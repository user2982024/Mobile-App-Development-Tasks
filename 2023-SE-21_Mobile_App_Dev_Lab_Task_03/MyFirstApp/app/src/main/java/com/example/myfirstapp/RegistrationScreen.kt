
package com.example.myfirstapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfirstapp.ui.theme.MyFirstAppTheme
import android.util.Patterns

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen() {

    // Text field states
    var fullName by remember { mutableStateOf("") }
    var rollNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    // Programme dropdown states
    var selectedProgramme by remember {
        mutableStateOf("Select programme")
    }

    var programmeExpanded by remember {
        mutableStateOf(false)
    }

    val programmes = listOf(
        "Software Engineering Technology",
        "Computer Science",
        "Information Technology"
    )

    // Study mode state
    var selectedStudyMode by remember {
        mutableStateOf("")
    }

    // Interest checkbox states
    var mobileDevelopment by remember {
        mutableStateOf(false)
    }

    var webDevelopment by remember {
        mutableStateOf(false)
    }

    var softwareTesting by remember {
        mutableStateOf(false)
    }

    // Course updates switch state
    var receiveCourseUpdates by remember {
        mutableStateOf(false)
    }

    // Weekly study hours slider state
    var weeklyStudyHours by remember {
        mutableStateOf(0f)
    }

    // Form submission states
    var hasSubmitted by remember {
        mutableStateOf(false)
    }

    var registrationSuccessful by remember {
        mutableStateOf(false)
    }

    // Validation conditions
    val isFullNameInvalid = fullName.isBlank()
    val isRollNumberInvalid = rollNumber.isBlank()
    val isEmailInvalid = email.isBlank() ||
            !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    val isProgrammeInvalid = selectedProgramme == "Select programme"
    val isStudyModeInvalid = selectedStudyMode.isBlank()

    // Overall form validation
    val isFormValid =
        !isFullNameInvalid &&
                !isRollNumberInvalid &&
                !isEmailInvalid &&
                !isProgrammeInvalid &&
                !isStudyModeInvalid

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Student Registration Form",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Please enter your details below.",
            style = MaterialTheme.typography.bodyMedium
        )

        // Full Name
        OutlinedTextField(
            value = fullName,
            onValueChange = {
                fullName = it
                registrationSuccessful = false
            },
            label = { Text("Full Name") },
            placeholder = { Text("Enter your full name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = hasSubmitted && isFullNameInvalid,
            supportingText = {
                if (hasSubmitted && isFullNameInvalid) {
                    Text("Full name is required")
                }
            }
        )

        // Roll Number
        OutlinedTextField(
            value = rollNumber,
            onValueChange = {
                rollNumber = it
                registrationSuccessful = false
            },
            label = { Text("Roll Number") },
            placeholder = { Text("Enter your roll number") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = hasSubmitted && isRollNumberInvalid,
            supportingText = {
                if (hasSubmitted && isRollNumberInvalid) {
                    Text("Roll number is required")
                }
            }
        )

        // Email Address
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                registrationSuccessful = false
            },
            label = { Text("Email Address") },
            placeholder = { Text("Enter your email address") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            isError = hasSubmitted && isEmailInvalid,
            supportingText = {
                if (hasSubmitted && isEmailInvalid) {
                    Text(
                        text = if (email.isBlank()) {
                            "Email address is required"
                        } else {
                            "Please enter a valid email address"
                        }
                    )
                }
            }
        )

        // Programme Dropdown
        Text(
            text = "Programme",
            style = MaterialTheme.typography.titleMedium
        )

        ExposedDropdownMenuBox(
            expanded = programmeExpanded,
            onExpandedChange = {
                programmeExpanded = !programmeExpanded
            }
        ) {

            OutlinedTextField(
                value = selectedProgramme,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = programmeExpanded
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                singleLine = true,
                isError = hasSubmitted && isProgrammeInvalid
            )

            ExposedDropdownMenu(
                expanded = programmeExpanded,
                onDismissRequest = {
                    programmeExpanded = false
                }
            ) {
                programmes.forEach { programme ->

                    DropdownMenuItem(
                        text = {
                            Text(programme)
                        },
                        onClick = {
                            selectedProgramme = programme
                            programmeExpanded = false
                            registrationSuccessful = false
                        }
                    )
                }
            }
        }

        if (hasSubmitted && isProgrammeInvalid) {
            Text(
                text = "Please select a programme",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        // Study Mode
        Text(
            text = "Study Mode",
            style = MaterialTheme.typography.titleMedium
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedStudyMode == "On campus",
                    onClick = {
                        selectedStudyMode = "On campus"
                        registrationSuccessful = false
                    }
                )

                Text(
                    text = "On campus",
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .clickable {
                            selectedStudyMode = "On campus"
                            registrationSuccessful = false
                        }
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedStudyMode == "Online",
                    onClick = {
                        selectedStudyMode = "Online"
                        registrationSuccessful = false
                    }
                )

                Text(
                    text = "Online",
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .clickable {
                            selectedStudyMode = "Online"
                            registrationSuccessful = false
                        }
                )
            }
        }

        if (hasSubmitted && isStudyModeInvalid) {
            Text(
                text = "Please select a study mode",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        // Areas of Interest
        Text(
            text = "Areas of Interest",
            style = MaterialTheme.typography.titleMedium
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = mobileDevelopment,
                    onCheckedChange = {
                        mobileDevelopment = it
                        registrationSuccessful = false
                    }
                )

                Text(
                    text = "Mobile Development",
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .clickable {
                            mobileDevelopment = !mobileDevelopment
                            registrationSuccessful = false
                        }
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = webDevelopment,
                    onCheckedChange = {
                        webDevelopment = it
                        registrationSuccessful = false
                    }
                )

                Text(
                    text = "Web Development",
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .clickable {
                            webDevelopment = !webDevelopment
                            registrationSuccessful = false
                        }
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = softwareTesting,
                    onCheckedChange = {
                        softwareTesting = it
                        registrationSuccessful = false
                    }
                )

                Text(
                    text = "Software Testing",
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .clickable {
                            softwareTesting = !softwareTesting
                            registrationSuccessful = false
                        }
                )
            }
        }

        // Receive Course Updates
        Text(
            text = "Course Updates",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Receive course updates",
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        receiveCourseUpdates = !receiveCourseUpdates
                        registrationSuccessful = false
                    }
            )

            Switch(
                checked = receiveCourseUpdates,
                onCheckedChange = {
                    receiveCourseUpdates = it
                    registrationSuccessful = false
                }
            )
        }

        // Weekly Study Hours
        Text(
            text = "Weekly Study Hours",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "${weeklyStudyHours.toInt()} hours per week",
            style = MaterialTheme.typography.bodyMedium
        )

        Slider(
            value = weeklyStudyHours,
            onValueChange = {
                weeklyStudyHours = it
                registrationSuccessful = false
            },
            valueRange = 0f..20f,
            steps = 19
        )

        // Register and Reset Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Button(
                onClick = {
                    hasSubmitted = true
                    registrationSuccessful = isFormValid
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Register")
            }

            OutlinedButton(
                onClick = {
                    // Reset text fields
                    fullName = ""
                    rollNumber = ""
                    email = ""

                    // Reset programme
                    selectedProgramme = "Select programme"
                    programmeExpanded = false

                    // Reset study mode
                    selectedStudyMode = ""

                    // Reset interests
                    mobileDevelopment = false
                    webDevelopment = false
                    softwareTesting = false

                    // Reset course updates
                    receiveCourseUpdates = false

                    // Reset study hours
                    weeklyStudyHours = 0f

                    // Clear validation and success messages
                    hasSubmitted = false
                    registrationSuccessful = false
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Reset")
            }
        }

        // Validation Success Message
        if (registrationSuccessful) {
            Text(
                text = "Registration form completed successfully.",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationScreenPreview() {
    MyFirstAppTheme {
        RegistrationScreen()
    }
}
