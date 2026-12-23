package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class B0 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final HashMap c = new HashMap();
    public final A0 d = new A0(this);

    public B0() {
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ႻO㳖Õ㘇ØᝬXᄂÞ㠐öᵺÒ㑟äᄛo㧗Bᢔíⵆü
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.B0.a(this.f20486hKqkFVOX);
            }
        };
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public static final void a(B0 b0) {
        I0 i0 = (I0) F0.a.getValue();
        A0 a0 = b0.d;
        i0.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(a0, "listener");
        i0.b = new WeakReference(a0);
    }

    public static final com.dev47apps.obsdroidcam.Ho b(B0 b0) {
        b0.a.set(true);
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C3256z0(b0, (AdConfig) AbstractC2768g4.a.a(AdConfig.class), null), 3, null);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a() {
        AbstractC2686d.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ᓡÎ㦻Ôᔮý㿋R㛔SㄞAᖙÑ㴎aゼêᏹã㟢æ㹫YᐫÐₘbᶫÓ㳣Lᶼd㭁H㞶ì
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.B0.b(this.f20867hKqkFVOX);
            }
        });
    }

    public static void a(AdQualityResult adQualityResult) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityResult, "result");
        try {
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C3230y0(adQualityResult, null), 1, null);
            if (adQualityResult.getImageLocation().length() == 0) {
                return;
            }
            new File(adQualityResult.getImageLocation()).delete();
        } catch (Exception unused) {
        }
    }
}
