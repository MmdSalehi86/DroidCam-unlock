package com.vungle.ads.internal.signals;

import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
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
import com.dev47apps.obsdroidcam.vIEcrQTnpu;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements FVOXoBRS {
    public static final k a;
    public static final /* synthetic */ C1337vc b;

    static {
        k kVar = new k();
        a = kVar;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.signals.SignaledAd", kVar, 5);
        c1337vc.m21650DjtfZs("500", true);
        c1337vc.m21650DjtfZs("109", false);
        c1337vc.m21650DjtfZs("107", true);
        c1337vc.m21650DjtfZs("110", true);
        c1337vc.m21650DjtfZs("108", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        Ak ak = Ak.f16505zyhKqkFVOX;
        S1 s1M22610DjtfZsNJMl = vIEcrQTnpu.m22610DjtfZsNJMl(ak);
        S1 s1M22610DjtfZsNJMl2 = vIEcrQTnpu.m22610DjtfZsNJMl(ak);
        U3 u3 = U3.f17845zyhKqkFVOX;
        return new S1[]{s1M22610DjtfZsNJMl, u3, s1M22610DjtfZsNJMl2, u3, C1496z.f20386zyhKqkFVOX};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        long jMo17344VOXoBRSAa;
        long jMo17344VOXoBRSAa2;
        int iMo17364LdHgwGPDjtfZsNJM;
        Object objMo17346RSAaY;
        int i;
        Object objMo17346RSAaY2;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        int i2 = 3;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            Ak ak = Ak.f16505zyhKqkFVOX;
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, ak, null);
            long jMo17344VOXoBRSAa3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17344VOXoBRSAa(c1337vc, 1);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, ak, null);
            long jMo17344VOXoBRSAa4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17344VOXoBRSAa(c1337vc, 3);
            i = 31;
            iMo17364LdHgwGPDjtfZsNJM = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17364LdHgwGPDjtfZsNJM(c1337vc, 4);
            jMo17344VOXoBRSAa2 = jMo17344VOXoBRSAa3;
            jMo17344VOXoBRSAa = jMo17344VOXoBRSAa4;
        } else {
            jMo17344VOXoBRSAa = 0;
            boolean z = true;
            int iMo17364LdHgwGPDjtfZsNJM2 = 0;
            Object objMo17346RSAaY3 = null;
            Object objMo17346RSAaY4 = null;
            jMo17344VOXoBRSAa2 = 0;
            int i3 = 0;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, Ak.f16505zyhKqkFVOX, objMo17346RSAaY4);
                    i3 |= 1;
                } else if (iMo17986DjtfZsNJMl == 1) {
                    jMo17344VOXoBRSAa2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17344VOXoBRSAa(c1337vc, 1);
                    i3 |= 2;
                } else if (iMo17986DjtfZsNJMl == 2) {
                    objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, Ak.f16505zyhKqkFVOX, objMo17346RSAaY3);
                    i3 |= 4;
                } else if (iMo17986DjtfZsNJMl == i2) {
                    jMo17344VOXoBRSAa = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17344VOXoBRSAa(c1337vc, i2);
                    i3 |= 8;
                } else {
                    if (iMo17986DjtfZsNJMl != 4) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    iMo17364LdHgwGPDjtfZsNJM2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17364LdHgwGPDjtfZsNJM(c1337vc, 4);
                    i3 |= 16;
                }
                i2 = 3;
            }
            Object obj = objMo17346RSAaY3;
            iMo17364LdHgwGPDjtfZsNJM = iMo17364LdHgwGPDjtfZsNJM2;
            objMo17346RSAaY = obj;
            i = i3;
            objMo17346RSAaY2 = objMo17346RSAaY4;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new m(i, (String) objMo17346RSAaY2, jMo17344VOXoBRSAa2, (String) objMo17346RSAaY, jMo17344VOXoBRSAa, iMo17364LdHgwGPDjtfZsNJM);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        m mVar = (m) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(mVar, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        m.a(mVar, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
