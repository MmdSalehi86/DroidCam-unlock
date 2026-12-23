package com.inmobi.media;

import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.SignalsConfig;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2836il {
    public static final C2836il a = new C2836il();
    public static final Hh b = new Hh();
    public static final LinkedHashSet c = new LinkedHashSet();
    public static InterfaceC2437x288c8471 d;
    public static C2914ll e;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (a((com.dev47apps.obsdroidcam.vIEcrQTn) r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2733el c2733el;
        if (abstractC1771ixm instanceof C2733el) {
            c2733el = (C2733el) abstractC1771ixm;
            int i = c2733el.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2733el.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2733el = new C2733el(this, abstractC1771ixm);
            }
        } else {
            c2733el = new C2733el(this, abstractC1771ixm);
        }
        Object obj = c2733el.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2733el.c;
        if (i2 != 0) {
            if (i2 == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Hh hh = b;
        C2759fl c2759fl = new C2759fl(null);
        c2733el.c = 1;
        if (N3.a(hh, c2759fl, c2733el) != objM18390jtfZsNJMlC) {
        }
        return objM18390jtfZsNJMlC;
        c2733el.c = 2;
    }

    public static Object a(vIEcrQTn viecrqtn) {
        Hh hh = AbstractC3223xj.a;
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, heJnkK.PehtvfeMhiasLZX);
        SignalsConfig.UnifiedIdServiceConfig unifiedIdServiceConfig = ((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getUnifiedIdServiceConfig();
        unifiedIdServiceConfig.getUrl();
        Object objA = N3.a(b, new C2785gl(unifiedIdServiceConfig, null), viecrqtn);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static Object a(InMobiUnifiedIdInterface inMobiUnifiedIdInterface, vIEcrQTn viecrqtn) {
        if (inMobiUnifiedIdInterface != null) {
            AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(c.add(inMobiUnifiedIdInterface));
        }
        if (b.b.get() != null) {
            Objects.toString(inMobiUnifiedIdInterface);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        Object objA = a(viecrqtn);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
