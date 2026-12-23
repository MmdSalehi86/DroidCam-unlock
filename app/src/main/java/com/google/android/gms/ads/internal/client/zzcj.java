package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbee;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcj extends zzbee implements zzcl {
    public zzcj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAppEventListener");
    }

    @Override // com.google.android.gms.ads.internal.client.zzcl
    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final void mo26675(String str, String str2) {
        Parcel parcelM30905Cixm = m30905Cixm();
        parcelM30905Cixm.writeString(str);
        parcelM30905Cixm.writeString(str2);
        m30904DjtfZsNJ(1, parcelM30905Cixm);
    }
}
