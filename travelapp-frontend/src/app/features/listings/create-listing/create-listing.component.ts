import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ListingService } from '../../../core/services/listing.service';
import { Router, ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-create-listing',
  templateUrl: './create-listing.component.html',
  styleUrls: ['./create-listing.component.css']
})
export class CreateListingComponent implements OnInit {

  listingForm: FormGroup;
  selectedFile!: File;
  listingId: number | null = null;

  constructor(
    private fb: FormBuilder,
    private listingService: ListingService,
    private router: Router,
    private route: ActivatedRoute
  ) {

    this.listingForm = this.fb.group({
      title: ['', Validators.required],
      description: ['', Validators.required],
      location: ['', Validators.required],
      pricePerNight: ['', Validators.required],
      wifi: [false],
      ac: [false],
      pool: [false],
      parking: [false]
    });

  }

  ngOnInit(): void {

    const id = this.route.snapshot.paramMap.get('id');

    if (id) {

      this.listingId = Number(id);

      this.listingService.getMyListings().subscribe((listings: any) => {

        const listing = listings.find((l: any) => l.id == this.listingId);

        if (listing) {

          this.listingForm.patchValue({
            title: listing.title,
            description: listing.description,
            location: listing.location,
            pricePerNight: listing.pricePerNight,
            wifi: listing.wifi,
            ac: listing.ac,
            pool: listing.pool,
            parking: listing.parking
          });

        }

      });

    }

  }

  onFileSelected(event: any) {
    this.selectedFile = event.target.files[0];
  }

  submitListing() {

const formData = new FormData();

formData.append('title', this.listingForm.get('title')?.value);
formData.append('description', this.listingForm.get('description')?.value);
formData.append('location', this.listingForm.get('location')?.value);
formData.append('pricePerNight', String(this.listingForm.get('pricePerNight')?.value));

formData.append('wifi', String(this.listingForm.get('wifi')?.value || false));
formData.append('ac', String(this.listingForm.get('ac')?.value || false));
formData.append('pool', String(this.listingForm.get('pool')?.value || false));
formData.append('parking', String(this.listingForm.get('parking')?.value || false));

    if (this.selectedFile) {
      formData.append('image', this.selectedFile);
    }

    if (this.listingId) {

      this.listingService.updateListing(this.listingId, formData).subscribe({
        next: () => {
          alert("Listing updated. Waiting for admin approval");
          this.router.navigate(['/listings']);
        }
      });

    } else {

      this.listingService.createListing(formData).subscribe({
        next: () => {
          alert("Listing created successfully (Waiting for admin approval)");
          this.router.navigate(['/listings']);
        }
      });

    }

  }

}