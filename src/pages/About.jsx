import "./css/About.css";

export default function About() {
    return (
        <div className="about-page">

            {/* HERO IMAGE */}
            <div className="about-hero-image">
                <img src="/Images/AboutUs.jpg" alt="About BlaBlaCar" />
            </div>

            {/* HERO SECTION */}
            <section className="about-hero">
                <h1>About Urban Rides</h1>
                <p>
                    Urban connects drivers with empty seats to passengers
                    looking for a ride, making travel affordable, social, and
                    sustainable.
                </p>
            </section>

            <section className="about-why">
                <h2>Why Choose Urban Rides?</h2>

                <div className="about-features">
                    <div className="feature">
                        <h3>💸 Cost Effective</h3>
                        <p>Split fuel costs and travel cheaper than traditional transport.</p>
                    </div>

                    <div className="feature">
                        <h3>🔒 Verified Users</h3>
                        <p>Drivers and passengers are verified for safer journeys.</p>
                    </div>

                    <div className="feature">
                        <h3>🌱 Eco Friendly</h3>
                        <p>Fewer cars on the road means lower emissions.</p>
                    </div>

                    <div className="feature">
                        <h3>🤝 Community Driven</h3>
                        <p>Meet people traveling the same route and build trust.</p>
                    </div>
                </div>
            </section>


            {/* CONTENT */}
            <section className="about-content">
                <div className="about-card">
                    <h2>Our Mission</h2>
                    <p>
                        To make road travel more efficient by filling empty
                        seats, reducing costs, and lowering carbon emissions.
                    </p>
                </div>

                <div className="about-card">
                    <h2>For Passengers</h2>
                    <p>
                        Find affordable rides, meet verified drivers, and travel
                        comfortably to your destination.
                    </p>
                </div>

                <div className="about-card">
                    <h2>For Drivers</h2>
                    <p>
                        Share your ride, split fuel costs, and meet fellow
                        travelers along the way.
                    </p>
                </div>
            </section>
        </div>
    );
}
