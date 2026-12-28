package lab9;

import mpi.*;

public class HelloWorld {
	public static void main(String[] args) throws Exception {
		MPI.Init(args);
		int me = MPI.COMM_WORLD.Rank();
		int size = MPI.COMM_WORLD.Size();
		System.out.println("Hi from <" + me + "> out of " + size);
		MPI.Finalize();
	}
}