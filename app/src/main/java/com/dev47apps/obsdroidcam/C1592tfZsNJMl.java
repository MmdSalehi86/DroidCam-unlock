package com.dev47apps.obsdroidcam;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᐁtᗤâ㠯Ûᝏf㐐Áዷà㘱Zᛟè㥽Ùㅏs㷳NᄻJⴥÀኤð㓗M㰓éᔔúᘟl, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1592tfZsNJMl extends CancellationException {
    public C1592tfZsNJMl() {
        super("Child of the scoped flow was cancelled");
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
