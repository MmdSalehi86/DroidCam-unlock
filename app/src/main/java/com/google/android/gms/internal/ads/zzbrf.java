package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbrf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        long jM28529ZsNJMlCixm = 0;
        boolean zM28530sNJMlCixm = false;
        int iM28526zyhKqkFVO = 0;
        boolean zM28530sNJMlCixm2 = false;
        String strM28519EcrQTnpuWeU = null;
        byte[] bArrM28548qkFVOXoBRSAaY = null;
        String[] strArrM28550zyhKqkFVOX = null;
        String[] strArrM28550zyhKqkFVOX2 = null;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 1:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 2:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    bArrM28548qkFVOXoBRSAaY = SafeParcelReader.m28548qkFVOXoBRSAaY(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    strArrM28550zyhKqkFVOX = SafeParcelReader.m28550zyhKqkFVOX(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    strArrM28550zyhKqkFVOX2 = SafeParcelReader.m28550zyhKqkFVOX(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 7:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzbre(zM28530sNJMlCixm, strM28519EcrQTnpuWeU, iM28526zyhKqkFVO, bArrM28548qkFVOXoBRSAaY, strArrM28550zyhKqkFVOX, strArrM28550zyhKqkFVOX2, zM28530sNJMlCixm2, jM28529ZsNJMlCixm);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbre[i];
    }
}
