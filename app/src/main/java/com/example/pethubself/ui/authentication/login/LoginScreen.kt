package com.example.pethubself.ui.authentication.login

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontSynthesis.Companion.Weight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pethubself.R
import com.example.pethubself.ui.components.AuthenticationButton
import com.example.pethubself.ui.components.AuthenticationGoogleButton
import com.example.pethubself.ui.components.AuthenticationImagesFooter
import com.example.pethubself.ui.components.AuthenticationSwitch
import com.example.pethubself.ui.components.AuthenticationTextField

@Composable
fun LoginScreen(){
    var emailInput by rememberSaveable {mutableStateOf("")}
    var passwordInput by rememberSaveable { mutableStateOf("") }
    var rememberMe by rememberSaveable { mutableStateOf(false)}
    var isLoggedIn by rememberSaveable {mutableStateOf(false)}

    val focusManager = LocalFocusManager.current

    val isPotrait =
        LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPotrait){
        LoginScreenVer(
            focusManager = focusManager,
            emailInput = emailInput,
            onEmailInputChange = {emailInput = it},
            passwordInput = passwordInput,
            onPasswordInputChange = {passwordInput = it},
            rememberMe = rememberMe,
            onRememberMeChange = {newValue -> rememberMe = newValue},
            isLoggedIn = isLoggedIn,
            onLoginClick = {isLoggedIn = true},
            {},
            {}
        )
    }
    else{
        LoginScreenHor(
            focusManager = focusManager,
            emailInput = emailInput,
            onEmailInputChange = {emailInput = it},
            passwordInput = passwordInput,
            onPasswordInputChange = {passwordInput = it},
            rememberMe = rememberMe,
            onRememberMeChange = {newValue -> rememberMe = newValue},
            isLoggedIn = isLoggedIn,
            onLoginClick = {isLoggedIn = true},
            {},
            {}
        )
    }
}

@Composable
fun LoginScreenVer(
    focusManager : FocusManager,
    emailInput: String,
    onEmailInputChange: (String) -> Unit,
    passwordInput: String,
    onPasswordInputChange: (String) -> Unit,
    rememberMe: Boolean,
    onRememberMeChange: (Boolean) -> Unit,
    isLoggedIn: Boolean,
    onLoginClick: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToSignUp: () -> Unit
){
    Box(
        modifier = Modifier.fillMaxSize()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ){
                focusManager.clearFocus()
            }
    )
    {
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
                text="Login",
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            AuthenticationTextField(
                value = emailInput,
                onValueChange = onEmailInputChange,
                label = "Email",
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.profile_icon),
                        contentDescription = "Email Icon",
                        modifier = Modifier.size(40.dp)
                    )
                },
                focusManager = focusManager,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(25.dp))
            AuthenticationTextField(
                value = passwordInput,
                onValueChange = onPasswordInputChange,
                label = "Password",
                leadingIcon = {
                    Icon(
                        painter = painterResource(R.drawable.profile_icon),
                        contentDescription = "Email Icon",
                        modifier = Modifier.size(40.dp)
                    )
                },
                focusManager = focusManager,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(6.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            )
            {
                AuthenticationSwitch(
                    isChecked = rememberMe,
                    onCheckedChange = onRememberMeChange,
                    placeholder = "Remember me?"
                )
                Text("Don't have an account?")
            }

            Spacer(Modifier.height(25.dp))

            AuthenticationButton(
                text = "Login",
                onClick = onLoginClick,
                modifier = Modifier
                    .width(200.dp),
                color = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFAC7F5E)
                )
            )

            Spacer(modifier = Modifier.weight(1f)) // Takes up all remaining space
            AuthenticationGoogleButton(
                icon =
                    {Image(
                    painter = painterResource(R.drawable.google_nobg),
                    contentDescription = "Google Icon",
                    modifier = Modifier.size(20.dp)
                )},
                modifier = Modifier
                    .width(250.dp)
                    .height(50.dp)
                    .background(Color(0xFFEDE3D1))
            )
            Spacer(modifier = Modifier.height(20.dp))
            AuthenticationImagesFooter()
        }
    }}}

@Composable
fun LoginScreenHor(
    focusManager: FocusManager,
    emailInput: String,
    onEmailInputChange: (String) -> Unit,
    passwordInput: String,
    onPasswordInputChange: (String) -> Unit,
    rememberMe: Boolean,
    onRememberMeChange: (Boolean) -> Unit,
    isLoggedIn: Boolean,
    onLoginClick: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToSignUp: () -> Unit
){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7E9))
            .padding(32.dp)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
    ) {
        focusManager.clearFocus()
    }
    )
    {
        Row(){
           Column(){
               Image(
                   painter = painterResource(id = R.drawable.returnbutton),
                   contentDescription = "Return Button",
                   modifier = Modifier
                       .size(30.dp)
               )
               Image(
                   painter = painterResource(id = R.drawable.logo_pethub_nobg),
                   contentDescription = "Logo",
                   modifier = Modifier
                       .size(160.dp)
               )
               Text(
                   text = "Your pet's care, all in one place.",
                   fontSize=12.sp,
                   modifier = Modifier
               )
           }
            Spacer(modifier = Modifier.width(8.dp))
            Box( //Act as a black vertical line
                modifier = Modifier
                    .width(2.dp)
                    .fillMaxHeight()
                    .background(Color.Gray)
            )
            Spacer(modifier = Modifier.width(16.dp))

            Column(){
                Text(
                    text = "Login",
                    fontSize = 24.sp
                )
                Spacer(modifier = Modifier.height(5.dp))

                AuthenticationTextField(
                    value = emailInput,
                    onValueChange = onEmailInputChange,
                    label = "Email",
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.profile_icon),
                            contentDescription = "Email Icon",
                            modifier = Modifier.size(40.dp)
                        )
                    },
                    focusManager = focusManager,
                    modifier = Modifier.fillMaxWidth(0.8f)
                )
                Spacer(modifier = Modifier.height(16.dp))
                AuthenticationTextField(
                    value = passwordInput,
                    onValueChange = onPasswordInputChange,
                    label = "Password",
                    leadingIcon = {
                        Icon(
                            painter = painterResource(R.drawable.profile_icon),
                            contentDescription = "Email Icon",
                            modifier = Modifier.size(40.dp)
                        )
                    },
                    focusManager = focusManager,
                    modifier = Modifier.fillMaxWidth(0.8f)
                )

                Spacer(Modifier.height(6.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                )
                {
                    AuthenticationSwitch(
                        isChecked = rememberMe,
                        onCheckedChange = onRememberMeChange,
                        placeholder = "Remember me?"
                    )
                    Text("Don't have an account?")
                }

                Spacer(Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    AuthenticationGoogleButton(
                        icon =
                            {
                                Image(
                                    painter = painterResource(R.drawable.google_nobg),
                                    contentDescription = "Google Icon",
                                    modifier = Modifier.size(20.dp)
                                )
                            },
                        modifier = Modifier
                            .width(210.dp)
                            .height(40.dp)
                            .background(Color(0xFFEDE3D1))
                    )

                    AuthenticationButton(
                        text = "Login",
                        onClick = onLoginClick,
                        modifier = Modifier
                            .width(160.dp)
                            .height(40.dp),
                        color = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFAC7F5E)
                        )
                    )

                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    device = Devices.PIXEL_4,
    uiMode = Configuration.UI_MODE_NIGHT_NO or Configuration.UI_MODE_TYPE_NORMAL,
    widthDp = 640,
    heightDp = 360
)
@Composable
fun LoginScreenPreview(){
    LoginScreenHor(
        focusManager = LocalFocusManager.current,
        emailInput = "emailInput",
        onEmailInputChange = {},
        passwordInput = "passwordInput",
        onPasswordInputChange = { },
        rememberMe = false,
        onRememberMeChange = {},
        isLoggedIn = false,
        onLoginClick = {},
        {},
        {}
    )
}