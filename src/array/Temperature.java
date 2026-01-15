package array;

public class Temperature {
    static float convertCelsiusToFehrenheit(float temp){
        return (temp * 1.8f) + 32;
    }

    public static void main(String[] args) {
    float temperature = convertCelsiusToFehrenheit(0);
        System.out.println(temperature);
    }
}

// °F = (°C × 9/5) + 32