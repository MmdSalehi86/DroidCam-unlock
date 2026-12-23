package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzblu implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        int iM28526zyhKqkFVO = 0;
        boolean zM28530sNJMlCixm = false;
        int iM28526zyhKqkFVO2 = 0;
        boolean zM28530sNJMlCixm2 = false;
        int iM28526zyhKqkFVO3 = 0;
        boolean zM28530sNJMlCixm3 = false;
        int iM28526zyhKqkFVO4 = 0;
        int iM28526zyhKqkFVO5 = 0;
        boolean zM28530sNJMlCixm4 = false;
        int iM28526zyhKqkFVO6 = 0;
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = null;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 1:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 2:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    iM28526zyhKqkFVO2 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    iM28526zyhKqkFVO3 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    zzfwVar = (com.google.android.gms.ads.internal.client.zzfw) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, com.google.android.gms.ads.internal.client.zzfw.CREATOR);
                    break;
                case 7:
                    zM28530sNJMlCixm3 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    iM28526zyhKqkFVO4 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 9:
                    iM28526zyhKqkFVO5 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 10:
                    zM28530sNJMlCixm4 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 11:
                    iM28526zyhKqkFVO6 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzblt(iM28526zyhKqkFVO, zM28530sNJMlCixm, iM28526zyhKqkFVO2, zM28530sNJMlCixm2, iM28526zyhKqkFVO3, zzfwVar, zM28530sNJMlCixm3, iM28526zyhKqkFVO4, iM28526zyhKqkFVO5, zM28530sNJMlCixm4, iM28526zyhKqkFVO6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzblt[i];
    }
}
