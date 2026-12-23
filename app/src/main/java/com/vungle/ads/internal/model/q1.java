package com.vungle.ads.internal.model;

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
import com.inmobi.sdk.InMobiSdk;
import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.fpd.FirstPartyData$$serializer;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 implements FVOXoBRS {
    public static final q1 a;
    public static final /* synthetic */ C1337vc b;

    static {
        q1 q1Var = new q1();
        a = q1Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.CommonRequestBody.User", q1Var, 5);
        c1337vc.m21650DjtfZs(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, true);
        c1337vc.m21650DjtfZs("ccpa", true);
        c1337vc.m21650DjtfZs("coppa", true);
        c1337vc.m21650DjtfZs("fpd", true);
        c1337vc.m21650DjtfZs("iab", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        return new S1[]{vIEcrQTnpu.m22610DjtfZsNJMl(e1.a), vIEcrQTnpu.m22610DjtfZsNJMl(u0.a), vIEcrQTnpu.m22610DjtfZsNJMl(x0.a), vIEcrQTnpu.m22610DjtfZsNJMl(FirstPartyData$$serializer.INSTANCE), vIEcrQTnpu.m22610DjtfZsNJMl(h1.a)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        Object objMo17346RSAaY;
        Object objMo17346RSAaY2;
        Object objMo17346RSAaY3;
        Object objMo17346RSAaY4;
        int i;
        Object objMo17346RSAaY5;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        Object objMo17346RSAaY6 = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            objMo17346RSAaY5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, e1.a, null);
            objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, u0.a, null);
            objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, x0.a, null);
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, FirstPartyData$$serializer.INSTANCE, null);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, h1.a, null);
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objMo17346RSAaY7 = null;
            Object objMo17346RSAaY8 = null;
            Object objMo17346RSAaY9 = null;
            Object objMo17346RSAaY10 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    objMo17346RSAaY10 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, e1.a, objMo17346RSAaY10);
                    i2 |= 1;
                } else if (iMo17986DjtfZsNJMl == 1) {
                    objMo17346RSAaY9 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, u0.a, objMo17346RSAaY9);
                    i2 |= 2;
                } else if (iMo17986DjtfZsNJMl == 2) {
                    objMo17346RSAaY8 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, x0.a, objMo17346RSAaY8);
                    i2 |= 4;
                } else if (iMo17986DjtfZsNJMl == 3) {
                    objMo17346RSAaY7 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, FirstPartyData$$serializer.INSTANCE, objMo17346RSAaY7);
                    i2 |= 8;
                } else {
                    if (iMo17986DjtfZsNJMl != 4) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    objMo17346RSAaY6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, h1.a, objMo17346RSAaY6);
                    i2 |= 16;
                }
            }
            objMo17346RSAaY = objMo17346RSAaY6;
            objMo17346RSAaY2 = objMo17346RSAaY7;
            objMo17346RSAaY3 = objMo17346RSAaY8;
            objMo17346RSAaY4 = objMo17346RSAaY9;
            i = i2;
            objMo17346RSAaY5 = objMo17346RSAaY10;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new s1(i, (g1) objMo17346RSAaY5, (w0) objMo17346RSAaY4, (z0) objMo17346RSAaY3, (FirstPartyData) objMo17346RSAaY2, (j1) objMo17346RSAaY);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        s1 s1Var = (s1) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(s1Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        s1.a(s1Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
