package com.vungle.ads.internal.persistence;

import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.executor.j;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.n;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0005J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/vungle/ads/internal/persistence/FilePreferences;", "", "", "key", "getString", "com/vungle/ads/internal/persistence/a", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class FilePreferences {
    public static final a d = new a();
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public final Executor a;
    public final File b;
    public final ConcurrentHashMap c;

    public /* synthetic */ FilePreferences(j jVar, PathProvider pathProvider, String str, int i) {
        this(jVar, pathProvider, str);
    }

    public final void b() {
        final HashMap map = new HashMap(this.c);
        this.a.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᠺª㕲ºᡓEᙏcᡈr㰉îℿQἋøⳒT㥨nᙓÌᗀp㐜u㻹W㙥õᘺe㣀U㒆È㻶ÉᱰÚⲼz㹀û
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                FilePreferences.a(this.f21344hKqkFVOX, map);
            }
        });
    }

    public final String c() {
        N.m18278jtfZsNJMlC("previous_tcf_token", "key");
        N.m18278jtfZsNJMlC("", "defaultValue");
        Object obj = this.c.get("previous_tcf_token");
        return obj instanceof String ? (String) obj : "";
    }

    public final String getString(String key) {
        N.m18278jtfZsNJMlC(key, "key");
        Object obj = this.c.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public FilePreferences(j jVar, PathProvider pathProvider, String str) throws Throwable {
        this.a = jVar;
        File file = new File(pathProvider.a(), str);
        this.b = file;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.c = concurrentHashMap;
        Object objC = n.c(file);
        if (objC instanceof HashMap) {
            concurrentHashMap.putAll((HashMap) objC);
        }
    }

    public static final void a(FilePreferences filePreferences, Serializable serializable) throws Throwable {
        N.m18278jtfZsNJMlC(filePreferences, "this$0");
        N.m18278jtfZsNJMlC(serializable, "$serializable");
        n.a(filePreferences.b, serializable);
    }

    public final FilePreferences a(boolean z, String str) {
        N.m18278jtfZsNJMlC(str, "key");
        this.c.put(str, Boolean.valueOf(z));
        return this;
    }

    public final FilePreferences b(String str, int i) {
        N.m18278jtfZsNJMlC(str, "key");
        this.c.put(str, Integer.valueOf(i));
        return this;
    }

    public final Boolean a(String str) {
        N.m18278jtfZsNJMlC(str, "key");
        Object obj = this.c.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public final FilePreferences b(String str, long j) {
        N.m18278jtfZsNJMlC(str, "key");
        this.c.put(str, Long.valueOf(j));
        return this;
    }

    public final FilePreferences a(String str, String str2) {
        N.m18278jtfZsNJMlC(str, "key");
        N.m18278jtfZsNJMlC(str2, "value");
        this.c.put(str, str2);
        return this;
    }

    public final int a(String str, int i) {
        N.m18278jtfZsNJMlC(str, "key");
        Object obj = this.c.get(str);
        return obj instanceof Integer ? ((Number) obj).intValue() : i;
    }

    public final long a(String str, long j) {
        N.m18278jtfZsNJMlC(str, "key");
        Object obj = this.c.get(str);
        return obj instanceof Long ? ((Number) obj).longValue() : j;
    }
}
