import React from 'react'
import { useNavigate } from 'react-router-dom';
import styles from './Home.module.css';

const Home = () => {
    const navigate = useNavigate(); 
    
    const handleMoviesClick = () => {
        navigate('/movies'); 
    };
    const handleSeriesClick = () => {
        navigate('/series');
    };
  return (
    <div className={styles.mainContainer}>
        <div className={styles.mainContent}>
            <h1>Welcome back!</h1>
            <h2>What are you going to watch today?</h2>
        </div>
        <div>
            <button className={styles.button} onClick={handleMoviesClick}>Movies</button>
            <button className={styles.button} onClick={handleSeriesClick}>Series</button>
        </div>
    </div>
  )
}
export default Home;