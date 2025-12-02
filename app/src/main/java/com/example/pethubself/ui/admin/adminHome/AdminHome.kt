package com.example.pethubself.ui.admin.adminHome

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import com.example.pethubself.ui.components.AdminHeader

@Composable
fun AdminHomeScreen(){
    AdminHeader()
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
    AdminHeader()
}