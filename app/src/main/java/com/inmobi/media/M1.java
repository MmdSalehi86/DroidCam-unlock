package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class M1 {
    public final gwGPDjtfZ a;
    public final boolean b;
    public volatile Object c;
    public final AtomicBoolean d;
    public boolean e;

    public /* synthetic */ M1(Integer num, gwGPDjtfZ gwgpdjtfz, int i) {
        this(num, gwgpdjtfz, (i & 4) == 0, false);
    }

    public final void a() {
        if (this.d.compareAndSet(false, true)) {
            this.e = true;
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new L1(this, null), 3, null);
        }
    }

    public final Object getValue(Object obj, com.dev47apps.obsdroidcam.R1 r1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(r1, "property");
        if (this.b || !this.e) {
            a();
        }
        return this.c;
    }

    public M1(Object obj, gwGPDjtfZ gwgpdjtfz, boolean z, boolean z2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "refreshLogic");
        this.a = gwgpdjtfz;
        this.b = z;
        this.c = obj;
        this.d = new AtomicBoolean(false);
        if (z2) {
            a();
        }
    }
}
