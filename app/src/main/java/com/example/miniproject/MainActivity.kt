package com.example.miniproject

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.miniproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var foodAdapter: FoodAdapter
    private val allItems = listOf(
        // Pizza Varieties
        FoodItem(1, "Margherita Pizza", "Classic tomato and mozzarella.", 249.0, R.drawable.pizza, "Pizza", 4.2f),
        FoodItem(2, "Peperoni Feast", "Loaded with spicy pepperoni.", 399.0, R.drawable.pizza, "Pizza", 4.8f),
        FoodItem(3, "Veggie Paradise", "Fresh veggies and olives.", 349.0, R.drawable.pizza, "Pizza", 4.5f),
        FoodItem(4, "Paneer Tikka Pizza", "Indian style paneer toppings.", 379.0, R.drawable.pizza, "Pizza", 4.6f),
        FoodItem(5, "Corn & Cheese Pizza", "Sweet corn with extra cheese.", 299.0, R.drawable.pizza, "Pizza", 4.3f),
        FoodItem(6, "Farmhouse Pizza", "All seasonal veggies.", 389.0, R.drawable.pizza, "Pizza", 4.7f),
        FoodItem(7, "Pink Special Pizza", "Beetroot infused dough with exotic toppings.", 449.0, R.drawable.pizza, "Pizza", 4.9f),

        // Burger Varieties
        FoodItem(8, "Aloo Tikki Burger", "Crispy potato patty.", 89.0, R.drawable.burger, "Burger", 4.0f),
        FoodItem(9, "Cheese Lava Burger", "Molten cheese center.", 159.0, R.drawable.burger, "Burger", 4.7f),
        FoodItem(10, "Maharaja Mac", "Double layer veg burger.", 199.0, R.drawable.burger, "Burger", 4.9f),
        FoodItem(11, "Veg Crispy Burger", "Fresh crunchy veg patty.", 129.0, R.drawable.burger, "Burger", 4.3f),
        FoodItem(12, "Spicy Paneer Burger", "Grilled paneer with spicy mayo.", 169.0, R.drawable.burger, "Burger", 4.5f),
        FoodItem(13, "Classic Veggie Burger", "The all-time favorite.", 99.0, R.drawable.burger, "Burger", 4.1f),
        FoodItem(14, "Pink Bun Burger", "Aesthetic pink buns with healthy fillings.", 179.0, R.drawable.burger, "Burger", 4.8f),

        // Snacks Varieties
        FoodItem(15, "Peri Peri Fries", "Spicy and crispy.", 129.0, R.drawable.fries, "Snacks", 4.3f),
        FoodItem(16, "Veg Grilled Sandwich", "Healthy grilled veggies.", 119.0, R.drawable.sandwich, "Snacks", 4.1f),
        FoodItem(17, "Cheese Corn Nuggets", "Sweet corn and cheese.", 149.0, R.drawable.fries, "Snacks", 4.4f),
        FoodItem(18, "Potato Wedges", "Seasoned and baked.", 109.0, R.drawable.fries, "Snacks", 4.2f),
        FoodItem(19, "Garlic Bread Sticks", "Cheesy and buttery.", 139.0, R.drawable.pizza, "Snacks", 4.5f),
        FoodItem(20, "Paneer Fingers", "Crunchy paneer strips.", 179.0, R.drawable.fries, "Snacks", 4.6f),
        FoodItem(21, "Pink Pasta", "Creamy beetroot sauce pasta.", 219.0, R.drawable.sandwich, "Snacks", 4.7f),

        // Drinks Varieties
        FoodItem(22, "Cold Coffee", "Rich creamy coffee.", 129.0, R.drawable.coke, "Drinks", 4.6f),
        FoodItem(23, "Pink Lemonade", "Refreshing strawberry lemon mix.", 99.0, R.drawable.coke, "Drinks", 4.5f),
        FoodItem(24, "Coca Cola", "Classic chilled coke.", 40.0, R.drawable.coke, "Drinks", 3.9f),
        FoodItem(25, "Strawberry Shake", "Thick and fruity.", 149.0, R.drawable.coke, "Drinks", 4.8f),
        FoodItem(26, "Iced Tea", "Peach flavored refresher.", 89.0, R.drawable.coke, "Drinks", 4.2f),
        FoodItem(27, "Fresh Lime Soda", "Zesty and bubbly.", 79.0, R.drawable.coke, "Drinks", 4.1f),
        FoodItem(28, "Rose Milkshake", "Aesthetic floral flavor.", 139.0, R.drawable.coke, "Drinks", 4.7f),

        // Dessert Varieties
        FoodItem(29, "Choco Lava Cake", "Hot chocolate core.", 99.0, R.drawable.cake, "Dessert", 4.8f),
        FoodItem(30, "Strawberry Sundae", "Fresh strawberry layers.", 149.0, R.drawable.cake, "Dessert", 4.5f),
        FoodItem(31, "Brownie with Ice Cream", "Warm brownie with vanilla.", 179.0, R.drawable.cake, "Dessert", 4.9f),
        FoodItem(32, "Red Velvet Pastry", "Rich and velvety.", 129.0, R.drawable.cake, "Dessert", 4.6f),
        FoodItem(33, "Vanilla Muffin", "Soft and fluffy.", 69.0, R.drawable.cake, "Dessert", 4.2f),
        FoodItem(34, "Pink Macarons", "Set of 3 sweet delights.", 199.0, R.drawable.cake, "Dessert", 4.7f),
        FoodItem(35, "Blueberry Cheesecake", "Creamy and tangy.", 249.0, R.drawable.cake, "Dessert", 4.8f),

        // Meals Varieties
        FoodItem(36, "Happy Meal", "Burger + Fries + Coke", 199.0, R.drawable.burger, "Meals", 4.7f),
        FoodItem(37, "Pizza Party Box", "2 Pizzas + 2 Cokes", 599.0, R.drawable.pizza, "Meals", 4.9f),
        FoodItem(38, "Mini Combo", "Sandwich + Fries", 159.0, R.drawable.sandwich, "Meals", 4.4f),
        FoodItem(39, "Family Feast", "2 Burgers + 2 Pizzas + 4 Cokes", 999.0, R.drawable.pizza, "Meals", 4.8f),
        FoodItem(40, "Snack Platter", "Nuggets + Wedges + Fries", 299.0, R.drawable.fries, "Meals", 4.6f),
        FoodItem(41, "Solo Treat", "Burger + Lava Cake", 179.0, R.drawable.burger, "Meals", 4.5f),
        FoodItem(42, "Couple Meal", "Pizza + Sandwich + 2 Shakes", 499.0, R.drawable.pizza, "Meals", 4.7f)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCategories()
        setupPopularItems()
        setupSearch()

        binding.ivCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        binding.ivProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun setupCategories() {
        val categories = listOf(
            Category("Pizza", R.drawable.pizza),
            Category("Burger", R.drawable.burger),
            Category("Snacks", R.drawable.fries),
            Category("Drinks", R.drawable.coke),
            Category("Dessert", R.drawable.cake),
            Category("Meals", R.drawable.burger)
        )
        binding.rvCategories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvCategories.adapter = CategoryAdapter(categories) { categoryName ->
            filterFoodByCategory(categoryName)
        }
    }

    private fun setupPopularItems() {
        foodAdapter = FoodAdapter(allItems)
        binding.rvPopular.layoutManager = LinearLayoutManager(this)
        binding.rvPopular.adapter = foodAdapter
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterFood(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterFood(query: String) {
        val filteredList = allItems.filter {
            it.name.contains(query, ignoreCase = true) || it.category.contains(query, ignoreCase = true)
        }
        foodAdapter.updateList(filteredList)
    }

    private fun filterFoodByCategory(category: String) {
        val filteredList = allItems.filter { it.category == category }
        foodAdapter.updateList(filteredList)
    }
}