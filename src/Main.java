import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {



    public static void main(String[] args)
    {
        // === PARAMETRY SYMULACJI ===
        int maxCylinder = 500;
        int startPosition = 1;
        int maxArrivalTime = 1;
        double realTimeProbability = 0.2;

        int numSimulations = 100;

        int[] requestSizes = {50, 100, 500, 1000};

        System.out.println("=== SYMULACJA PLANOWANIA DYSKU ===");
        System.out.println("Pojemność dysku (MAX): " + maxCylinder);
        System.out.println("Pozycja startowa głowicy: " + startPosition);
        System.out.println("Szansa na proces z Deadlinem: " + (realTimeProbability * 100) + "%");
        System.out.println("Liczba uśrednianych prób: " + numSimulations);
        System.out.println("----------------------------------\n");

        for(int n : requestSizes)
        {
            System.out.println("=============================================");
            System.out.println(" ŚREDNIE WYNIKI DLA N = " + n + " ŻĄDAŃ (" + numSimulations + " prób)");
            System.out.println("=============================================");

            long sumFCFS = 0;
            long sumSSTF = 0;
            long sumSCAN = 0;
            long sumCSCAN = 0;
            long sumEDF = 0;
            long sumFDSCAN = 0;

            for (int i = 0; i < numSimulations; i++)
            {
                Generator generator = new Generator(n, maxCylinder, startPosition, maxArrivalTime, realTimeProbability);
                List<DiskRequest> testData = generator.generateRequests();


                DiskScheduler fcfs = new DiskFCFS(testData, startPosition, maxCylinder);
                fcfs.runSimulation();
                sumFCFS += fcfs.getTotalHeadMovement();

                DiskScheduler sstf = new DiskSSTF(testData, startPosition, maxCylinder);
                sstf.runSimulation();
                sumSSTF += sstf.getTotalHeadMovement();

                DiskScheduler scan = new DiskSCAN(testData, startPosition, maxCylinder);
                scan.runSimulation();
                sumSCAN += scan.getTotalHeadMovement();

                DiskScheduler cscan = new DiskCSCAN(testData, startPosition, maxCylinder);
                cscan.runSimulation();
                sumCSCAN += cscan.getTotalHeadMovement();

                DiskScheduler edf = new DiskEDF(testData, startPosition, maxCylinder);
                edf.runSimulation();
                sumEDF += edf.getTotalHeadMovement();

                DiskScheduler fdscan = new DiskFDSCAN(testData, startPosition, maxCylinder);
                fdscan.runSimulation();
                sumFDSCAN += fdscan.getTotalHeadMovement();
            }

            System.out.printf("FCFS:    %5d\n", sumFCFS / numSimulations);
            System.out.printf("SSTF:    %5d\n", sumSSTF / numSimulations);
            System.out.printf("SCAN:    %5d\n", sumSCAN / numSimulations);
            System.out.printf("C-SCAN:  %5d\n", sumCSCAN / numSimulations);
            System.out.println("--- Algorytmy Real-Time ---");
            System.out.printf("EDF:     %5d\n", sumEDF / numSimulations);
            System.out.printf("FD-SCAN: %5d\n\n", sumFDSCAN / numSimulations);
        }
    }
}