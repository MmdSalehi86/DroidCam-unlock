package com.inmobi.media;

import android.content.Context;
import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class Bo {
    public P5 a;
    public final Ao b;

    public Bo(final Context context, final AdConfig.WebAssetCacheConfig webAssetCacheConfig) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webAssetCacheConfig, "webAssetCacheConfig");
        this.b = new Ao();
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.㾘Ú㙄z㩃û㨚yᥣÅሽÃᚯÄ㙓ïᇡÝᚦhჹôፋK㐧Ï㹾Â㓽q㺏Íᶶk㷫F㖭VጐçⲝOᖢÕ㖖ØⰙXፀÞቌö㛎Ò㫸ä㳠o
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.Bo.a(webAssetCacheConfig, this, context);
            }
        };
        Context context2 = AbstractC2757fj.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public final InputStream a(String str, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        P5 p5 = this.a;
        if (p5 == null) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed readFromCache: " + str);
            }
            return null;
        }
        try {
            O5 o5B = p5.b(String.valueOf(str.hashCode()));
            if (o5B != null && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, Al.a(new InputStreamReader(o5B.a[0], Al.b)))) {
                return o5B.a[1];
            }
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WebAssetLRUCacheHelper", "did not find any valid cache entry for " + str);
            }
            return null;
        } catch (Exception e) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WebAssetLRUCacheHelper", SnuEYR.cJoSTVXN + e.getMessage() + " for " + str);
            }
        }
    }

    public final boolean a(String str, String str2, InterfaceC3213x9 interfaceC3213x9) throws Throwable {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "data");
        if (this.a == null) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed writeToCache: " + str);
            }
            return false;
        }
        try {
            String strValueOf = String.valueOf(str.hashCode());
            P5 p5 = this.a;
            OutputStreamWriter outputStreamWriter = null;
            if (p5 == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("diskLruCache");
                p5 = null;
            }
            L5 l5A = p5.a(strValueOf);
            if (l5A == null) {
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: diskLruCache.editor is null for " + str);
                }
                return false;
            }
            try {
                OutputStream outputStreamA = l5A.a(0);
                Charset charset = Al.b;
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(outputStreamA, charset);
                try {
                    outputStreamWriter2.write(str);
                    Al.a(outputStreamWriter2);
                    try {
                        OutputStreamWriter outputStreamWriter3 = new OutputStreamWriter(l5A.a(1), charset);
                        try {
                            outputStreamWriter3.write(str2);
                            Al.a(outputStreamWriter3);
                            if (l5A.c) {
                                l5A.d.a(l5A, false);
                                l5A.d.d(l5A.a.a);
                            } else {
                                l5A.d.a(l5A, true);
                            }
                            return true;
                        } catch (Throwable th) {
                            th = th;
                            outputStreamWriter = outputStreamWriter3;
                            Al.a(outputStreamWriter);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    outputStreamWriter = outputStreamWriter2;
                    Al.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: " + e.getMessage() + " for " + str);
            }
        }
    }

    public static final void a(AdConfig.WebAssetCacheConfig webAssetCacheConfig, Bo bo, Context context) {
        try {
            F5.a.getClass();
            long j = F5.c;
            if (j < webAssetCacheConfig.getMinAvailableDiskSpace()) {
                bo.getClass();
                a(context, j);
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa.a(Pa.a(context, "web_asset_file_key"), "cache_enabled", false);
                return;
            }
            bo.a(context, webAssetCacheConfig, j);
            ConcurrentHashMap concurrentHashMap2 = Qa.b;
            Qa.a(Pa.a(context, "web_asset_file_key"), "cache_enabled", true);
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
            e.getMessage();
        }
    }

    public final void a(Context context, AdConfig.WebAssetCacheConfig webAssetCacheConfig, long j) throws IOException {
        File file = new File(context.getFilesDir(), "inmobiwebassetcache");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(webAssetCacheConfig, "webAssetCacheConfig");
        long jMin = ((long) (j == -1 ? 0 : Math.min(webAssetCacheConfig.getCacheSize(), (int) ((j * ((long) webAssetCacheConfig.getCacheSizeToDiskSpaceMaxPercent())) / ((long) 100))))) * RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE * ((long) Segment.SHARE_MINIMUM);
        Ao ao = this.b;
        Pattern pattern = P5.p;
        if (jMin > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else if (!file2.renameTo(file3)) {
                    throw new IOException();
                }
            }
            P5 p5 = new P5(file, jMin, ao);
            if (p5.c.exists()) {
                try {
                    p5.b();
                    p5.a();
                    p5.l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(p5.c, true), Al.a));
                } catch (IOException e) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                    p5.close();
                    Al.a(p5.b);
                    file.mkdirs();
                    p5 = new P5(file, jMin, ao);
                    p5.c();
                }
            } else {
                file.mkdirs();
                p5 = new P5(file, jMin, ao);
                p5.c();
            }
            this.a = p5;
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void a(Context context, long j) {
        C0239Ib c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX("size", Long.valueOf(j));
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Qa qaA = Pa.a(context, "web_asset_file_key");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("cache_enabled", "key");
        Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(c0239IbM21734zyhKqkFVOX, AbstractC1393wn.m21734zyhKqkFVOX("state", Boolean.valueOf(qaA.a.getBoolean("cache_enabled", false))));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("LowAvailableSpaceForCache", mapM19178lCixm, EnumC3276zk.SDK);
    }
}
