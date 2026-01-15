// src/pages/Home.jsx
import "./css/Home.css";

export default function Home() {
    return (
        <div className="home-page">

            {/* HERO SECTION */}
            <section className="hero">
                <div className="hero-content">
                    <h1 className="hero-title">Request a ride for now or later</h1>
                    <p className="hero-subtitle">Pune, IN • Change city</p>

                    {/* PROMO TEXT */}
                    <p className="hero-promo">
                        Up to <strong>50% off</strong> your first 5 UrbanRide rides. T&Cs apply.* <br />
                        *Valid within 15 days of signup.
                    </p>

                    {/* BUTTON */}
                    <a href="/rides" className="btn-primary">Browse Rides</a>
                </div>

                
                {/* BENEFITS */}
                <div className="hero-benefits">
                    <h2>Why Choose UrbanRide?</h2>
                    <div className="benefit">
                        <span>💨</span>
                        <div>
                            <h3>Fast Rides</h3>
                            <p>Get picked up within minutes, no waiting around.</p>
                        </div>
                    </div>
                    <div className="benefit">
                        <span>🔒</span>
                        <div>
                            <h3>Safe Travel</h3>
                            <p>All drivers and passengers are verified for your safety.</p>
                        </div>
                    </div>
                    <div className="benefit">
                        <span>💰</span>
                        <div>
                            <h3>Affordable</h3>
                            <p>Save money with shared rides compared to solo transport.</p>
                        </div>
                    </div>
                    <div className="benefit">
                        <span>🌱</span>
                        <div>
                            <h3>Eco-Friendly</h3>
                            <p>Reduce emissions by sharing rides with others.</p>
                        </div>
                    </div>
                </div>

                {/* HERO IMAGE */}
                <div className="hero-visual">
                    <img
                        src="/Images/HomeImage.webp"
                        alt="UrbanRide travel"
                        className="hero-image"
                    />
                </div>
            </section>

            <section className="cta-banner">
                <h2>Ready to Ride with UrbanRide?</h2>
                <p>Sign up today and get your first ride at 50% off!</p>
                <a href="/register" className="btn-primary">Sign Up Now</a>
            </section>


            {/* FEATURES */}
            <section className="features">
                <div className="feature-card">
                    <h2>For Passengers</h2>
                    <p>Browse available rides and book a trip easily.</p>
                </div>

                <div className="feature-card">
                    <h2>For Drivers</h2>
                    <p>Create rides, manage bookings, and earn money.</p>
                </div>

                <div className="feature-card">
                    <h2>Safe Travel</h2>
                    <p>Meet verified users and enjoy safe rides together.</p>
                </div>
            </section>

            {/* SHOWCASE */}
            <section className="showcase">
                <div className="showcase-row">
                    <div className="showcase-card">
                        <img src="/Images/HomePage1.webp" alt="Ride anywhere" />
                        <h3>Ride anywhere</h3>
                        <p>There’s more than one way to move with UrbanRide, no matter where you are or where you’re headed next.</p>
                    </div>

                    <div className="showcase-card">
                        <img src="/Images/HomePage2.webp" alt="Airport rides" />
                        <h3>Airport rides</h3>
                        <p>You can request a ride to and from most major airports. Schedule a ride to the airport for one less thing to worry about.</p>
                    </div>

                    <div className="showcase-card">
                        <img src="/Images/HomePage3.webp" alt="Global travel" />
                        <h3>Global travel</h3>
                        <p>The app is available in thousands of cities worldwide, so you can request a ride even when you’re far from home.</p>
                    </div>
                </div>
            </section>


        </div>
    );
}
