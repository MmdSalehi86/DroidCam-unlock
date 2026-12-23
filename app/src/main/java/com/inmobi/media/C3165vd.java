package com.inmobi.media;

import android.os.SystemClock;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.vd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3165vd implements Eh {
    public final /* synthetic */ C3191wd a;

    public C3165vd(C3191wd c3191wd) {
        this.a = c3191wd;
    }

    @Override // com.inmobi.media.Eh
    public final boolean a() {
        long userTouchResetTime = this.a.a.b.a.b.getRendering().getUserTouchResetTime();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.a.b;
        return j != 0 && jElapsedRealtime - j < userTouchResetTime;
    }

    @Override // com.inmobi.media.Eh
    public final boolean c() {
        return !this.a.a.b.a.b.getRendering().getAutoRedirectionEnforcement() || a();
    }

    @Override // com.inmobi.media.Eh
    public final long getViewTouchTimestamp() {
        return this.a.b;
    }

    @Override // com.inmobi.media.Eh
    public final void a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "api");
        Map mapA = Hk.a(this.a.a.e.a);
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("BlockAutoRedirection", mapA, EnumC3276zk.SDK);
    }
}
