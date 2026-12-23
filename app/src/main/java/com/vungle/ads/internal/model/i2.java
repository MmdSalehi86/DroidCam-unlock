package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C2093EcrQTnpuWeUzyh;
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
public final class i2 implements FVOXoBRS {
    public static final i2 a;
    public static final /* synthetic */ C1337vc b;

    static {
        i2 i2Var = new i2();
        a = i2Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", i2Var, 6);
        c1337vc.m21650DjtfZs("is_country_data_protected", true);
        c1337vc.m21650DjtfZs("consent_title", true);
        c1337vc.m21650DjtfZs("consent_message", true);
        c1337vc.m21650DjtfZs("consent_message_version", true);
        c1337vc.m21650DjtfZs("button_accept", true);
        c1337vc.m21650DjtfZs("button_deny", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        S1 s1M22610DjtfZsNJMl = vIEcrQTnpu.m22610DjtfZsNJMl(C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX);
        Ak ak = Ak.f16505zyhKqkFVOX;
        return new S1[]{s1M22610DjtfZsNJMl, vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak), vIEcrQTnpu.m22610DjtfZsNJMl(ak)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        Object objMo17346RSAaY;
        Object objMo17346RSAaY2;
        Object objMo17346RSAaY3;
        Object objMo17346RSAaY4;
        Object objMo17346RSAaY5;
        int i;
        Object objMo17346RSAaY6;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        int i2 = 5;
        Object objMo17346RSAaY7 = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            objMo17346RSAaY6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, null);
            Ak ak = Ak.f16505zyhKqkFVOX;
            objMo17346RSAaY5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, ak, null);
            objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, ak, null);
            objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, ak, null);
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, ak, null);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 5, ak, null);
            i = 63;
        } else {
            boolean z = true;
            int i3 = 0;
            Object objMo17346RSAaY8 = null;
            Object objMo17346RSAaY9 = null;
            Object objMo17346RSAaY10 = null;
            Object objMo17346RSAaY11 = null;
            Object objMo17346RSAaY12 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                switch (iMo17986DjtfZsNJMl) {
                    case -1:
                        z = false;
                        i2 = 5;
                        break;
                    case 0:
                        objMo17346RSAaY12 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, objMo17346RSAaY12);
                        i3 |= 1;
                        i2 = 5;
                        break;
                    case 1:
                        objMo17346RSAaY11 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, Ak.f16505zyhKqkFVOX, objMo17346RSAaY11);
                        i3 |= 2;
                        break;
                    case 2:
                        objMo17346RSAaY10 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, Ak.f16505zyhKqkFVOX, objMo17346RSAaY10);
                        i3 |= 4;
                        break;
                    case 3:
                        objMo17346RSAaY9 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, Ak.f16505zyhKqkFVOX, objMo17346RSAaY9);
                        i3 |= 8;
                        break;
                    case 4:
                        objMo17346RSAaY8 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, Ak.f16505zyhKqkFVOX, objMo17346RSAaY8);
                        i3 |= 16;
                        break;
                    case 5:
                        objMo17346RSAaY7 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, i2, Ak.f16505zyhKqkFVOX, objMo17346RSAaY7);
                        i3 |= 32;
                        break;
                    default:
                        throw new Jo(iMo17986DjtfZsNJMl);
                }
            }
            objMo17346RSAaY = objMo17346RSAaY7;
            objMo17346RSAaY2 = objMo17346RSAaY8;
            objMo17346RSAaY3 = objMo17346RSAaY9;
            objMo17346RSAaY4 = objMo17346RSAaY10;
            objMo17346RSAaY5 = objMo17346RSAaY11;
            i = i3;
            objMo17346RSAaY6 = objMo17346RSAaY12;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new k2(i, (Boolean) objMo17346RSAaY6, (String) objMo17346RSAaY5, (String) objMo17346RSAaY4, (String) objMo17346RSAaY3, (String) objMo17346RSAaY2, (String) objMo17346RSAaY);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        k2 k2Var = (k2) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(k2Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        k2.a(k2Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
