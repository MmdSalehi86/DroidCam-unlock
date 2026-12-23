package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbb implements Parcelable.Creator<zzba> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzba createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        List listM28536ixm = zzba.f46033XoBRSAaYbLdHgw;
        LocationRequest locationRequest = null;
        String strM28519EcrQTnpuWeU = null;
        String strM28519EcrQTnpuWeU2 = null;
        String strM28519EcrQTnpuWeU3 = null;
        boolean zM28530sNJMlCixm = false;
        boolean zM28530sNJMlCixm2 = false;
        boolean zM28530sNJMlCixm3 = false;
        boolean zM28530sNJMlCixm4 = false;
        boolean zM28530sNJMlCixm5 = false;
        long jM28529ZsNJMlCixm = Long.MAX_VALUE;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            int iM28547xm = SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM);
            if (iM28547xm != 1) {
                switch (iM28547xm) {
                    case 5:
                        listM28536ixm = SafeParcelReader.m28536ixm(parcel, iM28543LdHgwGPDjtfZsNJM, ClientIdentity.CREATOR);
                        break;
                    case 6:
                        strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                    case 7:
                        zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                    case 8:
                        zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                    case 9:
                        zM28530sNJMlCixm3 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                    case 10:
                        strM28519EcrQTnpuWeU2 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                    case 11:
                        zM28530sNJMlCixm4 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                    case 12:
                        zM28530sNJMlCixm5 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                    case 13:
                        strM28519EcrQTnpuWeU3 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                    case 14:
                        jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                    default:
                        SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, LocationRequest.CREATOR);
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzba(locationRequest, listM28536ixm, strM28519EcrQTnpuWeU, zM28530sNJMlCixm, zM28530sNJMlCixm2, zM28530sNJMlCixm3, strM28519EcrQTnpuWeU2, zM28530sNJMlCixm4, zM28530sNJMlCixm5, strM28519EcrQTnpuWeU3, jM28529ZsNJMlCixm);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzba[] newArray(int i) {
        return new zzba[i];
    }
}
