package com.example.vukacarrental.data.repository

import com.example.vukacarrental.data.model.CarResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object CarRepository {
    private val _cars = MutableStateFlow<List<CarResponse>>(emptyList())
    val cars: StateFlow<List<CarResponse>> = _cars

    fun setCars(newCars: List<CarResponse>) {
        _cars.value = newCars
    }

    fun addCar(car: CarResponse) {
        val current = _cars.value.toMutableList()
        current.add(0, car)
        _cars.value = current
    }

    fun updateCar(updatedCar: CarResponse) {
        val current = _cars.value.toMutableList()
        val index = current.indexOfFirst { it.id == updatedCar.id }
        if (index != -1) {
            current[index] = updatedCar
            _cars.value = current
        }
    }

    fun removeCar(carId: Int) {
        val current = _cars.value.toMutableList()
        if (current.removeIf { it.id == carId }) {
            _cars.value = current
        }
    }

    fun getSampleFleet(): List<CarResponse> {
        val baseUrl = "android.resource://com.example.vukacarrental/drawable/"
        return listOf(
            CarResponse(
                5,
                "Toyota Harrier",
                "SUV",
                10000.0,
                "${baseUrl}dad",
                "Elegant Urban SUV. A sophisticated and stylish SUV that combines comfort with versatility.\n\n" +
                        "1. Purpose & Terrain: Optimized for urban transit and business meetings. Best on paved city roads.\n" +
                        "2. Condition: Pristine urban finish. Check for front bumper clearance and side mirror integrity.\n" +
                        "3. Fuel: Highly efficient 2.5L Hybrid engine. Consumes Petrol at ~13.5 km/l.\n" +
                        "4. Insurance: Comprehensive CDW with KES 50,000 excess. Unlimited mileage within the Greater Nairobi Area.\n" +
                        "5. Transmission & Tech: Smooth e-CVT Automatic. Features 12.3-inch display, JBL sound, and wireless charging.\n" +
                        "6. Safety: 5-star rating with 7 airbags, Lane Tracing Assist, and Pre-Collision System.",
                listOf("${baseUrl}dad", "${baseUrl}dad_int", "${baseUrl}dad_int_2"),
                "KDC 123X"
            ),
            CarResponse(
                6,
                "Toyota RAV4",
                "SUV",
                8000.0,
                "${baseUrl}abby",
                "The Adventurous Spirit. Versatile, compact, and ready for any journey.\n\n" +
                        "1. Purpose & Terrain: Ideal for weekend escapes and light off-road trails. 190mm ground clearance handles speed bumps easily.\n" +
                        "2. Condition: Rugged exterior. Verify tire tread depth and check spare wheel pressure (32 psi) before departure.\n" +
                        "3. Fuel: Reliable 2.0L engine. Consumes Petrol at ~12.0 km/l. 55L fuel tank capacity.\n" +
                        "4. Insurance: Full coverage with theft protection. KES 30,000 damage excess applies.\n" +
                        "5. Transmission & Tech: Responsive 6-speed Direct Shift Automatic. Includes Apple CarPlay and Android Auto.\n" +
                        "6. Safety: Equipped with Toyota Safety Sense 2.0 and robust blind-spot monitoring.",
                listOf("${baseUrl}abby", "${baseUrl}abby_int", "${baseUrl}abby_int_2"),
                "KDA 456Y"
            ),
            CarResponse(
                7,
                "Mitsubishi Pajero",
                "SUV",
                12000.0,
                "${baseUrl}shiku",
                "Conquer Every Terrain. A rugged legend known for its off-road prowess.\n\n" +
                        "1. Purpose & Terrain: Built for tough Kenyan roads and rural safaris. 235mm ground clearance for deep mud and rocky trails.\n" +
                        "2. Condition: Heavy-duty chassis. Inspect undercarriage for rock guards and verify 4WD high/low range engagement.\n" +
                        "3. Fuel: Powerful 3.2L Turbo Diesel. Consumes Diesel at ~9.5 km/l. Ensure correct fuel nozzle usage.\n" +
                        "4. Insurance: Specialized off-road insurance included. KES 70,000 safari-tier excess.\n" +
                        "5. Transmission & Tech: INVECS-II 5-speed Auto with manual mode. Features Rockford Fosgate premium audio.\n" +
                        "6. Safety: High-tensile RISE body construction with 6 airbags and Active Stability Control.",
                listOf("${baseUrl}shiku", "${baseUrl}shiku_int", "${baseUrl}shiku_int_2"),
                "KDB 789Z"
            ),
            CarResponse(
                8,
                "Nissan X-Trail",
                "SUV",
                9000.0,
                "${baseUrl}mum",
                "Versatility for the Modern Family. A spacious and practical SUV designed for safety.\n\n" +
                        "1. Purpose & Terrain: Best for family trips with 7-seat flexibility. Intelligent 4x4-i system handles wet/slippery roads.\n" +
                        "2. Condition: Family-ready. Inspect child-lock operation on rear doors and ISOFIX points.\n" +
                        "3. Fuel: Efficient 2.5L 4-cylinder. Consumes Petrol at ~11.2 km/l. 60L tank capacity.\n" +
                        "4. Insurance: Standard CDW with KES 40,000 excess. Includes 24/7 roadside assistance.\n" +
                        "5. Transmission & Tech: Smooth Xtronic CVT. Features 360-degree Around View Monitor for easy parking.\n" +
                        "6. Safety: Nissan Intelligent Mobility suite with Emergency Braking and Rear Cross Traffic Alert.",
                listOf("${baseUrl}mum", "${baseUrl}shiku", "${baseUrl}abby"),
                "KDD 101A"
            ),
            CarResponse(
                9,
                "Subaru Impreza Anesis",
                "Sedan",
                7000.0,
                "${baseUrl}subaru",
                "Precision and Control. Symmetrical All-Wheel Drive provides exceptional stability.\n\n" +
                        "1. Purpose & Terrain: Spirited road trips and city commutes. Symmetrical AWD provides superior grip on rainy days.\n" +
                        "2. Condition: Low-profile sports finish. Inspect front lip for curb damage and check 17-inch alloy wheels.\n" +
                        "3. Fuel: Boxer engine 2.0L. Consumes Petrol at ~12.5 km/l. Requires high-octane fuel for best performance.\n" +
                        "4. Insurance: Standard liability with KES 25,000 excess. Unlimited mileage options available.\n" +
                        "5. Transmission & Tech: Linear Lineartronic CVT with paddle shifters. Features Subaru Starlink infotainment.\n" +
                        "6. Safety: Legendary EyeSight Driver Assist technology and 5-star ANCAP safety rating.",
                listOf("${baseUrl}subaru", "${baseUrl}mum", "${baseUrl}shiku"),
                "KDE 202B"
            ),
            CarResponse(
                1,
                "Toyota Land Cruiser V8",
                "SUV",
                15000.0,
                "${baseUrl}land_cruiser",
                "The King of the Road. Absolute Power, Unmatched Presence.\n\n" +
                        "1. Purpose & Terrain: Executive travel and luxury safaris. Kinetic Dynamic Suspension System (KDSS) for all terrains.\n" +
                        "2. Condition: Elite VIP condition. Verify cool box operation and air suspension leveling (Normal/High).\n" +
                        "3. Fuel: Massive 4.5L V8 Twin-Turbo Diesel. Consumes Diesel at ~7.5 km/l. Dual fuel tanks (93L + 45L).\n" +
                        "4. Insurance: Premium VIP coverage with zero excess option. Includes full theft and riot protection.\n" +
                        "5. Transmission & Tech: Heavy-duty 8-speed Automatic. Features rear-seat entertainment and Sunroof.\n" +
                        "6. Safety: 10 Airbags, Multi-terrain Monitor, and bulletproof reliability ratings.",
                listOf("${baseUrl}land_cruiser", "${baseUrl}subaru", "${baseUrl}mum"),
                "KDF 303C"
            ),
            CarResponse(
                2,
                "Mercedes-Benz S-Class",
                "Sedan",
                12000.0,
                "${baseUrl}sclass",
                "The Pinnacle of Luxury. First-Class Travel on Four Wheels.\n\n" +
                        "1. Purpose & Terrain: VIP Sanctuary for high-level meetings. Best restricted to Grade-A paved roads only.\n" +
                        "2. Condition: Immaculate interior. Please photograph leather upholstery and verify Magic Body Control.\n" +
                        "3. Fuel: Refined 3.0L V6 Turbo. Consumes Petrol at ~10.5 km/l. Extremely quiet operation.\n" +
                        "4. Insurance: Bespoke Luxury tier. KES 150,000 excess applies due to high repair costs.\n" +
                        "5. Transmission & Tech: Seamless 9G-TRONIC Automatic. Burmester® 3D Sound and Massage seats.\n" +
                        "6. Safety: Industry-leading Pre-Safe Plus and Level 2 Autonomous driving assistance.",
                listOf("${baseUrl}sclass", "${baseUrl}land_cruiser", "${baseUrl}subaru"),
                "KDG 404D"
            ),
            CarResponse(
                3,
                "Range Rover Sport",
                "SUV",
                25000.0,
                "${baseUrl}rangerover_sport",
                "The Dynamic Master. Stealthy Luxury. Sharp Performance.\n\n" +
                        "1. Purpose & Terrain: Dynamic urban luxury and Naivasha getaways. Terrain Response 2 automatically adapts to mud/sand.\n" +
                        "2. Condition: High-performance air suspension. Check dashboard for ride-height warnings before driving.\n" +
                        "3. Fuel: 3.0L i6 MHEV. Consumes Petrol at ~8.5 km/l. Performance-tuned exhaust.\n" +
                        "4. Insurance: High-end comprehensive. KES 100,000 excess. Tracker and recovery included.\n" +
                        "5. Transmission & Tech: 8-speed CommandShift Sport Auto. Touch Pro Duo screens and Meridian™ Sound.\n" +
                        "6. Safety: Advanced 360 Parking Aid, Driver Condition Monitor, and High-speed Emergency Braking.",
                listOf("${baseUrl}rangerover_sport", "${baseUrl}sclass", "${baseUrl}land_cruiser"),
                "KDH 505E"
            ),
            CarResponse(
                4,
                "Volkswagen Polo",
                "Hatchback",
                5000.0,
                "${baseUrl}volkswagen_polo",
                "The Urban Specialist. Compact. Clever. Confident.\n\n" +
                        "1. Purpose & Terrain: The gold standard for city commutes and easy Thika Road parking.\n" +
                        "2. Condition: Compact efficiency. Inspect for curb rash on wheels and check all indicator bulbs.\n" +
                        "3. Fuel: Economical 1.2L TSI engine. Consumes Petrol at ~16.5 km/l. Best in class fuel savings.\n" +
                        "4. Insurance: Standard Rental CDW with KES 15,000 excess. Ideal for budget-conscious professionals.\n" +
                        "5. Transmission & Tech: Lightning-fast 7-speed DSG (Dual-Clutch) Automatic. Includes App-Connect.\n" +
                        "6. Safety: 5-star Euro NCAP rating. Features Front Assist and Pedestrian Monitoring.",
                listOf("${baseUrl}volkswagen_polo", "${baseUrl}rangerover_sport", "${baseUrl}sclass"),
                "KDJ 606F"
            )
        )
    }
}
