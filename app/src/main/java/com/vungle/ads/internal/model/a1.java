package com.vungle.ads.internal.model;

import com.applovin.mediation.AppLovinUtils;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.C1760PDjtfZsNJ;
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
public final class a1 implements FVOXoBRS {
    public static final a1 a;
    public static final /* synthetic */ C1337vc b;

    static {
        a1 a1Var = new a1();
        a = a1Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.CommonRequestBody.CSBParam", a1Var, 7);
        c1337vc.m21650DjtfZs("bidfloor", false);
        c1337vc.m21650DjtfZs("phase", false);
        c1337vc.m21650DjtfZs("is_vx_winner", false);
        c1337vc.m21650DjtfZs("parent_auction_id", false);
        c1337vc.m21650DjtfZs("creative_id", false);
        c1337vc.m21650DjtfZs(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, false);
        c1337vc.m21650DjtfZs("ext", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        Ak ak = Ak.f16505zyhKqkFVOX;
        return new S1[]{C1760PDjtfZsNJ.f21426zyhKqkFVOX, C1496z.f20386zyhKqkFVOX, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, ak, ak, ak, vIEcrQTnpu.m22610DjtfZsNJMl(ak)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        int iMo17364LdHgwGPDjtfZsNJM;
        boolean z;
        int i;
        Object objMo17346RSAaY;
        String str;
        String str2;
        String str3;
        double d;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            double dMo17366zyhKq = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17366zyhKq(c1337vc, 0);
            iMo17364LdHgwGPDjtfZsNJM = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17364LdHgwGPDjtfZsNJM(c1337vc, 1);
            boolean zMo17370qkFVOXoBRSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17370qkFVOXoBRSAaY(c1337vc, 2);
            String strMo17341lCixm = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 3);
            String strMo17341lCixm2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 4);
            String strMo17341lCixm3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 5);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 6, Ak.f16505zyhKqkFVOX, null);
            str3 = strMo17341lCixm3;
            str = strMo17341lCixm;
            str2 = strMo17341lCixm2;
            z = zMo17370qkFVOXoBRSAaY;
            i = 127;
            d = dMo17366zyhKq;
        } else {
            boolean z2 = true;
            iMo17364LdHgwGPDjtfZsNJM = 0;
            String strMo17341lCixm4 = null;
            String strMo17341lCixm5 = null;
            String strMo17341lCixm6 = null;
            double dMo17366zyhKq2 = 0.0d;
            boolean zMo17370qkFVOXoBRSAaY2 = false;
            int i2 = 0;
            Object objMo17346RSAaY2 = null;
            while (z2) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                switch (iMo17986DjtfZsNJMl) {
                    case -1:
                        z2 = false;
                        continue;
                    case 0:
                        dMo17366zyhKq2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17366zyhKq(c1337vc, 0);
                        i2 |= 1;
                        continue;
                    case 1:
                        iMo17364LdHgwGPDjtfZsNJM = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17364LdHgwGPDjtfZsNJM(c1337vc, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        zMo17370qkFVOXoBRSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17370qkFVOXoBRSAaY(c1337vc, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        strMo17341lCixm4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        strMo17341lCixm5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        strMo17341lCixm6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 6, Ak.f16505zyhKqkFVOX, objMo17346RSAaY2);
                        i2 |= 64;
                        break;
                    default:
                        throw new Jo(iMo17986DjtfZsNJMl);
                }
            }
            z = zMo17370qkFVOXoBRSAaY2;
            i = i2;
            objMo17346RSAaY = objMo17346RSAaY2;
            str = strMo17341lCixm4;
            str2 = strMo17341lCixm5;
            str3 = strMo17341lCixm6;
            d = dMo17366zyhKq2;
        }
        int i3 = iMo17364LdHgwGPDjtfZsNJM;
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new c1(i, d, i3, z, str, str2, str3, (String) objMo17346RSAaY);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        c1 c1Var = (c1) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(c1Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        c1.a(c1Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
