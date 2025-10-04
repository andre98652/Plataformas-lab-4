package com.example.lab4

import android.os.Bundle
import android.content.res.Configuration
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab4.ui.theme.RestauranteTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RestauranteTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    // Snackbar para feedback accesible
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            // Ancho adaptable: cómodo en móvil, no gigante en tablet
            val maxContentWidth = 600.dp

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = maxContentWidth),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                val titleCd = stringResource(id = R.string.cd_title_home)

                Text(
                    text = stringResource(id = R.string.title_restaurant),
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics { contentDescription = titleCd },
                    softWrap = true
                )

                Button(
                    onClick = {
                        scope.launch {
                            val msg = context.getString(R.string.snackbar_order_received)
                            snackbarHostState.showSnackbar("😊 $msg")
                        }
                    }
                ) {
                    Text(
                        text = stringResource(id = R.string.action_make_order),
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                val conf = LocalConfiguration.current
                AssistiveInfo(fontScale = conf.fontScale)
            }
        }
    }
}

@Composable
private fun AssistiveInfo(fontScale: Float) {
    Text(
        text = stringResource(
            id = R.string.hint_accessibility,
            String.format("%.1f×", fontScale)
        ),
        style = MaterialTheme.typography.bodyMedium,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

// ------ PREVIEWS ------
@Preview(
    name = "Phone - Light",
    device = "spec:width=411dp,height=891dp,orientation=portrait", // teléfono típico (≈ Pixel 4)
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Composable
private fun PreviewPhoneLight() {
    RestauranteTheme(darkTheme = false) {
        Surface { HomeScreen() }
    }
}

@Preview(
    name = "Phone - Dark",
    device = "spec:width=411dp,height=891dp,orientation=portrait",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun PreviewPhoneDark() {
    RestauranteTheme(darkTheme = true) {
        Surface { HomeScreen() }
    }
}

@Preview(
    name = "Tablet - Light",
    device = "spec:width=1280dp,height=800dp,orientation=landscape", // tablet landscape
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Composable
private fun PreviewTabletLight() {
    RestauranteTheme(darkTheme = false) {
        Surface { HomeScreen() }
    }
}

@Preview(
    name = "Tablet - Dark",
    device = "spec:width=1280dp,height=800dp,orientation=landscape",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun PreviewTabletDark() {
    RestauranteTheme(darkTheme = true) {
        Surface { HomeScreen() }
    }
}
