/* Follows initial conditions of 
 * Princeton COS-126's N-Body Simulation Assignment */
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Body {
	public static void main(String[] args) throws FileNotFoundException {
		// 5 years of simulation
		double T = 157788000.0;
		// fast forward 25000 second per calculation
		double dt = 25000.0;
		// 25ms delay
		int delay = 25;
		// pause or resume boolean
		boolean pause = false;
		
		Scanner input = new Scanner(new File("planets.txt"));
		int N = input.nextInt();
		double R = input.nextDouble();
		
		//gravitational strength constant
		double G = 6.67e-11;
		double F;
		
		//creates grid like viewer class
		StdDraw.setXscale(-R, R);
		StdDraw.setYscale(-R, R);
		StdDraw.enableDoubleBuffering();
		
		//Reads initial condition from planets.txt
		double[] mass = new double[N];
		
		double[] rx = new double[N];
		double[] ry = new double[N];
		
		double[] vx = new double[N];
		double[] vy = new double[N];
		
		String[] image = new String[N];
		
		double[] ax = new double[N];
		double[] ay = new double[N];
		
		//visualize orbital trails
		double[][] trailX = new double[N][1000];
		double[][] trailY = new double[N][1000];
		int count = 0;
		int steps = 0;
		
		for (int i = 0; i <N; i++) {	
			rx[i] = input.nextDouble();
			ry[i] = input.nextDouble();
			
			vx[i] = input.nextDouble();
			vy[i] = input.nextDouble();
			
			mass[i] = input.nextDouble();
			image[i] = input.next();
		}
		
		input.close();
		
		//preserves initial conditions
		double[] irx = new double[N];
		double[] iry = new double[N];
		
		double[] ivx = new double[N];
		double[] ivy = new double[N];
		
		for (int i = 0; i < N; i++) {
			irx[i] = rx[i];
			iry[i] = ry[i];
			ivx[i] = vx[i];
			ivy[i] = vy[i];
		}
		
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
	
	//initializes trail position
	if (steps % 10 == 0 && count < 1000) {
		for (int i = 0; i < N; i++) {
			trailX[i][count] = rx[i];
			trailY[i][count] = ry[i];
		}
		count++;
	}
	steps++;

	
	//Pause and delay change inputs
	if (StdDraw.hasNextKeyTyped()) {
		char key = StdDraw.nextKeyTyped();
		
		if (key == '+' || key == '=') {
			delay = Math.max(0, delay - 5);
		}
		else if (key == '-') {
			delay = Math.max(0, delay + 5);
		}
		else if (key == ' ') {
			pause = !pause;
		}
		else if (key == 'r' || key == 'R') {
			//resets to initial conditions
			for (int i = 0; i < N; i++) {
				rx[i] = irx[i];
				ry[i] = iry[i];
				vx[i] = ivx[i];
				vy[i] = ivy[i];
			}
			//reset trails
			count = 0;
			steps = 0;
			
			//reset time
			t = -dt;
		}
	}
	
	//Displays paused when paused
	while (pause) {
		StdDraw.setPenColor(StdDraw.BLACK);
		StdDraw.filledRectangle(0,  R * .7,  R * .35,  R * .04);
		
		StdDraw.setPenColor(StdDraw.RED);
		StdDraw.text(0,  R * 0.7, "Status: Paused");
		
		StdDraw.show();
		if (StdDraw.hasNextKeyTyped()) {
			char key = StdDraw.nextKeyTyped();
			if (key == ' ') {
				pause = false;
			}
			else if (key == 'r' || key == 'R') {
				//resets to initial conditions
				for (int i = 0; i < N; i++) {
					rx[i] = irx[i];
					ry[i] = iry[i];
					vx[i] = ivx[i];
					vy[i] = ivy[i];
				}
				//reset trails
				count = 0;
				steps = 0;
				
				//reset time
				t = -dt;
				
				//redraws to initial conditions
				StdDraw.clear(StdDraw.BLACK);
				
				for (int i = 0; i < N; i++) {
					StdDraw.picture(rx[i],  ry[i],  image[i]);
				}
				
				//update info
				StdDraw.setPenColor(StdDraw.WHITE);
				StdDraw.text(0,  R * .9,  "Elapsed Time: 0.0 years");
				StdDraw.text(0,  R * .8, "Animation Delay: " + delay + " ms");
				StdDraw.setPenColor(StdDraw.RED);
				StdDraw.text(0,  R * 0.7, "Status: Paused");
				
				StdDraw.show();
				//stays paused
				pause = true;
			}
		}
		StdDraw.pause(50);
	}
	
	//Displays everything
	if (steps % 10 == 0) {
	StdDraw.clear(StdDraw.BLACK);
	StdDraw.setPenColor(StdDraw.WHITE);
	StdDraw.setPenRadius(0.001);
	
	//Draws trails
	for (int i = 0; i < N; i++) {
		for (int j = 1; j < count; j++) {
			StdDraw.line(trailX[i][j-1], trailY[i][j-1], trailX[i][j], trailY[i][j]);
		}
	}
	
	//draw planets
	for (int i = 0; i < N; i++) {
		
		StdDraw.picture(rx[i], ry[i], image[i]);
		
	}
	
	//draws interface text
	double years = (t + dt) / 31557600.0;
	StdDraw.setPenColor(StdDraw.WHITE);
	StdDraw.text(0,  R * .9,  "Elapsed Time: " + Math.round(years * 100.0) / 100.0 + " years");
	StdDraw.text(0,  R * .8, "Animation Delay: " + delay + " ms");
	
	String status = "";
	if (pause) {
		status = "Paused";
	}
	else if (!pause) {
		status = "Running";
	}
	StdDraw.text(0,  R * .7,  "Status: " + status);
	StdDraw.show();
	StdDraw.pause(delay);
	}
}
//outer end
	}
}
