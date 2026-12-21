package br.joaoldsxyz.jldslauncher

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun deve_exibir_a_tela_inicial() {
        composeRule.onNodeWithTag("home_root").assertIsDisplayed()
    }

    @Test
    fun deve_abrir_a_gaveta_pelo_botao_acessivel() {
        composeRule.onNodeWithTag("open_drawer_button").performClick()

        composeRule.onNodeWithTag("app_drawer").assertIsDisplayed()
    }
}
