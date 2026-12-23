package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzs implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        boolean zM28530sNJMlCixm = false;
        int iM28526zyhKqkFVO = 0;
        boolean zM28530sNJMlCixm2 = false;
        boolean zM28530sNJMlCixm3 = false;
        int iM28526zyhKqkFVO2 = 0;
        int iM28526zyhKqkFVO3 = 0;
        long jM28529ZsNJMlCixm = 0;
        long jM28529ZsNJMlCixm2 = 0;
        long jM28529ZsNJMlCixm3 = 0;
        long jM28529ZsNJMlCixm4 = 0;
        long jM28529ZsNJMlCixm5 = 0;
        long jM28529ZsNJMlCixm6 = 0;
        long jM28529ZsNJMlCixm7 = 0;
        String strM28519EcrQTnpuWeU = "";
        String strM28519EcrQTnpuWeU2 = strM28519EcrQTnpuWeU;
        String strM28519EcrQTnpuWeU3 = strM28519EcrQTnpuWeU2;
        String strM28519EcrQTnpuWeU4 = strM28519EcrQTnpuWeU3;
        String strM28519EcrQTnpuWeU5 = null;
        String strM28519EcrQTnpuWeU6 = null;
        String strM28519EcrQTnpuWeU7 = null;
        String strM28519EcrQTnpuWeU8 = null;
        String strM28519EcrQTnpuWeU9 = null;
        String strM28519EcrQTnpuWeU10 = null;
        Boolean boolM28545AaYbLdHgwGPDjtfZ = null;
        ArrayList arrayListM28549OXoBRSAaYbL = null;
        String strM28519EcrQTnpuWeU11 = null;
        String strM28519EcrQTnpuWeU12 = null;
        int iM28526zyhKqkFVO4 = 100;
        boolean zM28530sNJMlCixm4 = true;
        boolean zM28530sNJMlCixm5 = true;
        long jM28529ZsNJMlCixm8 = -2147483648L;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 2:
                    strM28519EcrQTnpuWeU5 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    strM28519EcrQTnpuWeU6 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    strM28519EcrQTnpuWeU7 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    strM28519EcrQTnpuWeU8 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 7:
                    jM28529ZsNJMlCixm2 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    strM28519EcrQTnpuWeU9 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 9:
                    zM28530sNJMlCixm4 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 10:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 11:
                    jM28529ZsNJMlCixm8 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 12:
                    strM28519EcrQTnpuWeU10 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 13:
                case 17:
                case 19:
                case 20:
                case 24:
                case 33:
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 14:
                    jM28529ZsNJMlCixm3 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 15:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 16:
                    zM28530sNJMlCixm5 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 18:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 21:
                    boolM28545AaYbLdHgwGPDjtfZ = SafeParcelReader.m28545AaYbLdHgwGPDjtfZ(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 22:
                    jM28529ZsNJMlCixm4 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 23:
                    arrayListM28549OXoBRSAaYbL = SafeParcelReader.m28549OXoBRSAaYbL(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 25:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 26:
                    strM28519EcrQTnpuWeU2 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 27:
                    strM28519EcrQTnpuWeU11 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 28:
                    zM28530sNJMlCixm3 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 29:
                    jM28529ZsNJMlCixm5 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 30:
                    iM28526zyhKqkFVO4 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 31:
                    strM28519EcrQTnpuWeU3 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 32:
                    iM28526zyhKqkFVO2 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 34:
                    jM28529ZsNJMlCixm6 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 35:
                    strM28519EcrQTnpuWeU12 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 36:
                    strM28519EcrQTnpuWeU4 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 37:
                    jM28529ZsNJMlCixm7 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 38:
                    iM28526zyhKqkFVO3 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzr(strM28519EcrQTnpuWeU5, strM28519EcrQTnpuWeU6, strM28519EcrQTnpuWeU7, strM28519EcrQTnpuWeU8, jM28529ZsNJMlCixm, jM28529ZsNJMlCixm2, strM28519EcrQTnpuWeU9, zM28530sNJMlCixm4, zM28530sNJMlCixm, jM28529ZsNJMlCixm8, strM28519EcrQTnpuWeU10, jM28529ZsNJMlCixm3, iM28526zyhKqkFVO, zM28530sNJMlCixm5, zM28530sNJMlCixm2, boolM28545AaYbLdHgwGPDjtfZ, jM28529ZsNJMlCixm4, arrayListM28549OXoBRSAaYbL, strM28519EcrQTnpuWeU, strM28519EcrQTnpuWeU2, strM28519EcrQTnpuWeU11, zM28530sNJMlCixm3, jM28529ZsNJMlCixm5, iM28526zyhKqkFVO4, strM28519EcrQTnpuWeU3, iM28526zyhKqkFVO2, jM28529ZsNJMlCixm6, strM28519EcrQTnpuWeU12, strM28519EcrQTnpuWeU4, jM28529ZsNJMlCixm7, iM28526zyhKqkFVO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzr[i];
    }
}
