package com.inmobi.media;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.nativeAd.MediaView;

/* JADX INFO: loaded from: classes3.dex */
public final class Td implements InterfaceC2969no {
    public final C2865jo a;
    public final Pe b;

    public Td(C2865jo c2865jo, Pe pe) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2865jo, "viewableConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(pe, "nativeViewabilityViewHolder");
        this.a = c2865jo;
        this.b = pe;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    @Override // com.inmobi.media.InterfaceC2969no
    public final EnumC2943mo a() {
        boolean zA;
        boolean z;
        ViewGroup viewGroup = this.b.a;
        Rect rect = new Rect();
        if (!viewGroup.getGlobalVisibleRect(rect)) {
            return EnumC2943mo.HIDDEN;
        }
        Pe pe = this.b;
        Te te = pe.e;
        Vn vn = te.b;
        if (vn.a) {
            MediaView mediaView = pe.c;
            if (mediaView == null || !vn.b) {
                zA = false;
            } else {
                zA = AbstractC3150uo.a(mediaView, vn.c);
            }
        } else {
            Vn vn2 = te.a;
            if (vn2.a) {
                ImageView imageView = pe.b;
                if (imageView == null || !vn2.b) {
                    zA = false;
                } else {
                    zA = AbstractC3150uo.a(imageView, vn2.c);
                }
            } else {
                zA = true;
            }
        }
        if (zA) {
            C2865jo c2865jo = this.a;
            z = AbstractC3150uo.a(viewGroup, rect, c2865jo.a, c2865jo.b) && AbstractC3150uo.a(viewGroup, rect, this.a.a, this.b.d);
        }
        return z ? EnumC2943mo.VISIBLE : EnumC2943mo.HIDDEN;
    }
}
