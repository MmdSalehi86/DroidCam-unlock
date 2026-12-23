package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zae implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM28532OXoBRSAa = SafeParcelReader.m28532OXoBRSAa(parcel);
        ArrayList arrayListM28536ixm = null;
        Account account = null;
        String strM28519EcrQTnpuWeU = null;
        String strM28519EcrQTnpuWeU2 = null;
        ArrayList arrayListM28536ixm2 = null;
        String strM28519EcrQTnpuWeU3 = null;
        int iM28526zyhKqkFVO = 0;
        boolean zM28530sNJMlCixm = false;
        boolean zM28530sNJMlCixm2 = false;
        boolean zM28530sNJMlCixm3 = false;
        while (parcel.dataPosition() < iM28532OXoBRSAa) {
            int iM28543LdHgwGPDjtfZsNJM = SafeParcelReader.m28543LdHgwGPDjtfZsNJM(parcel);
            switch (SafeParcelReader.m28547xm(iM28543LdHgwGPDjtfZsNJM)) {
                case 1:
                    iM28526zyhKqkFVO = SafeParcelReader.m28526zyhKqkFVO(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 2:
                    arrayListM28536ixm = SafeParcelReader.m28536ixm(parcel, iM28543LdHgwGPDjtfZsNJM, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) SafeParcelReader.m28533RSAaYbLdHgwGP(parcel, iM28543LdHgwGPDjtfZsNJM, Account.CREATOR);
                    break;
                case 4:
                    zM28530sNJMlCixm = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 5:
                    zM28530sNJMlCixm2 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 6:
                    zM28530sNJMlCixm3 = SafeParcelReader.m28530sNJMlCixm(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 7:
                    strM28519EcrQTnpuWeU = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 8:
                    strM28519EcrQTnpuWeU2 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                case 9:
                    arrayListM28536ixm2 = SafeParcelReader.m28536ixm(parcel, iM28543LdHgwGPDjtfZsNJM, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    strM28519EcrQTnpuWeU3 = SafeParcelReader.m28519EcrQTnpuWeU(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
                default:
                    SafeParcelReader.m28528eUzyhK(parcel, iM28543LdHgwGPDjtfZsNJM);
                    break;
            }
        }
        SafeParcelReader.m28527lCixm(parcel, iM28532OXoBRSAa);
        return new GoogleSignInOptions(iM28526zyhKqkFVO, arrayListM28536ixm, account, zM28530sNJMlCixm, zM28530sNJMlCixm2, zM28530sNJMlCixm3, strM28519EcrQTnpuWeU, strM28519EcrQTnpuWeU2, arrayListM28536ixm2, strM28519EcrQTnpuWeU3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInOptions[i];
    }
}
