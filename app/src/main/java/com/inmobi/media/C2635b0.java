package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0399af;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2635b0 {
    public final WeakReference a;
    public final String b;
    public final boolean c;
    public final AtomicBoolean d;
    public final String e;
    public C3239y9 f;

    public C2635b0(WeakReference weakReference, String str, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(weakReference, "adUnitEventListener");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "adtype");
        this.a = weakReference;
        this.b = str;
        this.c = z;
        this.d = new AtomicBoolean(false);
        this.e = String.valueOf(AbstractC0399af.m19654EcrQTnpuWeUzy(C2635b0.class).mo17399RSAaYb());
    }

    public final void a(Fk fk) {
        Xh xh;
        Gk gk;
        AtomicBoolean atomicBoolean;
        if (!this.d.getAndSet(true)) {
            C2938mj c2938mj = C2938mj.a;
            String str = this.b;
            Boolean boolValueOf = Boolean.valueOf(this.c);
            c2938mj.getClass();
            C2938mj.a(str, boolValueOf);
            AbstractC2791h1 abstractC2791h1 = (AbstractC2791h1) this.a.get();
            if (abstractC2791h1 != null) {
                abstractC2791h1.a(fk);
            } else if (fk != null) {
                fk.b();
            }
            C3239y9 c3239y9 = this.f;
            if (c3239y9 != null) {
                c3239y9.a(this.e, "==== CHECKPOINT REACHED - IMPRESSION FIRED ====");
            }
            C3239y9 c3239y10 = this.f;
            if (c3239y10 == null || (xh = c3239y10.a) == null) {
                return;
            }
            xh.a();
            return;
        }
        C3239y9 c3239y11 = this.f;
        if (c3239y11 != null) {
            c3239y11.c(this.e, "skipping as Impression is already Called");
        }
        if (fk != null) {
            C3075s1 c3075s1 = fk.a;
            if (c3075s1 == null || (gk = c3075s1.b) == null || (atomicBoolean = gk.a) == null || !atomicBoolean.getAndSet(true)) {
                LinkedHashMap linkedHashMapA = fk.a();
                linkedHashMapA.put("networkType", F5.g());
                linkedHashMapA.put("errorCode", (short) 2179);
                String str2 = fk.d;
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMapA.put("impressionId", str2);
                C3172vk c3172vk = C3172vk.a;
                C3172vk.b("AdImpressionSuccessful", linkedHashMapA, EnumC3276zk.SDK);
            }
        }
    }
}
