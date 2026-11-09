/* Follows initial conditions of 
 * Princeton COS-126's N-Body Simulation Assignment */

public class Body {
	public static void main(String[] args) {
		// 5 years of simulation
		double T = 157788000.0;
		// fast forward 25000 second per calculation
		double dt = 25000.0;
		
		// amount of bodies
		int N = 5;
		// universe radius
		double R = 2.50e11;
		
		//mass of planets and gravitational strength constant
		double earthMass = 5.974e24;
		double sunMass = 1.989e30;
		double marsMass = 6.419e23;
		double G = 6.67e-11;
		double F;
		
		//creates grid like viewer class
		StdDraw.setXscale(-R, R);
		StdDraw.setYscale(-R, R);
		StdDraw.enableDoubleBuffering();
		
		//sun position
		double sunX = 0;
		double sunY = 0;
		
		//earth initial values
		double earthX = 1.496e11;
		double earthY = 0;
		
		double earthVx = 0;
		double earthVy = 2.98e4;
		
		//mars initial values
		double marsX = 2.279e11;
		double marsY = 0;
		
		double marsVx = 0;
		double marsVy = 2.41e4;
		
		for (double t = 0; t < T; t += dt) {
			
			//using pythagorean theorem to find distance
			
			//earth position
			double E_S_dx = sunX - earthX;
			double E_S_dy = sunY - earthY;
			double r = Math.sqrt(E_S_dx*E_S_dx+E_S_dy*E_S_dy);
			
			// force vectors of Earth
			F = G * earthMass * sunMass / (r * r);
			
			double Fx = F * E_S_dx / r;
			double Fy = F * E_S_dy / r;
			
			// acceleration of Earth
			double ax = Fx / earthMass;
			double ay = Fy / earthMass;
			
			// (post) velocity equation
			earthVx = earthVx + ax * dt;
			earthVy = earthVy + ay * dt;
			
			// (post) position equation
			earthX = earthX + earthVx * dt;
			earthY = earthY + earthVy * dt;
			
			//redraws frame and makes background black
			StdDraw.clear(StdDraw.BLACK);
			
			/*
			Draws Sun 
			(stationary but must be in loop 
			as we include clear method too */
			StdDraw.setPenColor(StdDraw.YELLOW);
			StdDraw.filledCircle(sunX, sunY, 1.0e10);
			
			// Draws the Earth's path
			StdDraw.setPenColor(StdDraw.BLUE);
			StdDraw.filledCircle(earthX, earthY, 5.0e9);
			
			// Displays
			StdDraw.show();
			StdDraw.pause(1);
		}
	}
}
