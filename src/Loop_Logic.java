
public class Loop_Logic {

	public static void main(String[] args) {
		// 5 years of simulation
				double T = 157788000.0;
				// fast forward 25000 second per calculation
				double dt = 25000.0;
				
				// amount of bodies
				int N = 3;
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
				
		// TODO Auto-generated method stub

		//using pythagorean theorem to find distance
		
		//earth position
		double E_S_dx = sunX - earthX;
		double E_S_dy = sunY - earthY;
		double Earthr = Math.sqrt(E_S_dx*E_S_dx+E_S_dy*E_S_dy);
		
		// force vectors of Earth
		F = G * earthMass * sunMass / (Earthr * Earthr);
		
		double Fx = F * E_S_dx / Earthr;
		double Fy = F * E_S_dy / Earthr;
		
		// acceleration of Earth
		double Earthax = Fx / earthMass;
		double Earthay = Fy / earthMass;
		
		// (post) velocity equation
		earthVx = earthVx + Earthax * dt;
		earthVy = earthVy + Earthay * dt;
		
		// (post) position equation
		earthX = earthX + earthVx * dt;
		earthY = earthY + earthVy * dt;
		
		// Distance between Mars and Sun
		double M_S_dx = sunX - marsX;
		double M_S_dy = sunY - marsY;
		
		double marsR = Math.sqrt(M_S_dx * M_S_dx + M_S_dy * M_S_dy);
		
		// Forces
		double marsF = G * marsMass * sunMass / (marsR * marsR);
		
		double marsFx = marsF * M_S_dx / marsR;
		double marsFy = marsF * M_S_dy / marsR;
		
		// Acceleration
		double marsAx = marsFx / marsMass;
		double marsAy = marsFy / marsMass;
		
		// (post)
		marsVx = marsVx + marsAx * dt;
		marsVy = marsVy + marsAy * dt;
		
		marsX = marsX + marsVx * dt;
		marsY = marsY + marsVy * dt;
		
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
		
		// Draws Mars
		StdDraw.setPenColor(StdDraw.RED);
		StdDraw.filledCircle(marsX, marsY, 4.0e9);
		
		// Displays
		StdDraw.show();
		StdDraw.pause(1);
	}
	//sun 
			double sunMass = 1.989e30;
			double sunX = 0;
			double sunY = 0;
			
			//mercury
			double mercuryMass = 3.302e23;
			double mercuryX = 5.790e10;
			double mercuryY = 0;
			double mercuryVx = 0;
			double mercuryVy = 4.790e4;
			
			//venus
			double venusMass = 4.869e24;
			double venusX = 1.082e11;
			double venusY = 0;
			double venusVx = 0;
			double venusVy = 3.500e4;
			
			//earth
			double earthMass = 5.974e24;
			double earthX = 1.496e11;
			double earthY = 0;
			double earthVx = 0;
			double earthVy = 2.98e4;
			
			//mars
			double marsMass = 6.419e23;
			double marsX = 2.279e11;
			double marsY = 0;
			double marsVx = 0;
			double marsVy = 2.41e4;
	double[] mass = {sunMass, mercuryMass, venusMass, earthMass, marsMass};
	
	double[] rx = {sunX, mercuryX, venusX, earthX, marsX};
	double[] ry = {sunY, mercuryY, venusY, earthY, marsY};
	
	double[] vx = {0, mercuryVx, venusVx, earthVx, marsVx};
	double[] vy = {0, mercuryVy, venusVy, earthVy, marsVy};
}
