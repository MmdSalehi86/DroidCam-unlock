package com.vungle.ads.internal.model;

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
import com.dev47apps.obsdroidcam.puWeUzyh;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements FVOXoBRS {
    public static final r0 a;
    public static final /* synthetic */ C1337vc b;

    static {
        r0 r0Var = new r0();
        a = r0Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.CommonRequestBody.AdSizeParam", r0Var, 2);
        c1337vc.m21650DjtfZs("w", false);
        c1337vc.m21650DjtfZs("h", false);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        C1496z c1496z = C1496z.f20386zyhKqkFVOX;
        return new S1[]{c1496z, c1496z};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        int iMo17364LdHgwGPDjtfZsNJM;
        int iMo17364LdHgwGPDjtfZsNJM2;
        int i;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            iMo17364LdHgwGPDjtfZsNJM = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17364LdHgwGPDjtfZsNJM(c1337vc, 0);
            iMo17364LdHgwGPDjtfZsNJM2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17364LdHgwGPDjtfZsNJM(c1337vc, 1);
            i = 3;
        } else {
            boolean z = true;
            iMo17364LdHgwGPDjtfZsNJM = 0;
            int iMo17364LdHgwGPDjtfZsNJM3 = 0;
            int i2 = 0;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    iMo17364LdHgwGPDjtfZsNJM = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17364LdHgwGPDjtfZsNJM(c1337vc, 0);
                    i2 |= 1;
                } else {
                    if (iMo17986DjtfZsNJMl != 1) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    iMo17364LdHgwGPDjtfZsNJM3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17364LdHgwGPDjtfZsNJM(c1337vc, 1);
                    i2 |= 2;
                }
            }
            iMo17364LdHgwGPDjtfZsNJM2 = iMo17364LdHgwGPDjtfZsNJM3;
            i = i2;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new t0(i, iMo17364LdHgwGPDjtfZsNJM, iMo17364LdHgwGPDjtfZsNJM2);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        t0 t0Var = (t0) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(t0Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        t0.a(t0Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
