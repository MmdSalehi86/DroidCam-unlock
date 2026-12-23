package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.C1805ixm;
import com.dev47apps.obsdroidcam.C2093EcrQTnpuWeUzyh;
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
public final class u1 implements FVOXoBRS {
    public static final u1 a;
    public static final /* synthetic */ C1337vc b;

    static {
        u1 u1Var = new u1();
        a = u1Var;
        C1337vc c1337vc = new C1337vc("com.vungle.ads.internal.model.ConfigPayload", u1Var, 18);
        c1337vc.m21650DjtfZs("reuse_assets", true);
        c1337vc.m21650DjtfZs("config", true);
        c1337vc.m21650DjtfZs("endpoints", true);
        c1337vc.m21650DjtfZs("log_metrics", true);
        c1337vc.m21650DjtfZs("placements", true);
        c1337vc.m21650DjtfZs("user", true);
        c1337vc.m21650DjtfZs("config_extension", true);
        c1337vc.m21650DjtfZs("disable_ad_id", true);
        c1337vc.m21650DjtfZs("ri_enabled", true);
        c1337vc.m21650DjtfZs("session_timeout", true);
        c1337vc.m21650DjtfZs("wait_for_connectivity_for_tpat", true);
        c1337vc.m21650DjtfZs("sdk_session_timeout", true);
        c1337vc.m21650DjtfZs("signals_disabled", true);
        c1337vc.m21650DjtfZs("fpd_enabled", true);
        c1337vc.m21650DjtfZs("rta_debugging", true);
        c1337vc.m21650DjtfZs("config_last_validated_ts", true);
        c1337vc.m21650DjtfZs("auto_redirect", true);
        c1337vc.m21650DjtfZs("enable_ot", true);
        b = c1337vc;
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] childSerializers() {
        S1 s1M22610DjtfZsNJMl = vIEcrQTnpu.m22610DjtfZsNJMl(y1.a);
        S1 s1M22610DjtfZsNJMl2 = vIEcrQTnpu.m22610DjtfZsNJMl(c2.a);
        S1 s1M22610DjtfZsNJMl3 = vIEcrQTnpu.m22610DjtfZsNJMl(f2.a);
        S1 s1M22610DjtfZsNJMl4 = vIEcrQTnpu.m22610DjtfZsNJMl(p2.a);
        S1 s1M22610DjtfZsNJMl5 = vIEcrQTnpu.m22610DjtfZsNJMl(new C1805ixm(g3.a));
        S1 s1M22610DjtfZsNJMl6 = vIEcrQTnpu.m22610DjtfZsNJMl(s2.a);
        S1 s1M22610DjtfZsNJMl7 = vIEcrQTnpu.m22610DjtfZsNJMl(Ak.f16505zyhKqkFVOX);
        C2093EcrQTnpuWeUzyh c2093EcrQTnpuWeUzyh = C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX;
        S1 s1M22610DjtfZsNJMl8 = vIEcrQTnpu.m22610DjtfZsNJMl(c2093EcrQTnpuWeUzyh);
        S1 s1M22610DjtfZsNJMl9 = vIEcrQTnpu.m22610DjtfZsNJMl(c2093EcrQTnpuWeUzyh);
        C1496z c1496z = C1496z.f20386zyhKqkFVOX;
        return new S1[]{s1M22610DjtfZsNJMl, s1M22610DjtfZsNJMl2, s1M22610DjtfZsNJMl3, s1M22610DjtfZsNJMl4, s1M22610DjtfZsNJMl5, s1M22610DjtfZsNJMl6, s1M22610DjtfZsNJMl7, s1M22610DjtfZsNJMl8, s1M22610DjtfZsNJMl9, vIEcrQTnpu.m22610DjtfZsNJMl(c1496z), vIEcrQTnpu.m22610DjtfZsNJMl(c2093EcrQTnpuWeUzyh), vIEcrQTnpu.m22610DjtfZsNJMl(c1496z), vIEcrQTnpu.m22610DjtfZsNJMl(c2093EcrQTnpuWeUzyh), vIEcrQTnpu.m22610DjtfZsNJMl(c2093EcrQTnpuWeUzyh), vIEcrQTnpu.m22610DjtfZsNJMl(c2093EcrQTnpuWeUzyh), vIEcrQTnpu.m22610DjtfZsNJMl(U3.f17845zyhKqkFVOX), vIEcrQTnpu.m22610DjtfZsNJMl(v1.a), vIEcrQTnpu.m22610DjtfZsNJMl(c2093EcrQTnpuWeUzyh)};
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final Object deserialize(puWeUzyh puweuzyh) {
        Object objMo17346RSAaY;
        Object objMo17346RSAaY2;
        Object objMo17346RSAaY3;
        Object objMo17346RSAaY4;
        Object objMo17346RSAaY5;
        Object objMo17346RSAaY6;
        Object objMo17346RSAaY7;
        Object objMo17346RSAaY8;
        Object objMo17346RSAaY9;
        Object obj;
        Object objMo17346RSAaY10;
        Object objMo17346RSAaY11;
        Object objMo17346RSAaY12;
        Object objMo17346RSAaY13;
        Object objMo17346RSAaY14;
        Object obj2;
        Object objMo17346RSAaY15;
        Object objMo17346RSAaY16;
        int i;
        Object objMo17346RSAaY17;
        Object objMo17346RSAaY18;
        int i2;
        N.m18278jtfZsNJMlC(puweuzyh, "decoder");
        C1337vc c1337vc = b;
        InterfaceC1660Cixm interfaceC1660CixmMo21333EcrQTnpuWeUzy = puweuzyh.mo21333EcrQTnpuWeUzy(c1337vc);
        int i3 = 10;
        int i4 = 9;
        Object objMo17346RSAaY19 = null;
        if (interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17360EcrQTnpuWeUz()) {
            Object objMo17346RSAaY20 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, y1.a, null);
            objMo17346RSAaY14 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, c2.a, null);
            objMo17346RSAaY10 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, f2.a, null);
            objMo17346RSAaY11 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, p2.a, null);
            objMo17346RSAaY16 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, new C1805ixm(g3.a), null);
            objMo17346RSAaY5 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 5, s2.a, null);
            objMo17346RSAaY3 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 6, Ak.f16505zyhKqkFVOX, null);
            C2093EcrQTnpuWeUzyh c2093EcrQTnpuWeUzyh = C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX;
            objMo17346RSAaY13 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 7, c2093EcrQTnpuWeUzyh, null);
            Object objMo17346RSAaY21 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 8, c2093EcrQTnpuWeUzyh, null);
            C1496z c1496z = C1496z.f20386zyhKqkFVOX;
            objMo17346RSAaY6 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 9, c1496z, null);
            objMo17346RSAaY4 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 10, c2093EcrQTnpuWeUzyh, null);
            obj2 = objMo17346RSAaY20;
            Object objMo17346RSAaY22 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 11, c1496z, null);
            Object objMo17346RSAaY23 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 12, c2093EcrQTnpuWeUzyh, null);
            objMo17346RSAaY12 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 13, c2093EcrQTnpuWeUzyh, null);
            objMo17346RSAaY7 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 14, c2093EcrQTnpuWeUzyh, null);
            obj = objMo17346RSAaY21;
            objMo17346RSAaY8 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 15, U3.f17845zyhKqkFVOX, null);
            objMo17346RSAaY15 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 16, v1.a, null);
            objMo17346RSAaY9 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 17, c2093EcrQTnpuWeUzyh, null);
            i = 262143;
            objMo17346RSAaY = objMo17346RSAaY23;
            objMo17346RSAaY2 = objMo17346RSAaY22;
        } else {
            int i5 = 17;
            boolean z = true;
            int i6 = 0;
            Object objMo17346RSAaY24 = null;
            Object objMo17346RSAaY25 = null;
            Object objMo17346RSAaY26 = null;
            Object objMo17346RSAaY27 = null;
            Object objMo17346RSAaY28 = null;
            Object obj3 = null;
            Object obj4 = null;
            objMo17346RSAaY = null;
            objMo17346RSAaY2 = null;
            Object obj5 = null;
            Object objMo17346RSAaY29 = null;
            Object objMo17346RSAaY30 = null;
            Object objMo17346RSAaY31 = null;
            Object objMo17346RSAaY32 = null;
            Object objMo17346RSAaY33 = null;
            Object obj6 = null;
            Object objMo17346RSAaY34 = null;
            while (z) {
                int iMo17986DjtfZsNJMl = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17986DjtfZsNJMl(c1337vc);
                switch (iMo17986DjtfZsNJMl) {
                    case -1:
                        z = false;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        i3 = 10;
                        i4 = 9;
                        objMo17346RSAaY34 = objMo17346RSAaY34;
                        i5 = 17;
                        break;
                    case 0:
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY18 = obj6;
                        objMo17346RSAaY34 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 0, y1.a, objMo17346RSAaY34);
                        i2 = 1;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 1:
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY18 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 1, c2.a, obj6);
                        i2 = 2;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 2:
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY33 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 2, f2.a, objMo17346RSAaY33);
                        objMo17346RSAaY18 = obj6;
                        i2 = 4;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 3:
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY32 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 3, p2.a, objMo17346RSAaY32);
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY18 = obj6;
                        i2 = 8;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 4:
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        objMo17346RSAaY31 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 4, new C1805ixm(g3.a), objMo17346RSAaY31);
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY18 = obj6;
                        i2 = 16;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 5:
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY17 = obj5;
                        i2 = 32;
                        objMo17346RSAaY30 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 5, s2.a, objMo17346RSAaY30);
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 6:
                        objMo17346RSAaY17 = obj5;
                        i2 = 64;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY29 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 6, Ak.f16505zyhKqkFVOX, objMo17346RSAaY29);
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 7:
                        objMo17346RSAaY17 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 7, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, obj5);
                        i2 = 128;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 8:
                        i2 = 256;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY28 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 8, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, objMo17346RSAaY28);
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 9:
                        Object objMo17346RSAaY35 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, i4, C1496z.f20386zyhKqkFVOX, obj3);
                        i2 = 512;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        obj3 = objMo17346RSAaY35;
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 10:
                        Object objMo17346RSAaY36 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, i3, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, obj4);
                        i2 = 1024;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        obj4 = objMo17346RSAaY36;
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 11:
                        i2 = 2048;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY2 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 11, C1496z.f20386zyhKqkFVOX, objMo17346RSAaY2);
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 12:
                        i2 = 4096;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 12, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, objMo17346RSAaY);
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 13:
                        objMo17346RSAaY24 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 13, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, objMo17346RSAaY24);
                        i2 = 8192;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 14:
                        i2 = 16384;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY25 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 14, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, objMo17346RSAaY25);
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 15:
                        i2 = 32768;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY26 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 15, U3.f17845zyhKqkFVOX, objMo17346RSAaY26);
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 16:
                        i2 = 65536;
                        objMo17346RSAaY17 = obj5;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY27 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, 16, v1.a, objMo17346RSAaY27);
                        objMo17346RSAaY18 = obj6;
                        i6 |= i2;
                        obj6 = objMo17346RSAaY18;
                        objMo17346RSAaY29 = objMo17346RSAaY29;
                        objMo17346RSAaY30 = objMo17346RSAaY30;
                        objMo17346RSAaY33 = objMo17346RSAaY33;
                        objMo17346RSAaY32 = objMo17346RSAaY32;
                        objMo17346RSAaY31 = objMo17346RSAaY31;
                        objMo17346RSAaY24 = objMo17346RSAaY24;
                        obj5 = objMo17346RSAaY17;
                        i5 = 17;
                        i3 = 10;
                        i4 = 9;
                        break;
                    case 17:
                        objMo17346RSAaY19 = interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo17346RSAaY(c1337vc, i5, C2093EcrQTnpuWeUzyh.f22483zyhKqkFVOX, objMo17346RSAaY19);
                        i6 |= 131072;
                        break;
                    default:
                        throw new Jo(iMo17986DjtfZsNJMl);
                }
            }
            Object obj7 = objMo17346RSAaY24;
            Object obj8 = obj3;
            objMo17346RSAaY3 = objMo17346RSAaY29;
            objMo17346RSAaY4 = obj4;
            objMo17346RSAaY5 = objMo17346RSAaY30;
            objMo17346RSAaY6 = obj8;
            objMo17346RSAaY7 = objMo17346RSAaY25;
            objMo17346RSAaY8 = objMo17346RSAaY26;
            objMo17346RSAaY9 = objMo17346RSAaY19;
            obj = objMo17346RSAaY28;
            objMo17346RSAaY10 = objMo17346RSAaY33;
            objMo17346RSAaY11 = objMo17346RSAaY32;
            objMo17346RSAaY12 = obj7;
            objMo17346RSAaY13 = obj5;
            objMo17346RSAaY14 = obj6;
            obj2 = objMo17346RSAaY34;
            objMo17346RSAaY15 = objMo17346RSAaY27;
            objMo17346RSAaY16 = objMo17346RSAaY31;
            i = i6;
        }
        interfaceC1660CixmMo21333EcrQTnpuWeUzy.mo21336ixm(c1337vc);
        return new v2(i, (a2) obj2, (e2) objMo17346RSAaY14, (h2) objMo17346RSAaY10, (r2) objMo17346RSAaY11, (List) objMo17346RSAaY16, (u2) objMo17346RSAaY5, (String) objMo17346RSAaY3, (Boolean) objMo17346RSAaY13, (Boolean) obj, (Integer) objMo17346RSAaY6, (Boolean) objMo17346RSAaY4, (Integer) objMo17346RSAaY2, (Boolean) objMo17346RSAaY, (Boolean) objMo17346RSAaY12, (Boolean) objMo17346RSAaY7, (Long) objMo17346RSAaY8, (x1) objMo17346RSAaY15, (Boolean) objMo17346RSAaY9);
    }

    @Override // com.dev47apps.obsdroidcam.S1, com.dev47apps.obsdroidcam.InterfaceC0309Qh, com.dev47apps.obsdroidcam.InterfaceC2287lCixm
    public final InterfaceC0213Eh getDescriptor() {
        return b;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0309Qh
    public final void serialize(InterfaceC2499zyhKqkFVOX interfaceC2499zyhKqkFVOX, Object obj) {
        v2 v2Var = (v2) obj;
        N.m18278jtfZsNJMlC(interfaceC2499zyhKqkFVOX, "encoder");
        N.m18278jtfZsNJMlC(v2Var, "value");
        C1337vc c1337vc = b;
        InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy = interfaceC2499zyhKqkFVOX.mo21535EcrQTnpuWeUzy(c1337vc);
        v2.a(v2Var, interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy, c1337vc);
        interfaceC1859YbLdHgwGPDjMo21535EcrQTnpuWeUzy.mo17501ixm(c1337vc);
    }

    @Override // com.dev47apps.obsdroidcam.FVOXoBRS
    public final S1[] typeParametersSerializers() {
        return FVOXoBRS.zyhKqkFVOX.m24289zyhKqkFVOX(this);
    }
}
