package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.FVOXoBRS;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC1660Cixm;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.InterfaceC2499zyhKqkFVOX;
import com.dev47apps.obsdroidcam.Jo;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.U3;
import com.dev47apps.obsdroidcam.puWeUzyh;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements FVOXoBRS {
    public static final e1 a;
    public static final /* synthetic */ C1337vc b;

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        Ak ak = Ak.f16505zyhKqkFVOX;
        return new S1[]{ak, ak, U3.f17845zyhKqkFVOX, ak};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        String strMo17341lCixm;
        String strMo17341lCixm2;
        int i;
        String str;
        long j;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            strMo17341lCixm = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 0);
            String strMo17341lCixm3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 1);
            long jMo17344VOXoBRSAa = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17344VOXoBRSAa(c1337vc, 2);
            strMo17341lCixm2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 3);
            i = 15;
            str = strMo17341lCixm3;
            j = jMo17344VOXoBRSAa;
        } else {
            strMo17341lCixm = null;
            String strMo17341lCixm4 = null;
            boolean z = true;
            long jMo17344VOXoBRSAa2 = 0;
            String strMo17341lCixm5 = null;
            int i2 = 0;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    strMo17341lCixm = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 0);
                    i2 |= 1;
                } else if (iMo17986DjtfZsNJMl == 1) {
                    strMo17341lCixm4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 1);
                    i2 |= 2;
                } else if (iMo17986DjtfZsNJMl == 2) {
                    jMo17344VOXoBRSAa2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17344VOXoBRSAa(c1337vc, 2);
                    i2 |= 4;
                } else {
                    if (iMo17986DjtfZsNJMl != 3) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    strMo17341lCixm5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 3);
                    i2 |= 8;
                }
            }
            strMo17341lCixm2 = strMo17341lCixm5;
            i = i2;
            str = strMo17341lCixm4;
            j = jMo17344VOXoBRSAa2;
        }
        String str2 = strMo17341lCixm;
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new g1(i, str2, str, j, strMo17341lCixm2);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        g1 g1Var = (g1) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(g1Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        g1.a(g1Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }

    static {
        e1 e1Var = new e1();
        a = e1Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.CommonRequestBody.GDPR", e1Var, 4);
        c1337vc.m21650DjtfZs("consent_status", false);
        c1337vc.m21650DjtfZs("consent_source", false);
        c1337vc.m21650DjtfZs("consent_timestamp", false);
        c1337vc.m21650DjtfZs(xBrkh.wZtQqKmZTdiFi, false);
        b = c1337vc;
    }
}
