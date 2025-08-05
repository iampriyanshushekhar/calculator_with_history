const display = document.getElementById('display');
const historyList = document.getElementById('history-list');


const API_URL = 'http://localhost:8080/YourAppName/api/history'; 


function appendToDisplay(value) {
    display.value += value;
}


function clearDisplay() {
    display.value = '';
}


function deleteLast() {
    display.value = display.value.slice(0, -1);
}


async function calculateResult() {
    try {
        const expression = display.value;
        const result = eval(expression);
        display.value = result;

        const fullExpression = `${expression} = ${result}`;

        await fetch(API_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            },
            body: `expression=${encodeURIComponent(fullExpression)}`
        });

        fetchHistory();

    } catch (error) {
        display.value = 'Error';
        console.error('Calculation Error:', error);
    }
}

async function fetchHistory() {
    try {
        const response = await fetch(API_URL);
        const historyData = await response.json();
        
        historyList.innerHTML = ''; 

        historyData.forEach(item => {
            const li = document.createElement('li');
            li.textContent = item;
            historyList.appendChild(li);
        });
    } catch (error) {
        console.error('Failed to fetch history:', error);
    }
}


document.addEventListener('DOMContentLoaded', fetchHistory);