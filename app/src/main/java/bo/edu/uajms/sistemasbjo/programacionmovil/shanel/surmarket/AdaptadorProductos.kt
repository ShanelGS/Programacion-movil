package bo.edu.uajms.sistemasbjo.programacionmovil.shanel.surmarket

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.wigidget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorProductos(
    private val ListasProductos: List<Producto>,
    private val alHacerClickEnCompra: (Producto) -> Unit
) : RecyclerView.Adapter<AdaptadorProductos.ViewHolderProducto>() {

    class ViewHolderProducto(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val IMVProduct: ImageView = itemView.findViewById(R.id.IMVProduct)
        val TXVProductCategory: TextView = itemView.findViewById(R.id.TXVProductCategory)
        val TXVProductName: TextView = itemView.findViewById(R.id.TXVProductName)
        val TXVProductPrice: TextView = itemView.findViewById(R.id.TXVProductPrice)
        val BTNAddToCart: Button = itemView.findViewById(R.id.BTNAddToCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderProducto {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ViewHolderProducto(vista)
    }

    override fun getItemCount(): Int = ListasProductos.size

    override fun onBindViewHolder(holder: ViewHolderProducto, position: Int) {
        val producto = ListasProductos[position]

        holder.TXVProductCategory.text = "Categoría: ${producto.categoria}"
        holder.TXVProductName.text = producto.nombre
        holder.TXVProductPrice.text = "Precio: ${producto.precio} Bs."
        holder.BTNAddToCart.setOnClickListener {
            alHacerClickEnCompra(producto)
        }
    }

    fun notificarCambios() {
        notifyDataSetChanged()
    }
}
