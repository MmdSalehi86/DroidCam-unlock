package com.inmobi.media;

import android.view.View;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.media.C2910lh;

/* JADX INFO: renamed from: com.inmobi.media.lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2910lh {
    public static void a(C2858jh c2858jh, final InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2858jh, "publisherNativeViewData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onClick");
        c2858jh.a.getParentView().setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.ty
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2910lh.a(interfaceC1907DjtfZs, view);
            }
        });
        View titleView = c2858jh.a.getTitleView();
        if (titleView != null) {
            titleView.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.uy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2910lh.b(interfaceC1907DjtfZs, view);
                }
            });
        }
        View descriptionView = c2858jh.a.getDescriptionView();
        if (descriptionView != null) {
            descriptionView.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.vy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2910lh.c(interfaceC1907DjtfZs, view);
                }
            });
        }
        ImageView iconView = c2858jh.a.getIconView();
        if (iconView != null) {
            iconView.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.wy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2910lh.d(interfaceC1907DjtfZs, view);
                }
            });
        }
        View ctaView = c2858jh.a.getCtaView();
        if (ctaView != null) {
            ctaView.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.xy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2910lh.e(interfaceC1907DjtfZs, view);
                }
            });
        }
        View advertiserView = c2858jh.a.getAdvertiserView();
        if (advertiserView != null) {
            advertiserView.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.yy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2910lh.f(interfaceC1907DjtfZs, view);
                }
            });
        }
        View ratingView = c2858jh.a.getRatingView();
        if (ratingView != null) {
            ratingView.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.zy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C2910lh.g(interfaceC1907DjtfZs, view);
                }
            });
        }
        View view = c2858jh.c;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.Ay
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2910lh.h(interfaceC1907DjtfZs, view2);
                }
            });
        }
    }

    public static final void b(InterfaceC1907DjtfZs interfaceC1907DjtfZs, View view) {
        interfaceC1907DjtfZs.invoke((short) 3);
    }

    public static final void c(InterfaceC1907DjtfZs interfaceC1907DjtfZs, View view) {
        interfaceC1907DjtfZs.invoke((short) 4);
    }

    public static final void d(InterfaceC1907DjtfZs interfaceC1907DjtfZs, View view) {
        interfaceC1907DjtfZs.invoke((short) 5);
    }

    public static final void e(InterfaceC1907DjtfZs interfaceC1907DjtfZs, View view) {
        interfaceC1907DjtfZs.invoke((short) 6);
    }

    public static final void f(InterfaceC1907DjtfZs interfaceC1907DjtfZs, View view) {
        interfaceC1907DjtfZs.invoke((short) 9);
    }

    public static final void g(InterfaceC1907DjtfZs interfaceC1907DjtfZs, View view) {
        interfaceC1907DjtfZs.invoke((short) 8);
    }

    public static final void h(InterfaceC1907DjtfZs interfaceC1907DjtfZs, View view) {
        interfaceC1907DjtfZs.invoke((short) 7);
    }

    public static final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs, View view) {
        interfaceC1907DjtfZs.invoke((short) 2);
    }
}
