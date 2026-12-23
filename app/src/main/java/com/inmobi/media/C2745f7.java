package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.EnumC0350Wd;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2745f7 implements com.dev47apps.obsdroidcam.I {
    public static final C2745f7 a = new C2745f7();

    @Override // com.dev47apps.obsdroidcam.I
    public final C0187Bf intercept(com.dev47apps.obsdroidcam.I.zyhKqkFVOX zyhkqkfvox) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        AbstractC2719e7.a();
        Objects.toString(zyhkqkfvox.request());
        if (AbstractC2719e7.a()) {
            C0187Bf c0187BfMo17650zyhKqkFVOX = zyhkqkfvox.mo17650zyhKqkFVOX(zyhkqkfvox.request());
            com.dev47apps.obsdroidcam.N.m18273ixm(c0187BfMo17650zyhKqkFVOX);
            return c0187BfMo17650zyhKqkFVOX;
        }
        C0187Bf.zyhKqkFVOX zyhkqkfvoxM17058zyhKqkFVOX = new C0187Bf.zyhKqkFVOX().m17042DjtfZsNJMl(zyhkqkfvox.request()).m17058zyhKqkFVOX(EnumC0350Wd.HTTP_1_1);
        C2770g6 c2770g6 = EnumC2822i6.b;
        C0187Bf c0187BfM17046ixm = zyhkqkfvoxM17058zyhKqkFVOX.m17056qkFVOXoBRSAaY(192).m17052zyhKq("GDPR_COMPLIANCE_ENFORCED").m17030EcrQTnpuWeUzy(AbstractC0195Cf.create((com.dev47apps.obsdroidcam.X7) null, "")).m17046ixm();
        com.dev47apps.obsdroidcam.N.m18273ixm(c0187BfM17046ixm);
        return c0187BfM17046ixm;
    }
}
