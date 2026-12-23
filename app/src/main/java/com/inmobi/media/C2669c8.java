package com.inmobi.media;

import com.applovin.sdk.AppLovinEventTypes;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.HashMap;

/* JADX INFO: renamed from: com.inmobi.media.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2669c8 implements Xg {
    public final String a;

    public C2669c8(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, AppLovinEventTypes.USER_VIEWED_CONTENT);
        this.a = str;
    }

    @Override // com.inmobi.media.Xg
    public final Object a(vIEcrQTn viecrqtn) {
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.Xg
    public final Object b() {
        return this.a;
    }

    @Override // com.inmobi.media.Xg
    public final void a() {
        if (this.a.length() != 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("errorCode", (short) 2162);
        throw new Zg(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(map));
    }
}
