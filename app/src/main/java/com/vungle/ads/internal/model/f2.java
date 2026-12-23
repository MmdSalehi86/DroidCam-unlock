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
import com.dev47apps.obsdroidcam.puWeUzyh;
import com.dev47apps.obsdroidcam.vIEcrQTnpu;

/* JADX INFO: loaded from: classes3.dex */
public final class f2 implements FVOXoBRS {
    public static final f2 a;
    public static final /* synthetic */ C1337vc b;

    static {
        f2 f2Var = new f2();
        a = f2Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.ConfigPayload.Endpoints", f2Var, 5);
        c1337vc.m21650DjtfZs("ads", true);
        c1337vc.m21650DjtfZs("ri", true);
        c1337vc.m21650DjtfZs("error_logs", true);
        c1337vc.m21650DjtfZs("metrics", true);
        c1337vc.m21650DjtfZs("csb", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        Ak ak = Ak.f16505zyhKqkFVOX;
        return new S1[]{vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        Object objMo17346RSAaY;
        int i;
        Object objMo17346RSAaY2;
        Object objMo17346RSAaY3;
        Object objMo17346RSAaY4;
        Object objMo17346RSAaY5;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        Object objMo17346RSAaY6 = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            Ak ak = Ak.f16505zyhKqkFVOX;
            objMo17346RSAaY5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, ak, null);
            objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, ak, null);
            Object objMo17346RSAaY7 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, ak, null);
            objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, ak, null);
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, ak, null);
            objMo17346RSAaY = objMo17346RSAaY7;
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objMo17346RSAaY8 = null;
            objMo17346RSAaY = null;
            Object objMo17346RSAaY9 = null;
            Object objMo17346RSAaY10 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    objMo17346RSAaY10 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, Ak.f16505zyhKqkFVOX, objMo17346RSAaY10);
                    i2 |= 1;
                } else if (iMo17986DjtfZsNJMl == 1) {
                    objMo17346RSAaY9 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, Ak.f16505zyhKqkFVOX, objMo17346RSAaY9);
                    i2 |= 2;
                } else if (iMo17986DjtfZsNJMl == 2) {
                    objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, Ak.f16505zyhKqkFVOX, objMo17346RSAaY);
                    i2 |= 4;
                } else if (iMo17986DjtfZsNJMl == 3) {
                    objMo17346RSAaY8 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, Ak.f16505zyhKqkFVOX, objMo17346RSAaY8);
                    i2 |= 8;
                } else {
                    if (iMo17986DjtfZsNJMl != 4) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    objMo17346RSAaY6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, Ak.f16505zyhKqkFVOX, objMo17346RSAaY6);
                    i2 |= 16;
                }
            }
            i = i2;
            objMo17346RSAaY2 = objMo17346RSAaY6;
            objMo17346RSAaY3 = objMo17346RSAaY8;
            objMo17346RSAaY4 = objMo17346RSAaY9;
            objMo17346RSAaY5 = objMo17346RSAaY10;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new h2(i, (String) objMo17346RSAaY5, (String) objMo17346RSAaY4, (String) objMo17346RSAaY, (String) objMo17346RSAaY3, (String) objMo17346RSAaY2);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        h2 h2Var = (h2) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(h2Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        h2.a(h2Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
