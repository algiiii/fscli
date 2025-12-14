package application.observer;

public interface BackendObserver {

    void onOutputProduced(String output);


    void onErrorProduced(String error);
}
