package com.example.budakattusante

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import coil.compose.SubcomposeAsyncImage
import android.content.Context
import androidx.compose.ui.platform.LocalContext

data class Product(
    val id: Int,
    val name: String,
    val price: String,
    val msp: String,
    val category: String,
    val season: String,
    val imageUrl: String,
    val description: String,
    val familySupplier: String = ""
)

// Map product names to local drawable resources
fun getLocalDrawableUri(context: Context, productName: String): String? {
    val drawableMap = mapOf(
        "Handwoven Basket" to "handwoven_basket",
        "Tribal Necklace" to "tribal_necklace",
        "Organic Honey" to "organic_honey",
        "Terracotta Pot" to "terracotta_pot",
        "Bamboo Flute" to "bamboo_flute",
        "Tribal Painting" to "tribal_painting",
        "Wooden Mask" to "wodden_mask", // Note: typo in filename from your folder
        "Jute Handbag" to "jute_handbag",
        "Wooden Spice Box" to "wooden_spice_box",
        "Organic Turmeric" to "organic_turmeric",
        "Leaf Plates (50pc)" to "leaf_plate",
        "Traditional Dhoti" to "traditional_dhoti",
        "Wild Mushroom (Dried)" to "wild_mushroom",
        "Natural Resin" to "natural_resin",
        "Shell Necklace" to "shell_necklace",
        "Bamboo Rice" to "bamboo_rice",
        "Wooden Ladle" to "wodden_ladle", // Note: typo in filename
        "Beaded Bracelet" to "beaded_bracelet",
        "Tribal Shawl" to "tribal_shawl",
        "Copper Bangle" to "copper_bangle",
        "Bamboo Mat" to "bamboo_mat",
        "Wild Berries" to "wild_berries",
        "Clay Lamp" to "clay_lamp",
        "Ethnic Pouch" to "ethnic_pouch",
        "Neem Comb" to "neem_comb"
    )
    
    val resourceName = drawableMap[productName] ?: return null
    val resId = context.resources.getIdentifier(resourceName, "drawable", context.packageName)
    return if (resId != 0) {
        "android.resource://${context.packageName}/$resId"
    } else {
        null
    }
}

val sampleProducts = listOf(
    Product(1, "Handwoven Basket", "₹450", "₹400", "Crafts", "All Year", "https://images.unsplash.com/photo-1590424753062-3251773314cf?q=80&w=500", "Traditional tribal handwoven basket made from natural fibers.", "Tribal Artisans Co."),
    Product(2, "Tribal Necklace", "₹250", "₹200", "Jewelry", "All Year", "https://images.unsplash.com/photo-1611085583191-a3b1a308c02a?q=80&w=500", "Handcrafted ethnic necklace with traditional beads.", "Mountain Crafts"),
    Product(3, "Organic Honey", "₹300", "₹250", "Food", "Seasonal", "https://images.unsplash.com/photo-1587049352846-4a222e784d38?q=80&w=500", "Pure wild forest honey collected by local tribes.", "Forest Farmers"),
    Product(4, "Terracotta Pot", "₹150", "₹120", "Crafts", "All Year", "https://images.unsplash.com/photo-1610701596007-11502861dcfa?q=80&w=500", "Traditional clay pottery with tribal art patterns.", "Clay Masters"),
    Product(5, "Bamboo Flute", "₹120", "₹100", "Music", "All Year", "https://images.unsplash.com/photo-1596450514735-373851509894?q=80&w=500", "Hand-carved bamboo flute with rich ethnic sound.", "Village Musicians"),
    Product(6, "Tribal Painting", "₹1200", "₹1000", "Art", "All Year", "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?q=80&w=500", "Original Warli-style tribal wall painting.", "Art Collective"),
    Product(7, "Wooden Mask", "₹600", "₹500", "Crafts", "Seasonal", "https://images.unsplash.com/photo-1561839561-b13bcfe95249?q=80&w=500", "Hand-carved wooden mask used in traditional tribal ceremonies.", "Festival Crafts"),
    Product(8, "Jute Handbag", "₹400", "₹350", "Accessories", "All Year", "https://images.unsplash.com/photo-1584917865442-de89df76afd3?q=80&w=500", "Stylish and sustainable bag made from natural jute fiber.", "Green Weavers"),
    Product(9, "Wooden Spice Box", "₹700", "₹600", "Home", "All Year", "https://images.unsplash.com/photo-1532336414038-cf19250c5757?q=80&w=500", "Traditional carved box for keeping forest spices.", "Woodcraft Hub"),
    Product(10, "Organic Turmeric", "₹120", "₹100", "Food", "Seasonal", "https://images.unsplash.com/photo-1584433144859-1ff3ab9ff5e1?q=80&w=500", "Pure high-curcumin turmeric grown in tribal hills.", "Health Farm"),
    Product(11, "Leaf Plates (50pc)", "₹250", "₹200", "Eco", "Seasonal", "https://images.unsplash.com/photo-1621274403997-37aae1848b43?q=80&w=500", "Biodegradable plates made from dried Sal leaves.", "Eco Products"),
    Product(12, "Traditional Dhoti", "₹650", "₹550", "Clothing", "All Year", "https://images.unsplash.com/photo-1624222247344-550fbadec946?q=80&w=500", "Hand-loomed cotton dhoti with tribal border patterns.", "Textile Weavers"),
    Product(13, "Wild Mushroom (Dried)", "₹450", "₹380", "Food", "Seasonal", "https://images.unsplash.com/photo-1568241723642-0f16f393856d?q=80&w=500", "Rare edible mushrooms collected from forest floors.", "Forest Harvest"),
    Product(14, "Natural Resin", "₹300", "₹250", "Wellness", "Seasonal", "https://images.unsplash.com/photo-1602928321679-560bb453f190?q=80&w=500", "Aromatic forest resin used as traditional incense.", "Wellness Hub"),
    Product(15, "Shell Necklace", "₹200", "₹150", "Jewelry", "All Year", "https://images.unsplash.com/photo-1511413610313-2287f3b89083?q=80&w=500", "Coastal tribal jewelry made from river shells.", "Coastal Crafts"),
    Product(16, "Bamboo Rice", "₹380", "₹320", "Food", "Seasonal", "https://images.unsplash.com/photo-1586201375761-83865001e31c?q=80&w=500", "Highly nutritious rice collected from flowering bamboo.", "Organic Farmers"),
    Product(17, "Wooden Ladle", "₹180", "₹150", "Kitchen", "All Year", "https://images.unsplash.com/photo-1594385208974-2e75f9d3a513?q=80&w=500", "Hand-carved wooden spoon for traditional cooking.", "Kitchen Crafts"),
    Product(18, "Beaded Bracelet", "₹120", "₹100", "Jewelry", "All Year", "https://images.unsplash.com/photo-1611591437281-460bfbe1220a?q=80&w=500", "Handmade bracelet with vibrant forest beads.", "Bead Masters"),
    Product(19, "Tribal Shawl", "₹850", "₹750", "Clothing", "Seasonal", "https://images.unsplash.com/photo-1520903920243-00d872a2d1c9?q=80&w=500", "Hand-loomed shawl with ethnic geometric motifs.", "Winter Collection"),
    Product(20, "Copper Bangle", "₹220", "₹180", "Jewelry", "All Year", "https://images.unsplash.com/photo-1573408301185-9146fe634ad0?q=80&w=500", "Traditional hand-beaten copper accessory.", "Metalcraft"),
    Product(21, "Bamboo Mat", "₹350", "₹300", "Home", "All Year", "https://images.unsplash.com/photo-1528459105426-b997d3f47bb2?q=80&w=500", "Eco-friendly floor mat woven from local bamboo.", "Eco Home"),
    Product(22, "Wild Berries", "₹150", "₹120", "Food", "Seasonal", "https://images.unsplash.com/photo-1590701832087-9b2f69e6b35d?q=80&w=500", "Freshly picked wild berries from the tribal hills.", "Berry Farm"),
    Product(23, "Clay Lamp", "₹90", "₹75", "Home", "Seasonal", "https://images.unsplash.com/photo-1542642831-516fab1bb14e?q=80&w=500", "Decorative earthen lamp for traditional festivals.", "Festival Decor"),
    Product(24, "Ethnic Pouch", "₹160", "₹130", "Accessories", "All Year", "https://images.unsplash.com/photo-1566150905458-1bf1fd113961?q=80&w=500", "Small utility bag with hand-embroidered patterns.", "Embroidery Studio"),
    Product(25, "Neem Comb", "₹80", "₹60", "Personal Care", "All Year", "https://images.unsplash.com/photo-1626784215021-2e39ccf971cd?q=80&w=500", "Medicinal neem wood comb for hair health.", "Natural Care")
)

fun getCategoryColor(category: String): Color {
    return when (category) {
        "Crafts" -> Color(0xFFD4AF37)
        "Jewelry" -> Color(0xFFFF6B9D)
        "Food" -> Color(0xFFFF6B35)
        "Music" -> Color(0xFF8B6F47)
        "Art" -> Color(0xFFE94B3C)
        "Accessories" -> Color(0xFFC69C6D)
        "Home" -> Color(0xFF8B7355)
        "Clothing" -> Color(0xFF6B5B95)
        "Wellness" -> Color(0xFF6CAE75)
        "Eco" -> Color(0xFF2E7D32)
        "Personal Care" -> Color(0xFFF4A261)
        "Kitchen" -> Color(0xFFA0522D)
        else -> Color(0xFFD4AF37)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    viewModel: ProductViewModel,
    onProductClick: (Int) -> Unit,
    onCartClick: () -> Unit,
    onReportsClick: () -> Unit
) {
    val products by viewModel.allProducts.collectAsState()
    val categories by viewModel.categories.collectAsState()
    var selectedCategory by remember { mutableStateOf("All") }
    var showFilters by remember { mutableStateOf(false) }

    val filteredProducts = if (selectedCategory == "All") {
        products
    } else {
        products.filter { it.category == selectedCategory }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Budakattu Sante", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = onCartClick) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                    }
                    IconButton(onClick = onReportsClick) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Reports", tint = MaterialTheme.colorScheme.primary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Category Filter
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedCategory == "All",
                        onClick = { selectedCategory = "All" },
                        label = { Text("All") }
                    )
                }
                items(categories) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category) }
                    )
                }
            }

            // Product Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredProducts) { product ->
                    ProductCard(
                        product = ProductEntity(
                            id = product.id,
                            name = product.name,
                            price = product.price,
                            msp = product.msp,
                            category = product.category,
                            season = product.season,
                            imageUrl = product.imageUrl,
                            description = product.description,
                            familySupplier = product.familySupplier
                        ),
                        onClick = { onProductClick(product.id) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductCard(product: ProductEntity, onClick: (Int) -> Unit) {
    val context = LocalContext.current
    val localImageUri = getLocalDrawableUri(context, product.name)
    val imageModel = localImageUri ?: product.imageUrl

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        onClick = { onClick(product.id) }
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth()) {
                SubcomposeAsyncImage(
                    model = imageModel,
                    contentDescription = product.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    contentScale = ContentScale.Crop,
                    loading = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(getCategoryColor(product.category)),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                        }
                    },
                    error = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(getCategoryColor(product.category)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("No Image", style = MaterialTheme.typography.bodySmall, color = Color.White)
                        }
                    }
                )
                // Season Badge
                if (product.season == "Seasonal") {
                    Surface(
                        modifier = Modifier
                            .align(androidx.compose.ui.Alignment.TopEnd)
                            .padding(8.dp),
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.errorContainer
                    ) {
                        Text(
                            text = "Seasonal",
                            modifier = Modifier.padding(6.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2
                )
                Text(
                    text = product.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = product.price,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "MSP: ${product.msp}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Green
                        )
                    }
                    Button(
                        onClick = { onClick(product.id) },
                        modifier = Modifier
                            .height(36.dp)
                            .wrapContentWidth(),
                        contentPadding = PaddingValues(horizontal = 12.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("View", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}
