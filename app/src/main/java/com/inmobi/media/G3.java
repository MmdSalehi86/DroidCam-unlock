package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.ads.rendering.InMobiAdActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class G3 {
    public final GestureDetectorOnGestureListenerC3222xi a;
    public final boolean b;
    public final boolean c;
    public final InterfaceC3213x9 d;

    public G3(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, boolean z, boolean z2, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        this.a = gestureDetectorOnGestureListenerC3222xi;
        this.b = z;
        this.c = z2;
        this.d = interfaceC3213x9;
    }

    public final void a(final Uo uo) {
        final ViewGroup viewGroup;
        Handler handler;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uo, "insets");
        if (!(this.a.getContainerContext() instanceof InMobiAdActivity) || (viewGroup = (ViewGroup) this.a.getRootView().findViewById(65534)) == null || (handler = viewGroup.getHandler()) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.㯘w㩈á㠾GἏPⴡDㇷjᄞÇᏔtᔲâᡒÛ㢭fⱫÁᴒàᅵZⵄè㫚Ù㲣s㑳N㓲JᒵÀჸðᓃMᖎéᓗú㬉lヸþ㮏ù㼒ò㷬ÿ㶛C㹰µ
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.G3.a(this.f23291hKqkFVOX, viewGroup, uo);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    public static final void a(G3 g3, ViewGroup viewGroup, Uo uo) {
        InterfaceC3213x9 interfaceC3213x9;
        com.dev47apps.obsdroidcam.Ho ho;
        AbstractC2762fo viewableAd;
        AbstractC2762fo viewableAd2;
        C0239Ib c0239IbA = g3.a();
        View.OnClickListener onClickListener = (View.OnClickListener) c0239IbA.m17687zyhKqkFVOX();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) c0239IbA.m17684EcrQTnpuWeUzy();
        com.dev47apps.obsdroidcam.Ho ho2 = null;
        if (g3.b) {
            View viewFindViewById = viewGroup != null ? viewGroup.findViewById(65532) : null;
            if (viewFindViewById != null) {
                InterfaceC3213x9 interfaceC3213x10 = g3.d;
                if (interfaceC3213x10 != null) {
                    ((C3239y9) interfaceC3213x10).c("CloseButtonHandler", "Close button already present, not adding again");
                }
                g3.a(viewFindViewById);
            } else {
                Context context = g3.a.getContext();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
                View c3053r5 = new C3053r5(context, (byte) 0, g3.d);
                c3053r5.setId(65532);
                F5.a.getClass();
                if (F5.x()) {
                    c3053r5.setElevation(1.7014117E38f);
                }
                c3053r5.setOnClickListener(onClickListener);
                g3.a(c3053r5);
                if (viewGroup != null) {
                    viewGroup.addView(c3053r5, layoutParams);
                }
                layoutParams.setMargins(0, uo.b, uo.c, 0);
            }
        } else {
            View viewFindViewById2 = g3.a.getRootView().findViewById(65532);
            if (viewFindViewById2 != null) {
                Jo webViewFactory = g3.a.getWebViewFactory();
                webViewFactory.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("default", "id");
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) webViewFactory.b.get("default");
                if (gestureDetectorOnGestureListenerC3222xi != null && (viewableAd = gestureDetectorOnGestureListenerC3222xi.getViewableAd()) != null) {
                    viewableAd.a(viewFindViewById2);
                }
                ViewParent parent = viewFindViewById2.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(viewFindViewById2);
                    ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                } else {
                    ho = null;
                }
                if (ho == null) {
                    interfaceC3213x9 = g3.d;
                    if (interfaceC3213x9 != null) {
                        ((C3239y9) interfaceC3213x9).c("CloseButtonHandler", "Close button not present, not removing");
                        com.dev47apps.obsdroidcam.Ho ho3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                }
            } else {
                interfaceC3213x9 = g3.d;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).c("CloseButtonHandler", "Close button not present, not removing");
                    com.dev47apps.obsdroidcam.Ho ho4 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
        }
        if (g3.c) {
            View viewFindViewById3 = viewGroup != null ? viewGroup.findViewById(65531) : null;
            if (viewFindViewById3 != null) {
                InterfaceC3213x9 interfaceC3213x11 = g3.d;
                if (interfaceC3213x11 != null) {
                    ((C3239y9) interfaceC3213x11).c("CloseButtonHandler", "Close region already present, not adding again");
                }
                g3.a(viewFindViewById3);
                return;
            }
            Context context2 = g3.a.getContext();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context2, "getContext(...)");
            View c3053r6 = new C3053r5(context2, (byte) 1, g3.d);
            c3053r6.setId(65531);
            F5.a.getClass();
            if (F5.x()) {
                c3053r6.setElevation(1.7014117E38f);
            }
            c3053r6.setOnClickListener(onClickListener);
            g3.a(c3053r6);
            if (viewGroup != null) {
                viewGroup.addView(c3053r6, layoutParams);
            }
            layoutParams.setMargins(0, uo.b, uo.c, 0);
            return;
        }
        View viewFindViewById4 = g3.a.getRootView().findViewById(65531);
        if (viewFindViewById4 != null) {
            Jo webViewFactory2 = g3.a.getWebViewFactory();
            webViewFactory2.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("default", "id");
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) webViewFactory2.b.get("default");
            if (gestureDetectorOnGestureListenerC3222xi2 != null && (viewableAd2 = gestureDetectorOnGestureListenerC3222xi2.getViewableAd()) != null) {
                viewableAd2.a(viewFindViewById4);
            }
            ViewParent parent2 = viewFindViewById4.getParent();
            ViewGroup viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(viewFindViewById4);
                ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (ho2 != null) {
                return;
            }
        }
        InterfaceC3213x9 interfaceC3213x12 = g3.d;
        if (interfaceC3213x12 != null) {
            ((C3239y9) interfaceC3213x12).c("CloseButtonHandler", "Close region not present, not removing");
            com.dev47apps.obsdroidcam.Ho ho5 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
    }

    public final void a(View view) {
        AbstractC2762fo viewableAd;
        Jo webViewFactory = this.a.getWebViewFactory();
        webViewFactory.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("default", "id");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) webViewFactory.b.get("default");
        if (gestureDetectorOnGestureListenerC3222xi == null || (viewableAd = gestureDetectorOnGestureListenerC3222xi.getViewableAd()) == null) {
            return;
        }
        viewableAd.a(view, FriendlyObstructionPurpose.CLOSE_AD);
    }

    public final C0239Ib a() {
        float f = R5.d().c;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.㒱l㣩þ㛴ùዉòᅒÿ㞂C㬐µ㶶ñㄸå㼺i㙚xᚴm㛋Ëἷëစ㦁㤂㕟㽛ᕴ㘰㼔ጏ㼴㕐㖯
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.inmobi.media.G3.a(this.f22498hKqkFVOX, view);
            }
        };
        int i = (int) (50 * f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        layoutParams.addRule(11);
        return AbstractC1393wn.m21734zyhKqkFVOX(onClickListener, layoutParams);
    }

    public static final void a(G3 g3, View view) {
        try {
            g3.a.n();
        } catch (Exception e) {
            e.getMessage();
            Xb.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }
}
