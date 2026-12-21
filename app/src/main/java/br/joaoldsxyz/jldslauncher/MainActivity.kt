package br.joaoldsxyz.jldslauncher

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                LauncherScreen()
            }
        }
    }
}

@Composable
private fun LauncherScreen() {
    val drawerOpen = remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_root")
    ) {
        Button(
            onClick = { drawerOpen.value = true },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
                .heightIn(min = 48.dp)
                .testTag("open_drawer_button")
        ) {
            Text(stringResource(R.string.open_drawer))
        }

        if (drawerOpen.value) {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("app_drawer")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.app_drawer_title))
                }
            }
        }
    }
}
