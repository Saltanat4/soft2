public abstract class LandTransportFactory implements IAbstractTransportFactory {
    @Override
    public Transport createCar(){
        return new Car();
    }
    public Transport createBus(){
        return new Bus();
    }
}
