export default function SearchBar({ searchText, onSearchChange }) {
  return (
    <div className="search-bar">
      <input
        type="text"
        value={searchText}
        onChange={(event) => onSearchChange(event.target.value)}
        placeholder="Search by order no, customer, or product..."
      />
    </div>
  );
}
