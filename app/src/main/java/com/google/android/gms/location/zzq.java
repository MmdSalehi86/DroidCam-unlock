package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class zzq implements Comparator<DetectedActivity> {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
        DetectedActivity detectedActivity3 = detectedActivity;
        DetectedActivity detectedActivity4 = detectedActivity2;
        Preconditions.m28484qkFVOXoB(detectedActivity3);
        Preconditions.m28484qkFVOXoB(detectedActivity4);
        int iCompareTo = Integer.valueOf(detectedActivity4.m44594x30d4d93a()).compareTo(Integer.valueOf(detectedActivity3.m44594x30d4d93a()));
        return iCompareTo == 0 ? Integer.valueOf(detectedActivity3.m44595AaYbLdH()).compareTo(Integer.valueOf(detectedActivity4.m44595AaYbLdH())) : iCompareTo;
    }
}
