package com.example.vukacarrental.ui.home

import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.vukacarrental.R
import com.example.vukacarrental.data.model.Booking
import com.example.vukacarrental.databinding.ItemBookingBinding
import java.util.Locale
import java.util.concurrent.TimeUnit

class BookingAdapter(
    private val bookings: List<Booking>,
    private val onReverseClick: (Booking) -> Unit
) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    private val handler = Handler(Looper.getMainLooper())
    private val updateRunnable = object : Runnable {
        override fun run() {
            notifyDataSetChanged()
            handler.postDelayed(this, 1000)
        }
    }

    class BookingViewHolder(val binding: ItemBookingBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val binding = ItemBookingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val booking = bookings[position]
        holder.binding.apply {
            tvBookingName.text = booking.carName
            tvBookingStatus.text = booking.status
            tvBookingDate.text = "Booked: ${booking.bookingDate}"
            
            val remainingMillis = booking.expiryTimestamp - System.currentTimeMillis()
            if (remainingMillis > 0) {
                val hours = TimeUnit.MILLISECONDS.toHours(remainingMillis)
                val minutes = TimeUnit.MILLISECONDS.toMinutes(remainingMillis) % 60
                val seconds = TimeUnit.MILLISECONDS.toSeconds(remainingMillis) % 60
                tvTimeRemaining.text = String.format(Locale.getDefault(), "Time Left: %02d:%02d:%02d", hours, minutes, seconds)
                chipActive.text = "Active"
                chipActive.chipBackgroundColor = android.content.res.ColorStateList.valueOf(root.context.getColor(R.color.electric_blue))
            } else {
                tvTimeRemaining.text = "Time Left: Expired"
                chipActive.text = "Returned"
                chipActive.chipBackgroundColor = android.content.res.ColorStateList.valueOf(root.context.getColor(R.color.grey_light))
            }

            ivBookingCar.load(booking.imageUrl) {
                placeholder(R.drawable.ic_car)
                error(R.drawable.ic_car)
            }

            btnReverse.setOnClickListener { onReverseClick(booking) }
        }
    }

    override fun getItemCount() = bookings.size

    override fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
        super.onAttachedToRecyclerView(recyclerView)
        handler.post(updateRunnable)
    }

    override fun onDetachedFromRecyclerView(recyclerView: RecyclerView) {
        super.onDetachedFromRecyclerView(recyclerView)
        handler.removeCallbacks(updateRunnable)
    }
}
