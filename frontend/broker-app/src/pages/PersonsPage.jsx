import React, { useEffect, useState } from 'react';
import api from '../services/api';
import EditableTable from '../components/EditableTable';

const PersonsPage = () => {
  const [persons, setPersons] = useState([]);

  const fetchPersons = async () => {
    const { data } = await api.get('/persons');
    setPersons(data);
  };

  useEffect(() => {
    fetchPersons();
  }, []);

  const handleEdit = (id) => {
    alert(`Edit person with ID: ${id}`);
    // Implement editing logic
  };

  return (
    <div className="p-4">
      <h1 className="text-2xl font-bold mb-4">Persons</h1>
      <EditableTable persons={persons} onEdit={handleEdit} />
    </div>
  );
};

export default PersonsPage;
