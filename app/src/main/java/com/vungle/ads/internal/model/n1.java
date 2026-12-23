package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1805ixm;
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
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements FVOXoBRS {
    public static final n1 a;
    public static final /* synthetic */ C1337vc b;

    static {
        n1 n1Var = new n1();
        a = n1Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.CommonRequestBody.RequestParam", n1Var, 7);
        c1337vc.m21650DjtfZs("placements", true);
        c1337vc.m21650DjtfZs("ad_size", true);
        c1337vc.m21650DjtfZs("ad_start_time", true);
        c1337vc.m21650DjtfZs("app_id", true);
        c1337vc.m21650DjtfZs("placement_reference_id", true);
        c1337vc.m21650DjtfZs("user", true);
        c1337vc.m21650DjtfZs("csb", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        Ak ak = Ak.f16505zyhKqkFVOX;
        return new S1[]{vIEcrQTnpu.m22610DjtfZsNJMl(new C1805ixm(ak)), vIEcrQTnpu.m22610DjtfZsNJMl(r0.a), vIEcrQTnpu.m22610DjtfZsNJMl(U3.f17845zyhKqkFVOX), vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(a1.a)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        int i;
        Object objMo17346RSAaY;
        Object objMo17346RSAaY2;
        Object objMo17346RSAaY3;
        Object objMo17346RSAaY4;
        Object objMo17346RSAaY5;
        Object objMo17346RSAaY6;
        Object objMo17346RSAaY7;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        int i2 = 6;
        int i3 = 5;
        Object objMo17346RSAaY8 = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            Ak ak = Ak.f16505zyhKqkFVOX;
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, new C1805ixm(ak), null);
            objMo17346RSAaY7 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, r0.a, null);
            objMo17346RSAaY6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, U3.f17845zyhKqkFVOX, null);
            objMo17346RSAaY5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, ak, null);
            objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, ak, null);
            objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 5, ak, null);
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 6, a1.a, null);
            i = 127;
        } else {
            boolean z = true;
            int i4 = 0;
            Object objMo17346RSAaY9 = null;
            Object objMo17346RSAaY10 = null;
            Object objMo17346RSAaY11 = null;
            Object objMo17346RSAaY12 = null;
            Object objMo17346RSAaY13 = null;
            Object objMo17346RSAaY14 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                switch (iMo17986DjtfZsNJMl) {
                    case -1:
                        z = false;
                        i2 = 6;
                        i3 = 5;
                        break;
                    case 0:
                        objMo17346RSAaY14 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, new C1805ixm(Ak.f16505zyhKqkFVOX), objMo17346RSAaY14);
                        i4 |= 1;
                        i2 = 6;
                        i3 = 5;
                        break;
                    case 1:
                        objMo17346RSAaY13 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, r0.a, objMo17346RSAaY13);
                        i4 |= 2;
                        break;
                    case 2:
                        objMo17346RSAaY12 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, U3.f17845zyhKqkFVOX, objMo17346RSAaY12);
                        i4 |= 4;
                        break;
                    case 3:
                        objMo17346RSAaY11 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, Ak.f16505zyhKqkFVOX, objMo17346RSAaY11);
                        i4 |= 8;
                        break;
                    case 4:
                        objMo17346RSAaY10 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, Ak.f16505zyhKqkFVOX, objMo17346RSAaY10);
                        i4 |= 16;
                        break;
                    case 5:
                        objMo17346RSAaY9 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, i3, Ak.f16505zyhKqkFVOX, objMo17346RSAaY9);
                        i4 |= 32;
                        break;
                    case 6:
                        objMo17346RSAaY8 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, i2, a1.a, objMo17346RSAaY8);
                        i4 |= 64;
                        break;
                    default:
                        throw new Jo(iMo17986DjtfZsNJMl);
                }
            }
            Object obj = objMo17346RSAaY8;
            i = i4;
            objMo17346RSAaY = objMo17346RSAaY14;
            objMo17346RSAaY2 = obj;
            objMo17346RSAaY3 = objMo17346RSAaY9;
            objMo17346RSAaY4 = objMo17346RSAaY10;
            objMo17346RSAaY5 = objMo17346RSAaY11;
            objMo17346RSAaY6 = objMo17346RSAaY12;
            objMo17346RSAaY7 = objMo17346RSAaY13;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new p1(i, (List) objMo17346RSAaY, (t0) objMo17346RSAaY7, (Long) objMo17346RSAaY6, (String) objMo17346RSAaY5, (String) objMo17346RSAaY4, (String) objMo17346RSAaY3, (c1) objMo17346RSAaY2);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        p1 p1Var = (p1) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(p1Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        p1.a(p1Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
