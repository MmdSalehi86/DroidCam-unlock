package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        String strM28519EcrQTnpuWeU = null;
        String strM28519EcrQTnpuWeU2 = null;
        ArrayList arrayListM28549OXoBRSAaYbL = null;
        ArrayList arrayListM28549OXoBRSAaYbL2 = null;
        boolean zM28530sNJMlCixm = false;
        boolean zM28530sNJMlCixm2 = false;
        boolean zM28530sNJMlCixm3 = false;
        boolean zM28530sNJMlCixm4 = false;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 2:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    strM28519EcrQTnpuWeU2 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    arrayListM28549OXoBRSAaYbL = SafeParcelReader.m28549OXoBRSAaYbL(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 7:
                    zM28530sNJMlCixm3 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    zM28530sNJMlCixm4 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 9:
                    arrayListM28549OXoBRSAaYbL2 = SafeParcelReader.m28549OXoBRSAaYbL(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzcdk(strM28519EcrQTnpuWeU, strM28519EcrQTnpuWeU2, zM28530sNJMlCixm, zM28530sNJMlCixm2, arrayListM28549OXoBRSAaYbL, zM28530sNJMlCixm3, zM28530sNJMlCixm4, arrayListM28549OXoBRSAaYbL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzcdk[i];
    }
}
