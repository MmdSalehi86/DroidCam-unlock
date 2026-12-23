package com.inmobi.media;

import android.util.Base64;
import android.util.Log;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.inmobi.media.f6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2744f6 {
    public static final /* synthetic */ int a = 0;

    public static byte[] a(String str) {
        int i;
        if (str != null) {
            int length = str.length() % 4;
            i = length + ((((length ^ 4) & ((-length) | length)) >> 31) & 4);
        } else {
            i = 0;
        }
        String strValueOf = String.valueOf(str != null ? com.dev47apps.obsdroidcam.Rk.m18717sNJMl(str).toString() : null);
        for (int i2 = 0; i2 < i; i2++) {
            strValueOf = ((Object) strValueOf) + "=";
        }
        byte[] bytes = strValueOf.getBytes(EcrQTnpu.f22756EcrQTnpuWeUzy);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bytes, "getBytes(...)");
        return Base64.decode(bytes, 2);
    }

    public static String a(String str, byte[] bArr) {
        byte[] bArrDoFinal;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "data");
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("f6", "TAG");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(cipher, "getInstance(...)");
            cipher.init(1, secretKeySpec);
            byte[] bytes = str.getBytes(EcrQTnpu.f22756EcrQTnpuWeUzy);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bytes, "getBytes(...)");
            bArrDoFinal = cipher.doFinal(bytes);
        } catch (Throwable th) {
            Log.d("f6", "SDK encountered unexpected error in getting encrypted AES bytes; " + th.getMessage());
            bArrDoFinal = null;
        }
        byte[] bArrEncode = Base64.encode(bArrDoFinal, 2);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bArrEncode, "encode(...)");
        String str2 = new String(bArrEncode, EcrQTnpu.f22756EcrQTnpuWeUzy);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("f6", "TAG");
        return str2;
    }
}
