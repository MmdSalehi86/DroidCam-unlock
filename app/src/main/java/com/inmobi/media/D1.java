package com.inmobi.media;

import com.iab.omid.library.inmobi.processor.kw.xBrkh;

/* JADX INFO: loaded from: classes3.dex */
public final class D1 extends C2645ba {
    public final int g;
    public final String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D1(String str, int i, String str2) {
        super(xBrkh.ttzGwIDmyhoq, "AppExitReasonEvent", Hl.a("reason - " + i + " description - " + (str == null ? "ApplicationExit" : str), str2));
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "trace");
        this.g = i;
        this.h = str2;
    }
}
