package com.example.demo.repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.CartItem;

import jakarta.transaction.Transactional;

@Repository
public interface CartRepository extends JpaRepository<CartItem, Integer> {
	
	@Query("SELECT c FROM CartItem c where c.user.userId = :userId AND c.product.productId = :productId")
	Optional<CartItem > findByUserAndProduct(int userId, int productId);
	
	
	@Query("Select COALESCE(sum(c.quantity),0) FROM CartItem c Where c.user.userId = :userId")
	public int countTotalItems(int userId);
	
	
	@Query("SELECT c FROM CartItem c JOIN FETCH c.product p LEFT JOIN FETCH ProductImage pi ON p.productId = pi.product.productId WHERE c.user.userId = :userId")
	List<CartItem> findCartItemsWithProductDetails(int userId);
	
	
	@Query("Update CartItem c SET c.quantity = :quantity WHERE c.id = :cartItemId")
	void updateCartItemQuantity(int cartItemId, int quantity);
	
	@Modifying
	@Transactional
	@Query("Delete from CartItem c where c.user.userId = :userId AND c.product.productId = :productId")
	void deleteCartItem(int userId, int produtId);

	@Modifying
	@Transactional
	@Query("Delete from CartItem c where c.user.userId = :userId")
	void deleteAllCartItemsByUserId(int userId);
}
