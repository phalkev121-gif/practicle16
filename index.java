import React, { useState, useEffect } from "react";

function Child({ handleClick }) {
  useEffect(() => {
    console.log("Child Mounted");

    return () => {
      console.log("Child Will Unmount");
    };
  }, []);

  return (
    <div>
      <h2>Child Component</h2>
      <button onClick={handleClick}>
        Click Me
      </button>
    </div>
  );
}

function Parent() {
  const [count, setCount] = useState(0);
  const [showChild, setShowChild] = useState(true);

  useEffect(() => {
    console.log("Parent Mounted / Updated");
  });

  const handleClick = () => {
    setCount(count + 1);
  };

  return (
    <div>
      <h1>Parent Component</h1>
      <p>Count: {count}</p>

      <button onClick={() => setShowChild(!showChild)}>
        Toggle Child
      </button>

      {showChild && (
        <Child handleClick={handleClick} />
      )}
    </div>
  );
}

export default Parent;
