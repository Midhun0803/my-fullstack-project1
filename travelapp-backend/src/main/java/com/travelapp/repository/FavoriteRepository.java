package com.travelapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travelapp.entity.Favorite;
import com.travelapp.entity.Listing;
import com.travelapp.entity.User;

public interface FavoriteRepository extends JpaRepository<Favorite,Long>{

     List<Favorite> findByUser(User user);

     Optional<Favorite> findByUserAndListing(User user,Listing listing);

}
