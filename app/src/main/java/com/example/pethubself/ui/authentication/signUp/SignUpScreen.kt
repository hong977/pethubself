package com.example.pethubself.ui.authentication.signUp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pethubself.R
import com.example.pethubself.ui.components.AuthenticationButton
import com.example.pethubself.ui.components.AuthenticationGoogleButton
import com.example.pethubself.ui.components.AuthenticationImagesFooter
import com.example.pethubself.ui.components.AuthenticationTextField

@Composable
fun SignUpScreenVer(
    onNavigateToHome: () -> Unit,
    onNavigateToLogin: () -> Unit
){
    var emailInput by rememberSaveable { mutableStateOf("") }
    var passwordInput by rememberSaveable { mutableStateOf("") }
    var passwordInput2 by rememberSaveable { mutableStateOf("") }
    var isSignUp by rememberSaveable { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7E9))
            .padding(32.dp),
        color = Color(0xFFF8F7E9)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.returnbutton),
                    contentDescription = "Return Button",
                    modifier = Modifier
                        .size(30.dp)
                )
                Image(
                    painter = painterResource(id = R.drawable.logo_nobg),
                    contentDescription = "Logo",
                    modifier = Modifier
                        .padding(start = 55.dp)
                        .size(150.dp)
                )
            }

            Text(
                text="Register Account",
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

//            AuthenticationTextField(
//                value = emailInput,
//                onValueChange = {emailInput = it},
//                label = "Email",
//                leadingIcon = {
//                    Icon(
//                        painter = painterResource(R.drawable.profile_icon),
//                        contentDescription = "Email Icon",
//                        modifier = Modifier.size(40.dp)
//                    )
//                },
//                focusManager = focusManager,
//                modifier = Modifier.fillMaxWidth()
//            )
            Spacer(modifier = Modifier.height(25.dp))
//            AuthenticationTextField(
//                value = passwordInput,
//                onValueChange = {passwordInput = it},
//                label = "Password",
//                leadingIcon = {
//                    Icon(
//                        painter = painterResource(R.drawable.profile_icon),
//                        contentDescription = "Email Icon",
//                        modifier = Modifier.size(40.dp)
//                    )
//                },
//                modifier = Modifier.fillMaxWidth()
//            )
//            Spacer(modifier = Modifier.height(25.dp))
//            AuthenticationTextField(
//                value = passwordInput2,
//                onValueChange = {passwordInput2 = it},
//                label = "Confirm Password",
//                leadingIcon = {
//                    Icon(
//                        painter = painterResource(R.drawable.profile_icon),
//                        contentDescription = "Email Icon",
//                        modifier = Modifier.size(40.dp)
//                    )
//                },
//                modifier = Modifier.fillMaxWidth()
//            )


            Spacer(Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            )
            {
                Spacer(modifier = Modifier.weight(1f))
                Text("Already have an account?")
            }

            Spacer(Modifier.height(25.dp))

            AuthenticationButton(
                text = "Sign Up",
                onClick = {
                    isSignUp = true
                },
                modifier = Modifier
                    .width(200.dp),
                color = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFAC7F5E)
                )
            )

            Spacer(modifier = Modifier.weight(1f)) // Takes up all remaining space
            AuthenticationGoogleButton(
                icon =
                    {
                        Image(
                        painter = painterResource(R.drawable.google_nobg),
                        contentDescription = "Google Icon",
                        modifier = Modifier.size(20.dp)
                    )
                    }
            )
            Spacer(modifier = Modifier.height(20.dp))
            AuthenticationImagesFooter()
        }
    }
}

@Preview(
    showBackground = true,
    device = Devices.PIXEL_4
)@Composable
fun SignUpScreenPreview(){
    SignUpScreenVer(
        onNavigateToHome = {},
        onNavigateToLogin = {}
    )
}