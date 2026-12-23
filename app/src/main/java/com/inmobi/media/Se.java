package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1478yi;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.jtfZsNJMl;
import com.inmobi.media.ads.nativeAd.MediaView;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class Se {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final Tn b;
    public final Pe c;
    public final AtomicBoolean d;
    public final ArrayList e;

    public Se(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, Tn tn) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tn, "viewabilityModel");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = tn;
        this.d = new AtomicBoolean(false);
        this.e = new ArrayList();
        Te te = new Te(new Vn(tn.a, tn.c), new Vn(tn.b, tn.d));
        ViewGroup parentView = tn.e.a.getParentView();
        ImageView iconView = tn.e.a.getIconView();
        C2858jh c2858jh = tn.e;
        MediaView mediaView = c2858jh.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2858jh, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        MediaView mediaView2 = c2858jh.b;
        if (mediaView2 != null) {
            linkedHashSet.add(mediaView2);
        }
        View view = c2858jh.c;
        if (view != null) {
            linkedHashSet.add(view);
        }
        View ctaView = c2858jh.a.getCtaView();
        if (ctaView != null) {
            linkedHashSet.add(ctaView);
        }
        ImageView iconView2 = c2858jh.a.getIconView();
        if (iconView2 != null) {
            linkedHashSet.add(iconView2);
        }
        View titleView = c2858jh.a.getTitleView();
        if (titleView != null) {
            linkedHashSet.add(titleView);
        }
        View descriptionView = c2858jh.a.getDescriptionView();
        if (descriptionView != null) {
            linkedHashSet.add(descriptionView);
        }
        View ratingView = c2858jh.a.getRatingView();
        if (ratingView != null) {
            linkedHashSet.add(ratingView);
        }
        View advertiserView = c2858jh.a.getAdvertiserView();
        if (advertiserView != null) {
            linkedHashSet.add(advertiserView);
        }
        linkedHashSet.addAll(c2858jh.a.getExtraViews$media_release());
        this.c = new Pe(parentView, iconView, mediaView, AbstractC2183aYbLdHgw.m25145EcrQTnpuW(linkedHashSet), te);
    }

    public static final com.dev47apps.obsdroidcam.Ho b(Se se, boolean z) {
        se.c.e.b.b = z;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a() {
        if (this.d.getAndSet(true)) {
            return;
        }
        ViewGroup parentView = this.b.e.a.getParentView();
        a(this.b.e.a.getIconView(), parentView, this.b.a, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.gh
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Se.a(this.f19067hKqkFVOX, ((Boolean) obj).booleanValue());
            }
        });
        Tn tn = this.b;
        a(tn.e.b, parentView, tn.b, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.hh
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Se.b(this.f19137hKqkFVOX, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void b() {
        int i = 0;
        if (this.d.getAndSet(false)) {
            ArrayList arrayList = this.e;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "<this>");
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                P6.a((InterfaceC0912m0) obj);
            }
            arrayList.clear();
            this.e.clear();
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Se se, boolean z) {
        se.c.e.a.b = z;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(View view, ViewGroup viewGroup, boolean z, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        if (view == null || !z) {
            return;
        }
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = this.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewGroup, "parentView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        this.e.add(AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.a, null, null, new Re(jtfZsNJMl.m22696xm(jtfZsNJMl.m22682EcrQTnpuWeU(jtfZsNJMl.m22690ixm(new Sn(view, viewGroup, null)), C2350wGPDjtfZsNJMl.m25590ixm()), interfaceC2206gwGPDjtfZsNJM, InterfaceC1478yi.f20361zyhKqkFVOX.m21964EcrQTnpuWeUzy(), Boolean.valueOf(Un.b(view, viewGroup))), null, interfaceC1907DjtfZs), 3, null));
    }
}
