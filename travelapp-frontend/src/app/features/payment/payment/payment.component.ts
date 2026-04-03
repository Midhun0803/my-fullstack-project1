import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { PaymentService } from '../../../core/services/payment.service';

@Component({
  selector: 'app-payment',
  templateUrl: './payment.component.html',
  styleUrls: ['./payment.component.css']
})
export class PaymentComponent implements OnInit {

  bookingId!: number;
  paymentId!: number;
  loading = true;

  constructor(
    private route: ActivatedRoute,
    private paymentService: PaymentService,
    private router: Router
  ) {}

  ngOnInit(): void {

    // get booking id from URL
    this.bookingId = Number(this.route.snapshot.paramMap.get('id'));

    if (!this.bookingId) {
      alert("Invalid booking");
      this.router.navigate(['/my-bookings']);
      return;
    }

    // create payment
    this.paymentService.createPayment(this.bookingId).subscribe({

      next: (res: any) => {

        console.log("Payment response:", res);

        // handle different backend responses
        this.paymentId = res?.id || res?.paymentId || this.bookingId;

        if (!this.paymentId) {
          alert("Payment initialization failed");
          this.router.navigate(['/my-bookings']);
        }

        this.loading = false;
      },

      error: (err: any) => {
        console.error(err);
        alert("Payment creation failed");
        this.loading = false;
      }

    });

  }

  paySuccess() {

    if (!this.paymentId) {
      alert("Payment not initialized");
      return;
    }

    this.paymentService.paymentSuccess(this.paymentId).subscribe({

      next: () => {
        alert("Payment Successful");
        this.router.navigate(['/my-bookings']);
      },

      error: () => {
        alert("Payment processing error");
      }

    });

  }

  payFailed() {

    if (!this.paymentId) {
      alert("Payment not initialized");
      return;
    }

    this.paymentService.paymentFailed(this.paymentId).subscribe({

      next: () => {
        alert("Payment Failed");
        this.router.navigate(['/my-bookings']);
      },

      error: () => {
        alert("Payment processing error");
      }

    });

  }

}
