
package lab9;

import mpi.*;

public class scatterGather{

    public static void main(String[] args) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int unitSize = 4;
        int root = 0;

        int[] send_buffer = new int[size];

        if (rank == root) {
            send_buffer[0] = 10;
            send_buffer[1] = 20;
            send_buffer[2] = 30;
            send_buffer[3] = 40;
        }

        int[] receive_buffer = new int[1];
        int[] new_receive_buffer = new int[unitSize];

        // Scatter data among all processes
        MPI.COMM_WORLD.Scatter(
            send_buffer, 0, 1, MPI.INT,
            receive_buffer, 0, 1, MPI.INT,
            root
        );

        // Double the received value at each process
        receive_buffer[0] = receive_buffer[0] * 2;

        // Gather doubled values at root process
        MPI.COMM_WORLD.Gather(
            receive_buffer, 0, 1, MPI.INT,
            new_receive_buffer, 0, 1, MPI.INT,
            root
        );

        if (rank == root) {
            System.out.println("After Gather (Doubled Values):");

            for (int i = 0; i < unitSize; i++) {
                System.out.print(new_receive_buffer[i] + " ");
            }
        }

        MPI.Finalize();
    }
}
