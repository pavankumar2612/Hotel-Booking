import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Search, MapPin } from 'lucide-react';
import Header from '../components/Header';

const HomePage = () => {
  const navigate = useNavigate();
  const [city, setCity] = useState('');

  const handleSearch = (e) => {
    e.preventDefault();
    navigate(`/search${city ? `?city=${encodeURIComponent(city)}` : ''}`);
  };

  return (
    <div className="min-h-screen bg-slate-50">
      <Header />
      <div className="relative h-[70vh] min-h-[500px] overflow-hidden">
        <div className="absolute inset-0 bg-gradient-to-br from-emerald-900/90 to-slate-900/90" />
        <div
          className="absolute inset-0 bg-cover bg-center opacity-30"
          style={{
            backgroundImage:
              "url('https://images.unsplash.com/photo-1566073771259-6a8506099945?ixlib=rb-4.0.3&auto=format&fit=crop&w=1600&q=80')",
          }}
        />
        <div className="relative z-10 flex flex-col items-center justify-center h-full px-4 text-center">
          <h1 className="text-5xl md:text-6xl font-extrabold text-white mb-4">
            Find Your Perfect Stay
          </h1>
          <p className="text-xl text-emerald-100 mb-12 max-w-2xl">
            Discover handpicked hotels across India with seamless booking
          </p>

          <form
            onSubmit={handleSearch}
            className="w-full max-w-2xl bg-white rounded-2xl shadow-2xl p-4 flex flex-col sm:flex-row gap-4"
          >
            <div className="relative flex-grow">
              <MapPin className="absolute left-4 top-1/2 -translate-y-1/2 w-5 h-5 text-slate-400" />
              <input
                type="text"
                placeholder="Where are you going? (e.g., Goa, Mumbai)"
                value={city}
                onChange={(e) => setCity(e.target.value)}
                className="w-full pl-12 pr-4 py-4 rounded-xl border border-slate-200 focus:ring-2 focus:ring-emerald-500 focus:border-transparent"
              />
            </div>
            <button
              type="submit"
              className="bg-emerald-600 text-white px-8 py-4 rounded-xl font-semibold hover:bg-emerald-700 flex items-center justify-center gap-2"
            >
              <Search className="w-5 h-5" />
              Search
            </button>
          </form>
        </div>
      </div>

      <div className="max-w-7xl mx-auto px-4 py-16">
        <h2 className="text-2xl font-bold text-slate-800 mb-8">Popular Destinations</h2>
        <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
          {['Goa', 'Mumbai', 'Delhi', 'Bengaluru'].map((dest) => (
            <button
              key={dest}
              onClick={() => navigate(`/search?city=${encodeURIComponent(dest)}`)}
              className="p-6 bg-white rounded-2xl border border-slate-100 hover:shadow-lg hover:border-emerald-200 transition-all text-left"
            >
              <span className="text-2xl mb-2 block">🏖️</span>
              <span className="font-semibold text-slate-800">{dest}</span>
            </button>
          ))}
        </div>
      </div>
    </div>
  );
};

export default HomePage;
