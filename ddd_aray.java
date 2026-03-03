import java.util.Random;

public class ddd_aray {
    public static void main(String[] args) {
        int branches = 3;
        int floors = 5;
        int roomsPerFloor = 10;
        int[][][] chain = new int[branches][floors][roomsPerFloor];
        Random rand = new Random();

        // assign random occupancy
        for (int b = 0; b < branches; b++) {
            for (int f = 0; f < floors; f++) {
                for (int r = 0; r < roomsPerFloor; r++) {
                    chain[b][f][r] = rand.nextInt(2); // 0 or 1
                }
            }
        }

        // calculate total occupied across all branches
        int totalOccupied = 0;
        for (int b = 0; b < branches; b++) {
            for (int f = 0; f < floors; f++) {
                for (int r = 0; r < roomsPerFloor; r++) {
                    if (chain[b][f][r] == 1) {
                        totalOccupied++;
                    }
                }
            }
        }

        System.out.println("Total occupied rooms across all branches: " + totalOccupied);
    }
}
