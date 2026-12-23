package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zzm implements Parcelable.Creator {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m28634zyhKqkFVOX(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, getServiceRequest.f25742hKqkFVOX);
        SafeParcelWriter.m28555DjtfZs(parcel, 2, getServiceRequest.f25739EcrQTnpuWeUz);
        SafeParcelWriter.m28555DjtfZs(parcel, 3, getServiceRequest.f25731VOXoBRSAa);
        SafeParcelWriter.m28562lCixm(parcel, 4, getServiceRequest.f25732RSAaY, false);
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 5, getServiceRequest.f25740LdHgwGPDjtfZsNJM, false);
        SafeParcelWriter.m28575AaYbLdHgwGPDjtfZ(parcel, 6, getServiceRequest.f25741jtfZsNJMlC, i, false);
        SafeParcelWriter.m28581oBRSAaY(parcel, 7, getServiceRequest.f25734zyhKqkFVO, false);
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 8, getServiceRequest.f25729lCixm, i, false);
        SafeParcelWriter.m28575AaYbLdHgwGPDjtfZ(parcel, 10, getServiceRequest.f25736ZsNJMlCixm, i, false);
        SafeParcelWriter.m28575AaYbLdHgwGPDjtfZ(parcel, 11, getServiceRequest.f25730EcrQTnpuWeU, i, false);
        SafeParcelWriter.m28568ixm(parcel, 12, getServiceRequest.f25738Cixm);
        SafeParcelWriter.m28555DjtfZs(parcel, 13, getServiceRequest.f25733XoBRSAaYbLdHgw);
        SafeParcelWriter.m28568ixm(parcel, 14, getServiceRequest.f25735eUzyhK);
        SafeParcelWriter.m28562lCixm(parcel, 15, getServiceRequest.m28456x30d4d93a(), false);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        Scope[] scopeArr = GetServiceRequest.f25728YbLdHgw;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f25727OXoBRS;
        Feature[] featureArr2 = featureArr;
        String strM28519EcrQTnpuWeU = null;
        IBinder iBinderM28552jtfZsNJMlC = null;
        Account account = null;
        String strM28519EcrQTnpuWeU2 = null;
        int iM28526zyhKqkFVO = 0;
        int iM28526zyhKqkFVO2 = 0;
        int iM28526zyhKqkFVO3 = 0;
        boolean zM28530sNJMlCixm = false;
        int iM28526zyhKqkFVO4 = 0;
        boolean zM28530sNJMlCixm2 = false;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 1:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 2:
                    iM28526zyhKqkFVO2 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 3:
                    iM28526zyhKqkFVO3 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 4:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    iBinderM28552jtfZsNJMlC = SafeParcelReader.m28552jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.m28531DjtfZsNJMl(parcel, iM28543LdHgwGPDjtfZsNJM, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.m28546jtfZsNJMlC(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 10:
                    featureArr = (Feature[]) SafeParcelReader.m28531DjtfZsNJMl(parcel, iM28543LdHgwGPDjtfZsNJM, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) SafeParcelReader.m28531DjtfZsNJMl(parcel, iM28543LdHgwGPDjtfZsNJM, Feature.CREATOR);
                    break;
                case 12:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 13:
                    iM28526zyhKqkFVO4 = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 14:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 15:
                    strM28519EcrQTnpuWeU2 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new GetServiceRequest(iM28526zyhKqkFVO, iM28526zyhKqkFVO2, iM28526zyhKqkFVO3, strM28519EcrQTnpuWeU, iBinderM28552jtfZsNJMlC, scopeArr, bundle, account, featureArr, featureArr2, zM28530sNJMlCixm, iM28526zyhKqkFVO4, zM28530sNJMlCixm2, strM28519EcrQTnpuWeU2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
