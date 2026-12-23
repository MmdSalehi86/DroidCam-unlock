package com.inmobi.media;

import android.graphics.Rect;

/* JADX INFO: renamed from: com.inmobi.media.ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2891ko implements InterfaceC2969no {
    public final C2865jo a;
    public final C3275zj b;

    public C2891ko(C2865jo c2865jo, C3275zj c3275zj) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2865jo, "visibilityConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3275zj, "simpleViewHolder");
        this.a = c2865jo;
        this.b = c3275zj;
    }

    @Override // com.inmobi.media.InterfaceC2969no
    public final EnumC2943mo a() {
        C3002p5 c3002p5 = this.b.a;
        Rect rect = new Rect();
        if (!c3002p5.getGlobalVisibleRect(rect)) {
            return EnumC2943mo.HIDDEN;
        }
        C2865jo c2865jo = this.a;
        return (AbstractC3150uo.a(c3002p5, rect, c2865jo.a, c2865jo.b) && AbstractC3150uo.a(c3002p5, rect, this.a.a, this.b.b)) ? EnumC2943mo.VISIBLE : EnumC2943mo.HIDDEN;
    }
}
