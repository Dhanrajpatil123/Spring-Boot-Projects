import { useState } from "react";
import ExpenseForm from "./component/ExpenseForm";
import ExpenseList from "./component/ExpenseList";
import FilterDropdown from "./component/FilterDropdown";
import { ToastContainer } from "react-toastify";
import 'react-toastify/dist/ReactToastify.css';

function App() {
  const [filter, setFilter] = useState("");
  const [refresh, setRefresh] = useState(false);

  const triggerRefresh = () => setRefresh(!refresh);

  return (
    <div className="max-w-2xl mx-auto p-6">
      <h1 className="text-3xl font-bold text-center mb-6">Expense Tracker</h1>
      <ExpenseForm onAdd={triggerRefresh} />
      <FilterDropdown filter={filter} setFilter={setFilter} />
      <ExpenseList filter={filter} refreshTrigger={refresh} />
      <ToastContainer />
    </div>
  );
}

export default App;
