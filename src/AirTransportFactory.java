public abstract class AirTransportFactory implements IAbstractTransportFactory {
    @Override
    public Transport createAirplane() {
        return new Airplane();
    }
}
