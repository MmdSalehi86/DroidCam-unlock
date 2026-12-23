package com.inmobi.media;

import android.content.Context;
import android.os.storage.StorageManager;
import androidx.media3.common.MediaItem;
import androidx.media3.database.StandaloneDatabaseProvider;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.cache.CacheDataSink;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.ContentMetadata;
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor;
import androidx.media3.datasource.cache.SimpleCache;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1819ZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class P2 {
    public static final InterfaceC1049p2 g = AbstractC1274u2.m21560EcrQTnpuWeUzy(com.dev47apps.obsdroidcam.A2.SYNCHRONIZED, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Fb
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return com.inmobi.media.P2.b();
        }
    });
    public final Object a = new Object();
    public final Context b;
    public final AdConfig.VideoCacheConfig c;
    public final LeastRecentlyUsedCacheEvictor d;
    public final StandaloneDatabaseProvider e;
    public volatile SimpleCache f;

    public P2() {
        Context context = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18273ixm(context);
        this.b = context;
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        this.c = ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getHybridNative().getVideoCache();
        this.e = new StandaloneDatabaseProvider(context);
        this.d = new LeastRecentlyUsedCacheEvictor(a(context));
    }

    public static final P2 b() {
        return new P2();
    }

    public final long a(Context context) {
        long maxSize = this.c.getMaxSize();
        long j = Segment.SHARE_MINIMUM;
        long j2 = maxSize * j * j;
        F5.a.getClass();
        if (F5.A()) {
            try {
                Object systemService = context.getSystemService("storage");
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.os.storage.StorageManager");
                StorageManager storageManager = (StorageManager) systemService;
                UUID uuidForPath = storageManager.getUuidForPath(context.getCacheDir());
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(uuidForPath, "getUuidForPath(...)");
                return Math.min(j2, storageManager.getCacheQuotaBytes(uuidForPath));
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return j2;
    }

    public final SimpleCache a() throws IOException {
        File file = new File(this.b.getCacheDir(), "im_exoplayer_video_cache");
        if (!file.exists() && !file.mkdirs()) {
            throw new IOException("Could not create cache directory: " + file);
        }
        return new SimpleCache(file, this.d, this.e);
    }

    public final MediaSource a(String str, boolean z) {
        DataSource.Factory factory;
        SimpleCache simpleCacheA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        MediaItem mediaItemM7506zyhKqkFVOX = new MediaItem.Builder().m7507YbLdHgwGPDjtfZsN(str).m7500EcrQTnpuWeUzy(str).m7506zyhKqkFVOX();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(mediaItemM7506zyhKqkFVOX, "build(...)");
        if (this.c.getIsEnabled() && z) {
            DefaultDataSource.Factory factory2 = new DefaultDataSource.Factory(this.b);
            synchronized (this.a) {
                simpleCacheA = this.f;
                if (simpleCacheA == null) {
                    simpleCacheA = a();
                    this.f = simpleCacheA;
                }
            }
            factory = new CacheDataSource.Factory().m8649qkFVOXoBRSAaY(simpleCacheA).m8647YbLdHgwGPDjtfZsN(factory2).m8644lCixm(new CacheDataSink.Factory().m8624EcrQTnpuWeUzy(simpleCacheA)).m8646puWeUzyhK(new FileDataSource.Factory()).m8643fZsNJMl(2);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(factory, "setFlags(...)");
        } else {
            factory = new DefaultDataSource.Factory(this.b);
        }
        MediaSource mediaSourceMo10861EcrQTnpuWeUzy = new DefaultMediaSourceFactory(factory).mo10861EcrQTnpuWeUzy(mediaItemM7506zyhKqkFVOX);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(mediaSourceMo10861EcrQTnpuWeUzy, "createMediaSource(...)");
        return mediaSourceMo10861EcrQTnpuWeUzy;
    }

    public final int a(String str) {
        SimpleCache simpleCache;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        try {
            synchronized (this.a) {
                simpleCache = this.f;
            }
            if (simpleCache == null) {
                return 0;
            }
            ContentMetadata contentMetadataMo8612ixm = simpleCache.mo8612ixm(str);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(contentMetadataMo8612ixm, "getContentMetadata(...)");
            long jM23666zyhKqkFVOX = AbstractC1819ZsNJM.m23666zyhKqkFVOX(contentMetadataMo8612ixm);
            if (jM23666zyhKqkFVOX <= 0) {
                return 0;
            }
            return (int) ((simpleCache.mo8617qkFVOXoBRSAaY(str, 0L, jM23666zyhKqkFVOX) * ((long) 100)) / jM23666zyhKqkFVOX);
        } catch (Exception e) {
            e.getMessage();
            return 0;
        }
    }
}
