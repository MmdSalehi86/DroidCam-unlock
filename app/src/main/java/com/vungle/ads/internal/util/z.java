package com.vungle.ads.internal.util;

import android.content.Context;
import android.os.Build;
import android.webkit.URLUtil;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.dev47apps.obsdroidcam.AbstractC1672sNJMl;
import com.dev47apps.obsdroidcam.AbstractC2354ixm;
import com.dev47apps.obsdroidcam.N;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return URLUtil.isHttpsUrl(str) || URLUtil.isHttpUrl(str);
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT < 25;
    }

    public static long a(Context context) {
        long length;
        N.m18278jtfZsNJMlC(context, "context");
        long length2 = 0;
        try {
            File file = new File(context.getApplicationInfo().dataDir, IlwauBJaofeFM.eqAVhDvzjdPBy);
            if (file.exists() && file.exists()) {
                length = 0;
                for (File file2 : AbstractC2354ixm.m25595fZsNJMl(file)) {
                    if (file2.isFile()) {
                        length += file2.length();
                    }
                }
            } else {
                length = 0;
            }
            try {
                File cacheDir = context.getCacheDir();
                if (!cacheDir.exists()) {
                    return length;
                }
                N.m18281oBRSAaY(cacheDir, "cacheDir");
                File fileM22809DjtfZs = AbstractC1672sNJMl.m22809DjtfZs(cacheDir, "webviewCache");
                if (fileM22809DjtfZs.exists()) {
                    for (File file3 : AbstractC2354ixm.m25595fZsNJMl(fileM22809DjtfZs)) {
                        if (file3.isFile()) {
                            length2 += file3.length();
                        }
                    }
                }
                return length + length2;
            } catch (Exception e) {
                e = e;
                length2 = length;
                boolean z = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error reading WebView data size: ");
                sbA.append(e.getMessage());
                t.b("WebViewSize", sbA.toString());
                return length2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
