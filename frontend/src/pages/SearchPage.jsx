import React, { useState, useEffect } from 'react';
import { useSearchParams } from 'react-router-dom';
import { Search, SlidersHorizontal, MapPin, Loader2, Hotel } from 'lucide-react';
import { motion, AnimatePresence } from 'framer-motion';
import HotelCard from '../components/HotelCard';
import Header from '../components/Header';
import { hotelService } from '../api/hotelService';

const SearchPage = () => {
  const [searchParams] = useSearchParams();
  const initialCity = searchParams.get('city') || '';
  const [city, setCity] = useState(initialCity);
  const [maxPrice, setMaxPrice] = useState(10000);
  const [hotels, setHotels] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [initialLoad, setInitialLoad] = useState(true);

  const fetchHotels = async (searchCity = '', price = maxPrice) => {
    setLoading(true);
    setError('');
    try {
      const params = { maxPrice: price };
      if (searchCity?.trim()) params.city = searchCity.trim();
      const response = await hotelService.search(params);
      setHotels(response.data);
    } catch (err) {
      console.error("Error fetching hotels:", err);
      setError('Unable to fetch hotels. Please check if the backend is running.');
    } finally {
      setLoading(false);
      if (initialLoad) setInitialLoad(false);
    }
  };

  useEffect(() => {
    setCity(initialCity);
  }, [initialCity]);

  useEffect(() => {
    fetchHotels(initialCity || '', maxPrice);
  }, []);

  const handleSearch = (e) => {
    e.preventDefault();
    fetchHotels(city, maxPrice);
  };

  return (
    <div className="min-h-screen bg-slate-50 text-slate-800 font-sans selection:bg-emerald-200">
      <Header />
      {/* Header / Hero Section */}
      <div className="bg-white border-b border-slate-200 pt-12 pb-8 px-4 sm:px-6 lg:px-8 relative overflow-hidden">
        {/* Decorative background elements */}
        <div className="absolute top-0 left-0 w-full h-full overflow-hidden pointer-events-none">
          <div className="absolute top-[-10%] right-[-5%] w-[40%] h-[150%] bg-emerald-50/50 rounded-full blur-3xl transform rotate-12" />
          <div className="absolute bottom-[-20%] left-[-10%] w-[30%] h-[80%] bg-blue-50/50 rounded-full blur-3xl" />
        </div>

        <div className="max-w-7xl mx-auto relative z-10">
          <div className="text-center max-w-2xl mx-auto mb-10">
            <h1 className="text-4xl md:text-5xl font-extrabold text-slate-900 tracking-tight mb-4">
              Find your perfect stay
            </h1>
            <p className="text-lg text-slate-500">
              Discover handpicked hotels in your favorite cities with seamless "Antigravity" booking.
            </p>
          </div>

          {/* Search Bar & Filters */}
          <div className="max-w-4xl mx-auto bg-white p-3 rounded-2xl shadow-xl shadow-slate-200/50 border border-slate-100 backdrop-blur-xl">
            <form onSubmit={handleSearch} className="flex flex-col md:flex-row gap-4 items-end md:items-center">
              
              <div className="relative flex-grow w-full md:w-auto">
                <div className="absolute inset-y-0 left-4 flex items-center pointer-events-none">
                  <MapPin className="h-5 w-5 text-slate-400" />
                </div>
                <input
                  type="text"
                  placeholder="Where are you going? (e.g., Goa, Mumbai)"
                  className="w-full pl-12 pr-4 py-4 bg-slate-50 border-none rounded-xl focus:ring-2 focus:ring-emerald-500 focus:bg-white transition-all text-slate-700 font-medium placeholder:text-slate-400"
                  value={city}
                  onChange={(e) => setCity(e.target.value)}
                />
              </div>

              <div className="w-full md:w-64 px-4 py-2 border-l-0 md:border-l border-slate-100 flex flex-col justify-center">
                <div className="flex justify-between items-center mb-2">
                  <label className="text-sm font-semibold text-slate-500 flex items-center gap-1.5">
                    <SlidersHorizontal className="w-4 h-4" /> Max Price
                  </label>
                  <span className="text-sm font-bold text-emerald-600">₹{maxPrice}</span>
                </div>
                <input
                  type="range"
                  min="1000"
                  max="20000"
                  step="500"
                  className="w-full accent-emerald-500 cursor-pointer"
                  value={maxPrice}
                  onChange={(e) => setMaxPrice(e.target.value)}
                />
              </div>

              <button
                type="submit"
                disabled={loading}
                className="w-full md:w-auto bg-emerald-600 hover:bg-emerald-700 text-white p-4 rounded-xl font-semibold flex items-center justify-center gap-2 transition-all shadow-lg shadow-emerald-600/20 disabled:opacity-70 disabled:cursor-not-allowed"
              >
                {loading ? <Loader2 className="w-5 h-5 animate-spin" /> : <Search className="w-5 h-5" />}
                <span className="md:hidden lg:inline">Search</span>
              </button>
            </form>
          </div>
        </div>
      </div>

      {/* Main Content Area */}
      <main className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
        <AnimatePresence mode="wait">
          {loading && initialLoad ? (
             <motion.div 
              key="loader"
              initial={{ opacity: 0 }} 
              animate={{ opacity: 1 }} 
              exit={{ opacity: 0 }}
              className="flex flex-col items-center justify-center py-20"
             >
                <div className="relative w-16 h-16 mb-4">
                  <div className="absolute inset-0 rounded-full border-t-2 border-emerald-500 animate-spin"></div>
                  <div className="absolute inset-2 rounded-full border-t-2 border-blue-500 animate-spin-reverse"></div>
                </div>
                <h3 className="text-lg font-medium text-slate-500">Searching for the best experiences...</h3>
             </motion.div>
          ) : error ? (
            <motion.div 
              key="error"
              initial={{ opacity: 0, y: 10 }} 
              animate={{ opacity: 1, y: 0 }} 
              className="bg-red-50 border border-red-100 rounded-2xl p-8 text-center max-w-2xl mx-auto"
            >
              <div className="w-16 h-16 bg-red-100 rounded-full flex items-center justify-center mx-auto mb-4 text-red-500">
                <Hotel className="w-8 h-8" />
              </div>
              <h3 className="text-xl font-bold text-red-800 mb-2">Connectivity Issue</h3>
              <p className="text-red-600">{error}</p>
              <button 
                onClick={() => fetchHotels(city, maxPrice)}
                className="mt-6 bg-white border border-red-200 text-red-700 px-6 py-2.5 rounded-xl font-medium hover:bg-red-50 transition-colors"
               >
                 Try Again
              </button>
            </motion.div>
          ) : hotels.length === 0 ? (
            <motion.div 
              key="empty"
              initial={{ opacity: 0, scale: 0.95 }} 
              animate={{ opacity: 1, scale: 1 }} 
              className="flex flex-col items-center justify-center py-20 text-center"
            >
              <div className="w-24 h-24 bg-slate-100 rounded-full flex items-center justify-center mb-6 text-slate-400">
                <Search className="w-10 h-10" />
              </div>
              <h3 className="text-2xl font-bold text-slate-800 mb-3">No matching hotels found</h3>
              <p className="text-slate-500 max-w-md mx-auto">
                We couldn't find any hotels in <span className="font-semibold text-slate-700">{city || 'this area'}</span> under <span className="font-semibold text-slate-700">₹{maxPrice}</span>. Try adjusting your filters.
              </p>
              <button 
                onClick={() => {
                  setCity('');
                  setMaxPrice(10000);
                  fetchHotels('', 10000);
                }}
                className="mt-8 bg-slate-900 text-white px-6 py-3 rounded-xl font-medium hover:bg-slate-800 transition-colors shadow-lg shadow-slate-900/20"
              >
                Clear Filters
              </button>
            </motion.div>
          ) : (
            <motion.div 
              key="results"
              initial={{ opacity: 0 }} 
              animate={{ opacity: 1 }} 
              className="space-y-6"
            >
              <div className="flex justify-between items-end mb-8">
                <div>
                  <h2 className="text-2xl font-bold text-slate-900">Available Hotels</h2>
                  <p className="text-slate-500 mt-1">Found {hotels.length} perfect matches for your criteria</p>
                </div>
              </div>

              <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
                {hotels.map((hotel, index) => (
                  <HotelCard key={hotel.id} hotel={hotel} />
                ))}
              </div>
            </motion.div>
          )}
        </AnimatePresence>
      </main>
    </div>
  );
};

export default SearchPage;
