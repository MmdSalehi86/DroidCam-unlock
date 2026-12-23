package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zay implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        Scope[] scopeArr = null;
        int iM28526zyhKqkFVO = 0;
        int iM28526zyhKqkFVO2 = 0;
        int iM28526zyhKqkFVO3 = 0;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            int iM28547xm = SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM);
            if (iM28547xm == 1) {
                iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 2) {
                iM28526zyhKqkFVO2 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 3) {
                iM28526zyhKqkFVO3 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm != 4) {
                SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else {
                scopeArr = (Scope[]) SafeParcelReader.m28531DjtfZsNJMl(parcel, iM28543LdHgwGPDjtfZsNJM, Scope.CREATOR);
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zax(iM28526zyhKqkFVO, iM28526zyhKqkFVO2, iM28526zyhKqkFVO3, scopeArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zax[i];
    }
}
