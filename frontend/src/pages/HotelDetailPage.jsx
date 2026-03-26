import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { Star, MapPin, ArrowLeft } from 'lucide-react';
import RoomCard from '../components/RoomCard';
import { hotelService } from '../api/hotelService';
import Header from '../components/Header';

const FALLBACK_IMAGE = 'https://images.unsplash.com/photo-1566073771259-6a8506099945?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80';

const HotelDetailPage = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [hotel, setHotel] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [checkIn, setCheckIn] = useState('');
  const [checkOut, setCheckOut] = useState('');
  const [rooms, setRooms] = useState([]);
  const [imgError, setImgError] = useState(false);

  useEffect(() => {
    const fetch = async () => {
      try {
        const res = await hotelService.getById(id);
        setHotel(res.data);
        setRooms(res.data.rooms || []);
      } catch (err) {
        setError('Hotel not found');
      } finally {
        setLoading(false);
      }
    };
    fetch();
  }, [id]);

  const handleSelectRoom = (room) => {
    if (!checkIn || !checkOut) {
      alert('Please select check-in and check-out dates');
      return;
    }
    navigate(`/hotels/${id}/book`, {
      state: { room, hotel, checkIn, checkOut },
    });
  };

  const handleSearchRooms = async () => {
    if (!checkIn || !checkOut || new Date(checkOut) <= new Date(checkIn)) {
      alert('Please select valid check-in and check-out dates');
      return;
    }
    try {
      const res = await hotelService.getAvailableRooms(id, checkIn, checkOut);
      setRooms(res.data);
    } catch {
      setRooms(hotel?.rooms || []);
    }
  };

  if (loading) {
    return (
      <div className="min-h-screen flex items-center justify-center">
        <div className="animate-spin w-12 h-12 border-4 border-emerald-500 border-t-transparent rounded-full" />
      </div>
    );
  }

  if (error || !hotel) {
    return (
      <div className="min-h-screen flex items-center justify-center">
        <div className="text-center">
          <p className="text-red-600 mb-4">{error || 'Hotel not found'}</p>
          <button
            onClick={() => navigate('/search')}
            className="text-emerald-600 font-medium"
          >
            Back to Search
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-slate-50">
      <Header />
      <div className="max-w-5xl mx-auto px-4 py-8">
        <button
          onClick={() => navigate(-1)}
          className="flex items-center gap-2 text-slate-600 hover:text-emerald-600 mb-6"
        >
          <ArrowLeft className="w-5 h-5" />
          Back
        </button>

        <div className="bg-white rounded-2xl overflow-hidden shadow-sm mb-8">
          <img
            src={hotel.imageUrl && !imgError ? hotel.imageUrl : FALLBACK_IMAGE}
            alt={hotel.name}
            onError={() => setImgError(true)}
            className="w-full h-64 md:h-80 object-cover"
          />
          <div className="p-6">
            <div className="flex items-center gap-2 mb-2">
              <Star className="w-5 h-5 fill-amber-400 text-amber-400" />
              <span className="font-semibold">{hotel.rating?.toFixed(1)}</span>
            </div>
            <h1 className="text-3xl font-bold text-slate-800">{hotel.name}</h1>
            <p className="text-slate-500 flex items-center gap-2 mt-2">
              <MapPin className="w-4 h-4" />
              {hotel.city}, {hotel.country}
            </p>
            {hotel.description && (
              <p className="mt-4 text-slate-600">{hotel.description}</p>
            )}
          </div>
        </div>

        <div className="bg-white rounded-2xl p-6 mb-8">
          <h3 className="font-bold text-slate-800 mb-4">Select Dates</h3>
          <div className="flex flex-wrap gap-4 items-end">
            <div>
              <label className="block text-sm text-slate-600 mb-1">Check-in</label>
              <input
                type="date"
                value={checkIn}
                onChange={(e) => setCheckIn(e.target.value)}
                min={new Date().toISOString().split('T')[0]}
                className="border border-slate-200 rounded-xl px-4 py-2"
              />
            </div>
            <div>
              <label className="block text-sm text-slate-600 mb-1">Check-out</label>
              <input
                type="date"
                value={checkOut}
                onChange={(e) => setCheckOut(e.target.value)}
                min={checkIn || new Date().toISOString().split('T')[0]}
                className="border border-slate-200 rounded-xl px-4 py-2"
              />
            </div>
            <button
              onClick={handleSearchRooms}
              className="bg-emerald-600 text-white px-6 py-2 rounded-xl font-medium hover:bg-emerald-700 transition-colors"
            >
              Search
            </button>
          </div>
        </div>

        <h2 className="text-xl font-bold text-slate-800 mb-4">Available Rooms</h2>
        <div className="space-y-4">
          {rooms.map((room) => (
            <RoomCard
              key={room.id}
              room={room}
              onSelect={handleSelectRoom}
              checkIn={checkIn}
              checkOut={checkOut}
              isAvailable={true}
            />
          ))}
          {rooms.length === 0 && (
            <p className="text-slate-500 text-center py-8">
              {checkIn && checkOut
                ? 'No rooms available for selected dates'
                : 'Select check-in and check-out dates to see availability'}
            </p>
          )}
        </div>
      </div>
    </div>
  );
};

export default HotelDetailPage;
