package com.vungle.ads.internal.util;

import android.util.Base64;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.N;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q {
    public static String a(String str) throws IllegalAccessException, IOException, InvocationTargetException {
        N.m18278jtfZsNJMlC(str, "stringToConvert");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                byte[] bytes = str.getBytes(EcrQTnpu.f22756EcrQTnpuWeUzy);
                N.m18281oBRSAaY(bytes, "this as java.lang.String).getBytes(charset)");
                gZIPOutputStream.write(bytes);
                gZIPOutputStream.close();
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                N.m18281oBRSAaY(strEncodeToString, "encodeToString(compressed, Base64.NO_WRAP)");
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(gZIPOutputStream, null);
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(byteArrayOutputStream, null);
                return strEncodeToString;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(gZIPOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(byteArrayOutputStream, th3);
                throw th4;
            }
        }
    }
}
