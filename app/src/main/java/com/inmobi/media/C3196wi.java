package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.inmobi.ads.core.JI.hMPwF;

/* JADX INFO: renamed from: com.inmobi.media.wi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3196wi extends To {
    public final /* synthetic */ GestureDetectorOnGestureListenerC3222xi a;

    public C3196wi(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        this.a = gestureDetectorOnGestureListenerC3222xi;
    }

    @Override // com.inmobi.media.To
    public final boolean a() {
        return !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("Hidden", this.a.getViewState());
    }

    @Override // com.inmobi.media.To
    public final void a(Tf tf, Vo vo) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(vo, "finalInsets");
        this.a.a(tf, vo);
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.a;
        gestureDetectorOnGestureListenerC3222xi2.getClass();
        vo.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        Uo uo = (Uo) vo.a.get(tf);
        if (uo == null) {
            return;
        }
        if (uo.b == 0 && uo.c == 0) {
            return;
        }
        gestureDetectorOnGestureListenerC3222xi2.setCloseAssetArea(uo);
        InterfaceC1049p2 interfaceC1049p2 = Oi.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi2, hMPwF.ROUVGAm);
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(gestureDetectorOnGestureListenerC3222xi2.getRoute().b, "default")) {
            gestureDetectorOnGestureListenerC3222xi = gestureDetectorOnGestureListenerC3222xi2;
        } else {
            Jo webViewFactory = gestureDetectorOnGestureListenerC3222xi2.getWebViewFactory();
            webViewFactory.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("default", "id");
            gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) webViewFactory.b.get("default");
        }
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
            Uo uo2 = gestureDetectorOnGestureListenerC3222xi2.f1;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uo2, "insets");
            View viewFindViewById = gestureDetectorOnGestureListenerC3222xi.getRootView().findViewById(65532);
            C3053r5 c3053r5 = viewFindViewById instanceof C3053r5 ? (C3053r5) viewFindViewById : null;
            if (c3053r5 == null) {
                return;
            }
            View viewFindViewById2 = gestureDetectorOnGestureListenerC3222xi.getRootView().findViewById(65531);
            C3053r5 c3053r6 = viewFindViewById2 instanceof C3053r5 ? (C3053r5) viewFindViewById2 : null;
            if (c3053r6 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = c3053r5.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = c3053r6.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 == null) {
                return;
            }
            layoutParams2.setMargins(0, uo2.b, uo2.c, 0);
            layoutParams4.setMargins(0, uo2.b, uo2.c, 0);
        }
    }
}
