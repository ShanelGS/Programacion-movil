package bo.edu.uajms.sistemasbjo.programacionmovil.shanel.surmarket

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class RegisterFragment : Fragment() {

    // Declaración de controles
    private lateinit var edtUsuarioRegistro: EditText
    private lateinit var edtCorreo: EditText
    private lateinit var edtContrasenaRegistro: EditText
    private lateinit var edtNombreCompleto: EditText
    private lateinit var edtCelular: EditText
    private lateinit var btnRegistrarse: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        configureEvents()
    }

    private fun initializeViews(view: View) {
        edtUsuarioRegistro = view.findViewById(R.id.edtUsuarioRegistro)
        edtCorreo = view.findViewById(R.id.edtCorreo)
        edtContrasenaRegistro = view.findViewById(R.id.edtContrasenaRegistro)
        edtNombreCompleto = view.findViewById(R.id.edtNombreCompleto)
        edtCelular = view.findViewById(R.id.edtCelular)
        btnRegistrarse = view.findViewById(R.id.btnRegistrarse)
    }

    private fun configureEvents() {
        btnRegistrarse.setOnClickListener {
            registerUser()
        }
    }

    private fun registerUser() {
        // Obtiene el texto ingresado por el usuario y elimina espacios innecesarios
        val usuario = edtUsuarioRegistro.text.toString().trim()
        val correo = edtCorreo.text.toString().trim()
        val contrasena = edtContrasenaRegistro.text.toString().trim()
        val nombre = edtNombreCompleto.text.toString().trim()
        val celular = edtCelular.text.toString().trim()

        if (!validateFields(usuario, correo, contrasena, nombre, celular)) return

        Toast.makeText(context, "Registro exitoso. ¡Bienvenido, $nombre!", Toast.LENGTH_LONG).show()

    }

    private fun validateFields(
        usuario: String,
        correo: String,
        contrasena: String,
        nombre: String,
        celular: String
    ): Boolean {
        var isValid = true


        if (usuario.isEmpty()) {
            edtUsuarioRegistro.error = "Campo obligatorio"
            isValid = false
        } else if (!usuario.matches(Regex("^[A-Za-z0-9_]+$"))) {
            edtUsuarioRegistro.error = "Solo letras, números y guion bajo, sin espacios"
            isValid = false
        } else edtUsuarioRegistro.error = null


        if (correo.isEmpty()) {
            edtCorreo.error = "Campo obligatorio"
            isValid = false
        } else if (!correo.contains("@")) {
            edtCorreo.error = "El correo debe contener '@'"
            isValid = false
        } else edtCorreo.error = null


        if (contrasena.isEmpty()) {
            edtContrasenaRegistro.error = "Campo obligatorio"
            isValid = false
        } else edtContrasenaRegistro.error = null


        if (nombre.isEmpty()) {
            edtNombreCompleto.error = "Campo obligatorio"
            isValid = false
        } else if (!nombre.matches(Regex("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]+$"))) {
            edtNombreCompleto.error = "Solo se permiten letras"
            isValid = false
        } else edtNombreCompleto.error = null


        if (celular.isEmpty()) {
            edtCelular.error = "Campo obligatorio"
            isValid = false
        } else if (!celular.matches(Regex("^[0-9]+$"))) {
            edtCelular.error = "Solo se permiten números"
            isValid = false
        } else edtCelular.error = null

        return isValid
    }
}
