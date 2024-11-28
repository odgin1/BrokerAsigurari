import React from 'react';
import logo from '../logo.svg';
import { BellIcon, UserCircleIcon, SunIcon } from '@heroicons/react/24/outline';

const Header = () => (
  <header className="bg-white shadow-md flex items-center justify-between px-6 py-4">
    <img src={logo} className="w-8 h-8" alt="logo" />
    {/* Left Section: Branding */}
    <div className="text-2xl font-bold text-gray-800">
      Insurance Broker
    </div>

    {/* Right Section: Utilities */}
    <div className="flex items-center space-x-4">
      {/* Notifications Icon */}
      <button
        className="p-2 rounded-full bg-gray-100 hover:bg-gray-200"
        aria-label="Notifications"
      >
        <BellIcon className="w-6 h-6 text-gray-600" />
      </button>

      {/* Theme Toggle */}
      <button
        className="p-2 rounded-full bg-gray-100 hover:bg-gray-200"
        aria-label="Toggle Theme"
      >
        <SunIcon className="w-6 h-6 text-gray-600" />
      </button>

      {/* User Profile */}
      <div className="flex items-center space-x-2">
        <UserCircleIcon className="w-8 h-8 text-gray-600" />
        <span className="hidden sm:block text-gray-800 font-medium">John Doe</span>
      </div>
    </div>
  </header>
);

export default Header;
