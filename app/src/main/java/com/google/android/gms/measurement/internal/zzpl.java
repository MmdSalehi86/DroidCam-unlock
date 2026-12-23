package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zzpl implements Parcelable.Creator {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m45588zyhKqkFVOX(zzpk zzpkVar, Parcel parcel, int i) {
        int i2 = zzpkVar.f48842hKqkFVOX;
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, i2);
        SafeParcelWriter.m28562lCixm(parcel, 2, zzpkVar.f48839EcrQTnpuWeUz, false);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 3, zzpkVar.f48836VOXoBRSAa);
        SafeParcelWriter.m28580zyhKqkFVOX(parcel, 4, zzpkVar.f48837RSAaY, false);
        SafeParcelWriter.m28557fZsNJMl(parcel, 5, null, false);
        SafeParcelWriter.m28562lCixm(parcel, 6, zzpkVar.f48840LdHgwGPDjtfZsNJM, false);
        SafeParcelWriter.m28562lCixm(parcel, 7, zzpkVar.f48841jtfZsNJMlC, false);
        SafeParcelWriter.m28570puWeUzyhK(parcel, 8, zzpkVar.f48838zyhKqkFVO, false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        String strM28519EcrQTnpuWeU = null;
        Long lM28522EcrQTnpuWeU = null;
        Float fM28524RSAaY = null;
        String strM28519EcrQTnpuWeU2 = null;
        String strM28519EcrQTnpuWeU3 = null;
        Double dM28538EcrQTnpuWeUz = null;
        long jM28529ZsNJMlCixm = 0;
        int iM28526zyhKqkFVO = 0;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 1:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 2:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    jM28529ZsNJMlCixm = SafeParcelReader.m28529ZsNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    lM28522EcrQTnpuWeU = SafeParcelReader.m28522EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    fM28524RSAaY = SafeParcelReader.m28524RSAaY(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    strM28519EcrQTnpuWeU2 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 7:
                    strM28519EcrQTnpuWeU3 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    dM28538EcrQTnpuWeUz = SafeParcelReader.m28538EcrQTnpuWeUz(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new zzpk(iM28526zyhKqkFVO, strM28519EcrQTnpuWeU, jM28529ZsNJMlCixm, lM28522EcrQTnpuWeU, fM28524RSAaY, strM28519EcrQTnpuWeU2, strM28519EcrQTnpuWeU3, dM28538EcrQTnpuWeUz);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzpk[i];
    }
}
