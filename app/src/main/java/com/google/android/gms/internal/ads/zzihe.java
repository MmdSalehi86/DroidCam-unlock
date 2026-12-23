package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzihe extends Exception {
    public zzihe(int i, int i2) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 32 + String.valueOf(i2).length());
        sb.append("Unpaired surrogate at index ");
        sb.append(i);
        sb.append(" of ");
        sb.append(i2);
        super(sb.toString());
    }
}
