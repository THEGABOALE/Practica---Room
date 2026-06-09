package ni.edu.uam.inventarioacademico.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.BrandingWatermark
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ni.edu.uam.inventarioacademico.data.local.entity.Equipo
import ni.edu.uam.inventarioacademico.ui.viewmodel.EquipoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EquipoFormScreen(
    viewModel: EquipoViewModel,
    equipoToEdit: Equipo? = null,
    onNavigateBack: () -> Unit
) {
    var nombre by remember { mutableStateOf(equipoToEdit?.nombre ?: "") }
    var categoria by remember { mutableStateOf(equipoToEdit?.categoria ?: "") }
    var marca by remember { mutableStateOf(equipoToEdit?.marca ?: "") }
    var numeroSerie by remember { mutableStateOf(equipoToEdit?.numeroSerie ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        if (equipoToEdit == null) "Nuevo Registro" else "Editar Equipo",
                        fontWeight = FontWeight.Bold
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Detalles del Activo",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            CustomTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = "Nombre del Equipo",
                placeholder = "Ej: Laptop Dell Latitude",
                icon = Icons.Default.Devices
            )

            CustomTextField(
                value = categoria,
                onValueChange = { categoria = it },
                label = "Categoría",
                placeholder = "Ej: Computación, Audio, Video",
                icon = Icons.Default.Category
            )

            CustomTextField(
                value = marca,
                onValueChange = { marca = it },
                label = "Marca",
                placeholder = "Ej: Apple, Sony, HP",
                icon = Icons.AutoMirrored.Filled.BrandingWatermark
            )

            CustomTextField(
                value = numeroSerie,
                onValueChange = { numeroSerie = it },
                label = "Número de Serie",
                placeholder = "Ingrese el S/N único",
                icon = Icons.Default.QrCode
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (nombre.isNotBlank() && categoria.isNotBlank() && marca.isNotBlank() && numeroSerie.isNotBlank()) {
                        val equipo = (equipoToEdit?.copy(
                            nombre = nombre,
                            categoria = categoria,
                            marca = marca,
                            numeroSerie = numeroSerie
                        )) ?: Equipo(
                            nombre = nombre,
                            categoria = categoria,
                            marca = marca,
                            numeroSerie = numeroSerie
                        )
                        viewModel.saveEquipo(equipo)
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = MaterialTheme.shapes.medium,
                enabled = nombre.isNotBlank() && categoria.isNotBlank() && marca.isNotBlank() && numeroSerie.isNotBlank()
            ) {
                Icon(Icons.Default.Save, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Guardar Cambios", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    icon: ImageVector
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder) },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
            shape = MaterialTheme.shapes.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
            ),
            singleLine = true
        )
    }
}
