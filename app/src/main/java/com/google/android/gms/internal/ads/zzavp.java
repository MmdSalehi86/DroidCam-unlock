package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class zzavp implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        int length;
        zzavq zzavqVar = (zzavq) obj;
        zzavq zzavqVar2 = (zzavq) obj2;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = zzavqVar.f28558zyhKqkFVOX.length;
            if (i >= length || i2 >= zzavqVar2.f28558zyhKqkFVOX.length) {
                break;
            }
            int iCompare = Integer.compare(zzavq.m30230qkFVOXoBRSAaY(zzavqVar.m30232EcrQTnpuWeUzy(i)), zzavq.m30230qkFVOXoBRSAaY(zzavqVar2.m30232EcrQTnpuWeUzy(i2)));
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
            i2++;
        }
        return Integer.compare(length, zzavqVar2.f28558zyhKqkFVOX.length);
    }
}
