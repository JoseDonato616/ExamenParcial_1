package com.example.examen_parcial_1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun MyUI()
{
    val comida = listOf("Hamburguesa","Pizza","Tacos","Sushi")

    Column(
        modifier = Modifier
            .fillMaxSize()
    )
    {

        //encabezado
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(Color.Cyan),
            contentAlignment = Alignment.Center
        )
        {
            Text(
                text = "Encabezado",
                fontWeight = FontWeight.Bold
            )
        }

        //cajas verde y amarilla
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
        )
        {
            Caja("Caja 1", Color.Yellow)
            Caja("Caja 2", Color.Green)
        }

        //titulo de la lista
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .padding(10.dp)
        )
        {
            Text(
                text = "Lista de Elementos",
                fontWeight = FontWeight.Bold
            )
        }

        //lista
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .background(Color.LightGray)
        )
        {
            items(comida){ c ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.Gray)
                        .padding(17.dp),
                    verticalAlignment = Alignment.CenterVertically
                )
                {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "menu"
                    )

                    Spacer(
                        modifier = Modifier.width(0.dp)
                    )

                    Text(
                        text = c,
                        color = Color.Black
                    )
                }
            }
        }

        //pie de pagina
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
                .background(Color.Magenta),
            contentAlignment = Alignment.Center
        )
        {
            Text(
                text = "Pie de pagina",
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun RowScope.Caja(texto : String, color : Color)
{
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .weight(1f)
            .background(color),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = texto
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Button(
            onClick = { }
        )
        {
            Text(
                text = "Accion"
            )
        }
    }
}

@Preview
    (showSystemUi = true, showBackground = true)

@Composable
fun Preview()
{
    MyUI()
}