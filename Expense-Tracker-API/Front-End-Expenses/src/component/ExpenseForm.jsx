import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

export default function ExpenseForm({ onAdd }) {
  const [form, setForm] = useState({
    title: "", amount: "", category: "Food", expenseDate: ""
  });

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const userId = 1; // Static for now
      const res = await axios.post("http://localhost:8080/expense/add", {
        ...form, userId
      });
      toast.success("Expense added!");
      onAdd(); // refresh list
      setForm({ title: "", amount: "", category: "Food", expenseDate: "" });
    } catch (err) {
      toast.error("Failed to add expense!");
    }
  };

  return (
    <form onSubmit={handleSubmit} className="space-y-3 p-4 bg-white shadow rounded">
      <input name="title" value={form.title} onChange={handleChange} required
        placeholder="Title" className="w-full border p-2 rounded" />
      <input name="amount" value={form.amount} onChange={handleChange} required type="number"
        placeholder="Amount" className="w-full border p-2 rounded" />
      <select name="category" value={form.category} onChange={handleChange}
        className="w-full border p-2 rounded">
        <option>Food</option>
        <option>Travel</option>
        <option>Shopping</option>
        <option>Other</option>
      </select>
      <input type="date" name="expenseDate" value={form.expenseDate} onChange={handleChange}
        required className="w-full border p-2 rounded" />
      <button type="submit" className="bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600">
        Add Expense
      </button>
    </form>
  );
}
