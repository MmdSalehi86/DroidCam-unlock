package com.vungle.ads.internal.persistence;

import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.executor.j;
import com.vungle.ads.internal.util.PathProvider;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final synchronized FilePreferences a(j jVar, PathProvider pathProvider, String str) {
        Object filePreferences;
        Object objPutIfAbsent;
        try {
            N.m18278jtfZsNJMlC(jVar, "ioExecutor");
            N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
            N.m18278jtfZsNJMlC(str, "filename");
            ConcurrentHashMap concurrentHashMap = FilePreferences.e;
            filePreferences = concurrentHashMap.get(str);
            if (filePreferences == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (filePreferences = new FilePreferences(jVar, pathProvider, str, 0)))) != null) {
                filePreferences = objPutIfAbsent;
            }
            N.m18281oBRSAaY(filePreferences, "filePreferenceMap.getOrP…, filename)\n            }");
        } catch (Throwable th) {
            throw th;
        }
        return (FilePreferences) filePreferences;
    }
}
