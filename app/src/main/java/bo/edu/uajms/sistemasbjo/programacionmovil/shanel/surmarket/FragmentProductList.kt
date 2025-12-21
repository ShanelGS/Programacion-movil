package bo.edu.uajms.sistemasbjo.programacionmovil.shanel.surmarket;

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FragmentProductList : Fragment() {
    private lateinit var ETXSearchProduct: EditText
    private lateinit var BTNAddNewProduct : Button
    private lateinit var RCVProductList: RecyclerView

    private lateinit var adaptadorProductos: AdaptadorProductos
    private var listaProductos= mutableListOf<Producto>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        recyclerViewConfigure()
        productsExample()

    }
    private fun recyclerViewConfigure (){
        adaptadorProductos = AdaptadorProductos(
            ListasProductos = listaProductos,
            alHacerClickEnCompra = {producto ->
                Toast.makeText(requireContext(),"Adicionado al carrito: ${producto.nombre}", Toast.LENGTH_SHORT)
            }
        )
        RCVProductList.apply {
            layoutManager= LinearLayoutManager(requireContext())
            adapter = adaptadorProductos
        }
    }


    @SuppressLint("SuspiciousIndentation")
    private fun productsExample() {
    val productsExample = listOf(
        Producto(
            id=1,
            nombre = "Arroz",
            categoria = "Abarrote",
            precio = 12.5,
            imagenURL = "",
            descripcion = "alimento de la canasta basica",
            disponible = true,
            cantidad = 1
            ),
        Producto(
            id=2,
            nombre = "Chocolate",
            categoria = "Golosina",
            precio = 20.0,
            imagenURL = "https://jumbo.vtexassets.com/arquivos/ids/679123/Chocolate-Cofler-Block-Leche-500-g.jpg",
            descripcion = "Choclate Cofler bolck 500 grs",
            disponible = true,
            cantidad = 2
        ),
        Producto(
            id=3,
            nombre = "Caramelo",
            categoria = "Golosina",
            precio = 1.5,
            imagenURL = "",
            descripcion = "Caramelo Bon bon bun",
            disponible = true,
            cantidad = 10
        ),
        Producto(
            id=4,
            nombre = "Gaseosa Coca Cola",
            categoria = "Bebidas",
            precio = 22.0,
            imagenURL = "",
            descripcion = "Gaseosa Coca Cola Normal 3 Litros",
            disponible = true,
            cantidad = 20
        ),
        Producto(
            id=5,
            nombre = "Cerveza Paceña",
            categoria = "Bebida con Alcohol",
            precio = 12.0,
            imagenURL = "",
            descripcion = "Lata de 500 ml cerveza paceña",
            disponible = true,
            cantidad = 5
        ),
        Producto(
        id=6,
        nombre = "Power",
        categoria = "Bebida",
        precio = 13.0,
        imagenURL = "",
        descripcion = "Botella de 900 ml",
        disponible = true,
        cantidad = 10
        ),
        Producto(
            id=7,
            nombre = "Galleta Mabel",
            categoria = "Galletas",
            precio = 6.0,
            imagenURL = "https://jumbo.vtexassets.com/arquivos/ids/679123/Chocolate-Cofler-Block-Leche-500-g.jpg",
            descripcion = "Choclate Cofler bolck 500 grs",
            disponible = true,
            cantidad = 15
        ),
        Producto(
            id=8,
            nombre = "Pan",
            categoria = "Pan",
            precio = 0.8,
            imagenURL = "",
            descripcion = "Pan",
            disponible = true,
            cantidad = 30
        ),
        Producto(
            id=9,
            nombre = "Aquarios",
            categoria = "Bebidas",
            precio = 20.0,
            imagenURL = "",
            descripcion = "Juo aquarios Normal 3 Litros",
            disponible = true,
            cantidad = 20
        ),
        Producto(
            id=10,
            nombre = "Monster",
            categoria = "Bebida Energizante",
            precio = 15.0,
            imagenURL = "",
            descripcion = "Lata de 500 ml Monster Energizante",
            disponible = true,
            cantidad = 50
        )
            )
        listaProductos.clear()
        listaProductos.addAll(productsExample)
        adaptadorProductos.notificarCambios()
    }


    private fun initializeViews(view: View) {
        ETXSearchProduct = view.findViewById(R.id.ETXSearchProduct)
        BTNAddNewProduct = view.findViewById(R.id.BTNAddNewProduct)
        RCVProductList = view.findViewById(R.id.RCVProductList)
    }
}
