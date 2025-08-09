package com.isothermal;


import java.util.List;
import java.util.Scanner;

import com.isothermal.model.Entry;
import com.isothermal.model.Exit;
import com.isothermal.model.ParkingSpot;
import com.isothermal.model.ParkingSpotManagerFactory;
import com.isothermal.model.PaymentType;
import com.isothermal.model.VehicleType;

public class ParkingLotApp {
    private static final ParkingSpotManagerFactory parkingSpotManagerFactory=new ParkingSpotManagerFactory();
    private Entry entry;
    private Exit exit;
    ParkingLotApp(){
        entry=new Entry(parkingSpotManagerFactory);
        exit=new Exit(parkingSpotManagerFactory);
    }

    public void startApp(){
        while(true){
            Scanner scanner=new Scanner(System.in);
            System.out.println("Enter 1:Entry  2:Exit");
            int type=scanner.nextInt();
            if(type==1){
                System.out.println("Enter vehicle no");
                String vehicleNo=scanner.next();
                System.out.println("Enter vehicle type: 1-HMV,2-LMV,3-TW");
                int vt=scanner.nextInt();
                VehicleType vType=getVehicleType(vt);
                if(vType==null){
                    System.out.println("Invalid vehicle type!");
                    continue;
                }
                entry.entryVehicleForParking(vehicleNo, vType);
            }
            else{
                System.out.println("Enter ticketNo:");
                String ticketNo=scanner.next();
                System.out.println("Enter vehicle type: 1-HMV,2-LMV,3-TW");
                int vt=scanner.nextInt();
                VehicleType vType=getVehicleType(vt);
                if(vType==null){
                    System.out.println("Invalid vehicle type!");
                    continue;
                }
                String payment=exit.exitVehicleFromParking(ticketNo,vType);
                System.out.println("Enter payment Type: 1-CASH, 2-CREDIT CARD, 3-DEBIT CARD, 4-UPI");
                int pt=scanner.nextInt();
                PaymentType pType=getPaymentType(pt);
                if(pType==null){
                    System.out.println("Invalid payment Type!");
                    continue;
                }
                exit.makePayment(payment, pType);
            }
            // scanner.close();
        }
    }

    private VehicleType getVehicleType(int vt){
        VehicleType vType=null;
        switch (vt) {
            case 1:
                vType= VehicleType.HEAVY_MOTOR_VEHICLE;
                break;
            case 2:
                vType=VehicleType.LIGHT_MOTOR_VEHICLE;
                break;
            case 3:
                vType=VehicleType.TWO_WHEELER;
            default:
                break;
        }
        return vType;
    }

    private PaymentType getPaymentType(int pt){
        PaymentType pType=null;
        switch (pt) {
            case 1:
                pType=PaymentType.CASH;
                break;
            case 2:
                pType=PaymentType.CREDIT_CARD;
                break;
            case 3:
                pType=PaymentType.DEBIT_CARD;
                break;
            case 4:
                pType=PaymentType.UPI;
                break;
            default:
                break;
        }
        return pType;
    }

    public void addParkingSpots(List<ParkingSpot> parkingSpots){
        for(ParkingSpot parkingSpot:parkingSpots){
            parkingSpotManagerFactory.getParkingSpotManager(parkingSpot.getVehicleType())
            .addParkingSpot(parkingSpot);
        }
    }
}
