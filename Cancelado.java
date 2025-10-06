package state;
public class Cancelado implements OrderState {

    @Override
    public void pay(Order ctx) {
        throw new IllegalStateException("ya esta pagado");
    }

    @Override
    public void ship(Order ctx) {
        System.out.println(" ya se envio");
        
    }

	@Override
	public void cancel(Order ctx) {
		// TODO Auto-generated method stub
		throw new IllegalStateException("ya esta cancelado");
	}

        
   

}
