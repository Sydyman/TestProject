package com.projectx.testproject.adapter
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.projectx.domain.model.Item
import com.projectx.testproject.databinding.ItemListCoursesBinding

class ProductAdapter(
    private val products: MutableList<Item> = mutableListOf()
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    fun setData(newList: List<Item>) {
        products.clear()
        products.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemListCoursesBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }

    override fun getItemCount(): Int = products.size

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(products[position])
    }

    class ProductViewHolder(private val binding: ItemListCoursesBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Item) {
            binding.courseTitle .text = item.title
            binding.priceText.text = "$${item.price}"
            binding.dateText.text = Date(item.publishDate).toString()

        }
    }
}