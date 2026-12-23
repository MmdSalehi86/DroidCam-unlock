package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        Bundle bundleM28546jtfZsNJMlC = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int iM28526zyhKqkFVO = 0;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            int iM28547xm = SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM);
            if (iM28547xm == 1) {
                bundleM28546jtfZsNJMlC = SafeParcelReader.m28546jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 2) {
                featureArr = (Feature[]) SafeParcelReader.m28531DjtfZsNJMl(parcel, iM28543LdHgwGPDjtfZsNJM, Feature.CREATOR);
            } else if (iM28547xm == 3) {
                iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm != 4) {
                SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else {
                connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, ConnectionTelemetryConfiguration.CREATOR);
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzj(bundleM28546jtfZsNJMlC, featureArr, iM28526zyhKqkFVO, connectionTelemetryConfiguration);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzj[i];
    }
}
