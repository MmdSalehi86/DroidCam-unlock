package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.internal.ads.zzblt;

/* JADX INFO: loaded from: classes2.dex */
public class MediationNativeAdConfiguration extends MediationAdConfiguration {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzblt f24688fZsNJMl;

    public MediationNativeAdConfiguration(Context context, String str, Bundle bundle, Bundle bundle2, boolean z, Location location, int i, int i2, String str2, String str3, zzblt zzbltVar) {
        super(context, str, bundle, bundle2, z, location, i, i2, str2, str3);
        this.f24688fZsNJMl = zzbltVar;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public NativeAdOptions m27463jtfZsNJMlC() {
        return zzblt.m31506x30d4d93a(this.f24688fZsNJMl);
    }
}
