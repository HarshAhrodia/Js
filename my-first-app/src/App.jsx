import { useState } from "react";

function App() {
  const [count, setCount] = useState(0);

  return (
    <div style={styles.container}>
      <h1>Welcome to My First React App 🚀</h1>
      <p>You clicked {count} times</p>
      
      <button 
        style={styles.button}
        onClick={() => setCount(count + 1)}
      >
        Click Me
      </button>
    </div>
  );
}

const styles = {
  container: {
    textAlign: "center",
    marginTop: "50px",
    fontFamily: "Arial, sans-serif",
  },
  button: {
    padding: "10px 20px",
    fontSize: "16px",
    cursor: "pointer",
    borderRadius: "5px",
    border: "none",
    backgroundColor: "#61dafb",
  },
};

export default App;
