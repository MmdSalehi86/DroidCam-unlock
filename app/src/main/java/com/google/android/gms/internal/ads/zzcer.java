package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcer implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        String strM28519EcrQTnpuWeU = null;
        String strM28519EcrQTnpuWeU2 = null;
        com.google.android.gms.ads.internal.client.zzr zzrVar = null;
        com.google.android.gms.ads.internal.client.zzm zzmVar = null;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            int iM28547xm = SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM);
            if (iM28547xm == 1) {
                strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 2) {
                strM28519EcrQTnpuWeU2 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 3) {
                zzrVar = (com.google.android.gms.ads.internal.client.zzr) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, com.google.android.gms.ads.internal.client.zzr.CREATOR);
            } else if (iM28547xm != 4) {
                SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else {
                zzmVar = (com.google.android.gms.ads.internal.client.zzm) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, com.google.android.gms.ads.internal.client.zzm.CREATOR);
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzceq(strM28519EcrQTnpuWeU, strM28519EcrQTnpuWeU2, zzrVar, zzmVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzceq[i];
    }
}
