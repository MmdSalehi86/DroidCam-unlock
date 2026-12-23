package com.vungle.ads.internal.model;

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
public final class d0 implements FVOXoBRS {
    public static final d0 a;
    public static final /* synthetic */ C1337vc b;

    static {
        d0 d0Var = new d0();
        a = d0Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.AdPayload.WebViewSettings", d0Var, 2);
        c1337vc.m21650DjtfZs("allow_file_access_from_file_urls", true);
        c1337vc.m21650DjtfZs("allow_universal_access_from_file_urls", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        C2093EcrQTnpuWeUzyh c2093EcrQTnpuWeUzyh = C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX;
        return new S1[]{vIEcrQTnpu.m22610DjtfZsNJMl(c2093EcrQTnpuWeUzyh), vIEcrQTnpu.m22610DjtfZsNJMl(c2093EcrQTnpuWeUzyh)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        int i;
        Object objMo17346RSAaY;
        Object objMo17346RSAaY2;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        Object objMo17346RSAaY3 = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            C2093EcrQTnpuWeUzyh c2093EcrQTnpuWeUzyh = C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX;
            objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, c2093EcrQTnpuWeUzyh, null);
            objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, c2093EcrQTnpuWeUzyh, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objMo17346RSAaY4 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                if (iMo17986DjtfZsNJMl == -1) {
                    z = false;
                } else if (iMo17986DjtfZsNJMl == 0) {
                    objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, objMo17346RSAaY4);
                    i2 |= 1;
                } else {
                    if (iMo17986DjtfZsNJMl != 1) {
                        throw new Jo(iMo17986DjtfZsNJMl);
                    }
                    objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, objMo17346RSAaY3);
                    i2 |= 2;
                }
            }
            i = i2;
            objMo17346RSAaY = objMo17346RSAaY3;
            objMo17346RSAaY2 = objMo17346RSAaY4;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new f0(i, (Boolean) objMo17346RSAaY2, (Boolean) objMo17346RSAaY);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        f0 f0Var = (f0) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(f0Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        f0.a(f0Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
