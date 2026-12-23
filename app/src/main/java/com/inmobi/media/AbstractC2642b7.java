package com.inmobi.media;

import android.content.Context;
import android.os.Build;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2298HgwGPDjtfZsNJMl;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.inmobi.media.b7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2642b7 {
    public static final void a(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        ConcurrentHashMap concurrentHashMap = Qa.b;
        List<String> listM24806qkFVOXoB = AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Pa.a("carb_store"), Pa.a("aes_key_store"), Pa.a("mraid_js_store"), Pa.a("omid_js_store"), Pa.a("user_info_store"), Pa.a("coppa_store"), Pa.a("gesture_info_store"), Pa.a("display_info_store"), Pa.a("unified_id_info_store"), Pa.a("app_bundle_store"), Pa.a("pub_signals_store"), Pa.a("CrashSession-store"));
        if (Build.VERSION.SDK_INT >= 24) {
            Iterator it = listM24806qkFVOXoB.iterator();
            while (it.hasNext()) {
                context.deleteSharedPreferences((String) it.next());
            }
            return;
        }
        for (String str : listM24806qkFVOXoB) {
            File file = new File("/data/data/" + context.getPackageName() + "/shared_prefs/" + str + ".xml");
            if (file.exists() && file.delete()) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("b7", "TAG");
                file.getName();
            }
        }
    }

    public static final void a(File file) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(file, "path");
        try {
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    Iterator itM25470zyhKqkFVOX = AbstractC2298HgwGPDjtfZsNJMl.m25470zyhKqkFVOX(fileArrListFiles);
                    while (itM25470zyhKqkFVOX.hasNext()) {
                        File file2 = (File) itM25470zyhKqkFVOX.next();
                        if (file2.isDirectory()) {
                            com.dev47apps.obsdroidcam.N.m18273ixm(file2);
                            a(file2);
                        } else if (file2.delete()) {
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("b7", "TAG");
                            file2.getName();
                        }
                    }
                }
                if (file.delete()) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("b7", "TAG");
                    file.getName();
                }
            }
        } catch (Exception e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("b7", "TAG");
            e.getMessage();
        }
    }
}
