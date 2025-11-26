package amAntDron;

import Utility.Tools;

public class amHHerbivora extends amHormiga implements IamIA {
    Tools tools = new Tools();

    @Override
    public boolean amBuscar(String TA) {

        int q0 = 0;
        int q1 = 1;
        int q2 = 2;
        int q3 = 3;
        int q4 = 4;
        int q5 = 5;

        int e = -1;

        int[][] MT = {
                { q1, e, e, e, e },
                { q1, q2, e, e, e },
                { e, e, q3, e, e },
                { e, e, e, q4, e },
                { e, e, e, e, q5 },
                { e, e, e, e, q5 }
        };

        TA = TA.trim();
        int estado = q0;

        for (int i = 0; i < TA.length(); i++) {

            char c = TA.charAt(i);
            int col = -1;

            if (c == 'a')
                col = 0;
            else if (c == 'b')
                col = 1;
            else if (c == 'c')
                col = 2;
            else if (c == 'd')
                col = 3;
            else if (c == 't')
                col = 4;
            else
                return false;

            int nuevo = MT[estado][col];
            if (nuevo == e)
                return false;

            estado = nuevo;
        }

        return (estado == q1 || estado == q5);
    }
}
