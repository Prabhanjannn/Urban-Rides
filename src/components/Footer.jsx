// src/components/Footer.jsx
import { FontAwesomeIcon } from "@fortawesome/react-fontawesome";
import { faFacebookF, faTwitter, faInstagram } from "@fortawesome/free-brands-svg-icons";
import "./Footer.css";

export default function Footer() {
    return (
        <footer className="footer">
            <div className="footer-container">

                {/* Left section */}
                <div className="footer-left">
                    <h2 className="footer-logo">BlaBlaCar</h2>
                    <p>© {new Date().getFullYear()} BlaBlaCar. All rights reserved.</p>
                </div>

                {/* Center section */}
                <div className="footer-center">
                    <h3>Company</h3>
                    <ul>
                        <li><a href="/about">About</a></li>
                       
                    </ul>
                </div>

                {/* Right section */}
               

            </div>

            {/* Bottom row: Language & Social */}
            <div className="footer-bottom">
                <div className="footer-language">
                    <p>EN</p>
                </div>

                
            </div>
        </footer>
    );
}
