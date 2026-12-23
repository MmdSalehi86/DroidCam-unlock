package com.vungle.ads.internal.downloader;

import com.dev47apps.obsdroidcam.C0333Ua;
import com.dev47apps.obsdroidcam.C1869x8c2bc7ca;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public static C0333Ua a;

    public static C0333Ua a(PathProvider pathProvider) {
        N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
        C0333Ua c0333Ua = a;
        if (c0333Ua != null) {
            return c0333Ua;
        }
        C0333Ua.zyhKqkFVOX zyhkqkfvox = new C0333Ua.zyhKqkFVOX();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C0333Ua.zyhKqkFVOX zyhkqkfvoxM19021puWeUzyhK = zyhkqkfvox.m18993xb13f1487(60L, timeUnit).m19033oBRSAaY(60L, timeUnit).m18991RSAaYb(null).m19030qkFVOXoBRSAaY(true).m19021puWeUzyhK(true);
        ConfigManager.INSTANCE.getClass();
        long jE = ConfigManager.e();
        int iD = ConfigManager.d();
        String absolutePath = pathProvider.getCleverCacheDir().getAbsolutePath();
        N.m18281oBRSAaY(absolutePath, "pathProvider.getCleverCacheDir().absolutePath");
        long jMin = Math.min(jE, (PathProvider.a(absolutePath) * ((long) iD)) / ((long) 100));
        if (jMin > 0) {
            zyhkqkfvoxM19021puWeUzyhK.m18991RSAaYb(new C1869x8c2bc7ca(pathProvider.getCleverCacheDir(), jMin));
        } else {
            boolean z = u.a;
            t.c("AssetDownloader", "cache disk capacity size <=0, no clever cache active.");
        }
        C0333Ua c0333UaM19017ixm = zyhkqkfvoxM19021puWeUzyhK.m19017ixm();
        a = c0333UaM19017ixm;
        return c0333UaM19017ixm;
    }
}
