package Problemes.Probl3;

import Exceptions.IsClosedException;

import java.math.BigDecimal;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ReceiptImpl implements Receipt{

    private List<Map.Entry<BigDecimal, Integer>> Receipt;
    private boolean isClosed;

    public ReceiptImpl(){
        this.Receipt = new ArrayList<>();
        this.isClosed = false;
    }
    @Override
    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {
        if(this.isClosed){
            throw new IsClosedException("This receipt is closed");
        }
        if(pricePerUnit == null || pricePerUnit.compareTo(BigDecimal.ZERO) <= 0 || numUnits <= 0){
            throw new IllegalArgumentException("Illegal pricePerUnit or numUnits");
        }
        this.Receipt.add(new AbstractMap.SimpleEntry<>(pricePerUnit, numUnits));
    }

    @Override
    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if(this.isClosed){
            throw new IsClosedException("This receipt is closed");
        }
        if(percent == null||percent.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Illegal percent as tax");
        }

        for(int i = 0; i < this.Receipt.size(); i++){
            Map.Entry<BigDecimal, Integer> tuple = this.Receipt.get(i);
            BigDecimal priceWithTax = tuple.getKey().add(tuple.getKey().multiply(percent).divide(BigDecimal.valueOf(100)));
            this.Receipt.set(i, new AbstractMap.SimpleEntry<>(priceWithTax, tuple.getValue()));
        }
        this.isClosed = true;
    }

    @Override
    public BigDecimal getTotal() {
        BigDecimal total = new BigDecimal(0);

        for(Map.Entry<BigDecimal, Integer> tuple : this.Receipt){
            total = total.add(tuple.getKey().multiply(BigDecimal.valueOf(tuple.getValue())));
        }

        return total;
    }
}
