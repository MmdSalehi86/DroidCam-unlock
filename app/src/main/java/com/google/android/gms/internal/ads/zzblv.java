package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzblv extends zzbee implements zzblx {
    public zzblv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    @Override // com.google.android.gms.internal.ads.zzblx
    public final List zzc() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(3, m30905Cixm());
        ArrayList arrayListM30911jtfZsNJMlC = zzbeg.m30911jtfZsNJMlC(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return arrayListM30911jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzblx
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final String mo31490EcrQTnpuWeUzy() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, m30905Cixm());
        String string = parcelM30903AaYbLdH.readString();
        parcelM30903AaYbLdH.recycle();
        return string;
    }
}
