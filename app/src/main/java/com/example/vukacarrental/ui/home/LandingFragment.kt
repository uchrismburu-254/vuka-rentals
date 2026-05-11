package com.example.vukacarrental.ui.home

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.vukacarrental.R
import com.example.vukacarrental.databinding.FragmentLandingBinding
import com.example.vukacarrental.ui.theme.ElectricBlue
import com.example.vukacarrental.ui.theme.GreyDark
import com.example.vukacarrental.ui.theme.GreyLight
import com.example.vukacarrental.ui.theme.VukaCarRentalTheme
import com.google.firebase.auth.FirebaseAuth

class LandingFragment : Fragment() {

    private var _binding: FragmentLandingBinding? = null
    private val binding get() = _binding!!
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        auth = FirebaseAuth.getInstance()
        
        // Check if user is already signed in (real-time auth persistence)
        if (auth.currentUser != null) {
            findNavController().navigate(R.id.action_landingFragment_to_dashboardFragment)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLandingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnGetStarted.setOnClickListener {
            findNavController().navigate(R.id.action_landingFragment_to_dashboardFragment)
        }

        binding.btnAdmin.setOnClickListener {
            findNavController().navigate(R.id.action_landingFragment_to_loginFragment)
        }

        binding.cvAboutSection.apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                VukaCarRentalTheme {
                    AboutUsSection()
                }
            }
        }
    }

    @Composable
    fun AboutUsSection() {
        val gradientBrush = Brush.linearGradient(
            colors = listOf(ElectricBlue, Color.Transparent)
        )

        ElevatedCard(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, gradientBrush, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = GreyDark
            ),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth()
            ) {
                // Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "About Vuka Rentals",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "About Icon",
                        tint = ElectricBlue,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Mission Statement
                Text(
                    text = "Vuka Rentals redefines mobility for Kenya's professionals. We bridge the gap between luxury, reliability, and seamless technology, ensuring your journey is as exceptional as your destination.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = GreyLight,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Values Chips
                val values = listOf(
                    ValueItem(Icons.Default.VerifiedUser, "Reliability"),
                    ValueItem(Icons.Default.Devices, "Tech-Driven"),
                    ValueItem(Icons.Default.Weekend, "Comfort")
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 8.dp)
                ) {
                    items(values) { value ->
                        ValueChip(value)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Exclusive Offers Section
                Text(
                    text = "Exclusive Offers & Savings",
                    style = MaterialTheme.typography.titleMedium,
                    color = ElectricBlue,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OfferItem(
                        icon = Icons.Default.AutoAwesome,
                        title = "Early Bird Discount",
                        desc = "Save 5-7% when you book and pay 7+ days in advance."
                    )
                    OfferItem(
                        icon = Icons.Default.CalendarToday,
                        title = "Mid-Week Professional",
                        desc = "Enjoy special reduced rates for Tuesday–Thursday travel."
                    )
                    OfferItem(
                        icon = Icons.Default.Stars,
                        title = "Long-Stay Tiered Savings",
                        desc = "3-6 days: 5% off | 7+ days: 10% off your entire rental."
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Locations Section
                Text(
                    text = "Our Hubs",
                    style = MaterialTheme.typography.titleMedium,
                    color = ElectricBlue,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                val hubs = listOf("Gatitu (Thika)", "Kamakis (Ruiru)", "Westlands (Nairobi)")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    hubs.forEach { hub ->
                        LocationCard(hub)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Polished Footer
                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    thickness = 0.5.dp,
                    color = GreyLight.copy(alpha = 0.3f)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Powered by Kotlin & Django",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelSmall,
                    color = GreyLight,
                    fontStyle = FontStyle.Italic
                )
            }
        }
    }

    @Composable
    fun OfferItem(icon: ImageVector, title: String, desc: String) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = ElectricBlue,
                modifier = Modifier.size(20.dp).padding(top = 2.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = desc,
                    style = MaterialTheme.typography.bodySmall,
                    color = GreyLight
                )
            }
        }
    }

    @Composable
    fun ValueChip(item: ValueItem) {
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = ElectricBlue.copy(alpha = 0.1f)),
            modifier = Modifier.border(0.5.dp, ElectricBlue.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = null,
                    tint = ElectricBlue,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = item.label,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White
                )
            }
        }
    }

    @Composable
    fun LocationCard(name: String) {
        val context = LocalContext.current
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    val uri = Uri.parse("geo:0,0?q=$name")
                    val intent = Intent(Intent.ACTION_VIEW, uri)
                    context.startActivity(intent)
                },
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = ElectricBlue,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White
                )
            }
        }
    }

    data class ValueItem(val icon: ImageVector, val label: String)

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
