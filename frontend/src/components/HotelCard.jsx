import React from 'react';
import { useNavigate } from 'react-router-dom';
import { Star, MapPin } from 'lucide-react';
import { motion } from 'framer-motion';

const FALLBACK_IMAGE = 'https://images.unsplash.com/photo-1566073771259-6a8506099945?ixlib=rb-4.0.3&auto=format&fit=crop&w=800&q=80';

const HotelCard = ({ hotel }) => {
  const navigate = useNavigate();
  const [imgError, setImgError] = React.useState(false);
  const imgSrc = hotel.imageUrl && !imgError ? hotel.imageUrl : FALLBACK_IMAGE;

  return (
    <motion.div 
      onClick={() => navigate(`/hotels/${hotel.id}`)}
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      transition={{ duration: 0.3 }}
      className="bg-white rounded-2xl overflow-hidden shadow-sm hover:shadow-xl transition-all duration-300 border border-slate-100 flex flex-col h-full group cursor-pointer"
    >
      <div className="relative h-48 sm:h-56 overflow-hidden">
        <img 
          src={imgSrc} 
          alt={hotel.name}
          onError={() => setImgError(true)}
          className="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500 ease-out"
        />
        <div className="absolute top-4 right-4 bg-white/90 backdrop-blur-md px-2.5 py-1 rounded-full flex items-center gap-1 shadow-sm">
          <Star className="w-4 h-4 fill-amber-400 text-amber-400" />
          <span className="text-sm font-semibold text-slate-700">{(hotel.rating || 0).toFixed(1)}</span>
        </div>
      </div>
      
      <div className="p-5 flex flex-col flex-grow">
        <div className="flex justify-between items-start mb-2">
          <h3 className="text-xl font-bold text-slate-800 line-clamp-1">{hotel.name}</h3>
        </div>
        
        <div className="flex items-center gap-1.5 text-slate-500 mb-4">
          <MapPin className="w-4 h-4 text-emerald-500" />
          <span className="text-sm font-medium">{hotel.city}</span>
        </div>
        
        <div className="mt-auto flex items-end justify-between pt-4 border-t border-slate-100">
          <div>
            <span className="text-xs font-semibold text-slate-400 uppercase tracking-wider block mb-1">Price</span>
            <div className="flex items-baseline gap-1">
              <span className="text-2xl font-bold text-emerald-600">₹{(hotel.pricePerNight || 0).toLocaleString()}</span>
              <span className="text-sm text-slate-500">/night</span>
            </div>
          </div>
          <button
            onClick={(e) => {
              e.stopPropagation();
              navigate(`/hotels/${hotel.id}`);
            }}
            className="bg-slate-900 hover:bg-slate-800 text-white px-4 py-2 rounded-xl text-sm font-medium transition-colors"
          >
            Book
          </button>
        </div>
      </div>
    </motion.div>
  );
};

export default HotelCard;
