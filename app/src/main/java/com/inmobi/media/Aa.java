package com.inmobi.media;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2213DjtfZsNJMlCixm;
import com.dev47apps.obsdroidcam.InterfaceC2326xm;

/* JADX INFO: loaded from: classes3.dex */
public final class Aa implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final InterfaceC3213x9 b;
    public int c;
    public int d;
    public final InterfaceC2326xm e;

    public Aa(FrameLayout frameLayout, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(frameLayout, "view");
        this.a = frameLayout;
        this.b = interfaceC3213x9;
        this.e = AbstractC2213DjtfZsNJMlCixm.m25306EcrQTnpuWeUzy(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        try {
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                String str = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x9).a(str, "close called");
            }
            this.c = N3.b(this.a.getWidth() / R5.b());
            this.d = N3.b(this.a.getHeight() / R5.b());
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C3266za(this, null), 3, null);
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x10 = this.b;
            if (interfaceC3213x10 != null) {
                String str2 = Ia.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "access$getTAG$p(...)");
                ((C3239y9) interfaceC3213x10).b(str2, "SDK encountered unexpected error in JavaScriptBridge$1.onGlobalLayout(); " + e.getMessage());
            }
        }
    }
}
