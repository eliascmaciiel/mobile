    package com.example.aplicacaoteste

    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.activity.enableEdgeToEdge
    import androidx.compose.foundation.background
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.layout.height
    import androidx.compose.foundation.layout.width
    import androidx.compose.foundation.shape.RoundedCornerShape
    import androidx.compose.material3.Button
    import androidx.compose.material3.ButtonDefaults
    import androidx.compose.material3.MaterialTheme
    import androidx.compose.material3.Text
    import androidx.compose.runtime.*
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.unit.dp
    import androidx.compose.ui.unit.sp

    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()

            setContent {
                MaterialTheme {
                    Calculadora()
                }
            }
        }
    }

    @Composable
    fun Calculadora() {
        var numero1 by remember { mutableStateOf("") }
        var numero2 by remember { mutableStateOf("") }
        var operacao by remember { mutableStateOf("") }
        var display by remember { mutableStateOf("0") }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF2B2B2B))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .background(Color.Black),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = display,
                    color = Color.White,
                    fontSize = 32.sp,
                    modifier = Modifier.padding(10.dp)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        if (display == "0") {
                            display = "7"
                        } else {
                            display += "7"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("7", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        if (display == "0") {
                            display = "8"
                        } else {
                            display += "8"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("8", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        if (display == "0") {
                            display = "9"
                        } else {
                            display += "9"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("9", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        numero1 = display
                        operacao = "/"
                        display = "0"
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("/", fontSize = 24.sp)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        if (display == "0") {
                            display = "4"
                        } else {
                            display += "4"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("4", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        if (display == "0") {
                            display = "5"
                        } else {
                            display += "5"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("5", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        if (display == "0") {
                            display = "6"
                        } else {
                            display += "6"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("6", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        numero1 = display
                        operacao = "*"
                        display = "0"
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("*", fontSize = 24.sp)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        if (display == "0") {
                            display = "1"
                        } else {
                            display += "1"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("1", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        if (display == "0") {
                            display = "2"
                        } else {
                            display += "2"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("2", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        if (display == "0") {
                            display = "3"
                        } else {
                            display += "3"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("3", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        numero1 = display
                        operacao = "-"
                        display = "0"
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("-", fontSize = 24.sp)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        if (display == "0") {
                            display = "0"
                        } else {
                            display += "0"
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("0", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        numero1 = ""
                        numero2 = ""
                        operacao = ""
                        display = "0"
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("C", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        numero2 = display

                        if (numero1 != "" && numero2 != "") {
                            val n1 = numero1.toDouble()
                            val n2 = numero2.toDouble()
                            var resultado = 0.0

                            if (operacao == "+") {
                                resultado = n1 + n2
                            }

                            if (operacao == "-") {
                                resultado = n1 - n2
                            }

                            if (operacao == "*") {
                                resultado = n1 * n2
                            }

                            if (operacao == "/") {
                                if (n2 != 0.0) {
                                    resultado = n1 / n2
                                } else {
                                    display = "Erro"
                                }
                            }

                            if (display != "Erro") {
                                if (resultado % 1 == 0.0) {
                                    display = resultado.toInt().toString()
                                } else {
                                    display = resultado.toString()
                                }
                            }
                        }
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("=", fontSize = 24.sp)
                }

                Button(
                    onClick = {
                        numero1 = display
                        operacao = "+"
                        display = "0"
                    },
                    modifier = Modifier.width(75.dp).height(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5871B8))
                ) {
                    Text("+", fontSize = 24.sp)
                }
            }
        }
    }
