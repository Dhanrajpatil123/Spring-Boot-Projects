import axios from "axios";
import { useEffect, useState } from "react";
import Spinner from "./Spinner";

export default function ExpenseList({ filter, refreshTrigger }) {
  const [expenses, setExpenses] = useState([]);
  const [loading, setLoading] = useState(true);

  const userId = 1;

  useEffect(() => {
    const fetchExpenses = async () => {
      setLoading(true);
      try {
        const res = await axios.get(`http://localhost:8080/expense/${userId}`);
        let data = res.data;
        if (filter) {
          data = data.filter((e) => e.category === filter);
        }
        setExpenses(data);
      } catch (err) {
        console.error("Failed to load expenses");
      }
      setLoading(false);
    };
    fetchExpenses();
  }, [filter, refreshTrigger]);

  const handleDelete = async (id) => {
    await axios.delete(`http://localhost:8080/expense/${id}`);
    setExpenses(expenses.filter((e) => e.id !== id));
  };

  if (loading) return <Spinner />;

  return (
    <div className="mt-4">
      {expenses.length === 0 ? (
        <p>No expenses found.</p>
      ) : (
        <ul className="space-y-2">
          {expenses.map((exp) => (
            <li
              key={exp.id}
              className="border p-3 rounded shadow flex justify-between items-center"
            >
              <div>
                <p className="font-bold">{exp.title}</p>
                <p className="text-sm text-gray-500">{exp.expenseDate}</p>
              </div>
              <div className="flex items-center gap-2">
                <span className="bg-gray-200 px-2 py-1 rounded text-sm">
                  {exp.category}
                </span>
                <span className="text-blue-600 font-bold">₹{exp.amount}</span>
                <button
                  onClick={() => handleDelete(exp.id)}
                  className="text-red-500 hover:underline"
                >
                  Delete
                </button>
              </div>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
