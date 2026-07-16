package learn.Kafka.consumer;

public class Order {
    long  id;
    String timeStamp;
    String data;

    public Order(long id, String timeStamp, String data) {
        this.id = id;
        this.timeStamp = timeStamp;
        this.data = data;
    }

    public Order() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", timeStamp='" + timeStamp + '\'' +
                ", data='" + data + '\'' +
                '}';
    }
}
