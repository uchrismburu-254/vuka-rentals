package com.example.vukacarrental.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.vukacarrental.R
import com.example.vukacarrental.data.model.CarResponse
import com.example.vukacarrental.databinding.ItemCarBinding

class CarAdapter(
    private val cars: List<CarResponse>,
    private val onBookClick: (CarResponse) -> Unit
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    class CarViewHolder(val binding: ItemCarBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val binding = ItemCarBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CarViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = cars[position]
        holder.binding.apply {
            tvCarName.text = car.name
            tvCarType.text = car.type
            tvCarPrice.text = "KES ${car.pricePerDay}/day"
            
            ivCar.load(car.imageUrl) {
                crossfade(true)
                placeholder(R.drawable.ic_launcher_background)
                error(R.drawable.ic_launcher_background)
            }
            
            btnBook.setOnClickListener { onBookClick(car) }
        }
    }

    override fun getItemCount() = cars.size
}
