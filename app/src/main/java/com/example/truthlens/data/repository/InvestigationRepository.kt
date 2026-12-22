package com.example.truthlens.data.repository

import com.example.truthlens.data.model.*
import com.example.truthlens.domain.engine.TruthLensEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InvestigationRepository {

    private val _investigations = MutableStateFlow<List<Investigation>>(emptyList())
    val investigations: StateFlow<List<Investigation>> = _investigations.asStateFlow()

    private val _activeInvestigation = MutableStateFlow<Investigation?>(null)
    val activeInvestigation: StateFlow<Investigation?> = _activeInvestigation.asStateFlow()

    init {
        // Initialize with the Flagship Demo
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        _investigations.value = listOf(demo)
        _activeInvestigation.value = demo
    }

    fun startFlagshipDemo(): Investigation {
        val demo = TruthLensEngine.createFlagshipDemoInvestigation()
        _activeInvestigation.value = demo
        saveOrUpdate(demo)
        return demo
    }

    fun startNewInvestigation(rawInput: String, inputType: String = "User Typed"): Investigation {
        val inv = TruthLensEngine.analyzeNewClaim(rawInput, inputType)
        _activeInvestigation.value = inv
        saveOrUpdate(inv)
        return inv
    }

    fun setActiveInvestigation(id: String) {
        val found = _investigations.value.find { it.id == id }
        if (found != null) {
            _activeInvestigation.value = found
        }
    }

    fun updateInvestigation(investigation: Investigation) {
        _activeInvestigation.value = investigation
        saveOrUpdate(investigation)
    }

    fun updateCurrentStep(step: Int) {
        _activeInvestigation.update { current ->
            current?.copy(currentStep = step, updatedAt = System.currentTimeMillis())
        }
        _activeInvestigation.value?.let { saveOrUpdate(it) }
    }

    fun updateSelectedSubclaim(index: Int) {
        _activeInvestigation.update { current ->
            current?.let { inv ->
                val updatedSubclaims = inv.subclaims.mapIndexed { i, sc ->
                    sc.copy(isSelected = i == index)
                }
                inv.copy(
                    subclaims = updatedSubclaims,
                    selectedSubclaimIndex = index,
                    updatedAt = System.currentTimeMillis()
                )
            }
        }
        _activeInvestigation.value?.let { saveOrUpdate(it) }
    }

    fun addSubclaim(statement: String) {
        _activeInvestigation.update { current ->
            current?.let { inv ->
                val newSc = Subclaim(
                    id = "sc-${inv.subclaims.size}",
                    statement = statement,
                    isSelected = false,
                    rationale = "User-added subclaim."
                )
                inv.copy(
                    subclaims = inv.subclaims + newSc,
                    updatedAt = System.currentTimeMillis()
                )
            }
        }
        _activeInvestigation.value?.let { saveOrUpdate(it) }
    }

    fun editSubclaim(index: Int, newStatement: String) {
        _activeInvestigation.update { current ->
            current?.let { inv ->
                if (index in inv.subclaims.indices) {
                    val updated = inv.subclaims.toMutableList()
                    updated[index] = updated[index].copy(statement = newStatement)
                    inv.copy(subclaims = updated, updatedAt = System.currentTimeMillis())
                } else inv
            }
        }
        _activeInvestigation.value?.let { saveOrUpdate(it) }
    }

    fun removeSubclaim(index: Int) {
        _activeInvestigation.update { current ->
            current?.let { inv ->
                if (inv.subclaims.size > 1 && index in inv.subclaims.indices) {
                    val updated = inv.subclaims.toMutableList()
                    updated.removeAt(index)
                    val newSelectedIndex = inv.selectedSubclaimIndex.coerceAtMost(updated.size - 1)
                    val remapped = updated.mapIndexed { i, sc -> sc.copy(isSelected = i == newSelectedIndex) }
                    inv.copy(subclaims = remapped, selectedSubclaimIndex = newSelectedIndex, updatedAt = System.currentTimeMillis())
                } else inv
            }
        }
        _activeInvestigation.value?.let { saveOrUpdate(it) }
    }

    fun splitSubclaim(index: Int) {
        _activeInvestigation.update { current ->
            current?.let { inv ->
                if (index in inv.subclaims.indices) {
                    val target = inv.subclaims[index]
                    val words = target.statement.split(" ")
                    val mid = words.size / 2
                    val part1 = words.take(mid).joinToString(" ").ifBlank { target.statement }
                    val part2 = words.drop(mid).joinToString(" ").ifBlank { "Secondary assertion of claim." }
                    val updated = inv.subclaims.toMutableList()
                    updated[index] = target.copy(statement = part1)
                    updated.add(index + 1, Subclaim("sc-${System.currentTimeMillis() % 10000}", part2, isSelected = false, rationale = "Split from previous subclaim."))
                    inv.copy(subclaims = updated, updatedAt = System.currentTimeMillis())
                } else inv
            }
        }
        _activeInvestigation.value?.let { saveOrUpdate(it) }
    }

    fun mergeSubclaimWithNext(index: Int) {
        _activeInvestigation.update { current ->
            current?.let { inv ->
                if (index in 0 until (inv.subclaims.size - 1)) {
                    val first = inv.subclaims[index]
                    val second = inv.subclaims[index + 1]
                    val mergedStatement = "${first.statement} and ${second.statement}"
                    val updated = inv.subclaims.toMutableList()
                    updated[index] = first.copy(statement = mergedStatement)
                    updated.removeAt(index + 1)
                    inv.copy(subclaims = updated, updatedAt = System.currentTimeMillis())
                } else inv
            }
        }
        _activeInvestigation.value?.let { saveOrUpdate(it) }
    }

    fun submitChallenge(submissionType: String, content: String, rationale: String) {
        val current = _activeInvestigation.value ?: return
        val updated = TruthLensEngine.challengeAssessment(current, submissionType, content, rationale)
        _activeInvestigation.value = updated
        saveOrUpdate(updated)
    }

    fun saveUserConclusion(conclusion: String, reasons: String, stance: UserConfidenceStance) {
        _activeInvestigation.update { current ->
            current?.copy(
                userConclusion = UserConclusion(
                    conclusionText = conclusion,
                    reasons = reasons,
                    confidenceStance = stance,
                    isSaved = true,
                    updatedAt = System.currentTimeMillis()
                ),
                updatedAt = System.currentTimeMillis()
            )
        }
        _activeInvestigation.value?.let { saveOrUpdate(it) }
    }

    fun deleteInvestigation(id: String) {
        _investigations.update { list -> list.filterNot { it.id == id } }
        if (_activeInvestigation.value?.id == id) {
            _activeInvestigation.value = _investigations.value.firstOrNull()
        }
    }

    private fun saveOrUpdate(inv: Investigation) {
        _investigations.update { list ->
            val index = list.indexOfFirst { it.id == inv.id }
            if (index >= 0) {
                list.toMutableList().apply { set(index, inv) }
            } else {
                listOf(inv) + list
            }
        }
    }
}
