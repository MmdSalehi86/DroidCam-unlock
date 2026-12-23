package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccd extends zzbee implements zzccf {
    public zzccd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
    }

    @Override // com.google.android.gms.internal.ads.zzccf
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int mo32130RSAaYb() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, m30905Cixm());
        int i = parcelM30903AaYbLdH.readInt();
        parcelM30903AaYbLdH.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzccf
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String mo32131ixm() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, m30905Cixm());
        String string = parcelM30903AaYbLdH.readString();
        parcelM30903AaYbLdH.recycle();
        return string;
    }
}
