package lab9;

import mpi.*;

public class PingPong {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        int limit = 10;
        int[] counter = new int[1];

        if (size < 2) {
            if (rank == 0) System.out.println("Run with at least 2 processes.");
            MPI.Finalize();
            return;
        }

        while (counter[0] < limit) {
            if (rank == 0) {
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, 0);
                System.out.println("Rank 0 sent: " + counter[0]);
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, 0);
                System.out.println("Rank 0 received: " + counter[0]);
            } else if (rank == 1) {
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, 0);
                System.out.println("Rank 1 received: " + counter[0]);
                counter[0] = counter[0] + 1;
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, 0);
                System.out.println("Rank 1 incremented & sent: " + counter[0]);
            }
        }
        MPI.Finalize();
    }
}