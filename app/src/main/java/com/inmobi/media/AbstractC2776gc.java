package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1599MlCixm;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.inmobi.media.gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2776gc {
    public static final boolean a(String str, String str2, String str3) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "data");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "filePath");
        try {
            a(str3);
            File file = new File(str3);
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bytes = str2.getBytes(EcrQTnpu.f22756EcrQTnpuWeUzy);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
            return true;
        } catch (IOException | RuntimeException unused) {
            return false;
        }
    }

    public static final String b(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "filePath");
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            try {
                return AbstractC1599MlCixm.m22659jtfZsNJMlC(file, null, 1, null);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final void a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "filePath");
        File file = new File(str);
        if (file.exists() && file.delete()) {
            file.getName();
        }
    }
}
