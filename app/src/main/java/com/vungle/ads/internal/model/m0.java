package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.C1805ixm;
import com.dev47apps.obsdroidcam.FVOXoBRS;
import com.dev47apps.obsdroidcam.InterfaceC0213Eh;
import com.dev47apps.obsdroidcam.InterfaceC1660Cixm;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.InterfaceC2499zyhKqkFVOX;
import com.dev47apps.obsdroidcam.Jo;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.puWeUzyh;
import com.dev47apps.obsdroidcam.vIEcrQTnpu;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 implements FVOXoBRS {
    public static final m0 a;
    public static final /* synthetic */ C1337vc b;

    static {
        m0 m0Var = new m0();
        a = m0Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.BidPayload", m0Var, 4);
        c1337vc.m21650DjtfZs("version", true);
        c1337vc.m21650DjtfZs("adunit", true);
        c1337vc.m21650DjtfZs("impression", true);
        c1337vc.m21650DjtfZs("ad", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        S1 s1M22610DjtfZsNJMl = vIEcrQTnpu.m22610DjtfZsNJMl(C1496z.f20386zyhKqkFVOX);
        Ak ak = Ak.f16505zyhKqkFVOX;
        return new S1[]{s1M22610DjtfZsNJMl, vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(new C1805ixm(ak)), vIEcrQTnpu.m22610DjtfZsNJMl(c.a)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        Object objMo17346RSAaY;
        Object objMo17346RSAaY2;
        Object objMo17346RSAaY3;
        int i;
        Object objMo17346RSAaY4;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        Object objMo17346RSAaY5 = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, C1496z.f20386zyhKqkFVOX, null);
            Ak ak = Ak.f16505zyhKqkFVOX;
            objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, ak, null);
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, new C1805ixm(ak), null);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, c.a, null);
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objMo17346RSAaY6 = null;
            Object objMo17346RSAaY7 = null;
            Object objMo17346RSAaY8 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    objMo17346RSAaY8 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, C1496z.f20386zyhKqkFVOX, objMo17346RSAaY8);
                    i2 |= 1;
                } else if (iMo17986DjtfZsNJMl == 1) {
                    objMo17346RSAaY7 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, Ak.f16505zyhKqkFVOX, objMo17346RSAaY7);
                    i2 |= 2;
                } else if (iMo17986DjtfZsNJMl == 2) {
                    objMo17346RSAaY6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, new C1805ixm(Ak.f16505zyhKqkFVOX), objMo17346RSAaY6);
                    i2 |= 4;
                } else {
                    if (iMo17986DjtfZsNJMl != 3) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    objMo17346RSAaY5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, c.a, objMo17346RSAaY5);
                    i2 |= 8;
                }
            }
            objMo17346RSAaY = objMo17346RSAaY5;
            objMo17346RSAaY2 = objMo17346RSAaY6;
            objMo17346RSAaY3 = objMo17346RSAaY7;
            i = i2;
            objMo17346RSAaY4 = objMo17346RSAaY8;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new p0(i, (Integer) objMo17346RSAaY4, (String) objMo17346RSAaY3, (List) objMo17346RSAaY2, (h0) objMo17346RSAaY);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        p0 p0Var = (p0) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(p0Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        p0.a(p0Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
