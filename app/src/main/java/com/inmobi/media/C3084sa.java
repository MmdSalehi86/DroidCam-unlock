package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.EnumC0350Wd;

/* JADX INFO: renamed from: com.inmobi.media.sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3084sa implements com.dev47apps.obsdroidcam.I {
    public static final C3084sa a = new C3084sa();

    @Override // com.dev47apps.obsdroidcam.I
    public final C0187Bf intercept(com.dev47apps.obsdroidcam.I.zyhKqkFVOX zyhkqkfvox) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        EnumC2822i6 enumC2822i6A = AbstractC2753ff.a();
        if (enumC2822i6A != null) {
            new C0187Bf.zyhKqkFVOX().m17042DjtfZsNJMl(zyhkqkfvox.request()).m17058zyhKqkFVOX(EnumC0350Wd.HTTP_1_1).m17056qkFVOXoBRSAaY(enumC2822i6A.a).m17052zyhKq(enumC2822i6A.toString()).m17030EcrQTnpuWeUzy(AbstractC0195Cf.create((com.dev47apps.obsdroidcam.X7) null, "")).m17046ixm();
        }
        C0187Bf c0187BfMo17650zyhKqkFVOX = zyhkqkfvox.mo17650zyhKqkFVOX(zyhkqkfvox.request());
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(c0187BfMo17650zyhKqkFVOX, "proceed(...)");
        return c0187BfMo17650zyhKqkFVOX;
    }
}
