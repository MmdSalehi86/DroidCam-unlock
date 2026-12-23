package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class Z {
    public final C2998p1 a;
    public final X b;
    public final C3024q1 c;
    public final AdConfig d;
    public final C3063rf e;
    public final Ok f;
    public final boolean g;

    public Z(C2998p1 c2998p1, Ac ac) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ac, "mediationSpecificConfig");
        this.a = c2998p1;
        this.b = new X(c2998p1.d, c2998p1.f);
        C3024q1 c3024q1 = c2998p1.a;
        this.c = c3024q1;
        AdConfig adConfig = c3024q1.b;
        this.d = adConfig;
        this.e = new C3115tf(c2998p1.b, c2998p1.c).a();
        Integer num = ac.d;
        int i = TimeoutConfigurations.DEFAULT_TIMEOUT;
        long jIntValue = num != null ? num.intValue() : 15000;
        Integer num2 = ac.d;
        long jIntValue2 = num2 != null ? num2.intValue() : 15000;
        Integer num3 = ac.d;
        this.f = new Ok(jIntValue, jIntValue2, num3 != null ? num3.intValue() : i);
        this.g = adConfig.getApplyGzipReq();
    }

    public final Object a(X6 x6) {
        C3239y9 c3239y9 = this.a.c;
        if (c3239y9 != null) {
            c3239y9.a("AdFetchManager", "fetchAd Called");
        }
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        C2626ah c2626ah = this.c.a;
        Map map = c2626ah.d;
        long j = c2626ah.a;
        Context context = this.a.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        String str = context instanceof Activity ? "activity" : "others";
        this.c.getClass();
        return new C3254yo(new C2997p0(this.d.getUrl(), new Zk(this.d.getIncludeIds()), new C2945n0(string, map, j, str, "native", com.dev47apps.obsdroidcam.V4.m19188oBRSAaY(), this.c.a.c, this.d.getRendering().getEnablePubMuteControl() && AbstractC2757fj.f), this.f, this.e, this.a.c, this.g).a(), this.a.c).a(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.zs
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Z.a(this.f20439hKqkFVOX, (com.inmobi.media.W) obj);
            }
        }, x6);
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Z z, W w) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(w, "adFetchEvent");
        C3239y9 c3239y9 = z.a.c;
        if (c3239y9 != null) {
            c3239y9.a(QoFXof.oJLeXQxPIdiKsSY, "adFetchEvent " + w);
        }
        z.b.a(w);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
