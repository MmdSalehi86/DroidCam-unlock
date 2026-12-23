package com.vungle.ads.internal.downloader;

import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static boolean a(b bVar) {
        N.m18278jtfZsNJMlC(bVar, "error");
        if (bVar.b() != 1) {
            return false;
        }
        int iC = bVar.c();
        if (iC != -1 && iC != 408 && iC != 500) {
            switch (iC) {
                case 502:
                case 503:
                case 504:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }
}
