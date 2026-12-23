package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class Df {
    public static final Df a = new Df();
    public static final AtomicInteger b = new AtomicInteger(0);
    public static Gf c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3271zf c3271zf;
        AdConfig.OmidConfig omidConfig;
        Context context;
        if (abstractC1771ixm instanceof C3271zf) {
            c3271zf = (C3271zf) abstractC1771ixm;
            int i = c3271zf.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3271zf.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3271zf = new C3271zf(this, abstractC1771ixm);
            }
        } else {
            c3271zf = new C3271zf(this, abstractC1771ixm);
        }
        Object obj = c3271zf.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3271zf.e;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
            AdConfig.OmidConfig omidConfig2 = ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getViewability().getOmidConfig();
            Context context2 = AbstractC2757fj.a;
            if (context2 == null) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            c3271zf.a = omidConfig2;
            c3271zf.b = context2;
            c3271zf.e = 1;
            Object objA = a(context2, omidConfig2, c3271zf);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            omidConfig = omidConfig2;
            obj = objA;
            context = context2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = c3271zf.b;
            omidConfig = c3271zf.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        b.set(2);
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new Af(omidConfig, context, null), 3, null);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, AdConfig.OmidConfig omidConfig, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Cf cf;
        if (abstractC1771ixm instanceof Cf) {
            cf = (Cf) abstractC1771ixm;
            int i = cf.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                cf.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                cf = new Cf(this, abstractC1771ixm);
            }
        } else {
            cf = new Cf(this, abstractC1771ixm);
        }
        Object objM23873qkFVOXoBRSAaY = cf.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = cf.c;
        boolean z = true;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            AtomicInteger atomicInteger = b;
            if (atomicInteger.get() != 1 && atomicInteger.get() != 2) {
                Gf gf = c;
                if (gf == null) {
                    gf = new Gf(context);
                    c = gf;
                }
                cf.c = 1;
                objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy(), new Ef(gf, omidConfig, null), cf);
                if (objM23873qkFVOXoBRSAaY == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
        if (((Boolean) objM23873qkFVOXoBRSAaY).booleanValue()) {
            z = false;
        }
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(z);
    }
}
