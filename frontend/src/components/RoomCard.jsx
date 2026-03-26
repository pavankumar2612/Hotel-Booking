import React from 'react';
import { motion } from 'framer-motion';
import { Users, Bed, Maximize } from 'lucide-react';

const RoomCard = ({ room, onSelect, checkIn, checkOut, isAvailable = true }) => {
  const amenities = room.amenities?.slice(0, 3).join(' • ') || 'Standard amenities';

  return (
    <motion.div
      initial={{ opacity: 0, y: 10 }}
      animate={{ opacity: 1, y: 0 }}
      className="bg-white rounded-2xl border border-slate-100 p-5 hover:shadow-lg transition-all"
    >
      <div className="flex justify-between items-start mb-4">
        <div>
          <h3 className="text-lg font-bold text-slate-800">{room.category}</h3>
          <p className="text-sm text-slate-500 mt-1">{amenities}</p>
        </div>
        <div className="text-right">
          <div className="text-2xl font-bold text-emerald-600">
            ₹{room.pricePerNight?.toLocaleString()}
          </div>
          <div className="text-sm text-slate-500">/ night</div>
        </div>
      </div>

      <div className="flex gap-4 text-sm text-slate-600 mb-4">
        {room.maxGuests && (
          <span className="flex items-center gap-1">
            <Users className="w-4 h-4" />
            {room.maxGuests} guests
          </span>
        )}
        {room.bedType && (
          <span className="flex items-center gap-1">
            <Bed className="w-4 h-4" />
            {room.bedType}
          </span>
        )}
        {room.sizeSqft && (
          <span className="flex items-center gap-1">
            <Maximize className="w-4 h-4" />
            {room.sizeSqft} sqft
          </span>
        )}
      </div>

      <button
        onClick={() => onSelect?.(room)}
        disabled={!isAvailable}
        className={`w-full py-3 rounded-xl font-semibold transition-colors ${
          isAvailable
            ? 'bg-emerald-600 text-white hover:bg-emerald-700'
            : 'bg-slate-200 text-slate-500 cursor-not-allowed'
        }`}
      >
        {isAvailable ? 'Select Room' : 'Not Available'}
      </button>
    </motion.div>
  );
};

export default RoomCard;
