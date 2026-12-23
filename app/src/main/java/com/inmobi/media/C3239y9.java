package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC2015x88314b18;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.inmobi.media.y9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3239y9 implements InterfaceC3213x9 {
    public Xh a;
    public final C2913lk b;

    public C3239y9(Context context, double d, Nb nb, boolean z, int i, long j) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nb, "logLevel");
        this.b = new C2913lk();
        if (z) {
            return;
        }
        Xh xh = new Xh(context, d, nb, j, i);
        this.a = xh;
        CopyOnWriteArrayList copyOnWriteArrayList = Zb.a;
        com.dev47apps.obsdroidcam.N.m18273ixm(xh);
        Yb.b(xh);
    }

    public final void a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        Xh xh = this.a;
        if (xh != null) {
            xh.a(Nb.DEBUG, str, str2);
        }
        if (this.b != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        }
    }

    public final void b(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        Xh xh = this.a;
        if (xh != null) {
            xh.a(Nb.ERROR, str, str2);
        }
        if (this.b != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        }
    }

    public final void c(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        Xh xh = this.a;
        if (xh != null) {
            xh.a(Nb.INFO, str, str2);
        }
        if (this.b != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        }
    }

    public final void d(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        Xh xh = this.a;
        if (xh != null) {
            xh.a(Nb.STATE, str, str2);
        }
        if (this.b != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("STATE_CHANGE: " + str2, "message");
        }
    }

    public final void a(String str, String str2, Exception exc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(exc, "error");
        Xh xh = this.a;
        if (xh != null) {
            xh.a(Nb.ERROR, str, str2 + "\nError: " + AbstractC2015x88314b18.m24458EcrQTnpuWeUzy(exc));
        }
        if (this.b != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "message");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(exc, "error");
        }
    }

    public final void a(boolean z) {
        Xh xh = this.a;
        if (xh != null) {
            xh.b(z);
        }
        if (z) {
            return;
        }
        Xh xh2 = this.a;
        if (xh2 == null || !xh2.f.a()) {
            CopyOnWriteArrayList copyOnWriteArrayList = Zb.a;
            Yb.a(this.a);
            this.a = null;
        }
    }

    public final void a() {
        Xh xh = this.a;
        if (xh != null) {
            xh.b();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = Zb.a;
        Yb.a(this.a);
    }
}
