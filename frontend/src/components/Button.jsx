import React from 'react';

const Button = ({ children, type = 'button', onClick, disabled = false, loading = false, fullWidth = false, variant = 'primary' }) => {
  const baseStyles = "inline-flex justify-center items-center px-6 py-3.5 text-base font-semibold rounded-xl border-none cursor-pointer transition-all shadow-sm";
  const widthStyles = fullWidth ? "w-full" : "";
  const variantStyles = variant === 'primary' 
    ? "bg-slate-900 hover:bg-slate-800 text-white shadow-slate-900/10" 
    : "bg-slate-100 hover:bg-slate-200 text-slate-900";
  
  return (
    <button
      type={type}
      onClick={onClick}
      disabled={disabled || loading}
      className={`${baseStyles} ${widthStyles} ${variantStyles} ${disabled ? 'opacity-70 cursor-not-allowed' : 'active:scale-[0.98]'}`}
    >
      {loading ? (
        <div className="w-5 h-5 border-2 border-white/30 border-t-white rounded-full animate-spin"></div>
      ) : (
        children
      )}
    </button>
  );
};

export default Button;
