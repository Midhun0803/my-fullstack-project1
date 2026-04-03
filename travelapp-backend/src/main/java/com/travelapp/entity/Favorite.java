package com.travelapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Favorite {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   @ManyToOne
   private User user;
   
   @ManyToOne
   private Listing listing;

   public User getUser() {
	  return user;
   }

   public void setUser(User user) {
	  this.user = user;
   }

   public Listing getListing() {
	   return listing;
   }

   public void setListing(Listing listing) {
	   this.listing = listing;
   }

   public Favorite(User user, Listing listing) {
	   super();
	   this.user = user;
	   this.listing = listing;
   }

   public Favorite() {
	  super();
   }
   
}

