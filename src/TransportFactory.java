public class TransportFactory {
    public static Transport createTransport(String type) {
        switch (type.toLowerCase()) {
            case "car":
                return new Car();
            case "bus":
                return new Bus();
            case "airplane":
                return new Airplane();
            default:
                return null;
        }
    }
}
