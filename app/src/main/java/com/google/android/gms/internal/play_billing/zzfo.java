package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class zzfo extends IOException {
    public zzfo(IOException iOException) {
        super(iOException.getMessage(), iOException);
    }

    public zzfo(String str) {
        super(str);
    }
}
