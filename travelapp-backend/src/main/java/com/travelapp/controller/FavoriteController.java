package com.travelapp.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelapp.entity.Favorite;
import com.travelapp.entity.Listing;
import com.travelapp.entity.User;
import com.travelapp.repository.FavoriteRepository;
import com.travelapp.repository.ListingRepository;
import com.travelapp.repository.UserRepository;

@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {
	
    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final ListingRepository listingRepository;

    public FavoriteController(
           FavoriteRepository favoriteRepository,
           UserRepository userRepository,
           ListingRepository listingRepository){
                this.favoriteRepository=favoriteRepository;
                this.userRepository=userRepository;
                this.listingRepository=listingRepository;
    }

    @PostMapping("/{listingId}")
    public void addFavorite(@PathVariable Long listingId,Authentication auth){

        User user=userRepository.findByEmail(auth.getName()).orElseThrow();
        Listing listing=listingRepository.findById(listingId).orElseThrow();

        if(favoriteRepository.findByUserAndListing(user,listing).isPresent()){
            return;
        }

        Favorite fav=new Favorite();
        fav.setUser(user);
        fav.setListing(listing);

        favoriteRepository.save(fav);
    } 

    @GetMapping
    public List<Favorite> getFavorites(Authentication auth){

        User user=userRepository.findByEmail(auth.getName()).orElseThrow();

        return favoriteRepository.findByUser(user);
    }

    @DeleteMapping("/{listingId}")
    public void removeFavorite(@PathVariable Long listingId,Authentication auth){

        User user=userRepository.findByEmail(auth.getName()).orElseThrow();
        Listing listing=listingRepository.findById(listingId).orElseThrow();

        favoriteRepository.findByUserAndListing(user,listing)
        .ifPresent(favoriteRepository::delete);

    }

}
