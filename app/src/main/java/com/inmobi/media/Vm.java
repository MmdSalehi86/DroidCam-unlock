package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Vm {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Ol ol, double d, EnumC2702df enumC2702df, int i, AdConfig.VastVideoConfig vastVideoConfig, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Pm pm;
        double d2;
        if (abstractC1771ixm instanceof Pm) {
            pm = (Pm) abstractC1771ixm;
            int i2 = pm.e;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                pm.e = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                pm = new Pm(abstractC1771ixm);
            }
        } else {
            pm = new Pm(abstractC1771ixm);
        }
        Object objA = pm.d;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = pm.e;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            pm.a = ol;
            pm.b = enumC2702df;
            pm.c = i;
            pm.e = 1;
            objA = a(ol, d, vastVideoConfig, pm);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = pm.c;
            enumC2702df = pm.b;
            ol = pm.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        double dDoubleValue = ((Number) objA).doubleValue();
        if (dDoubleValue == Double.MAX_VALUE) {
            return AbstractC2253ZsNJMlC.m25397EcrQTnpuWeUzy(Double.MAX_VALUE);
        }
        double dAbs = Math.abs((ol.a * ol.b) - i);
        int iOrdinal = enumC2702df.ordinal();
        if (iOrdinal != 2) {
            d2 = iOrdinal != 3 ? 0.5d : 1.5d;
        } else {
            d2 = 1.0d;
        }
        return AbstractC2253ZsNJMlC.m25397EcrQTnpuWeUzy((dAbs * d2) / Math.exp(dDoubleValue / 3.145728E7d));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Ol ol, double d, AdConfig.VastVideoConfig vastVideoConfig, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Qm qm;
        double dDoubleValue;
        if (abstractC1771ixm instanceof Qm) {
            qm = (Qm) abstractC1771ixm;
            int i = qm.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                qm.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                qm = new Qm(abstractC1771ixm);
            }
        } else {
            qm = new Qm(abstractC1771ixm);
        }
        Object objA = qm.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = qm.c;
        double d2 = Double.MAX_VALUE;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            dDoubleValue = ((double) ol.d) * d;
            if (dDoubleValue <= 0.0d && !vastVideoConfig.getBitRate().getFetchFromHead()) {
                return AbstractC2253ZsNJMlC.m25397EcrQTnpuWeUzy(Double.MAX_VALUE);
            }
            if (dDoubleValue <= 0.0d) {
                qm.a = vastVideoConfig;
                qm.c = 1;
                objA = a(ol, vastVideoConfig, qm);
                if (objA == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            if (dDoubleValue > 0.0d && dDoubleValue <= vastVideoConfig.getVastMaxAssetSize()) {
                d2 = dDoubleValue;
            }
            return AbstractC2253ZsNJMlC.m25397EcrQTnpuWeUzy(d2);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        vastVideoConfig = qm.a;
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        dDoubleValue = ((Number) objA).doubleValue();
        if (dDoubleValue > 0.0d) {
            d2 = dDoubleValue;
        }
        return AbstractC2253ZsNJMlC.m25397EcrQTnpuWeUzy(d2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Ol ol, AdConfig.VastVideoConfig vastVideoConfig, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Rm rm;
        InterfaceC2650bf interfaceC2650bf;
        if (abstractC1771ixm instanceof Rm) {
            rm = (Rm) abstractC1771ixm;
            int i = rm.b;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                rm.b = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                rm = new Rm(abstractC1771ixm);
            }
        } else {
            rm = new Rm(abstractC1771ixm);
        }
        Object objA = rm.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = rm.b;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                Ye ye = new Ye(ol.c, new Ok(vastVideoConfig.getBitRate().getHeaderTimeout(), vastVideoConfig.getBitRate().getHeaderTimeout(), vastVideoConfig.getBitRate().getHeaderTimeout()));
                F9 f9 = (F9) Ve.c.getValue();
                rm.b = 1;
                objA = f9.a.a(ye, rm);
                if (objA == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            }
            interfaceC2650bf = (InterfaceC2650bf) objA;
        } catch (Exception unused) {
            interfaceC2650bf = null;
        }
        if (interfaceC2650bf != null && interfaceC2650bf.c() == 200) {
            return AbstractC2253ZsNJMlC.m25397EcrQTnpuWeUzy(interfaceC2650bf.b().c);
        }
        return AbstractC2253ZsNJMlC.m25397EcrQTnpuWeUzy(Double.MAX_VALUE);
    }
}
