package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.AbstractC0361Ya;
import com.dev47apps.obsdroidcam.AbstractC1322v5;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.C3263z7;
import com.inmobi.media.GestureDetectorOnGestureListenerC3222xi;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.z7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3263z7 {
    public final RelativeLayout a;
    public Tf b;
    public float c;
    public boolean d;
    public final WeakReference e;
    public final GestureDetectorOnGestureListenerC3222xi f;
    public final RelativeLayout g;
    public boolean h;

    public C3263z7(WeakReference weakReference, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, RelativeLayout relativeLayout) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(weakReference, "activityRef");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "adContainer");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "adBackgroundView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(relativeLayout, "adBackgroundView");
        this.a = relativeLayout;
        this.b = Uf.a(R5.g());
        this.c = 1.0f;
        this.e = weakReference;
        this.f = gestureDetectorOnGestureListenerC3222xi;
        this.g = relativeLayout;
    }

    public final void a(final Tf tf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        this.b = tf;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.f;
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(gestureDetectorOnGestureListenerC3222xi, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
        gestureDetectorOnGestureListenerC3222xi.getWebViewFactory().a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.fE
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C3263z7.a(tf, (GestureDetectorOnGestureListenerC3222xi) obj);
            }
        });
    }

    public final void b() {
        Activity activity = (Activity) this.e.get();
        if (!(activity instanceof InMobiAdActivity) ? false : ((InMobiAdActivity) activity).e) {
            try {
                B fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    C3041qi c3041qi = (C3041qi) fullScreenEventsListener;
                    InterfaceC3213x9 interfaceC3213x9 = c3041qi.a.i;
                    if (interfaceC3213x9 != null) {
                        String str = GestureDetectorOnGestureListenerC3222xi.i1;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
                        ((C3239y9) interfaceC3213x9).a(str, "onAdScreenDismissed");
                    }
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("Default", c3041qi.a.getViewState())) {
                        c3041qi.a.setAndUpdateViewState("Hidden");
                    }
                    c3041qi.a.W();
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            } catch (Exception e) {
                e.getMessage();
                Xb.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
                com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.f;
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(gestureDetectorOnGestureListenerC3222xi, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            gestureDetectorOnGestureListenerC3222xi.setFullScreenActivityContext(null);
            try {
                gestureDetectorOnGestureListenerC3222xi.n();
            } catch (Exception e2) {
                e2.getMessage();
                Xb.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
            }
            SparseArray sparseArray = InMobiAdActivity.t;
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = this.f;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi2, "container");
            InMobiAdActivity.t.remove(gestureDetectorOnGestureListenerC3222xi2.hashCode());
        }
        this.f.b();
    }

    public final void c() {
        Q5 q5;
        RelativeLayout.LayoutParams layoutParams;
        if (this.c == 1.0f) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(10);
            this.a.setLayoutParams(layoutParams2);
            return;
        }
        if (this.d) {
            T5 t5 = R5.a;
            Context context = this.a.getContext();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
            q5 = R5.b(context);
        } else {
            T5 t6 = R5.a;
            Context context2 = this.a.getContext();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context2, "getContext(...)");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context2, "context");
            Display displayA = R5.a(context2);
            if (displayA == null) {
                q5 = R5.b;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                displayA.getMetrics(displayMetrics);
                q5 = new Q5(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
        }
        int i = q5.a;
        Objects.toString(this.b);
        if (Uf.b(this.b)) {
            layoutParams = new RelativeLayout.LayoutParams(AbstractC1322v5.m21637EcrQTnpuWeUzy(q5.a * this.c), -1);
            layoutParams.addRule(9);
        } else {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, AbstractC1322v5.m21637EcrQTnpuWeUzy(q5.b * this.c));
            layoutParams3.addRule(10);
            layoutParams = layoutParams3;
        }
        this.a.setLayoutParams(layoutParams);
    }

    public final void d() {
        this.g.setBackgroundColor(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        AbstractC2762fo viewableAd = this.f.getViewableAd();
        View viewC = viewableAd != null ? viewableAd.c() : null;
        if (viewC != null) {
            ViewParent parent = viewC.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(viewC);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this.g.getContext());
            relativeLayout.addView(viewC, new RelativeLayout.LayoutParams(-1, -1));
            this.g.addView(relativeLayout, layoutParams);
            this.f.a(relativeLayout);
        }
    }

    public final void e() {
        if (1 == this.f.getPlacementType()) {
            try {
                HashMap map = new HashMap();
                AbstractC2762fo viewableAd = this.f.getViewableAd();
                if (viewableAd != null) {
                    viewableAd.a(map);
                }
            } catch (Exception e) {
                e.getMessage();
                B fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    ((C3041qi) fullScreenEventsListener).a();
                }
            }
        }
    }

    public final void a() {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.f;
        if (!AbstractC0361Ya.m19411zyhKqkFVOX(gestureDetectorOnGestureListenerC3222xi)) {
            gestureDetectorOnGestureListenerC3222xi = null;
        }
        if (gestureDetectorOnGestureListenerC3222xi == null) {
            return;
        }
        gestureDetectorOnGestureListenerC3222xi.getWebViewFactory().a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.gE
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C3263z7.a((GestureDetectorOnGestureListenerC3222xi) obj);
            }
        });
        if (gestureDetectorOnGestureListenerC3222xi.L) {
            return;
        }
        try {
            gestureDetectorOnGestureListenerC3222xi.n();
        } catch (Exception e) {
            e.getMessage();
            Xb.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, KLiisXuGtUW.gPMFIYPQaP);
        gestureDetectorOnGestureListenerC3222xi.r();
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Tf tf, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "it");
        gestureDetectorOnGestureListenerC3222xi.b(tf);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
