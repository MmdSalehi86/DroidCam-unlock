package com.google.android.gms.internal.ads;

import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes2.dex */
final class zzasi extends zzasj {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final byte[] f28304EcrQTnpuWeUz;

    public zzasi(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.f28304EcrQTnpuWeUz = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzasj, java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.f28304EcrQTnpuWeUz;
    }
}
