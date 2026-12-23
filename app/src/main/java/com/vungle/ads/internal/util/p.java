package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.Mk;
import com.dev47apps.obsdroidcam.N;
import com.inmobi.ads.core.JI.hMPwF;
import com.vungle.ads.internal.j1;
import com.vungle.ads.internal.n1;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final p b = new p();
    public Executor a;

    public final void a(com.vungle.ads.internal.executor.j jVar) {
        N.m18278jtfZsNJMlC(jVar, "ioExecutor");
        this.a = jVar;
    }

    public final void a(final String str, final j1 j1Var) {
        N.m18278jtfZsNJMlC(j1Var, "onImageLoaded");
        Executor executor = this.a;
        String str2 = hMPwF.wKAc;
        if (executor == null) {
            boolean z = u.a;
            N.m18281oBRSAaY(str2, "TAG");
            t.c(str2, "ImageLoader not initialized.");
        } else if (str.length() == 0) {
            boolean z2 = u.a;
            N.m18281oBRSAaY(str2, "TAG");
            t.c(str2, "the uri is required.");
        } else {
            Executor executor2 = this.a;
            if (executor2 != null) {
                executor2.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.DA
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.vungle.ads.internal.util.p.a(str, j1Var);
                    }
                });
            }
        }
    }

    public static final void a(String str, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "$onImageLoaded");
        if (Mk.m18203OXoBRSAa(str, "file://", false, 2, null)) {
            String strSubstring = str.substring(7);
            N.m18281oBRSAaY(strSubstring, "this as java.lang.String).substring(startIndex)");
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strSubstring);
            if (bitmapDecodeFile != null) {
                interfaceC1907DjtfZs.invoke(bitmapDecodeFile);
                return;
            }
            boolean z = u.a;
            N.m18281oBRSAaY("p", "TAG");
            t.c("p", "decode bitmap failed.");
        }
    }

    public static void a(String str, n1 n1Var) {
        N.m18278jtfZsNJMlC(n1Var, "onImageSizeLoaded");
        if (str.length() == 0 || !Mk.m18203OXoBRSAa(str, "file://", false, 2, null)) {
            boolean z = u.a;
            N.m18281oBRSAaY("p", "TAG");
            t.c("p", "the valid uri is required.");
        } else {
            String strSubstring = str.substring(7);
            N.m18281oBRSAaY(strSubstring, "this as java.lang.String).substring(startIndex)");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(strSubstring, options);
            n1Var.invoke(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
        }
    }
}
