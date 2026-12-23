package com.google.android.gms.ads.internal.overlay;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzo implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        long jM28529ZsNJMlCixm = 0;
        boolean zM28530sNJMlCixm = false;
        int iM28526zyhKqkFVO = 0;
        int iM28526zyhKqkFVO2 = 0;
        boolean zM28530sNJMlCixm2 = false;
        zzc zzcVar = null;
        IBinder iBinderM28552jtfZsNJMlC = null;
        IBinder iBinderM28552jtfZsNJMlC2 = null;
        IBinder iBinderM28552jtfZsNJMlC3 = null;
        IBinder iBinderM28552jtfZsNJMlC4 = null;
        String strM28519EcrQTnpuWeU = null;
        String strM28519EcrQTnpuWeU2 = null;
        IBinder iBinderM28552jtfZsNJMlC5 = null;
        String strM28519EcrQTnpuWeU3 = null;
        VersionInfoParcel versionInfoParcel = null;
        String strM28519EcrQTnpuWeU4 = null;
        com.google.android.gms.ads.internal.zzl zzlVar = null;
        IBinder iBinderM28552jtfZsNJMlC6 = null;
        String strM28519EcrQTnpuWeU5 = null;
        String strM28519EcrQTnpuWeU6 = null;
        String strM28519EcrQTnpuWeU7 = null;
        IBinder iBinderM28552jtfZsNJMlC7 = null;
        IBinder iBinderM28552jtfZsNJMlC8 = null;
        IBinder iBinderM28552jtfZsNJMlC9 = null;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 2:
                    zzcVar = (zzc) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, zzc.CREATOR);
                    break;
                case 3:
                    iBinderM28552jtfZsNJMlC = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    iBinderM28552jtfZsNJMlC2 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    iBinderM28552jtfZsNJMlC3 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    iBinderM28552jtfZsNJMlC4 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 7:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 9:
                    strM28519EcrQTnpuWeU2 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 10:
                    iBinderM28552jtfZsNJMlC5 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 11:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 12:
                    iM28526zyhKqkFVO2 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 13:
                    strM28519EcrQTnpuWeU3 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 14:
                    versionInfoParcel = (VersionInfoParcel) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, VersionInfoParcel.CREATOR);
                    break;
                case 15:
                case 20:
                case 21:
                case 22:
                case 23:
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 16:
                    strM28519EcrQTnpuWeU4 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 17:
                    zzlVar = (com.google.android.gms.ads.internal.zzl) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, com.google.android.gms.ads.internal.zzl.CREATOR);
                    break;
                case 18:
                    iBinderM28552jtfZsNJMlC6 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 19:
                    strM28519EcrQTnpuWeU5 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 24:
                    strM28519EcrQTnpuWeU6 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 25:
                    strM28519EcrQTnpuWeU7 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 26:
                    iBinderM28552jtfZsNJMlC7 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 27:
                    iBinderM28552jtfZsNJMlC8 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 28:
                    iBinderM28552jtfZsNJMlC9 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 29:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 30:
                    jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new AdOverlayInfoParcel(zzcVar, iBinderM28552jtfZsNJMlC, iBinderM28552jtfZsNJMlC2, iBinderM28552jtfZsNJMlC3, iBinderM28552jtfZsNJMlC4, strM28519EcrQTnpuWeU, zM28530sNJMlCixm, strM28519EcrQTnpuWeU2, iBinderM28552jtfZsNJMlC5, iM28526zyhKqkFVO, iM28526zyhKqkFVO2, strM28519EcrQTnpuWeU3, versionInfoParcel, strM28519EcrQTnpuWeU4, zzlVar, iBinderM28552jtfZsNJMlC6, strM28519EcrQTnpuWeU5, strM28519EcrQTnpuWeU6, strM28519EcrQTnpuWeU7, iBinderM28552jtfZsNJMlC7, iBinderM28552jtfZsNJMlC8, iBinderM28552jtfZsNJMlC9, zM28530sNJMlCixm2, jM28529ZsNJMlCixm);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AdOverlayInfoParcel[i];
    }
}
