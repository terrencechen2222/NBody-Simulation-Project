
public class Body {
	public static void main(String[] args) {
		// 5 years of simulation
		double T = 1157788000.0;
		// fast forward 25000 second per calculation
		double dt = 25000.0;
		
		// amount of bodies
		int N = 5;
		// universe radius
		double R = 2.50e11;
		
		//mass of planets and gravitational strength constant
		double earthMass = 5.974e24;
		double sunMass = 1.989e30;
		double G = 6.67e-11;
		double F;
		
		//creates grid like viewer class
		StdDraw.setXscale(-R, R);
		StdDraw.setYscale(-R, R);
		StdDraw.enableDoubleBuffering();
		
		//sun at (0, 0) on coordinate plane
		StdDraw.setPenColor(StdDraw.YELLOW);
		StdDraw.filledCircle(0, 0, 1.0e10);
		
		//sun stuff
		double sunX = 0;
		double sunY = 0;
		
		
		
		
		
		
		
		
		//earth t=0 position
		double earthX = 1.496e11;
		double earthY = 0;
		
		double ESx = sunX - earthX;
		double ESy = sunY - earthY;
		
		double r = Math.sqrt(ESx*ESx+ESy*ESy);
		
		//Gravitational Force
		F = G * earthMass * sunMass / (r * r);
		//Components
		double Fx = F * ESx / r;
		double Fy = F * ESy / r;
		
		double ax = Fx / earthMass;
		double ay = Fy / earthMass;
		
		double earthVx = 0;
		double earthVy = 2.98e4;
		
		StdDraw.setPenColor(StdDraw.BLUE);
		StdDraw.filledCircle(earthX, earthY, 5.0e9);
		
		// displays application
		StdDraw.show();
		
		
		//* testing the values 
		System.out.println("Force X: " + Fx);
		System.out.println("Force Y: " + Fy);
		System.out.println("Acceleration X: " + ax);
		System.out.println("Acceleration Y: " + ay);
	}
}
