package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C1250tf;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class Ui implements com.dev47apps.obsdroidcam.I {
    public static void a(Vi vi, int i) throws IOException {
        long jPow = (long) (Math.pow(1.0d, i) * vi.b);
        if (jPow > 0) {
            try {
                Thread.sleep(jPow);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IOException("Retry delay interrupted", e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    @Override // com.dev47apps.obsdroidcam.I
    public final C0187Bf intercept(com.dev47apps.obsdroidcam.I.zyhKqkFVOX zyhkqkfvox) throws IOException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        C1250tf c1250tfRequest = zyhkqkfvox.request();
        Object objM21455fZsNJMl = c1250tfRequest.m21455fZsNJMl();
        C0187Bf c0187BfMo17650zyhKqkFVOX = null;
        Vi vi = objM21455fZsNJMl instanceof Vi ? (Vi) objM21455fZsNJMl : null;
        if (vi == null) {
            com.dev47apps.obsdroidcam.N.m18273ixm(c1250tfRequest);
            try {
                C0187Bf c0187BfMo17650zyhKqkFVOX2 = zyhkqkfvox.mo17650zyhKqkFVOX(c1250tfRequest);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(c0187BfMo17650zyhKqkFVOX2, "proceed(...)");
                return c0187BfMo17650zyhKqkFVOX2;
            } catch (IllegalArgumentException e) {
                String message = e.getMessage();
                if (!com.dev47apps.obsdroidcam.Pk.m18540VOXoBRSAaYb(message != null ? message : "", "port out of range", true)) {
                    throw e;
                }
                InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                AbstractC2619aa.a(new Q2(e));
                throw new IOException("Proxy configuration error", e);
            }
        }
        int i = vi.a;
        int i2 = i + 1;
        Throwable e2 = null;
        for (int i3 = 0; i3 < i2; i3++) {
            if (c0187BfMo17650zyhKqkFVOX != null) {
                try {
                    AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187BfMo17650zyhKqkFVOX.m17025zyhKqkFVOX();
                    if (abstractC0195CfM17025zyhKqkFVOX != null) {
                        abstractC0195CfM17025zyhKqkFVOX.close();
                    }
                } catch (IOException e3) {
                    e2 = e3;
                    if (i3 == i) {
                        if (c0187BfMo17650zyhKqkFVOX != null) {
                            return c0187BfMo17650zyhKqkFVOX;
                        }
                        throw new IOException("Retry policy exhausted", e2);
                    }
                    a(vi, i3);
                } catch (IllegalArgumentException e4) {
                    String message2 = e4.getMessage();
                    if (!com.dev47apps.obsdroidcam.Pk.m18540VOXoBRSAaYb(message2 != null ? message2 : "", "port out of range", true)) {
                        throw e4;
                    }
                    InterfaceC1049p2 interfaceC1049p3 = AbstractC2619aa.a;
                    AbstractC2619aa.a(new Q2(e4));
                    throw new IOException("Proxy configuration error", e4);
                } catch (CancellationException e5) {
                    throw e5;
                } catch (IllegalStateException e6) {
                    e2 = e6;
                    if (i3 == i) {
                        if (c0187BfMo17650zyhKqkFVOX != null) {
                            return c0187BfMo17650zyhKqkFVOX;
                        }
                        throw new IOException("Retry policy exhausted", e2);
                    }
                    a(vi, i3);
                }
            }
            c0187BfMo17650zyhKqkFVOX = zyhkqkfvox.mo17650zyhKqkFVOX(c1250tfRequest);
            com.dev47apps.obsdroidcam.N.m18273ixm(c0187BfMo17650zyhKqkFVOX);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c0187BfMo17650zyhKqkFVOX, "<this>");
            int iM17015lCixm = c0187BfMo17650zyhKqkFVOX.m17015lCixm();
            if (400 <= iM17015lCixm && iM17015lCixm < 600 && Ag.a(c0187BfMo17650zyhKqkFVOX) && i3 < i) {
                a(vi, i3);
            }
            return c0187BfMo17650zyhKqkFVOX;
        }
        if (c0187BfMo17650zyhKqkFVOX != null) {
            return c0187BfMo17650zyhKqkFVOX;
        }
        throw new IOException("Retry policy exhausted", e2);
    }
}
