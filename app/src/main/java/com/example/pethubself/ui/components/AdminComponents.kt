package com.example.pethubself.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pethubself.R
import com.example.pethubself.ui.authentication.login.LoginScreenHor

@Composable
fun AdminHeader(){
    Column(
        modifier = Modifier
        .fillMaxWidth()
    ){
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ){
            Image(
                painter = painterResource(R.drawable.pethub_rvbg),
                contentDescription = "PetHub",
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 24.dp)
                    .size(32.dp)
            )
            Image(
                painter = painterResource(R.drawable.logout),
                contentDescription = "Logout"
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .background(Color.Gray)
        ){}
    }
}

@Composable
fun AdminFooter(
    currentPage: String
){
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(Color.Black)
        ){}
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .weight(1f)
                    .background(
                    if (currentPage == "Home") Color(0xFFE0E0E0) else Color.Transparent
                    )
                    .padding(
                        vertical = 4.dp
                    )
            ) {
                Image(
                    painter = painterResource(R.drawable.admin_footer_home),
                    contentDescription = "Footer Home logo",
                    modifier = Modifier.size(32.dp)
                )
                Text("Home")
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.weight(1f)
            ) {
                Image(
                    painter = painterResource(R.drawable.admin_footer_stock),
                    contentDescription = "Footer stock logo",
                    modifier = Modifier.size(32.dp)
                )
                Text("Stock")
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.weight(1f)
            ) {
                Image(
                    painter = painterResource(R.drawable.admin_footer_service),
                    contentDescription = "Footer service logo",
                    modifier = Modifier.size(32.dp)
                )
                Text("Service")
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.weight(1f)
            ) {
                Image(
                    painter = painterResource(R.drawable.admin_footer_qr),
                    contentDescription = "Footer QR logo",
                    modifier = Modifier.size(32.dp)
                )
                Text("Scanner")
            }
        }
        
    }
}

@Preview(
    showBackground = true,
    device = Devices.PIXEL_4,
    uiMode = Configuration.UI_MODE_NIGHT_NO or Configuration.UI_MODE_TYPE_NORMAL,
    widthDp = 360,
    heightDp = 640
)
@Composable
fun AdminPreview(){
    AdminFooter("Home")
}