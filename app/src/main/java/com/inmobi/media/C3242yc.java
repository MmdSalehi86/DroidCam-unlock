package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1298ui;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.media.ads.nativeAd.MediaView;

/* JADX INFO: renamed from: com.inmobi.media.yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3242yc {
    public final C3239y9 a;
    public AbstractC2973o2 b;
    public final MediaView c;
    public final F6 d;
    public final com.dev47apps.obsdroidcam.S8 e;

    public C3242yc(Context context, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        this.a = c3239y9;
        com.dev47apps.obsdroidcam.S8 s8M21604EcrQTnpuWeUzy = AbstractC1298ui.m21604EcrQTnpuWeUzy(0, 0, null, 7, null);
        this.c = new MediaView(context);
        this.d = new F6(context, interfaceC2206gwGPDjtfZsNJM, s8M21604EcrQTnpuWeUzy, c3239y9);
        this.e = s8M21604EcrQTnpuWeUzy;
    }

    public final Object a(G6 g6, AbstractC1771ixm abstractC1771ixm) {
        C3239y9 c3239y9 = this.a;
        if (c3239y9 != null) {
            c3239y9.a("MediaViewManager", "load called - experienceModel: " + g6);
        }
        return this.b != null ? this.c : AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy(), new C3216xc(this, g6, null), abstractC1771ixm);
    }
}
