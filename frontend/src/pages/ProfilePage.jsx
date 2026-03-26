import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { bookingService } from '../api/bookingService';
import { useAuth } from '../context/AuthContext';
import Header from '../components/Header';

const ProfilePage = () => {
  const navigate = useNavigate();
  const { user } = useAuth();
  const [bookings, setBookings] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetch = async () => {
      try {
        const res = await bookingService.getMyBookings();
        setBookings(res.data);
      } catch {
        setBookings([]);
      } finally {
        setLoading(false);
      }
    };
    fetch();
  }, []);


  const handleQuickRebook = (b) => {
    navigate(`/hotels/${b.roomId}/book`, {
      state: {
        hotel: { id: b.hotelId, name: b.hotelName },
        room: { id: b.roomId, category: b.roomCategory, pricePerNight: b.pricePerNight },
        checkIn: b.checkIn,
        checkOut: b.checkOut,
      },
    });
  };

  return (
    <div className="min-h-screen bg-slate-50">
      <Header />
      <div className="max-w-4xl mx-auto px-4 py-8">
        <div className="flex justify-between items-center mb-8">
          <h1 className="text-2xl font-bold text-slate-800">My Bookings</h1>
          {user && user.loyaltyPoints != null && (
            <div className="bg-yellow-50 border border-yellow-200 px-4 py-2 rounded-xl flex items-center gap-3">
              <span className="text-yellow-600 text-sm font-bold tracking-wider">{user.tier} TIER</span>
              <span className="w-px h-4 bg-yellow-200" />
              <span className="font-semibold text-sm text-slate-700">{user.loyaltyPoints} Points</span>
            </div>
          )}
        </div>

        {loading ? (
          <div className="flex justify-center py-12">
            <div className="animate-spin w-12 h-12 border-4 border-emerald-500 border-t-transparent rounded-full" />
          </div>
        ) : bookings.length === 0 ? (
          <div className="bg-white rounded-2xl p-12 text-center">
            <p className="text-slate-500 mb-6">You have no bookings yet.</p>
            <button
              onClick={() => navigate('/search')}
              className="px-6 py-3 bg-emerald-600 text-white rounded-xl font-medium hover:bg-emerald-700"
            >
              Search Hotels
            </button>
          </div>
        ) : (
          <div className="space-y-4">
            {bookings.map((b) => (
              <div
                key={b.id}
                className="bg-white rounded-2xl p-6 border border-slate-100 hover:shadow-md transition-shadow"
              >
                <div className="flex justify-between items-start flex-wrap gap-4">
                  <div>
                    <h3 className="font-bold text-slate-800">{b.hotelName}</h3>
                    <p className="text-slate-500">{b.roomCategory}</p>
                    <p className="text-sm text-slate-500 mt-2">
                      {b.checkIn} – {b.checkOut} • ₹{b.totalAmount?.toLocaleString()}
                    </p>
                    <p className="text-xs text-slate-400 mt-1">
                      Confirmation: {b.confirmationNumber}
                    </p>
                  </div>
                  <div className="flex gap-2">
                    {b.status === 'CONFIRMED' && (
                      <>
                        <button
                          onClick={() => handleQuickRebook(b)}
                          className="px-4 py-2 text-emerald-600 border border-emerald-600 rounded-xl text-sm font-medium hover:bg-emerald-50"
                        >
                          Rebook
                        </button>
                      </>
                    )}
                    {b.status === 'CANCELLED' && (
                      <span className="px-4 py-2 bg-slate-100 text-slate-500 rounded-xl text-sm">
                        Cancelled
                      </span>
                    )}
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
};

export default ProfilePage;
