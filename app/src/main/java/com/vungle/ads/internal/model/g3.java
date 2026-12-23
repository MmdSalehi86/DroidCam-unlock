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
public final class g3 implements FVOXoBRS {
    public static final g3 a;
    public static final /* synthetic */ C1337vc b;

    static {
        g3 g3Var = new g3();
        a = g3Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.Placement", g3Var, 3);
        c1337vc.m21650DjtfZs("placement_ref_id", false);
        c1337vc.m21650DjtfZs("is_hb", true);
        c1337vc.m21650DjtfZs("type", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        Ak ak = Ak.f16505zyhKqkFVOX;
        return new S1[]{ak, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, vIEcrQTnpu.m22610DjtfZsNJMl(ak)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        boolean zMo17370qkFVOXoBRSAaY;
        int i;
        Object objMo17346RSAaY;
        String strMo17341lCixm;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            strMo17341lCixm = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 0);
            zMo17370qkFVOXoBRSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17370qkFVOXoBRSAaY(c1337vc, 1);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, Ak.f16505zyhKqkFVOX, null);
            i = 7;
        } else {
            boolean z = true;
            boolean zMo17370qkFVOXoBRSAaY2 = false;
            Object objMo17346RSAaY2 = null;
            String strMo17341lCixm2 = null;
            int i2 = 0;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    strMo17341lCixm2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17341lCixm(c1337vc, 0);
                    i2 |= 1;
                } else if (iMo17986DjtfZsNJMl == 1) {
                    zMo17370qkFVOXoBRSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17370qkFVOXoBRSAaY(c1337vc, 1);
                    i2 |= 2;
                } else {
                    if (iMo17986DjtfZsNJMl != 2) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, Ak.f16505zyhKqkFVOX, objMo17346RSAaY2);
                    i2 |= 4;
                }
            }
            zMo17370qkFVOXoBRSAaY = zMo17370qkFVOXoBRSAaY2;
            i = i2;
            objMo17346RSAaY = objMo17346RSAaY2;
            strMo17341lCixm = strMo17341lCixm2;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new i3(i, strMo17341lCixm, zMo17370qkFVOXoBRSAaY, (String) objMo17346RSAaY);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        i3 i3Var = (i3) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(i3Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        i3.a(i3Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
