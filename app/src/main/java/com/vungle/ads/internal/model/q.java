package com.vungle.ads.internal.model;

import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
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
public final class q implements FVOXoBRS {
    public static final q a;
    public static final /* synthetic */ C1337vc b;

    static {
        q qVar = new q();
        a = qVar;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.AdPayload.PlacementAdUnit", qVar, 3);
        c1337vc.m21650DjtfZs("placement_reference_id", true);
        c1337vc.m21650DjtfZs("ad_markup", true);
        c1337vc.m21650DjtfZs("csb", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        return new S1[]{vIEcrQTnpu.m22610DjtfZsNJMl(Ak.f16505zyhKqkFVOX), vIEcrQTnpu.m22610DjtfZsNJMl(g.a), vIEcrQTnpu.m22610DjtfZsNJMl(j.a)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        int i;
        Object objMo17346RSAaY;
        Object objMo17346RSAaY2;
        Object objMo17346RSAaY3;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        Object objMo17346RSAaY4 = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, Ak.f16505zyhKqkFVOX, null);
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, g.a, null);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, j.a, null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objMo17346RSAaY5 = null;
            Object objMo17346RSAaY6 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    objMo17346RSAaY6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, Ak.f16505zyhKqkFVOX, objMo17346RSAaY6);
                    i2 |= 1;
                } else if (iMo17986DjtfZsNJMl == 1) {
                    objMo17346RSAaY5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, g.a, objMo17346RSAaY5);
                    i2 |= 2;
                } else {
                    if (iMo17986DjtfZsNJMl != 2) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, j.a, objMo17346RSAaY4);
                    i2 |= 4;
                }
            }
            i = i2;
            objMo17346RSAaY = objMo17346RSAaY4;
            objMo17346RSAaY2 = objMo17346RSAaY5;
            objMo17346RSAaY3 = objMo17346RSAaY6;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new s(i, (String) objMo17346RSAaY3, (i) objMo17346RSAaY2, (l) objMo17346RSAaY);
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
        s sVar = (s) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, xcsxTCsNzokgj.EfNGsZJckw);
        N.m18278jtfZsNJMlC(sVar, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        s.a(sVar, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }
}
