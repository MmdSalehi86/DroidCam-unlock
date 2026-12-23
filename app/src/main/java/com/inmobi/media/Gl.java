package com.inmobi.media;

import android.os.Build;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Gl {
    public static final H5 a(List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "<this>");
        return list.size() != 2 ? new H5(0, 0) : new H5(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
    }

    public static final String a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        if (Build.VERSION.SDK_INT >= 33) {
            return URLEncoder.encode(str, Charset.defaultCharset());
        }
        return URLEncoder.encode(str);
    }
}
