import React, { useState } from 'react';
import { useParams, useNavigate, useLocation } from 'react-router-dom';
import { bookingService } from '../api/bookingService';
import { promotionService } from '../api/promotionService';
import Header from '../components/Header';

const BookingPage = () => {
  const { hotelId } = useParams();
  const navigate = useNavigate();
  const { state } = useLocation();
  const room = state?.room;
  const hotel = state?.hotel;
  const checkIn = state?.checkIn;
  const checkOut = state?.checkOut;

  const [guests, setGuests] = useState(1);
  const [promoCode, setPromoCode] = useState('');
  const [promoDiscount, setPromoDiscount] = useState(0);
  const [promoError, setPromoError] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  if (!room || !hotel || !checkIn || !checkOut) {
    navigate(`/hotels/${hotelId}`);
    return null;
  }

  const nights = Math.ceil((new Date(checkOut) - new Date(checkIn)) / (1000 * 60 * 60 * 24));
  const baseAmount = room.pricePerNight * nights;
  const totalAmount = Math.max(0, baseAmount - promoDiscount);

  const handleValidatePromo = async () => {
    if (!promoCode.trim()) return;
    setPromoError('');
    try {
      const res = await promotionService.validate(promoCode, baseAmount);
      setPromoDiscount(res.data.discountAmount || 0);
    } catch {
      setPromoError('Invalid or expired promo code');
      setPromoDiscount(0);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');
    try {
      const res = await bookingService.create({
        roomId: room.id,
        checkIn,
        checkOut,
        guestCount: guests,
        promoCode: promoCode || undefined,
      });
      navigate(`/bookings/${res.data.id}/confirm`, { state: { booking: res.data } });
    } catch (err) {
      setError(err.response?.data?.message || 'Booking failed. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-slate-50">
      <Header />
      <div className="max-w-4xl mx-auto px-4 py-8">
        <h1 className="text-2xl font-bold text-slate-800 mb-8">Complete Your Booking</h1>

        <form onSubmit={handleSubmit} className="grid md:grid-cols-2 gap-8">
          <div className="space-y-6">
            <div className="bg-white rounded-2xl p-6">
              <h3 className="font-bold text-slate-800 mb-4">Booking Details</h3>
              <div className="space-y-4">
                <div>
                  <label className="block text-sm text-slate-600 mb-1">Hotel</label>
                  <p className="font-medium">{hotel.name}</p>
                </div>
                <div>
                  <label className="block text-sm text-slate-600 mb-1">Room</label>
                  <p className="font-medium">{room.category}</p>
                </div>
                <div className="grid grid-cols-2 gap-4">
                  <div>
                    <label className="block text-sm text-slate-600 mb-1">Check-in</label>
                    <p className="font-medium">{checkIn}</p>
                  </div>
                  <div>
                    <label className="block text-sm text-slate-600 mb-1">Check-out</label>
                    <p className="font-medium">{checkOut}</p>
                  </div>
                </div>
                <div>
                  <label className="block text-sm text-slate-600 mb-1">Guests</label>
                  <select
                    value={guests}
                    onChange={(e) => setGuests(Number(e.target.value))}
                    className="w-full border border-slate-200 rounded-xl px-4 py-2"
                  >
                    {[1, 2, 3, 4, 5].map((n) => (
                      <option key={n} value={n}>{n}</option>
                    ))}
                  </select>
                </div>
                <div>
                  <label className="block text-sm text-slate-600 mb-1">Promo Code</label>
                  <div className="flex gap-2">
                    <input
                      type="text"
                      value={promoCode}
                      onChange={(e) => {
                        setPromoCode(e.target.value);
                        setPromoError('');
                      }}
                      placeholder="Enter code"
                      className="flex-1 border border-slate-200 rounded-xl px-4 py-2"
                    />
                    <button
                      type="button"
                      onClick={handleValidatePromo}
                      className="px-4 py-2 border border-emerald-600 text-emerald-600 rounded-xl font-medium hover:bg-emerald-50"
                    >
                      Apply
                    </button>
                  </div>
                  {promoError && <p className="text-red-500 text-sm mt-1">{promoError}</p>}
                  {promoDiscount > 0 && (
                    <p className="text-emerald-600 text-sm mt-1">
                      ₹{promoDiscount.toLocaleString()} discount applied!
                    </p>
                  )}
                </div>
              </div>
            </div>
          </div>

          <div>
            <div className="bg-white rounded-2xl p-6 sticky top-24">
              <h3 className="font-bold text-slate-800 mb-4">Price Summary</h3>
              <div className="space-y-2 text-slate-600">
                <div className="flex justify-between">
                  <span>₹{room.pricePerNight?.toLocaleString()} x {nights} nights</span>
                  <span>₹{baseAmount.toLocaleString()}</span>
                </div>
                {promoDiscount > 0 && (
                  <div className="flex justify-between text-emerald-600">
                    <span>Discount</span>
                    <span>-₹{promoDiscount.toLocaleString()}</span>
                  </div>
                )}
              </div>
              <div className="border-t border-slate-200 mt-4 pt-4 flex justify-between font-bold text-lg">
                <span>Total</span>
                <span className="text-emerald-600">₹{totalAmount.toLocaleString()}</span>
              </div>

              {error && <p className="text-red-500 text-sm mt-4">{error}</p>}

              <button
                type="submit"
                disabled={loading}
                className="w-full mt-6 py-4 bg-emerald-600 text-white rounded-xl font-semibold hover:bg-emerald-700 disabled:opacity-70"
              >
                {loading ? 'Confirming...' : 'Confirm Booking'}
              </button>
            </div>
          </div>
        </form>
      </div>
    </div>
  );
};

export default BookingPage;
