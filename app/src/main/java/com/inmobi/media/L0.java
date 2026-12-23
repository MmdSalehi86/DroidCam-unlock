package com.inmobi.media;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public final class L0 implements Vg {
    public final /* synthetic */ M0 a;
    public final /* synthetic */ AbstractC3232y2 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ C2808hi d;

    public L0(M0 m0, AbstractC3232y2 abstractC3232y2, boolean z, C2808hi c2808hi) {
        this.a = m0;
        this.b = abstractC3232y2;
        this.c = z;
        this.d = c2808hi;
    }

    @Override // com.inmobi.media.Vg
    public final void a(Object obj) {
        this.a.a((Bitmap) obj, this.b, this.c, this.d);
    }

    @Override // com.inmobi.media.Vg
    public final void onError(Exception exc) {
        this.a.a(exc, this.b);
    }
}
