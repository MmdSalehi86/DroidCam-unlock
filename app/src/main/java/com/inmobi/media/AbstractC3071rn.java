package com.inmobi.media;

import androidx.media3.common.MediaLibraryInfo;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.rn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3071rn {
    public static final void a(String str) {
        try {
            Class.forName("androidx.media3.exoplayer.ExoPlayerImpl");
            if (str == null || str.length() == 0) {
                return;
            }
            String str2 = null;
            try {
                HashSet hashSet = MediaLibraryInfo.f7495zyhKqkFVOX;
                Field declaredField = MediaLibraryInfo.class.getDeclaredField("VERSION");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                String str3 = obj instanceof String ? (String) obj : null;
                if (str3 != null && !com.dev47apps.obsdroidcam.Pk.m18528zyhK(str3)) {
                    str2 = str3;
                }
            } catch (Throwable unused) {
            }
            if (str2 == null) {
                throw new Ig(8800);
            }
            C2834ij c2834ijB = b(str2);
            if (c2834ijB == null) {
                throw new Ig(8802);
            }
            C2834ij c2834ijB2 = b(str);
            if (c2834ijB2 == null) {
                throw new Ig(8803);
            }
            int i = c2834ijB.a;
            int i2 = c2834ijB2.a;
            if (i >= i2) {
                if (i != i2 || c2834ijB.b > c2834ijB2.b) {
                    throw new Ig(8804);
                }
            }
        } catch (ClassNotFoundException unused2) {
            throw new Ig(8800);
        }
    }

    public static final C2834ij b(String str) {
        List listM18514hKqkFVO = com.dev47apps.obsdroidcam.Pk.m18514hKqkFVO(str, new String[]{"."}, false, 3, 2, null);
        if (listM18514hKqkFVO.size() < 2) {
            return null;
        }
        int iC = c((String) listM18514hKqkFVO.get(0));
        int iC2 = c((String) listM18514hKqkFVO.get(1));
        int iC3 = listM18514hKqkFVO.size() >= 3 ? c((String) listM18514hKqkFVO.get(2)) : 0;
        if (iC < 0 || iC2 < 0) {
            return null;
        }
        return new C2834ij(iC, iC2, iC3);
    }

    public static final int c(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isDigit(str.charAt(i))) {
                str = str.substring(0, i);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "substring(...)");
                break;
            }
        }
        Integer numM18046zyhKqkFVOX = com.dev47apps.obsdroidcam.Lk.m18046zyhKqkFVOX(str);
        if (numM18046zyhKqkFVOX != null) {
            return numM18046zyhKqkFVOX.intValue();
        }
        return 0;
    }
}
