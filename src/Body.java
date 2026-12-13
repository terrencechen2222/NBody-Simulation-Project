/* Follows initial conditions of 
 * Princeton COS-126's N-Body Simulation Assignment */

public class Body {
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
		
		double[] mass = {earthMass, marsMass, sunMass};
		
		double[] rx = {earthX, marsX, sunX};
		double[] ry = {earthY, marsY, sunY};
		
		double[] vx = {earthVx, marsVx, 0};
		double[] vy = {earthVy, marsVy, 0};
		
		double[] ax = new double[N];
		double[] ay = new double[N];
		
		//for display purposes
		java.awt.Color[] colors = {StdDraw.BLUE, StdDraw.RED, StdDraw.YELLOW};
		double[] radius = {5.0e9, 4.0e9, 1.0e10};
		
for (double t = 0; t < T; t += dt) {

//calculate accelerations
for (int i = 0; i < N; i++) {
	
	double netFx = 0;
	double netFy = 0;
	
	for (int j = 0; j < N; j++) {
		
		if (i != j) {
		//calculates forces
		double dx = rx[j] - rx[i];
		double dy = ry[j] - ry[i];
		
		double r = Math.sqrt(dx*dx + dy*dy);
		
		F = G * mass[i] * mass[j] / (r * r);
		
		double Fx = F * dx / r;
		double Fy = F * dy / r;
		
		netFx += Fx;
		netFy += Fy;
		
		}	
	}
	
	//gives total acceleration
	ax[i] = netFx / mass[i];
	ay[i] = netFy / mass[i];

}

	for (int i = 0; i < N; i++) {
		
		//(post) velocity and position
		vx[i] += ax[i] * dt;
		vy[i] += ay[i] * dt;
		
		rx[i] += vx[i] * dt;
		ry[i] += vy[i] * dt;
	}

	
	//display
	StdDraw.clear(StdDraw.BLACK);
	
	for (int i = 0; i < N; i++) {
		
		StdDraw.setPenColor(colors[i]);
		StdDraw.filledCircle(rx[i],  ry[i],  radius[i]);
		
	}
	
	StdDraw.show();
	StdDraw.pause(1);
	
}
//outer end
	}
}
