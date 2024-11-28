import React, { useState } from 'react';

const EditableTable = ({ persons, onEdit }) => {
  const [isEditing, setIsEditing] = useState(false);

  return (
    <div>
      <button
        onClick={() => setIsEditing(!isEditing)}
        className="mb-4 px-4 py-2 bg-blue-500 text-white rounded hover:bg-blue-600"
      >
        {isEditing ? 'Stop Editing' : 'Edit'}
      </button>
      <table className="table-auto w-full border-collapse border border-gray-300">
        <thead>
          <tr>
            <th className="border border-gray-300 px-4 py-2">Name</th>
            <th className="border border-gray-300 px-4 py-2">Email</th>
            <th className="border border-gray-300 px-4 py-2">Phone</th>
            {isEditing && <th className="border border-gray-300 px-4 py-2">Actions</th>}
          </tr>
        </thead>
        <tbody>
          {persons.map((person) => (
            <tr key={person.id}>
              <td className="border border-gray-300 px-4 py-2">{person.name}</td>
              <td className="border border-gray-300 px-4 py-2">{person.email}</td>
              <td className="border border-gray-300 px-4 py-2">{person.phone}</td>
              {isEditing && (
                <td className="border border-gray-300 px-4 py-2">
                  <button onClick={() => onEdit(person.id)} className="px-2 py-1 bg-green-500 text-white rounded">
                    Edit
                  </button>
                </td>
              )}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default EditableTable;
