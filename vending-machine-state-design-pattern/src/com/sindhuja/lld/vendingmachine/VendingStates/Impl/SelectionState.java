package com.sindhuja.lld.vendingmachine.VendingStates.Impl;
import com.sindhuja.lld.vendingmachine.VendingStates.Coin;
import com.sindhuja.lld.vendingmachine.VendingStates.State;
import com.sindhuja.lld.vendingmachine.VendingStates.Item;
import com.sindhuja.lld.vendingmachine.VendingStates.VendingMachine;

import java.util.List;

public class SelectionState implements State {

    public SelectionState(){
        System.out.println("Currently Vending Machine is in Selection State");
    }

    @Override
    public void clickOnInsertCoinButton(VendingMachine machine) throws Exception {
        throw new Exception("You cannot click on insert coin button in Selection State");
    }

    @Override
    public void insertCoin(VendingMachine machine, Coin coin) throws Exception {
        throw new Exception("You cannot insert coin in Selection State");
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine machine) throws Exception {
        return;
    }

    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {
        //get item of this code number
        Item item = machine.getInventory().getItem(codeNumber);
        //total amount paid by user
        int paidbyUser = 0;
        for(Coin coin: machine.getCoinList()){
            paidbyUser = paidbyUser + coin.value;
        }

        //compare product price and amount paid by user
        if(paidbyUser < item.getPrice()){
            System.out.println("Insufficient Amount, Prodct you selected is for price: " + item.getPrice() + " and you paid:" + paidbyUser);
            refundFullMoney(machine);
            throw new Exception("insufficient amount");
        }else if(paidbyUser >= item.getPrice()){
            if(paidbyUser > item.getPrice()){
                getChange(paidbyUser-item.getPrice());
            }
            machine.setVendingMachineState(new DispenseState(machine, codeNumber));
        }
    }

    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        //actual logic should be to return COINS in the dispense tray, but for simplicity I am returning the amount to be refunded
        System.out.println("Returned the change in the Coin Dispense Tray: " + returnChangeMoney);
        return returnChangeMoney;
    }

    @Override
    public Item dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        throw new Exception("product cannot be dispensed in Selection State");
    }

    @Override
    public List<Coin> refundFullMoney(VendingMachine machine) throws Exception {
        System.out.println("Returned the full amount back in the Coin Dispense Tray");
        machine.setVendingMachineState(new IdleState(machine));
        return machine.getCoinList();
    }

    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        throw new Exception("Inventory cannot be updated in Selection State");
    }
}
