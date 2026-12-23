package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbvj extends zzbee implements zzbvl {
    public zzbvj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbvl
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean mo31836RSAaYb() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(2, m30905Cixm());
        boolean zM30910zyhKqkFVOX = zzbeg.m30910zyhKqkFVOX(parcelM30903AaYbLdH);
        parcelM30903AaYbLdH.recycle();
        return zM30910zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzbvl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final IObjectWrapper mo31837ixm() {
        Parcel parcelM30903AaYbLdH = m30903AaYbLdH(1, m30905Cixm());
        IObjectWrapper iObjectWrapperM28857AaYbLdH = IObjectWrapper.Stub.m28857AaYbLdH(parcelM30903AaYbLdH.readStrongBinder());
        parcelM30903AaYbLdH.recycle();
        return iObjectWrapperM28857AaYbLdH;
    }
}
