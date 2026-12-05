package com.example.baitaptuan4
// GIỮ NGUYÊN dòng package của bạn ở đây, ví dụ:
// package com.example.uicomponents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

val Blue = Color(0xFF2196F3)
val LightBlue = Color(0xFFBBDEFB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme { AppNav() }
        }
    }
}

// ---------- NAVIGATION ----------
@Composable
fun AppNav() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "welcome") {
        composable("welcome") { WelcomeScreen { nav.navigate("list") } }
        composable("list") { ListScreen(nav) }
        composable("text") { TextDetailScreen { nav.popBackStack() } }
        composable("image") { ImageScreen { nav.popBackStack() } }
        composable("textfield") { TextFieldScreen { nav.popBackStack() } }
        composable("column") { ColumnScreen { nav.popBackStack() } }
        composable("row") { RowScreen { nav.popBackStack() } }
    }
}

// ---------- KHUNG CHUNG CHO MÀN CHI TIẾT ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScaffold(title: String, onBack: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(title, color = Blue) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Blue)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize(),
            content = content
        )
    }
}

// ---------- MÀN 1: WELCOME ----------
@Composable
fun WelcomeScreen(onReady: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        Image(
            painter = painterResource(R.drawable.jetpack),
            contentDescription = null,
            modifier = Modifier.size(150.dp)
        )
        Spacer(Modifier.height(24.dp))
        Text("Jetpack Compose", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(Modifier.height(8.dp))
        Text(
            "Jetpack Compose is a modern UI toolkit for building native Android applications using a declarative programming approach.",
            textAlign = TextAlign.Center,
            fontSize = 13.sp
        )
        Spacer(Modifier.weight(1f))
        Button(
            onClick = onReady,
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(25.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Blue)
        ) { Text("I'm ready") }
    }
}

// ---------- MÀN 2: DANH SÁCH ----------
@Composable
fun SectionTitle(text: String) {
    Text(text, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp, bottom = 4.dp))
}

@Composable
fun ItemCard(title: String, desc: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = LightBlue),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(desc, fontSize = 14.sp)
        }
    }
}

@Composable
fun ListScreen(nav: NavController) {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text(
                "UI Components List", color = Blue, fontSize = 20.sp,
                modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center
            )
        }
        item { SectionTitle("Display") }
        item { ItemCard("Text", "Displays text") { nav.navigate("text") } }
        item { ItemCard("Image", "Displays an image") { nav.navigate("image") } }
        item { SectionTitle("Input") }
        item { ItemCard("TextField", "Input field for text") { nav.navigate("textfield") } }
        item { ItemCard("PasswordField", "Input field for passwords") { nav.navigate("textfield") } }
        item { SectionTitle("Layout") }
        item { ItemCard("Column", "Arranges elements vertically") { nav.navigate("column") } }
        item { ItemCard("Row", "Arranges elements horizontally") { nav.navigate("row") } }
    }
}

// ---------- MÀN 3: TEXT DETAIL ----------
@Composable
fun TextDetailScreen(onBack: () -> Unit) {
    DetailScaffold("Text Detail", onBack) {
        val styled = buildAnnotatedString {
            append("The ")
            withStyle(SpanStyle(textDecoration = TextDecoration.LineThrough)) { append("quick ") }
            withStyle(SpanStyle(color = Color(0xFFB8860B), fontSize = 36.sp)) { append("Brown\n") }
            append("fox ")
            withStyle(SpanStyle(letterSpacing = 8.sp)) { append("jumps ") }
            withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic)) { append("over\n") }
            withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) { append("the ") }
            withStyle(SpanStyle(fontFamily = FontFamily.Cursive, fontStyle = FontStyle.Italic)) { append("lazy ") }
            append("dog.")
        }
        Spacer(Modifier.height(80.dp))
        Text(styled, fontSize = 28.sp, lineHeight = 44.sp)
    }
}

// ---------- MÀN 4: IMAGES ----------
@Composable
fun ImageScreen(onBack: () -> Unit) {
    DetailScaffold("Images", onBack) {
        val url = "https://giaothongvantaitphcm.edu.vn/wp-content/uploads/2025/01/Logo-GTVT.png"
        AsyncImage(
            model = url,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(180.dp),
            contentScale = ContentScale.Fit
        )
        Text(url, fontSize = 11.sp, textDecoration = TextDecoration.Underline,
            modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        Spacer(Modifier.height(24.dp))
        Image(
            painter = painterResource(R.drawable.truong), // tên file ảnh bạn đã thêm ở Bước 4
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(180.dp),
            contentScale = ContentScale.Crop
        )
        Text("In app", fontSize = 12.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
    }
}

// ---------- MÀN 5: TEXTFIELD ----------
@Composable
fun TextFieldScreen(onBack: () -> Unit) {
    DetailScaffold("TextField", onBack) {
        var input by remember { mutableStateOf("") }
        var pass by remember { mutableStateOf("") }
        Spacer(Modifier.height(60.dp))
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            placeholder = { Text("Thông tin nhập") },
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            if (input.isEmpty()) "Tự động cập nhật dữ liệu theo textfield" else input,
            color = Color.Red, fontSize = 13.sp,
            modifier = Modifier.padding(top = 8.dp)
        )
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            placeholder = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// ---------- MÀN 6: COLUMN ----------
@Composable
fun ColumnScreen(onBack: () -> Unit) {
    DetailScaffold("Column Layout", onBack) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(4) {
                Box(Modifier.fillMaxWidth().height(48.dp)
                    .background(Color(0xFF90CAF9), RoundedCornerShape(8.dp)))
            }
        }
    }
}

// ---------- MÀN 7: ROW ----------
@Composable
fun RowScreen(onBack: () -> Unit) {
    DetailScaffold("Row Layout", onBack) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(4) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(Color(0xFF90CAF9), Color(0xFF3B82F6), Color(0xFF90CAF9)).forEach { c ->
                        Box(Modifier.weight(1f).height(48.dp).background(c, RoundedCornerShape(8.dp)))
                    }
                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllComponentsScreen(onBack: () -> Unit) {
    DetailScaffold("All Components", onBack) {
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Button
            Button(onClick = { }) { Text("Button") }
            HorizontalDivider()

            // Toggle
            var on by remember { mutableStateOf(false) }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Toggle", Modifier.weight(1f))
                Switch(checked = on, onCheckedChange = { on = it })
            }

            // Checkbox
            var checked by remember { mutableStateOf(false) }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = checked, onCheckedChange = { checked = it })
                Text("Checkbox")
            }

            // RadioButton
            var selected by remember { mutableStateOf("A") }
            Row(verticalAlignment = Alignment.CenterVertically) {
                listOf("A", "B", "C").forEach { opt ->
                    RadioButton(selected = selected == opt, onClick = { selected = opt })
                    Text(opt)
                }
            }

            // Slider
            var value by remember { mutableFloatStateOf(0.3f) }
            Slider(value = value, onValueChange = { value = it })
            Text("Giá trị: ${(value * 100).toInt()}")
            HorizontalDivider()

            // Picker
            val options = listOf("Hà Nội", "Đà Nẵng", "TP.HCM")
            var expanded by remember { mutableStateOf(false) }
            var picked by remember { mutableStateOf(options[0]) }
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                OutlinedTextField(
                    value = picked, onValueChange = {}, readOnly = true,
                    label = { Text("Picker") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    options.forEach {
                        DropdownMenuItem(text = { Text(it) }, onClick = { picked = it; expanded = false })
                    }
                }
            }

            // DatePicker
            var showDate by remember { mutableStateOf(false) }
            val dateState = rememberDatePickerState()
            Button(onClick = { showDate = true }) { Text("Chọn ngày") }
            dateState.selectedDateMillis?.let { Text("Đã chọn (millis): $it") }
            if (showDate) {
                DatePickerDialog(
                    onDismissRequest = { showDate = false },
                    confirmButton = { TextButton(onClick = { showDate = false }) { Text("OK") } }
                ) { DatePicker(state = dateState) }
            }
            HorizontalDivider()

            // Menu
            var menuOpen by remember { mutableStateOf(false) }
            Box {
                TextButton(onClick = { menuOpen = true }) { Text("Menu ▾") }
                DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                    DropdownMenuItem(text = { Text("Sửa") }, onClick = { menuOpen = false })
                    DropdownMenuItem(text = { Text("Xóa") }, onClick = { menuOpen = false })
                }
            }

            // TabBar
            var tab by remember { mutableIntStateOf(0) }
            TabRow(selectedTabIndex = tab) {
                listOf("Tab 1", "Tab 2", "Tab 3").forEachIndexed { i, t ->
                    Tab(selected = tab == i, onClick = { tab = i }, text = { Text(t) })
                }
            }
            Text("Nội dung của Tab ${tab + 1}")
        }
    }
}
