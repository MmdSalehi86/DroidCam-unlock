package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzt extends com.google.android.gms.internal.common.zza implements IAccountAccessor {
    public zzt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.IAccountAccessor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Account mo28370EcrQTnpuWeUzy() {
        Parcel parcelM41437Cixm = m41437Cixm(2, m41436DjtfZsNJ());
        Account account = (Account) com.google.android.gms.internal.common.zzc.m41461EcrQTnpuWeUzy(parcelM41437Cixm, Account.CREATOR);
        parcelM41437Cixm.recycle();
        return account;
    }
}
