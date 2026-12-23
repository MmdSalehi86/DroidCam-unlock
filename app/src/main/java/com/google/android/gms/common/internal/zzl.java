package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrM28518fZsNJMl = null;
        int[] iArrM28518fZsNJMl2 = null;
        boolean zM28530sNJMlCixm = false;
        boolean zM28530sNJMlCixm2 = false;
        int iM28526zyhKqkFVO = 0;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    iArrM28518fZsNJMl = SafeParcelReader.m28518fZsNJMl(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    iArrM28518fZsNJMl2 = SafeParcelReader.m28518fZsNJMl(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zM28530sNJMlCixm, zM28530sNJMlCixm2, iArrM28518fZsNJMl, iM28526zyhKqkFVO, iArrM28518fZsNJMl2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionTelemetryConfiguration[i];
    }
}
