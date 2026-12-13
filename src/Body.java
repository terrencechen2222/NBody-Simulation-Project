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
		
		//gravitational strength constant
		double G = 6.67e-11;
		double F;
		
		//creates grid like viewer class
		StdDraw.setXscale(-R, R);
		StdDraw.setYscale(-R, R);
		StdDraw.enableDoubleBuffering();
		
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
		
		double[] ax = new double[N];
		double[] ay = new double[N];
		
		//for display purposes
		java.awt.Color[] colors = {StdDraw.YELLOW, StdDraw.GRAY, StdDraw.ORANGE, StdDraw.BLUE, StdDraw.RED};
		double[] radius = {1.0e10, 3.0e9, 4.5e9, 5.0e9, 4.0e9};
		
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
