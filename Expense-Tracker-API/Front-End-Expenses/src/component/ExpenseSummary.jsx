export default function ExpenseSummary({ expenses }) {
    const total = expenses.reduce((sum, e) => sum + e.amount, 0);
    return (
      <div className="mt-4 text-xl font-semibold">
        Total Spent: ₹{total.toFixed(2)}
      </div>
    );
  }
  