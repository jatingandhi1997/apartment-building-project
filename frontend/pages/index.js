import { useEffect, useState } from 'react';

function BuildingCard({ building, refresh }) {
  const [temp, setTemp] = useState(building.requestedTemperature);
  useEffect(()=> setTemp(building.requestedTemperature), [building]);
  const update = async () => {
    await fetch('/api/proxy/building/requestedTemperature', {
      method: 'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify({requestedTemperature: parseFloat(temp)})
    });
    refresh();
  };
  return (
    <div style={{border:'1px solid #ccc', padding:12, marginBottom:12}}>
      <h2>Building</h2>
      <div>Requested temperature: <input value={temp} onChange={e=>setTemp(e.target.value)} style={{width:80}}/> <button onClick={update}>Set</button></div>
      <div>Rooms: {building.rooms.length}</div>
    </div>
  );
}

function RoomCard({ room, onDelete, onRefresh }) {
  const [editing, setEditing] = useState(false);
  const [temp, setTemp] = useState(room.temperature.toFixed(2));
  useEffect(()=> setTemp(room.temperature.toFixed(2)), [room]);
  const save = async () => {
    const body = {...room, temperature: parseFloat(temp)};
    await fetch('/api/proxy/building/room', {method:'PUT', headers:{'Content-Type':'application/json'}, body: JSON.stringify(body)});
    setEditing(false);
    onRefresh();
  };
  return (
    <div style={{border:'1px solid #ddd', padding:10, marginBottom:8}}>
      <div><strong>ID:</strong> {room.id}</div>
      {'ownerName' in room && <div><strong>Owner:</strong> {room.ownerName}</div>}
      {'type' in room && <div><strong>Type:</strong> {room.type}</div>}
      <div><strong>Temp:</strong> {room.temperature.toFixed(2)} °C</div>
      <div>Heating: {room.heatingEnabled ? 'ON' : 'OFF'} | Cooling: {room.coolingEnabled ? 'ON' : 'OFF'}</div>
      {editing ? (
        <div>
          <input value={temp} onChange={e=>setTemp(e.target.value)} style={{width:80}}/> <button onClick={save}>Save</button> <button onClick={()=>setEditing(false)}>Cancel</button>
        </div>
      ) : (
        <div>
          <button onClick={()=>setEditing(true)}>Edit</button> <button onClick={()=>onDelete(room.id)}>Delete</button>
        </div>
      )}
    </div>
  );
}

export default function Home() {
  const [building, setBuilding] = useState({rooms:[], requestedTemperature:20});
  const [newRoomType, setNewRoomType] = useState('Apartment');
  const [newRoomId, setNewRoomId] = useState('201');
  const [owner, setOwner] = useState('New Owner');
  const refresh = async ()=> {
    const res = await fetch('/api/proxy/building');
    const data = await res.json();
    setBuilding(data);
  };
  useEffect(()=> { refresh(); const iv = setInterval(refresh, 5000); return ()=>clearInterval(iv); }, []);

  const add = async () => {
    if (newRoomType==='Apartment') {
      await fetch('/api/proxy/building/apartment', {method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify({id:newRoomId, ownerName: owner})});
    } else {
      await fetch('/api/proxy/building/commonroom', {method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify({id:newRoomId, type: newRoomType})});
    }
    setNewRoomId((parseInt(newRoomId)+1).toString());
    refresh();
  };

  const deleteRoom = async (id) => { await fetch('/api/proxy/building/room/'+id, {method:'DELETE'}); refresh(); };

  return (
    <div style={{maxWidth:900, margin:'20px auto', fontFamily:'Arial'}}>
      <h1>Apartment Building Controls</h1>
      <BuildingCard building={building} refresh={refresh} />
      <div style={{marginBottom:20}}>
        <h3>Manage Rooms</h3>
        <select value={newRoomType} onChange={e=>setNewRoomType(e.target.value)}>
          <option>Apartment</option><option>Gym</option><option>Library</option><option>Laundry</option>
        </select>
        <input value={newRoomId} onChange={e=>setNewRoomId(e.target.value)} style={{width:80}}/>
        {newRoomType==='Apartment' && <input value={owner} onChange={e=>setOwner(e.target.value)} placeholder='Owner'/>}
        <button onClick={add}>Add</button>
      </div>
      <div>
        <h3>Rooms</h3>
        {building.rooms.map(r=> <RoomCard key={r.id} room={r} onDelete={deleteRoom} onRefresh={refresh} />)}
      </div>
    </div>
  );
}
