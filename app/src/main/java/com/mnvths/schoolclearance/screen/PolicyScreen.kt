package com.mnvths.schoolclearance.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

private val SchoolBlue = Color(0xFF0038A8)
private val BackgroundGray = Color(0xFFF5F5F5)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PolicyScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("App Policies", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = SchoolBlue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = BackgroundGray
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                PolicySection(
                    title = "Privacy Policy",
                    icon = Icons.Default.PrivacyTip,
                    content = """
                        The School Clearance System is committed to protecting your privacy.

                        1. Data Collection: We collect essential student information including Student ID, Name, Grade Level, and Section to facilitate the clearance process.

                        2. Data Usage: Your data is exclusively used for tracking clearance status and generating necessary school reports.

                        3. Data Sharing: Your information is only accessible by authorized school administrators and signatories. We do not share your data with third parties.

                        4. Data Retention: Records are maintained for the duration of your academic stay and as required by school policy.
                    """.trimIndent()
                )
            }

            item {
                PolicySection(
                    title = "Terms of Service",
                    icon = Icons.Default.Gavel,
                    content = """
                        By using this system, you agree to the following terms:

                        1. User Conduct: Users must not attempt to falsify clearance records or bypass security measures.

                        2. Account Security: You are responsible for maintaining the confidentiality of your login credentials.

                        3. Accuracy: Users must ensure that all information provided is accurate and up to date.

                        4. System Availability: While we strive for 24/7 availability, maintenance may occasionally cause downtime.
                    """.trimIndent()
                )
            }

            item {
                PolicySection(
                    title = "Clearance Guidelines",
                    icon = Icons.Default.Info,
                    content = """
                        To ensure a smooth clearance process, please follow these guidelines:

                        1. Requirement Completion: Students must fulfill all academic and financial obligations before seeking clearance from signatories.

                        2. Digital Approval: Clearance is only official when marked as "Cleared" by the respective signatory in this system.

                        3. Deadlines: All clearance items must be completed before the school-mandated deadline for each term.

                        4. Disputes: Any discrepancies in clearance status should be addressed directly with the concerned signatory or the administrator.
                    """.trimIndent()
                )
            }

            item {
                PolicySection(
                    title = "Security",
                    icon = Icons.Default.Security,
                    content = """
                        We implement various security measures to safeguard your information:

                        1. Encrypted Communication: All data transmitted between your device and our servers is encrypted.

                        2. Role-Based Access: Access to administrative functions is strictly restricted to authorized personnel.

                        3. Password Policy: Users are encouraged to use strong, unique passwords and update them periodically.
                    """.trimIndent()
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Last updated: October 2023",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun PolicySection(title: String, icon: ImageVector, content: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = null, tint = SchoolBlue)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = SchoolBlue
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 20.sp,
                color = Color.DarkGray
            )
        }
    }
}
