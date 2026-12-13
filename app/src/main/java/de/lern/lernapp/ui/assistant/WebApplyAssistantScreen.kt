package de.lern.lernapp.ui.assistant

import android.annotation.SuppressLint
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import de.lern.lernapp.data.model.JobPosting
import de.lern.lernapp.data.model.UserProfile

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebApplyAssistantScreen(
    job: JobPosting,
    userProfile: UserProfile,
    coverLetterText: String,
    onBackClicked: () -> Unit
) {
    var webView: WebView? by remember { mutableStateOf(null) }
    val clipboardManager = LocalClipboardManager.current
    val snackbarHostState = remember { SnackbarHostState() }
    var snackbarMessage by remember { mutableStateOf("") }

    LaunchedEffect(snackbarMessage) {
        if (snackbarMessage.isNotEmpty()) {
            snackbarHostState.showSnackbar(snackbarMessage)
            snackbarMessage = ""
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(job.company, fontWeight = FontWeight.Bold)
                        Text(job.portalSource, style = MaterialTheme.typography.bodySmall)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClicked) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        clipboardManager.setText(AnnotatedString(coverLetterText))
                        snackbarMessage = "Cover letter copied to clipboard!"
                    }) {
                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy Cover Letter")
                    }

                    IconButton(onClick = {
                        val autoFillJs = """
                            (function() {
                                var inputs = document.querySelectorAll('input, textarea');
                                inputs.forEach(function(input) {
                                    var name = (input.name || input.id || input.placeholder || '').toLowerCase();
                                    if (name.includes('name') || name.includes('vorname') || name.includes('nachname')) {
                                        input.value = '${userProfile.fullName}';
                                    } else if (name.includes('email') || name.includes('e-mail')) {
                                        input.value = '${userProfile.email}';
                                    } else if (name.includes('phone') || name.includes('tel') || name.includes('telefon')) {
                                        input.value = '${userProfile.phone}';
                                    }
                                });
                            })();
                        """.trimIndent()

                        webView?.evaluateJavascript(autoFillJs, null)
                        snackbarMessage = "Auto-filled candidate details into form!"
                    }) {
                        Icon(Icons.Default.AutoFixHigh, contentDescription = "Auto Fill Form")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            AndroidView(
                factory = { context ->
                    WebView(context).apply {
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        webViewClient = WebViewClient()
                        loadUrl(job.applyUrl)
                        webView = this
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
