package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Og extends AbstractC3098so {
    public final AdConfig.ViewabilityConfig l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Og(AdConfig.ViewabilityConfig viewabilityConfig, byte b, InterfaceC3213x9 interfaceC3213x9) {
        super(new WeakHashMap(10), new Handler(Looper.getMainLooper()), b, interfaceC3213x9);
        C3159v7 c3159v7 = C3237y7.k;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3159v7, "visibilityChecker");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3159v7, "visibilityChecker");
        this.l = viewabilityConfig;
    }

    @Override // com.inmobi.media.AbstractC3098so
    public final void d() {
        toString();
        if (this.k || this.g.get()) {
            return;
        }
        this.k = true;
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C3072ro(this, null), 3, null);
    }
}
