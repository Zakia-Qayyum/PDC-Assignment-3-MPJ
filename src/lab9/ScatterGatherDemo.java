package lab9;

import mpi.*;

public class ScatterGatherDemo {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int unitSize = 4;
        int root = 0;

        int[] sendbuf = new int[unitSize * 4];
        int[] recvbuf = new int[unitSize];
        int[] resultbuf = new int[unitSize * 4];

        if (rank == root) {
            for (int i = 0; i < sendbuf.length; i++) {
                sendbuf[i] = i + 1;
            }
            System.out.print("Root original data: ");
            for (int val : sendbuf) System.out.print(val + " ");
            System.out.println();
        }

        // Scatter 4 integers to each process
        MPI.COMM_WORLD.Scatter(sendbuf, 0, unitSize, MPI.INT, recvbuf, 0, unitSize, MPI.INT, root);

        // Double each received integer locally
        for (int i = 0; i < unitSize; i++) {
            recvbuf[i] = recvbuf[i] * 2;
        }

        // Gather doubled values back to root
        MPI.COMM_WORLD.Gather(recvbuf, 0, unitSize, MPI.INT, resultbuf, 0, unitSize, MPI.INT, root);

        if (rank == root) {
            System.out.print("Root gathered doubled data: ");
            for (int val : resultbuf) System.out.print(val + " ");
            System.out.println();
        }

        MPI.Finalize();
    }
}