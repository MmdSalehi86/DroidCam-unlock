package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbf implements Parcelable.Creator<zzbe> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbe createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        String strM28519EcrQTnpuWeU = null;
        int iM28526zyhKqkFVO = 0;
        short sM28535Cixm = 0;
        int iM28526zyhKqkFVO2 = 0;
        double dM28553hKqkFVOX = 0.0d;
        double dM28553hKqkFVOX2 = 0.0d;
        float fM28523VOXoBRSAa = 0.0f;
        long jM28529ZsNJMlCixm = 0;
        int iM28526zyhKqkFVO3 = -1;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 1:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 2:
                    jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    sM28535Cixm = SafeParcelReader.m28535Cixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    dM28553hKqkFVOX = SafeParcelReader.m28553hKqkFVOX(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    dM28553hKqkFVOX2 = SafeParcelReader.m28553hKqkFVOX(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    fM28523VOXoBRSAa = SafeParcelReader.m28523VOXoBRSAa(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 7:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    iM28526zyhKqkFVO2 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 9:
                    iM28526zyhKqkFVO3 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzbe(strM28519EcrQTnpuWeU, iM28526zyhKqkFVO, sM28535Cixm, dM28553hKqkFVOX, dM28553hKqkFVOX2, fM28523VOXoBRSAa, jM28529ZsNJMlCixm, iM28526zyhKqkFVO2, iM28526zyhKqkFVO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbe[] newArray(int i) {
        return new zzbe[i];
    }
}
