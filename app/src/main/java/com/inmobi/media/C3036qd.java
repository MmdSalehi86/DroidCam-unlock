package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.InMobiNative;

/* JADX INFO: renamed from: com.inmobi.media.qd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3036qd implements Qo {
    public final C2626ah a;
    public final C2832ih b;
    public final Uc c;
    public final Tc d;
    public C3011pe e;

    public C3036qd(InMobiNative inMobiNative, Context context, long j) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNative, "inMobiNative");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        C2626ah c2626ah = new C2626ah();
        c2626ah.a = j;
        this.a = c2626ah;
        C3010pd c3010pd = new C3010pd(this);
        C2832ih c2832ih = new C2832ih();
        this.b = c2832ih;
        Uc uc = new Uc(inMobiNative, c2832ih, c3010pd);
        this.c = uc;
        this.d = new Tc(context, c2626ah, uc);
    }

    @Override // com.inmobi.media.Qo
    public final String a(double d) {
        return this.d.a(d);
    }

    @Override // com.inmobi.media.Qo
    public final String a(int i, double d) {
        return this.d.a(i, d);
    }
}
