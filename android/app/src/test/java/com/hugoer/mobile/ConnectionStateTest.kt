package com.hugoer.mobile

import com.hugoer.mobile.data.model.SiteProfile
import org.junit.Assert.assertEquals
import org.junit.Test

class ConnectionStateTest {
    @Test
    fun discardingVerificationRestoresEmptyConfigTab() {
        val emptyConfig = AppUiState(selectedTab = AppTab.CONFIG)
        val verified = emptyConfig.copy(
            verifiedSite = SiteProfile(owner = "owner", repository = "site"),
            verificationSummary = "verified"
        )
        assertEquals(emptyConfig, verified.withoutVerification())
        assertEquals(emptyConfig, emptyConfig.copy(error = "invalid input").withoutVerification())
    }
}
