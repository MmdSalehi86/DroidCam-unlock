package com.inmobi.media;

import android.content.Context;
import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.C0333Ua;
import com.inmobi.media.core.config.models.AdConfig;
import com.squareup.picasso.OkHttp3Downloader;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.inmobi.media.gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2780gg {
    public static volatile Picasso a;
    public static final com.dev47apps.obsdroidcam.U8 b = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
    public static final ArrayList c = new ArrayList();
    public static final C2754fg d = new C2754fg();

    public static final Picasso a(Context context) {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        Picasso picassoBuild = new Picasso.Builder(context).downloader(new OkHttp3Downloader(new C0333Ua.zyhKqkFVOX().m19022zyhKqkFVOX(new J8(((long) ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getNative().getAssetConfig().getMaxImageSize()) * RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE * ((long) Segment.SHARE_MINIMUM))).m19017ixm())).build();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(picassoBuild, "build(...)");
        return picassoBuild;
    }

    public static Picasso b(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        return (Picasso) AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2677cg(context, null), 1, null);
    }
}
