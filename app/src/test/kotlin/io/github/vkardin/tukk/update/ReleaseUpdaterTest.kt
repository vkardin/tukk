package io.github.vkardin.tukk.update

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReleaseUpdaterTest {
    @Test
    fun `xiaomi phones get the installer's window`() {
        assertTrue(refusesSilentInstall("Xiaomi", "Redmi"))
        assertTrue(refusesSilentInstall("Xiaomi", "POCO"))
        assertFalse(refusesSilentInstall("Google", "google"))
    }

    @Test
    fun `a silent refusal is told from other failures`() {
        assertTrue(isSilentRefusal("INSTALL_FAILED_ABORTED: Permission denied"))
        assertFalse(isSilentRefusal("INSTALL_FAILED_ABORTED: User rejected permissions"))
        assertFalse(isSilentRefusal(null))
    }
}
