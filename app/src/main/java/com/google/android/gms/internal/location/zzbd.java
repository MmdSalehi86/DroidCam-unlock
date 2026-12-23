package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbd implements Parcelable.Creator<zzbc> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbc createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        int iM28526zyhKqkFVO = 1;
        zzba zzbaVar = null;
        IBinder iBinderM28552jtfZsNJMlC = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderM28552jtfZsNJMlC2 = null;
        IBinder iBinderM28552jtfZsNJMlC3 = null;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 1:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 2:
                    zzbaVar = (zzba) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, zzba.CREATOR);
                    break;
                case 3:
                    iBinderM28552jtfZsNJMlC = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderM28552jtfZsNJMlC2 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    iBinderM28552jtfZsNJMlC3 = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzbc(iM28526zyhKqkFVO, zzbaVar, iBinderM28552jtfZsNJMlC, pendingIntent, iBinderM28552jtfZsNJMlC2, iBinderM28552jtfZsNJMlC3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzbc[] newArray(int i) {
        return new zzbc[i];
    }
}
