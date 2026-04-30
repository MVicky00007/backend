package com.dendouser.config;

import com.dendouser.model.Coupon;
import com.dendouser.model.MenuItem;
import com.dendouser.model.Restaurant;
import com.dendouser.repository.CouponRepository;
import com.dendouser.repository.MenuItemRepository;
import com.dendouser.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository menuItemRepository;
    private final CouponRepository couponRepository;

    @Override
    public void run(String... args) {
        if (restaurantRepository.count() == 0) {
            seedRestaurantsAndMenuItems();
        }
        if (couponRepository.count() == 0) {
            seedCoupons();
        }
        log.info("Data seeding complete.");
    }

    private void seedRestaurantsAndMenuItems() {
        log.info("Seeding restaurants and menu items...");

        // Restaurant 1: Burger Barn
        Restaurant burgerBarn = restaurantRepository.save(Restaurant.builder()
                .name("Burger Barn")
                .tags(List.of("Burgers", "Fast Food", "American"))
                .priceRange("₹200-400")
                .rating(4.3)
                .deliveryTime(25)
                .distance(1.2)
                .offer("20% off on orders above ₹300")
                .isVeg(false)
                .imageUrl("https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=800")
                .address("12, MG Road, Bangalore - 560001")
                .location(Restaurant.Location.builder().lat(12.9716).lng(77.5946).build())
                .build());

        menuItemRepository.saveAll(List.of(
                MenuItem.builder()
                        .name("Classic Cheeseburger")
                        .description("Juicy beef patty with cheddar cheese, lettuce, tomato, and special sauce")
                        .price(199.0)
                        .originalPrice(249.0)
                        .rating(4.5)
                        .isVeg(false)
                        .imageUrl("https://images.unsplash.com/photo-1550547660-d9450f859349?w=400")
                        .category("Burgers")
                        .isBestseller(true)
                        .restaurantId(burgerBarn.getId())
                        .details(MenuItem.Details.builder()
                                .information("Our signature burger made with 100% beef")
                                .servingSize("1 burger (280g)")
                                .temperature("Hot")
                                .dietaryPreference("Non-Vegetarian")
                                .nutritionalValue("Calories: 550, Protein: 28g, Carbs: 42g, Fat: 30g")
                                .disclaimer("Contains gluten, dairy")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("Crispy Chicken Burger")
                        .description("Crispy fried chicken breast with coleslaw and mayo")
                        .price(229.0)
                        .rating(4.4)
                        .isVeg(false)
                        .imageUrl("https://images.unsplash.com/photo-1606755962773-d324e0a13086?w=400")
                        .category("Burgers")
                        .isBestseller(true)
                        .restaurantId(burgerBarn.getId())
                        .details(MenuItem.Details.builder()
                                .information("Crispy fried chicken with house coleslaw")
                                .servingSize("1 burger (260g)")
                                .temperature("Hot")
                                .dietaryPreference("Non-Vegetarian")
                                .nutritionalValue("Calories: 520, Protein: 25g, Carbs: 45g, Fat: 25g")
                                .disclaimer("Contains gluten, dairy, eggs")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("Veggie Delight Burger")
                        .description("Grilled veggie patty with fresh vegetables and chipotle sauce")
                        .price(169.0)
                        .rating(4.1)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1520072959219-c595dc870360?w=400")
                        .category("Burgers")
                        .isBestseller(false)
                        .restaurantId(burgerBarn.getId())
                        .details(MenuItem.Details.builder()
                                .information("100% plant-based patty")
                                .servingSize("1 burger (250g)")
                                .temperature("Hot")
                                .dietaryPreference("Vegetarian")
                                .nutritionalValue("Calories: 420, Protein: 15g, Carbs: 55g, Fat: 16g")
                                .disclaimer("Contains gluten")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("Loaded Fries")
                        .description("Crispy fries topped with cheese sauce, jalapenos, and sour cream")
                        .price(149.0)
                        .rating(4.3)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1573080496219-bb080dd4f877?w=400")
                        .category("Sides")
                        .isBestseller(false)
                        .restaurantId(burgerBarn.getId())
                        .details(MenuItem.Details.builder()
                                .information("Seasoned potato fries with toppings")
                                .servingSize("1 serving (200g)")
                                .temperature("Hot")
                                .dietaryPreference("Vegetarian")
                                .nutritionalValue("Calories: 380, Protein: 8g, Carbs: 50g, Fat: 18g")
                                .disclaimer("Contains dairy")
                                .build())
                        .build()
        ));

        // Restaurant 2: Spice Garden (Indian)
        Restaurant spiceGarden = restaurantRepository.save(Restaurant.builder()
                .name("Spice Garden")
                .tags(List.of("Indian", "Biryani", "Curries", "North Indian"))
                .priceRange("₹300-600")
                .rating(4.6)
                .deliveryTime(35)
                .distance(2.1)
                .offer("Free delivery on first order")
                .isVeg(false)
                .imageUrl("https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=800")
                .address("45, Indiranagar, Bangalore - 560038")
                .location(Restaurant.Location.builder().lat(12.9784).lng(77.6408).build())
                .build());

        menuItemRepository.saveAll(List.of(
                MenuItem.builder()
                        .name("Chicken Biryani")
                        .description("Aromatic basmati rice cooked with tender chicken and whole spices")
                        .price(299.0)
                        .originalPrice(349.0)
                        .rating(4.8)
                        .isVeg(false)
                        .imageUrl("https://images.unsplash.com/photo-1563379091339-03246963d96c?w=400")
                        .category("Biryani")
                        .isBestseller(true)
                        .restaurantId(spiceGarden.getId())
                        .details(MenuItem.Details.builder()
                                .information("Hyderabadi style dum biryani")
                                .servingSize("1 portion (400g)")
                                .temperature("Hot")
                                .dietaryPreference("Non-Vegetarian")
                                .nutritionalValue("Calories: 650, Protein: 35g, Carbs: 70g, Fat: 22g")
                                .disclaimer("Contains nuts")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("Paneer Butter Masala")
                        .description("Soft paneer cubes in rich tomato and cream gravy")
                        .price(249.0)
                        .rating(4.5)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1601050690597-df0568f70950?w=400")
                        .category("Curries")
                        .isBestseller(true)
                        .restaurantId(spiceGarden.getId())
                        .details(MenuItem.Details.builder()
                                .information("Classic North Indian paneer dish")
                                .servingSize("1 bowl (300g)")
                                .temperature("Hot")
                                .dietaryPreference("Vegetarian")
                                .nutritionalValue("Calories: 420, Protein: 18g, Carbs: 25g, Fat: 28g")
                                .disclaimer("Contains dairy, nuts")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("Dal Makhani")
                        .description("Slow-cooked black lentils with butter and cream")
                        .price(199.0)
                        .rating(4.4)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1546833999-b9f581a1996d?w=400")
                        .category("Curries")
                        .isBestseller(false)
                        .restaurantId(spiceGarden.getId())
                        .details(MenuItem.Details.builder()
                                .information("Overnight slow-cooked black lentils")
                                .servingSize("1 bowl (300g)")
                                .temperature("Hot")
                                .dietaryPreference("Vegetarian")
                                .nutritionalValue("Calories: 320, Protein: 14g, Carbs: 38g, Fat: 12g")
                                .disclaimer("Contains dairy")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("Butter Naan")
                        .description("Soft leavened bread baked in tandoor and finished with butter")
                        .price(49.0)
                        .rating(4.3)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1569050467447-ce54b3bbc37d?w=400")
                        .category("Breads")
                        .isBestseller(false)
                        .restaurantId(spiceGarden.getId())
                        .details(MenuItem.Details.builder()
                                .information("Tandoor-baked flatbread")
                                .servingSize("2 pieces (120g)")
                                .temperature("Hot")
                                .dietaryPreference("Vegetarian")
                                .nutritionalValue("Calories: 260, Protein: 7g, Carbs: 48g, Fat: 6g")
                                .disclaimer("Contains gluten, dairy")
                                .build())
                        .build()
        ));

        // Restaurant 3: Pizza Palace
        Restaurant pizzaPalace = restaurantRepository.save(Restaurant.builder()
                .name("Pizza Palace")
                .tags(List.of("Pizza", "Italian", "Fast Food"))
                .priceRange("₹350-700")
                .rating(4.2)
                .deliveryTime(30)
                .distance(0.8)
                .offer("Buy 1 Get 1 on medium pizzas")
                .isVeg(false)
                .imageUrl("https://images.unsplash.com/photo-1513104890138-7c749659a591?w=800")
                .address("78, Koramangala, Bangalore - 560034")
                .location(Restaurant.Location.builder().lat(12.9352).lng(77.6245).build())
                .build());

        menuItemRepository.saveAll(List.of(
                MenuItem.builder()
                        .name("Margherita Pizza")
                        .description("Classic pizza with tomato sauce, mozzarella, and fresh basil")
                        .price(349.0)
                        .rating(4.4)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=400")
                        .category("Pizzas")
                        .isBestseller(true)
                        .restaurantId(pizzaPalace.getId())
                        .details(MenuItem.Details.builder()
                                .information("Classic Neapolitan-style pizza")
                                .servingSize("1 medium pizza (300g)")
                                .temperature("Hot")
                                .dietaryPreference("Vegetarian")
                                .nutritionalValue("Calories: 750, Protein: 28g, Carbs: 90g, Fat: 30g")
                                .disclaimer("Contains gluten, dairy")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("BBQ Chicken Pizza")
                        .description("Smoky BBQ sauce, grilled chicken, onions, and mozzarella")
                        .price(449.0)
                        .originalPrice(549.0)
                        .rating(4.6)
                        .isVeg(false)
                        .imageUrl("https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=400")
                        .category("Pizzas")
                        .isBestseller(true)
                        .restaurantId(pizzaPalace.getId())
                        .details(MenuItem.Details.builder()
                                .information("Smoky BBQ pizza with premium chicken")
                                .servingSize("1 medium pizza (350g)")
                                .temperature("Hot")
                                .dietaryPreference("Non-Vegetarian")
                                .nutritionalValue("Calories: 850, Protein: 42g, Carbs: 88g, Fat: 35g")
                                .disclaimer("Contains gluten, dairy")
                                .build())
                        .build()
        ));

        // Restaurant 4: Sushi Station
        Restaurant sushiStation = restaurantRepository.save(Restaurant.builder()
                .name("Sushi Station")
                .tags(List.of("Japanese", "Sushi", "Asian"))
                .priceRange("₹500-1200")
                .rating(4.7)
                .deliveryTime(45)
                .distance(3.5)
                .offer("10% off on orders above ₹800")
                .isVeg(false)
                .imageUrl("https://images.unsplash.com/photo-1579584425555-c3ce17fd4351?w=800")
                .address("22, UB City, Bangalore - 560001")
                .location(Restaurant.Location.builder().lat(12.9716).lng(77.5984).build())
                .build());

        menuItemRepository.saveAll(List.of(
                MenuItem.builder()
                        .name("Salmon Nigiri (8 pcs)")
                        .description("Fresh salmon slices on hand-pressed sushi rice")
                        .price(599.0)
                        .rating(4.8)
                        .isVeg(false)
                        .imageUrl("https://images.unsplash.com/photo-1617196034794-67f74fa6f4e5?w=400")
                        .category("Nigiri")
                        .isBestseller(true)
                        .restaurantId(sushiStation.getId())
                        .details(MenuItem.Details.builder()
                                .information("Premium Atlantic salmon")
                                .servingSize("8 pieces (200g)")
                                .temperature("Chilled")
                                .dietaryPreference("Non-Vegetarian")
                                .nutritionalValue("Calories: 320, Protein: 24g, Carbs: 38g, Fat: 8g")
                                .disclaimer("Contains raw fish, soy")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("Veggie California Roll (8 pcs)")
                        .description("Avocado, cucumber, and pickled radish in nori and sushi rice")
                        .price(399.0)
                        .rating(4.3)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1559410545-0bdcd187e0a6?w=400")
                        .category("Rolls")
                        .isBestseller(false)
                        .restaurantId(sushiStation.getId())
                        .details(MenuItem.Details.builder()
                                .information("Classic California roll without seafood")
                                .servingSize("8 pieces (180g)")
                                .temperature("Chilled")
                                .dietaryPreference("Vegetarian")
                                .nutritionalValue("Calories: 280, Protein: 6g, Carbs: 52g, Fat: 6g")
                                .disclaimer("Contains soy, sesame")
                                .build())
                        .build()
        ));

        // Restaurant 5: Green Bowl (Healthy)
        Restaurant greenBowl = restaurantRepository.save(Restaurant.builder()
                .name("Green Bowl")
                .tags(List.of("Healthy", "Salads", "Vegan", "Wraps"))
                .priceRange("₹250-500")
                .rating(4.4)
                .deliveryTime(20)
                .distance(1.8)
                .offer("Flat ₹50 off on orders above ₹400")
                .isVeg(true)
                .imageUrl("https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=800")
                .address("5, HSR Layout, Bangalore - 560102")
                .location(Restaurant.Location.builder().lat(12.9116).lng(77.6389).build())
                .build());

        menuItemRepository.saveAll(List.of(
                MenuItem.builder()
                        .name("Quinoa Power Bowl")
                        .description("Quinoa, roasted vegetables, hummus, and tahini dressing")
                        .price(299.0)
                        .rating(4.5)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=400")
                        .category("Bowls")
                        .isBestseller(true)
                        .restaurantId(greenBowl.getId())
                        .details(MenuItem.Details.builder()
                                .information("High-protein plant-based bowl")
                                .servingSize("1 bowl (400g)")
                                .temperature("Room temperature")
                                .dietaryPreference("Vegan")
                                .nutritionalValue("Calories: 450, Protein: 18g, Carbs: 55g, Fat: 14g")
                                .disclaimer("Contains sesame, nuts")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("Caesar Salad with Grilled Tofu")
                        .description("Romaine lettuce, croutons, parmesan (vegan), and Caesar dressing")
                        .price(249.0)
                        .rating(4.2)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1540420773420-3366772f4999?w=400")
                        .category("Salads")
                        .isBestseller(false)
                        .restaurantId(greenBowl.getId())
                        .details(MenuItem.Details.builder()
                                .information("Classic Caesar with vegan twist")
                                .servingSize("1 bowl (350g)")
                                .temperature("Chilled")
                                .dietaryPreference("Vegan")
                                .nutritionalValue("Calories: 320, Protein: 16g, Carbs: 28g, Fat: 16g")
                                .disclaimer("Contains gluten, soy")
                                .build())
                        .build(),
                MenuItem.builder()
                        .name("Avocado Toast Wrap")
                        .description("Smashed avocado, cherry tomatoes, microgreens in a whole wheat wrap")
                        .price(219.0)
                        .rating(4.4)
                        .isVeg(true)
                        .imageUrl("https://images.unsplash.com/photo-1588137378633-dea1336ce1e2?w=400")
                        .category("Wraps")
                        .isBestseller(true)
                        .restaurantId(greenBowl.getId())
                        .details(MenuItem.Details.builder()
                                .information("Nutritious whole wheat wrap")
                                .servingSize("1 wrap (280g)")
                                .temperature("Fresh")
                                .dietaryPreference("Vegan")
                                .nutritionalValue("Calories: 390, Protein: 12g, Carbs: 42g, Fat: 20g")
                                .disclaimer("Contains gluten")
                                .build())
                        .build()
        ));

        log.info("Seeded 5 restaurants and menu items successfully.");
    }

    private void seedCoupons() {
        log.info("Seeding coupons...");

        couponRepository.saveAll(List.of(
                Coupon.builder()
                        .code("WELCOME50")
                        .discountAmount(50.0)
                        .description("Welcome offer! Get ₹50 off on your first order")
                        .minOrderAmount(200.0)
                        .isActive(true)
                        .expiresAt(LocalDateTime.now().plusDays(30))
                        .build(),
                Coupon.builder()
                        .code("FEAST100")
                        .discountAmount(100.0)
                        .description("Enjoy ₹100 off on orders above ₹500")
                        .minOrderAmount(500.0)
                        .isActive(true)
                        .expiresAt(LocalDateTime.now().plusDays(15))
                        .build(),
                Coupon.builder()
                        .code("SAVE75")
                        .discountAmount(75.0)
                        .description("Save ₹75 on your order above ₹350")
                        .minOrderAmount(350.0)
                        .isActive(true)
                        .expiresAt(LocalDateTime.now().plusDays(20))
                        .build(),
                Coupon.builder()
                        .code("BIGSAVE150")
                        .discountAmount(150.0)
                        .description("Big savings! ₹150 off on orders above ₹700")
                        .minOrderAmount(700.0)
                        .isActive(true)
                        .expiresAt(LocalDateTime.now().plusDays(10))
                        .build(),
                Coupon.builder()
                        .code("SPECIAL200")
                        .discountAmount(200.0)
                        .description("Special offer! ₹200 off on orders above ₹1000")
                        .minOrderAmount(1000.0)
                        .isActive(true)
                        .expiresAt(LocalDateTime.now().plusDays(7))
                        .build()
        ));

        log.info("Seeded 5 coupons successfully.");
    }
}
