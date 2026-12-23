package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzag implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        long jM28529ZsNJMlCixm = 0;
        long jM28529ZsNJMlCixm2 = 0;
        int iM28526zyhKqkFVO = 0;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            int iM28547xm = SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM);
            if (iM28547xm == 1) {
                jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 2) {
                iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm != 3) {
                SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else {
                jM28529ZsNJMlCixm2 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzaf(jM28529ZsNJMlCixm, iM28526zyhKqkFVO, jM28529ZsNJMlCixm2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzaf[i];
    }
}
