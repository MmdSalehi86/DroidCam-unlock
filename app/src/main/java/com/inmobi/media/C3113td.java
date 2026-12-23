package com.inmobi.media;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.nativeAd.MediaView;

/* JADX INFO: renamed from: com.inmobi.media.td, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3113td implements InterfaceC2969no {
    public final C2865jo a;
    public final Pe b;

    public C3113td(C2865jo c2865jo, Pe pe) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2865jo, "viewableConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(pe, "nativeViewabilityViewHolder");
        this.a = c2865jo;
        this.b = pe;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    @Override // com.inmobi.media.InterfaceC2969no
    public final EnumC2943mo a() {
        boolean z;
        boolean z2;
        C2865jo c2865jo;
        ViewGroup viewGroup = this.b.a;
        Rect rect = new Rect();
        if (!viewGroup.getGlobalVisibleRect(rect)) {
            return EnumC2943mo.HIDDEN;
        }
        Pe pe = this.b;
        Te te = pe.e;
        if (te.b.a || te.a.a) {
            Vn vn = te.a;
            ImageView imageView = pe.b;
            if (vn.a) {
                if ((imageView == null || !vn.b) ? false : AbstractC3150uo.a(imageView, vn.c)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                c2865jo = this.a;
                if (AbstractC3150uo.a(viewGroup, rect, c2865jo.a, c2865jo.b)) {
                    return EnumC2943mo.VISIBLE;
                }
            } else {
                Vn vn2 = te.b;
                MediaView mediaView = this.b.c;
                if (vn2.a) {
                    z2 = (mediaView == null || !vn2.b) ? false : AbstractC3150uo.a(mediaView, vn2.c);
                }
                if (z2) {
                    c2865jo = this.a;
                    if (AbstractC3150uo.a(viewGroup, rect, c2865jo.a, c2865jo.b) && AbstractC3150uo.a(viewGroup, rect, this.a.a, this.b.d)) {
                        return EnumC2943mo.VISIBLE;
                    }
                }
            }
        } else {
            c2865jo = this.a;
            if (AbstractC3150uo.a(viewGroup, rect, c2865jo.a, c2865jo.b)) {
                return EnumC2943mo.VISIBLE;
            }
        }
        return EnumC2943mo.HIDDEN;
    }
}
