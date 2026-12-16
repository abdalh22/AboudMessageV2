package com.aboud.message

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ChatMessage(
    val text: String,
    val isMe: Boolean
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                AboudMessageApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboudMessageApp() {
    val blackBg = Color(0xFF0B0B0D)
    val darkCard = Color(0xFF17171B)
    val goldPrimary = Color(0xFFD4AF37)
    val goldSoft = Color(0xFF2B230E)
    val textLight = Color(0xFFF5F5F7)

    var inputText by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf(
            ChatMessage("أهلاً بك في عبود مسج، الدردشة جاهزة باللغة العربية.", isMe = false),
            ChatMessage("تصميم أسود وذهبي أنيق — اكتب رسالتك الأولى هنا.", isMe = false)
        )
    }

    Scaffold(
        containerColor = blackBg,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "عبود مسج",
                        color = goldPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = darkCard,
                    titleContentColor = goldPrimary
                )
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(darkCard)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text(
                            text = "اكتب رسالة...",
                            color = Color(0xFF9A9AA0)
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = goldPrimary,
                        unfocusedBorderColor = Color(0xFF34343C),
                        focusedTextColor = textLight,
                        unfocusedTextColor = textLight,
                        cursorColor = goldPrimary,
                        focusedContainerColor = blackBg,
                        unfocusedContainerColor = blackBg
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        val cleanText = inputText.trim()
                        if (cleanText.isNotEmpty()) {
                            messages.add(ChatMessage(cleanText, isMe = true))
                            inputText = ""
                        }
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .background(goldPrimary, RoundedCornerShape(24.dp))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "إرسال",
                        tint = blackBg
                    )
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { msg ->
                val bubbleColor = if (msg.isMe) goldSoft else darkCard
                val borderTint = if (msg.isMe) goldPrimary else Color(0xFF282830)
                val align = if (msg.isMe) Alignment.End else Alignment.Start

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = align
                ) {
                    Surface(
                        color = bubbleColor,
                        shape = RoundedCornerShape(16.dp),
                        tonalElevation = 2.dp
                    ) {
                        Text(
                            text = msg.text,
                            color = if (msg.isMe) Color(0xFFFFE58F) else textLight,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Box(
                        modifier = Modifier
                            .width(24.dp)
                            .height(2.dp)
                            .background(borderTint)
                    )
                }
            }
        }
    }
}
