package com.google.android.gms.ads.internal.client;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzo implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        long jM28529ZsNJMlCixm = 0;
        long jM28529ZsNJMlCixm2 = 0;
        long jM28529ZsNJMlCixm3 = 0;
        int iM28526zyhKqkFVO = 0;
        int iM28526zyhKqkFVO2 = 0;
        boolean zM28530sNJMlCixm = false;
        int iM28526zyhKqkFVO3 = 0;
        boolean zM28530sNJMlCixm2 = false;
        boolean zM28530sNJMlCixm3 = false;
        int iM28526zyhKqkFVO4 = 0;
        int iM28526zyhKqkFVO5 = 0;
        int iM28526zyhKqkFVO6 = 0;
        Bundle bundleM28546jtfZsNJMlC = null;
        ArrayList arrayListM28549OXoBRSAaYbL = null;
        String strM28519EcrQTnpuWeU = null;
        zzft zzftVar = null;
        Location location = null;
        String strM28519EcrQTnpuWeU2 = null;
        Bundle bundleM28546jtfZsNJMlC2 = null;
        Bundle bundleM28546jtfZsNJMlC3 = null;
        ArrayList arrayListM28549OXoBRSAaYbL2 = null;
        String strM28519EcrQTnpuWeU3 = null;
        String strM28519EcrQTnpuWeU4 = null;
        zzc zzcVar = null;
        String strM28519EcrQTnpuWeU5 = null;
        ArrayList arrayListM28549OXoBRSAaYbL3 = null;
        String strM28519EcrQTnpuWeU6 = null;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 1:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 2:
                    jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    bundleM28546jtfZsNJMlC = SafeParcelReader.m28546jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    iM28526zyhKqkFVO2 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    arrayListM28549OXoBRSAaYbL = SafeParcelReader.m28549OXoBRSAaYbL(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 7:
                    iM28526zyhKqkFVO3 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 9:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 10:
                    zzftVar = (zzft) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, zzft.CREATOR);
                    break;
                case 11:
                    location = (Location) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, Location.CREATOR);
                    break;
                case 12:
                    strM28519EcrQTnpuWeU2 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 13:
                    bundleM28546jtfZsNJMlC2 = SafeParcelReader.m28546jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 14:
                    bundleM28546jtfZsNJMlC3 = SafeParcelReader.m28546jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 15:
                    arrayListM28549OXoBRSAaYbL2 = SafeParcelReader.m28549OXoBRSAaYbL(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 16:
                    strM28519EcrQTnpuWeU3 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 17:
                    strM28519EcrQTnpuWeU4 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 18:
                    zM28530sNJMlCixm3 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 19:
                    zzcVar = (zzc) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, zzc.CREATOR);
                    break;
                case 20:
                    iM28526zyhKqkFVO4 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 21:
                    strM28519EcrQTnpuWeU5 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 22:
                    arrayListM28549OXoBRSAaYbL3 = SafeParcelReader.m28549OXoBRSAaYbL(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 23:
                    iM28526zyhKqkFVO5 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 24:
                    strM28519EcrQTnpuWeU6 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 25:
                    iM28526zyhKqkFVO6 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 26:
                    jM28529ZsNJMlCixm2 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 27:
                    jM28529ZsNJMlCixm3 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzm(iM28526zyhKqkFVO, jM28529ZsNJMlCixm, bundleM28546jtfZsNJMlC, iM28526zyhKqkFVO2, arrayListM28549OXoBRSAaYbL, zM28530sNJMlCixm, iM28526zyhKqkFVO3, zM28530sNJMlCixm2, strM28519EcrQTnpuWeU, zzftVar, location, strM28519EcrQTnpuWeU2, bundleM28546jtfZsNJMlC2, bundleM28546jtfZsNJMlC3, arrayListM28549OXoBRSAaYbL2, strM28519EcrQTnpuWeU3, strM28519EcrQTnpuWeU4, zM28530sNJMlCixm3, zzcVar, iM28526zyhKqkFVO4, strM28519EcrQTnpuWeU5, arrayListM28549OXoBRSAaYbL3, iM28526zyhKqkFVO5, strM28519EcrQTnpuWeU6, iM28526zyhKqkFVO6, jM28529ZsNJMlCixm2, jM28529ZsNJMlCixm3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzm[i];
    }
}
