package br.joaoldsxyz.jldslauncher

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LauncherVisibilityTest {

    @Test
    fun deve_aparecer_na_lista_de_apps_iniciaveis() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val launchIntent = context.packageManager.getLaunchIntentForPackage(context.packageName)

        assertNotNull(
            "O launcher deve ter uma atividade LAUNCHER para aparecer na lista de apps",
            launchIntent
        )
    }
}
