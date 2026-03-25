import React, { useState } from "react";
import axios from "axios";
import "./App.css";
const API_URL = process.env.REACT_APP_API_URL;

function App() {
    const [personalCode, setPersonalCode] = useState("");
    const [loanAmount, setLoanAmount] = useState("");
    const [loanPeriod, setLoanPeriod] = useState("");
    const [response, setResponse] = useState(null);
    const [error, setError] = useState("");

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");
        setResponse(null);

        try {
            const res = await axios.post(`${API_URL}/api/loan/decision`, {
                personalCode: personalCode.trim(),
                loanAmount: loanAmount === "" ? null : Number(loanAmount),
                loanPeriodMonths: loanPeriod === "" ? null : Number(loanPeriod),
            });

            setResponse(res.data);
        } catch (err) {
            if (err.response) {
                setError(err.response.data.message);
            } else {
                setError("Failed to get response from server");
            }
        }
    };

    return (
        <div className="app-container">
            <div className="loan-card">
                <h2>Loan Decision Form</h2>
                <form onSubmit={handleSubmit}>
                    <label htmlFor="personal-code">Personal Code:</label>
                    <input
                        id="personal-code"
                        type="text"
                        value={personalCode}
                        onChange={(e) => setPersonalCode(e.target.value)}
                    />

                    <label htmlFor="loan-amount">Requested Loan Amount (€):</label>
                    <input
                        id="loan-amount"
                        type="number"
                        step="0.01"
                        value={loanAmount}
                        onChange={(e) => setLoanAmount(e.target.value)}
                    />

                    <label htmlFor="loan-period">Loan Period (months):</label>
                    <input
                        id="loan-period"
                        type="number"
                        step="1"
                        value={loanPeriod}
                        onChange={(e) => setLoanPeriod(e.target.value)}
                    />

                    <button type="submit">Get Decision</button>
                </form>

                {error && <div className="error">{error}</div>}

                {response && (
                    <div className="response">
                        <p>Approved: {response.approved ? "Yes" : "No"}</p>
                        <p>Approved Amount: €{response.maximumApprovedAmount}</p>
                        <p>Loan Period: {response.approvedPeriodMonths} months</p>
                    </div>
                )}
            </div>
        </div>
    );
}

export default App;