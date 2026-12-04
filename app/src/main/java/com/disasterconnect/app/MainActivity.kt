
package com.disasterconnect.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.disasterconnect.app.data.local.entity.EmergencyReport
import com.disasterconnect.app.ui.theme.DisasterConnectTheme
import com.disasterconnect.app.ui.viewmodel.EmergencyReportViewModel
import com.disasterconnect.app.ui.viewmodel.EmergencyReportViewModelFactory

private val Blue = Color(0xFF1565C0)
private val Background = Color(0xFFF5F8FC)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as DisasterConnectApplication

        val viewModel = ViewModelProvider(
            this,
            EmergencyReportViewModelFactory(
                app.emergencyReportRepository
            )
        )[EmergencyReportViewModel::class.java]

        setContent {
            DisasterConnectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Background
                ) {
                    DisasterConnectApp(viewModel)
                }
            }
        }
    }
}

@Composable
fun DisasterConnectApp(
    viewModel: EmergencyReportViewModel
) {
    var screen by remember { mutableStateOf("home") }
    var userName by remember { mutableStateOf("") }
    var userEmail by remember { mutableStateOf("") }


    when (screen) {

        "home" -> HomeScreen(
            onLogin = { screen = "login" },
            onRegister = { screen = "register" }
        )

        "login" -> LoginScreen(
            onBack = { screen = "home" },
            onLogin = { email ->
                userEmail = email
                userName = email.substringBefore("@")
                screen = "dashboard"
            }
        )

        "register" -> RegisterScreen(
            onBack = { screen = "home" },
            onRegister = { name, email ->
                userName = name
                userEmail = email
                screen = "dashboard"
            }
        )

        "dashboard" -> DashboardScreen(
            userName = userName,
            onReport = { screen = "report" },
            onProfile = { screen = "profile" },
            onLogout = {
                userName = ""
                userEmail = ""
                screen = "home"
            }
        )

        "report" -> ReportScreen(
            viewModel = viewModel,
            onBack = { screen = "dashboard" }
        )

        "profile" -> ProfileScreen(
            name = userName,
            email = userEmail,
            onBack = { screen = "dashboard" },
            onLogout = {
                userName = ""
                userEmail = ""
                screen = "home"
            }
        )
    }
}


@Composable
fun HomeScreen(
    onLogin: () -> Unit,
    onRegister: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "DISASTERCONNECT",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Blue
        )

        Spacer(Modifier.height(12.dp))

        Text("Emergency Response & Disaster Support")

        Spacer(Modifier.height(40.dp))

        Button(
            onClick = onLogin,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("LOGIN")
        }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(
            onClick = onRegister,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("CREATE ACCOUNT")
        }

        Spacer(Modifier.height(30.dp))

        Text(
            "Help is just one step away.",
            color = Color.Gray
        )
    }
}

@Composable
fun LoginScreen(
    onBack: () -> Unit,
    onLogin: (String) -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Welcome Back",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Blue
        )

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email Address") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = { onLogin(email) },
            enabled = email.isNotBlank() && password.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("LOGIN")
        }

        TextButton(onClick = onBack) {
            Text("Back to Home")
        }
    }
}

@Composable
fun RegisterScreen(
    onBack: () -> Unit,
    onRegister: (String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Create Account",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Blue
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email Address") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { onRegister(name, email) },
            enabled = name.isNotBlank() &&
                    email.isNotBlank() &&
                    password.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("REGISTER")
        }

        TextButton(onClick = onBack) {
            Text("Back to Home")
        }
    }
}

@Composable
fun DashboardScreen(
    userName: String,
    onReport: () -> Unit,
    onProfile: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "DISASTERCONNECT",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = Blue
        )

        Spacer(Modifier.height(12.dp))

        Text("Welcome, $userName", fontSize = 20.sp)

        Text(
            "Emergency Support Dashboard",
            color = Color.Gray
        )

        Spacer(Modifier.height(35.dp))

        Button(
            onClick = onReport,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("REPORT AN EMERGENCY")
        }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(
            onClick = onProfile,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("MY PROFILE")
        }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("LOGOUT")
        }
    }
}

@Composable

fun ReportScreen(
    viewModel: EmergencyReportViewModel,
    onBack: () -> Unit
) {
    var category by remember { mutableStateOf("Flood") }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    var locationError by remember { mutableStateOf<String?>(null) }
    var descriptionError by remember { mutableStateOf<String?>(null) }

    var reportToDelete by remember {
        mutableStateOf<EmergencyReport?>(null)
    }

    val reports by viewModel.reports.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            "Report Emergency",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Blue
        )

        Spacer(Modifier.height(20.dp))

        Text(
            "Select Emergency Category",
            fontWeight = FontWeight.SemiBold
        )

        listOf(
            "Flood",
            "Fire",
            "Medical",
            "Road Blockage",
            "Missing Person",
            "Other"
        ).forEach { item ->
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = category == item,
                    onClick = { category = item }
                )

                Text(item)
            }
        }

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = location,
            onValueChange = {
                location = it
                locationError = null
                submitted = false
            },
            label = { Text("Emergency Location") },
            modifier = Modifier.fillMaxWidth(),
            isError = locationError != null
        )

        if (locationError != null) {
            Text(
                text = locationError!!,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp
            )
        }

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = {
                description = it
                descriptionError = null
                submitted = false
            },
            label = { Text("Describe the Emergency") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            isError = descriptionError != null
        )

        if (descriptionError != null) {
            Text(
                text = descriptionError!!,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp
            )
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                val cleanLocation = location.trim()
                val cleanDescription = description.trim()

                locationError = if (cleanLocation.isBlank()) {
                    "Please enter the emergency location."
                } else {
                    null
                }

                descriptionError = if (cleanDescription.isBlank()) {
                    "Please describe the emergency."
                } else {
                    null
                }

                submitted = false

                if (
                    cleanLocation.isNotBlank() &&
                    cleanDescription.isNotBlank()
                ) {
                    viewModel.addReport(
                        category = category,
                        location = cleanLocation,
                        description = cleanDescription
                    )

                    submitted = true
                    location = ""
                    description = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("SUBMIT REPORT")
        }

        if (submitted) {
            Spacer(Modifier.height(12.dp))

            Text(
                "Report submitted successfully!",
                color = Color(0xFF2E7D32),
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(Modifier.height(24.dp))

        Text(
            "Saved Emergency Reports (${reports.size})",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        if (reports.isEmpty()) {
            Text(
                "No emergency reports available yet.",
                color = Color.Gray
            )
        }

        reports.forEach { report ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        report.category,
                        fontWeight = FontWeight.Bold
                    )

                    Text("Location: ${report.location}")
                    Text("Description: ${report.description}")
                    Text("Status: ${report.status}")

                    Spacer(Modifier.height(10.dp))

                    OutlinedButton(
                        onClick = {
                            reportToDelete = report
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("DELETE REPORT")
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        TextButton(onClick = onBack) {
            Text("Back to Dashboard")
        }
    }

    reportToDelete?.let { report ->
        AlertDialog(
            onDismissRequest = {
                reportToDelete = null
            },
            title = {
                Text("Delete Emergency Report?")
            },
            text = {
                Text(
                    "Are you sure you want to delete this " +
                            "${report.category} report? " +
                            "This action cannot be undone."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteReport(report)
                        reportToDelete = null
                    }
                ) {
                    Text(
                        "DELETE",
                        color = Color(0xFFD32F2F)
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        reportToDelete = null
                    }
                ) {
                    Text("CANCEL")
                }
            }
        )
    }
}


@Composable

fun ProfileScreen(
    name: String,
    email: String,
    onBack: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "MY PROFILE",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Blue
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Account Information",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Name",
                    fontWeight = FontWeight.Bold,
                    color = Blue
                )

                Text(
                    text = name,
                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Email",
                    fontWeight = FontWeight.Bold,
                    color = Blue
                )

                Text(
                    text = email,
                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Account Type",
                    fontWeight = FontWeight.Bold,
                    color = Blue
                )

                Text(
                    text = "Demo Account",
                    fontSize = 17.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("BACK TO DASHBOARD")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD32F2F)
            )
        ) {
            Text("LOGOUT")
        }
    }
}
