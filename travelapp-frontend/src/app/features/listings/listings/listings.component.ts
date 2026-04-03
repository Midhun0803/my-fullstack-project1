import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ListingService } from '../../../core/services/listing.service';

@Component({
  selector: 'app-listings',
  templateUrl: './listings.component.html',
  styleUrls: ['./listings.component.css']
})
export class ListingsComponent implements OnInit {

  listings: any[] = [];
  loading: boolean = true;

  constructor(
    private listingService: ListingService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.getMyListings();
  }

  // GET HOST LISTINGS ONLY
  getMyListings() {

    this.listingService.getMyListings().subscribe({

      next: (res: any) => {

        console.log("Host Listings:", res);

        this.listings = res;
        this.loading = false;

      },

      error: (err) => {

        console.error(err);
        this.loading = false;

      }

    });

  }

  // EDIT LISTING
  editListing(id: number) {
    this.router.navigate(['/edit-listing', id]);
  }

  // DELETE LISTING
  deleteListing(id: number) {

    console.log("Delete clicked for listing:", id);

    if (confirm("Are you sure you want to delete this listing?")) {

      this.listingService.deleteListing(id).subscribe({

        next: () => {

          console.log("Deleted successfully");

          // reload host listings
          this.getMyListings();

        },

        error: (err) => {
          console.error(err);
        }

      });

    }

  }

}
