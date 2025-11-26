package amAntDron;

import java.io.IOException;

public class KGD {

    public void bombardeo() throws IOException, InterruptedException {
        amCoordenadas coord = new amCoordenadas();
        coord.amPresentar();
        coord.amDestruir();
    }
}
