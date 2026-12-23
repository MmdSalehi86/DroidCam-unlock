package com.vungle.ads.internal.model;

import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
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
public final class q0 implements FVOXoBRS {
    public static final q0 a;
    public static final /* synthetic */ C1337vc b;

    static {
        q0 q0Var = new q0();
        a = q0Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.CommonRequestBody", q0Var, 5);
        c1337vc.m21650DjtfZs("device", false);
        c1337vc.m21650DjtfZs("app", true);
        c1337vc.m21650DjtfZs("user", true);
        c1337vc.m21650DjtfZs("ext", true);
        c1337vc.m21650DjtfZs("request", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        return new S1[]{w2.a, vIEcrQTnpu.m22610DjtfZsNJMl(j0.a), vIEcrQTnpu.m22610DjtfZsNJMl(q1.a), vIEcrQTnpu.m22610DjtfZsNJMl(k1.a), vIEcrQTnpu.m22610DjtfZsNJMl(n1.a)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        Object objMo17346RSAaY;
        Object objMo17346RSAaY2;
        Object objMo17346RSAaY3;
        Object objMo17346RSAaY4;
        int i;
        Object objMo17348zyhKqkFVO;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        Object objMo17346RSAaY5 = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            objMo17348zyhKqkFVO = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17348zyhKqkFVO(c1337vc, 0, w2.a, null);
            objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, j0.a, null);
            objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, q1.a, null);
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, k1.a, null);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, n1.a, null);
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objMo17346RSAaY6 = null;
            Object objMo17346RSAaY7 = null;
            Object objMo17346RSAaY8 = null;
            Object objMo17348zyhKqkFVO2 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    objMo17348zyhKqkFVO2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17348zyhKqkFVO(c1337vc, 0, w2.a, objMo17348zyhKqkFVO2);
                    i2 |= 1;
                } else if (iMo17986DjtfZsNJMl == 1) {
                    objMo17346RSAaY8 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, j0.a, objMo17346RSAaY8);
                    i2 |= 2;
                } else if (iMo17986DjtfZsNJMl == 2) {
                    objMo17346RSAaY7 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, q1.a, objMo17346RSAaY7);
                    i2 |= 4;
                } else if (iMo17986DjtfZsNJMl == 3) {
                    objMo17346RSAaY6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, k1.a, objMo17346RSAaY6);
                    i2 |= 8;
                } else {
                    if (iMo17986DjtfZsNJMl != 4) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    objMo17346RSAaY5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, n1.a, objMo17346RSAaY5);
                    i2 |= 16;
                }
            }
            objMo17346RSAaY = objMo17346RSAaY5;
            objMo17346RSAaY2 = objMo17346RSAaY6;
            objMo17346RSAaY3 = objMo17346RSAaY7;
            objMo17346RSAaY4 = objMo17346RSAaY8;
            i = i2;
            objMo17348zyhKqkFVO = objMo17348zyhKqkFVO2;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new t1(i, (b3) objMo17348zyhKqkFVO, (l0) objMo17346RSAaY4, (s1) objMo17346RSAaY3, (m1) objMo17346RSAaY2, (p1) objMo17346RSAaY);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        t1 t1Var = (t1) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(t1Var, heJnkK.mgJWbHCFmfUiLtJ);
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        t1.a(t1Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }
}
