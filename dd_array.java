import java.util.Random;

public class dd_array {
    public static void main(String[] args) {
        int[][] occupancy = new int[5][10]; // 5 floors, 10 rooms each
        Random rand = new Random();

        // simulate occupancy: 1 for occupied, 0 for vacant
        for (int floor = 0; floor < occupancy.length; floor++) {
            for (int room = 0; room < occupancy[floor].length; room++) {
                occupancy[floor][room] = rand.nextInt(2);
            }
        }

        // display counts per floor
        for (int floor = 0; floor < occupancy.length; floor++) {
            int occupied = 0;
            int vacant = 0;
            for (int room = 0; room < occupancy[floor].length; room++) {
                if (occupancy[floor][room] == 1) {
                    occupied++;
                } else {
                    vacant++;
                }
            }
            System.out.printf("Floor %d: Occupied = %d, Vacant = %d%n", floor + 1, occupied, vacant);
        }
    }
}
