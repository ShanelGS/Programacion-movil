package bo.edu.uajms.sistemasbjo.programacionmovil.shanel.surmarket

import kotlinx.serialization.descriptors.PrimitiveKind


data class Producto (
    val id: Int,
    val nombre: String,
    val categoria: String,
    val precio: Double,
    val imagenURL: String,
    val descripcion: String,
    val disponible: Boolean,
    val cantidad: Int
)