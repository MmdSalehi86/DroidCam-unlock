package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.internal.ads.zzbjq;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzink;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzk implements zzbjq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ Bundle f24554EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ Uri f24555RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ Context f24556ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbjr f24557zyhKqkFVOX;

    public zzk(zzs zzsVar, zzbjr zzbjrVar, Bundle bundle, Context context, Uri uri) {
        this.f24557zyhKqkFVOX = zzbjrVar;
        this.f24554EcrQTnpuWeUzy = bundle;
        this.f24556ixm = context;
        this.f24555RSAaYb = uri;
        Objects.requireNonNull(zzsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbjq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo27261zyhKqkFVOX() {
        zzbjr zzbjrVar = this.f24557zyhKqkFVOX;
        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder(zzbjrVar.m31432ixm());
        zzs.m27279XoBRSAaYbLdHgw(builder, this.f24554EcrQTnpuWeUzy);
        CustomTabsIntent customTabsIntentM1716zyhKqkFVOX = builder.m1716zyhKqkFVOX();
        Intent intent = customTabsIntentM1716zyhKqkFVOX.f1937zyhKqkFVOX;
        Context context = this.f24556ixm;
        intent.setPackage(zzink.m40072zyhKqkFVOX(context));
        customTabsIntentM1716zyhKqkFVOX.m1697zyhKqkFVOX(context, this.f24555RSAaYb);
        zzbjrVar.m31430EcrQTnpuWeUzy((Activity) context);
    }
}
