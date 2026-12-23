package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzt implements Parcelable.Creator<zzs> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzs createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        boolean zM28530sNJMlCixm = true;
        long jM28529ZsNJMlCixm = 50;
        float fM28523VOXoBRSAa = 0.0f;
        long jM28529ZsNJMlCixm2 = Long.MAX_VALUE;
        int iM28526zyhKqkFVO = Integer.MAX_VALUE;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            int iM28547xm = SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM);
            if (iM28547xm == 1) {
                zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 2) {
                jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 3) {
                fM28523VOXoBRSAa = SafeParcelReader.m28523VOXoBRSAa(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 4) {
                jM28529ZsNJMlCixm2 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm != 5) {
                SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else {
                iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzs(zM28530sNJMlCixm, jM28529ZsNJMlCixm, fM28523VOXoBRSAa, jM28529ZsNJMlCixm2, iM28526zyhKqkFVO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzs[] newArray(int i) {
        return new zzs[i];
    }
}
