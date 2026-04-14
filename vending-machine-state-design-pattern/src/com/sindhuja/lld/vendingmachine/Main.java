package com.sindhuja.lld.vendingmachine;

import VendingStates.*;
import com.sindhuja.lld.vendingmachine.VendingStates.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();
        try{
            System.out.println("|");
            System.out.println("filling up the inventory");
            System.out.println("|");

            fillUpInventory(VendingMachine);
            displayInventory(VendingMachine);

            System.out.println("|");
            System.out.println("Clicking on InsertCoinButton");
            System.out.println("|");

            State vendingState = vendingMachine.getVendingMachineState();
            vendingState.clickOnInsertCoinButton(vendingMachine);

            vendingState = vendingMachine.getVendingMachineState();
            vendingState.insertCoin(VendingMachine, Coin.NICKEL);
            vendingState.insertCoin(VendingMachine, Coin.Quarter);

            System.out.println("|");
            System.out.println("Clicking on Product Selection Button");
            System.out.println("|");
            vendingState.clickOnstartProductSelectionButton(vendingMachine);

            vendingState = vendingMachine.getVendingMachineState();
            vendingState.chooseProduct(vendingMachine, 102);

            displayInventory(vendingMachine);
        }
        catch(Exception e){
            displayInventory(vendingMachine);
        }

        private static void fillUpInventory(VendingMachine vendingMachine){
            ItemShelf[] slots = vendingMachine.getInventory().getInventory();
            for(int i=0; i< slots.length; i++) {
                Item newItem = new Item();
                if (i > 0 && i < 3) {
                    newItem.setType(ItemType.COKE);
                    newItem.setPrice(12);
                } else if (i >= 3 && i < 5) {
                    newItem.setType(ItemType.PEPSI);
                    newItem.setprice(9);
                } else if (i >= 5 && i < 7) {
                    newItem.setType(ItemType.JUICE);
                    newItem.setprice(13);
                } else if (i >= 7 && i < 10) {
                    newItem.setType(ItemType.SODA);
                    newItem.setprice(7);
                }
                slots[i].setItem(newItem);
                slots[i].setSoldOut(false);
            }
        }

        private static void displayInventory(VendingMachine vendingMachine){
            ItemShelf[] slots = vendingMachine.getInventory().getInventory();
            for(int i=0; i<slots.length; i++){
                System.out.println("CodeNumber: " + slots[i].getCode()+
                        " Item: "+ slots[i].getItem().getType().name() +
                        " Price: " + slots[i].getItem().getPrice() +
                        "isAvailable: " + !slots[i].isSoldOut());
            }
        }
}
