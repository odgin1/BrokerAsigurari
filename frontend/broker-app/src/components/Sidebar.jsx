import React from 'react';
import { Link } from 'react-router-dom';
import { TruckIcon } from '@heroicons/react/24/outline';
import { UserIcon } from '@heroicons/react/24/outline';

const Sidebar = () => (
  <div className="h-screen w-60 bg-gray-800 text-white flex flex-col">
    <div className="p-4 text-lg font-bold">Insurance Broker</div>
    <nav className="flex-grow">
      <Link to="/broker/persons" className="flex items-center p-4 hover:bg-gray-700">
        <UserIcon className="w-5 h-5 mr-2" /> Persons
      </Link>
      <Link to="/broker/vehicles" className="flex items-center p-4 hover:bg-gray-700">
        <TruckIcon className="w-5 h-5 mr-2" /> Vehicles
      </Link>
    </nav>
  </div>
);

export default Sidebar;
