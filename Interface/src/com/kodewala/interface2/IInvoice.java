package com.kodewala.interface2;
// Functional Interface
@FunctionalInterface
public interface IInvoice {

	void doInvoice();  // void doInvoice(); --> public abstract void doInvoice();
	
}
class InvoiceImp implements IInvoice{

	@Override
	public void doInvoice() {
		
	}
	
}
