package com.example

import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.data.model.UserConfidenceStance
import com.example.truthlens.ui.navigation.MainDestination
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class TruthLensPhase1Test {

    private lateinit var viewModel: TruthLensViewModel

    @Before
    fun setUp() {
        viewModel = TruthLensViewModel()
    }

    @Test
    fun testInitialNavigationAndFlagshipDemo() {
        val initialInv = viewModel.activeInvestigation.value
        assertNotNull(initialInv)
        assertEquals("Are There Two Gods in the Bible?", initialInv?.title)
        assertTrue(initialInv?.isFlagshipDemo == true)
        assertEquals(1, initialInv?.currentStep)
    }

    @Test
    fun testClaimCaptureInput() {
        val testClaim = "Jesus and the Old Testament reveal different gods."
        viewModel.onClaimTextChanged(testClaim)
        assertEquals(testClaim, viewModel.claimInputText.value)

        viewModel.onInputModeSelected("Speak")
        assertEquals("Speak", viewModel.claimInputMode.value)

        viewModel.onInputModeSelected("Screenshot")
        assertEquals("Screenshot", viewModel.claimInputMode.value)

        viewModel.onInputModeSelected("Share")
        assertEquals("Share", viewModel.claimInputMode.value)
    }

    @Test
    fun testClaimConfirmationAndAnalysis() {
        val claim = "Every spiritual experience is evidence of God."
        viewModel.onClaimTextChanged(claim)
        viewModel.analyzeCurrentClaim("User Typed")

        val active = viewModel.activeInvestigation.value
        assertNotNull(active)
        assertEquals(claim, active?.rawInput)
        assertTrue(active?.subclaims?.isNotEmpty() == true)
        assertEquals(2, active?.currentStep)
    }

    @Test
    fun testClaimPeelSubclaimManipulation() {
        val claim = "Jesus rejected the Old Testament."
        viewModel.onClaimTextChanged(claim)
        viewModel.analyzeCurrentClaim("User Typed")

        val initialCount = viewModel.activeInvestigation.value?.subclaims?.size ?: 0

        // Test adding a subclaim
        viewModel.addSubclaim("New subclaim assertion about the Law.")
        assertEquals(initialCount + 1, viewModel.activeInvestigation.value?.subclaims?.size)

        // Test editing a subclaim
        viewModel.editSubclaim(0, "Edited first assertion.")
        assertEquals("Edited first assertion.", viewModel.activeInvestigation.value?.subclaims?.get(0)?.statement)

        // Test splitting a subclaim
        val beforeSplit = viewModel.activeInvestigation.value?.subclaims?.size ?: 0
        viewModel.splitSubclaim(0)
        assertEquals(beforeSplit + 1, viewModel.activeInvestigation.value?.subclaims?.size)

        // Test removing a subclaim
        val beforeRemove = viewModel.activeInvestigation.value?.subclaims?.size ?: 0
        viewModel.removeSubclaim(0)
        assertEquals(beforeRemove - 1, viewModel.activeInvestigation.value?.subclaims?.size)
    }

    @Test
    fun testInvestigationStageProgression() {
        viewModel.startFlagshipDemo()
        assertEquals(1, viewModel.activeInvestigation.value?.currentStep)

        // Navigate through investigation stages
        viewModel.goToStep(3) // Peel
        assertEquals(3, viewModel.activeInvestigation.value?.currentStep)

        viewModel.goToStep(5) // Scripture Lens
        assertEquals(5, viewModel.activeInvestigation.value?.currentStep)

        viewModel.goToStep(12) // Assessment
        assertEquals(12, viewModel.activeInvestigation.value?.currentStep)
    }

    @Test
    fun testThemeModeSwitching() {
        assertEquals("System", viewModel.themeMode.value)

        viewModel.setThemeMode("Dark")
        assertEquals("Dark", viewModel.themeMode.value)

        viewModel.setThemeMode("Light")
        assertEquals("Light", viewModel.themeMode.value)
    }

    @Test
    fun testStartOverResetsInput() {
        viewModel.onClaimTextChanged("Some temporary claim")
        viewModel.startOver()
        assertEquals("", viewModel.claimInputText.value)
        assertEquals(1, viewModel.activeInvestigation.value?.currentStep)
    }

    @Test
    fun testUserConclusionPersistence() {
        viewModel.startFlagshipDemo()
        viewModel.saveUserConclusion(
            conclusion = "Jesus affirmed Yahweh as His Father.",
            reasons = "Gospel of John chapters 8 and 17.",
            stance = UserConfidenceStance.I_THINK
        )

        val active = viewModel.activeInvestigation.value
        assertEquals("Jesus affirmed Yahweh as His Father.", active?.userConclusion?.conclusionText)
        assertEquals(UserConfidenceStance.I_THINK, active?.userConclusion?.confidenceStance)
        assertTrue(active?.userConclusion?.isSaved == true)
    }
}
