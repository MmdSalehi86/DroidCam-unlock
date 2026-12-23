package com.google.android.gms.ads.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzm implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        boolean zM28530sNJMlCixm = false;
        boolean zM28530sNJMlCixm2 = false;
        boolean zM28530sNJMlCixm3 = false;
        int iM28526zyhKqkFVO = 0;
        boolean zM28530sNJMlCixm4 = false;
        boolean zM28530sNJMlCixm5 = false;
        boolean zM28530sNJMlCixm6 = false;
        float fM28523VOXoBRSAa = 0.0f;
        String strM28519EcrQTnpuWeU = null;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 2:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    zM28530sNJMlCixm3 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    fM28523VOXoBRSAa = SafeParcelReader.m28523VOXoBRSAa(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 7:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    zM28530sNJMlCixm4 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 9:
                    zM28530sNJMlCixm5 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 10:
                    zM28530sNJMlCixm6 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzl(zM28530sNJMlCixm, zM28530sNJMlCixm2, strM28519EcrQTnpuWeU, zM28530sNJMlCixm3, fM28523VOXoBRSAa, iM28526zyhKqkFVO, zM28530sNJMlCixm4, zM28530sNJMlCixm5, zM28530sNJMlCixm6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzl[i];
    }
}
