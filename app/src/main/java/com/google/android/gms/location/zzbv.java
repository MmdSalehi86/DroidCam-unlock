package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbv implements Parcelable.Creator<SleepSegmentEvent> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SleepSegmentEvent createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        long jM28529ZsNJMlCixm = 0;
        long jM28529ZsNJMlCixm2 = 0;
        int iM28526zyhKqkFVO = 0;
        int iM28526zyhKqkFVO2 = 0;
        int iM28526zyhKqkFVO3 = 0;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            int iM28547xm = SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM);
            if (iM28547xm == 1) {
                jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 2) {
                jM28529ZsNJMlCixm2 = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 3) {
                iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm == 4) {
                iM28526zyhKqkFVO2 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else if (iM28547xm != 5) {
                SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
            } else {
                iM28526zyhKqkFVO3 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new SleepSegmentEvent(jM28529ZsNJMlCixm, jM28529ZsNJMlCixm2, iM28526zyhKqkFVO, iM28526zyhKqkFVO2, iM28526zyhKqkFVO3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SleepSegmentEvent[] newArray(int i) {
        return new SleepSegmentEvent[i];
    }
}
