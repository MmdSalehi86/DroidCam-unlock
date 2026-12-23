package com.inmobi.media;

import android.os.HandlerThread;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;

/* JADX INFO: loaded from: classes3.dex */
public abstract class P6 {
    public static final boolean a(String str) {
        return str == null || com.dev47apps.obsdroidcam.Pk.m18515XoBRSAaYbLdH(str).toString().length() == 0 || !(com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "http://", false, 2, null) || com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "https://", false, 2, null));
    }

    public static final void a(HandlerThread handlerThread, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(handlerThread, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, GbCuehJmsKna.djP);
        try {
            handlerThread.start();
        } catch (InternalError e) {
            e.toString();
        }
    }

    public static final void a(InterfaceC0912m0 interfaceC0912m0) {
        if (interfaceC0912m0 == null || !interfaceC0912m0.mo20345ixm()) {
            return;
        }
        InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m0, null, 1, null);
    }
}
