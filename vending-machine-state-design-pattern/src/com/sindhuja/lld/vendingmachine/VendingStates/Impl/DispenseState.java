package com.sindhuja.lld.vendingmachine.VendingStates.Impl;

import com.sindhuja.lld.vendingmachine.VendingStates.Coin;
import com.sindhuja.lld.vendingmachine.VendingStates.Item;
import com.sindhuja.lld.vendingmachine.VendingStates.State;
import com.sindhuja.lld.vendingmachine.VendingStates.VendingMachine;

import java.util.List;

public class DispenseState implements State {

    DispenseState(VendingMachine machine, int codeNumber) throws Exception{
        System.out.println("Currently, Vending Machine is in Dispense State");
        dispenseProduct(machine, codeNumber);
    }
    @Override
    public void clickOnInsertCoinButton(VendingMachine machine) throws Exception {
        throw new Exception("Insert coin button cannot be clicked in Dispense State");
    }

    @Override
    public void insertCoin(VendingMachine machine, Coin coin) throws Exception {
        throw new Exception("Coin cannot be inserted in Dispense State");
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine machine) throws Exception {
        throw new Exception("Product selection button cannot be choosen in Dispense State");
    }

    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {
        throw new Exception("Product cannot be choosen in Dispense State");
    }

    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        throw new Exception("Change cannot be returned in Dispense State");
    }

    @Override
    public Item dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        System.out.println("Product has been dispensed");
        Item item = machine.getInventory().getItem(codeNumber);
        machine.getInventory().updateSoldOutItem(codeNumber);
        machine.setVendingMachineState(new IdleState(machine));
        return item;
    }

    @Override
    public List<Coin> refundFullMoney(VendingMachine machine) throws Exception {
        throw new Exception("Refund cannot be happen in dispense state");
    }

    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {
        throw new Exception("Inventory cannot be updated in dispense state");
    }
}
