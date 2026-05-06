package com.example.donutapp.presentation.login

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.donutapp.R
import com.example.donutapp.ui.theme.Gray
import com.example.donutapp.ui.theme.Primary

@Composable
fun LoginScreen(onClick: () -> Unit) {
    Box {
        BackgroundUI()
        CardUI(onClick)
    }
}

@Composable
fun BackgroundUI() {
    Column(modifier = Modifier.Companion.fillMaxSize()) {
        Box(
            contentAlignment = Alignment.Companion.TopCenter,
            modifier = Modifier.Companion.weight(0.70f)
        ) {
            Image(
                painter = painterResource(id = R.drawable.decoration),
                contentDescription = "colors",
            )
            Image(
                painter = painterResource(id = R.drawable.ellipse_1),
                contentDescription = "eclipse"
            )

            Image(
                painter = painterResource(id = R.drawable.dounts),
                contentDescription = "donuts",
                modifier = Modifier.Companion.size(197.dp)
            )
        }

        Image(
            painter = painterResource(id = R.drawable.dounts_2),
            contentDescription = "donuts",
            modifier = Modifier.Companion
                .align(alignment = Alignment.Companion.End)
                .offset(x = 65.dp, y = 65.dp)
                .width(350.dp),
            contentScale = ContentScale.Companion.Crop
        )
    }
}

@Composable
fun CardUI(onClick: () -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.Companion
            .fillMaxSize()
            .padding(horizontal = 48.dp, vertical = 180.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.Companion.CenterHorizontally,
            modifier = Modifier.Companion
                .fillMaxSize()
                .background(Color.Companion.White)
        ) {
            ButtonsUI()
            TextFieldUI("Email")
            TextFieldUI("Password")
            ForgetPasswordText(Modifier.Companion.align(alignment = Alignment.Companion.End))
            SignInButton(onClick)
            DividerUI()
            IconsUI(onClick)
        }
    }
}

@Composable
fun ButtonsUI() {
    var isSignInSelected by remember { mutableStateOf(true) }
    Surface(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .padding(horizontal = 45.dp)
            .padding(top = 48.dp)
            .border(
                width = 1.dp,
                color = Primary,
                shape = RoundedCornerShape(24.dp)
            ),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(50),
        color = Color.Companion.White,
    ) {
        Row(
            modifier = Modifier.Companion.fillMaxWidth(),
            verticalAlignment = Alignment.Companion.CenterVertically
        ) {
            if (isSignInSelected) {
                MyText(
                    "Sign In", Modifier.Companion
                        .weight(1f)
                        .background(
                            Primary, androidx.compose.foundation.shape.RoundedCornerShape(50)
                        )
                        .clickable { isSignInSelected = true },
                    color = Color.Companion.White
                )
                MyText(
                    "Sign Up",
                    Modifier.Companion
                        .weight(1f)
                        .clickable { isSignInSelected = false },
                    color = Primary
                )
            } else {
                MyText(
                    "Sign In",
                    Modifier.Companion
                        .weight(1f)
                        .clickable { isSignInSelected = true },
                    color = Primary
                )
                MyText(
                    "Sign Up", Modifier.Companion
                        .weight(1f)
                        .background(
                            Primary,
                            androidx.compose.foundation.shape.RoundedCornerShape(50)
                        )
                        .clickable { isSignInSelected = false },
                    color = Color.Companion.White
                )
            }
        }
    }
}

@Composable
fun MyText(txt: String, modifier: Modifier, color: Color) {
    Text(
        text = txt,
        modifier = modifier.padding(vertical = 8.dp),
        textAlign = TextAlign.Companion.Center,
        color = color,
        fontSize = 12.sp,
        fontWeight = FontWeight.Companion.Medium
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextFieldUI(placeHolder: String) {
    var text by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier.Companion
            .padding(horizontal = 32.dp)
            .fillMaxWidth()
    ) {
        BasicTextField(
            value = text,
            onValueChange = { text = it },
            visualTransformation = if (placeHolder == "Password" && !isPasswordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.Companion.None
            },
            modifier = Modifier.Companion
                .padding(top = 24.dp)
                .fillMaxWidth(),
        ) { innerTextField ->
            TextFieldDefaults.DecorationBox(
                value = text,
                innerTextField = innerTextField,
                enabled = true,
                singleLine = true,
                visualTransformation = VisualTransformation.Companion.None,
                interactionSource = remember { MutableInteractionSource() },
                placeholder = {
                    Text(
                        text = placeHolder, color = Gray,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Companion.Normal
                    )
                },
                contentPadding = PaddingValues(0.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.Companion.Transparent,
                    unfocusedIndicatorColor = Gray,
                ),
            )
        }
        if (placeHolder == "Password") {
            Image(
                painter = painterResource(
                    if (isPasswordVisible)
                        R.drawable.baseline_visibility_off_24
                    else
                        R.drawable.baseline_visibility_24
                ), contentDescription = null,
                colorFilter = ColorFilter.Companion.tint(Gray),
                modifier = Modifier.Companion
                    .align(Alignment.Companion.BottomEnd)
                    .clickable { isPasswordVisible = !isPasswordVisible }
                    .padding(vertical = 8.dp, horizontal = 4.dp)
                    .size(9.dp)
            )
        }
    }
}

@Composable
fun ForgetPasswordText(modifier: Modifier) {
    val context = LocalContext.current
    Text(
        "Forgot password?", color = Gray,
        modifier = modifier
            .padding(end = 32.dp, top = 8.dp)
            .clickable { Toast.makeText(context, "Forgot password", Toast.LENGTH_SHORT).show() },
        fontSize = 8.sp,
        fontWeight = FontWeight.Companion.Normal
    )
}

@Composable
fun SignInButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Primary),
        modifier = Modifier.Companion
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 32.dp)
            .padding(top = 24.dp)
    ) {
        Text(
            "Sign In",
            fontSize = 14.sp,
            color = Color.Companion.White,
            fontWeight = FontWeight.Companion.Bold
        )
    }
}

@Composable
fun DividerUI() {
    Row(
        verticalAlignment = Alignment.Companion.CenterVertically,
        modifier = Modifier.Companion.padding(vertical = 10.dp, horizontal = 32.dp)
    ) {
        HorizontalDivider(modifier = Modifier.Companion.weight(0.40f), color = Gray)
        Text("or", modifier = Modifier.Companion.padding(horizontal = 15.dp), color = Gray)
        HorizontalDivider(modifier = Modifier.Companion.weight(0.40f), color = Gray)
    }
}

@Composable
fun IconsUI(onClick: () -> Unit) {
    Row(modifier = Modifier.Companion.padding(vertical = 20.dp)) {
        MyIcon(R.drawable.ic_facebook, "facebook", onClick)
        MyIcon(R.drawable.ic_google, "google", onClick)
    }
}

@Composable
fun MyIcon(icon: Int, iconDescription: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier.Companion
            .size(60.dp)
            .padding(6.dp)
            .clip(CircleShape)
            .border(1.dp, Gray, CircleShape)
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(id = icon), contentDescription = iconDescription,
            modifier = Modifier.Companion.padding(10.dp)
        )
    }
}