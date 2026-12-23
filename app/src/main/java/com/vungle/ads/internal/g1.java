package com.vungle.ads.internal;

import android.content.Context;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.model.i3;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 extends b1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(Context context) {
        super(context);
        N.m18278jtfZsNJMlC(context, "context");
    }

    @Override // com.vungle.ads.internal.s
    public final boolean a(i3 i3Var) {
        N.m18278jtfZsNJMlC(i3Var, "placement");
        return i3Var.g() || i3Var.d();
    }
}
