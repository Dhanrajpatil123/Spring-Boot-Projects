export default function FilterDropdown({ filter, setFilter }) {
    return (
      <select value={filter} onChange={(e) => setFilter(e.target.value)}
        className="mt-4 border p-2 rounded">
        <option value="">All</option>
        <option value="Food">Food</option>
        <option value="Travel">Travel</option>
        <option value="Shopping">Shopping</option>
        <option value="Other">Other</option>
      </select>
    );
  }
  