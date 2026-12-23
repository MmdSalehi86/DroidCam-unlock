package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbik implements zzblg {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ SharedPreferences f29473zyhKqkFVOX;

    public zzbik(zzbio zzbioVar, SharedPreferences sharedPreferences) {
        this.f29473zyhKqkFVOX = sharedPreferences;
        Objects.requireNonNull(zzbioVar);
    }

    @Override // com.google.android.gms.internal.ads.zzblg
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Long mo31372EcrQTnpuWeUzy(String str, long j) {
        try {
            return Long.valueOf(this.f29473zyhKqkFVOX.getLong(str, j));
        } catch (ClassCastException unused) {
            return Long.valueOf(this.f29473zyhKqkFVOX.getInt(str, (int) j));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzblg
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Boolean mo31373RSAaYb(String str, boolean z) {
        try {
            return Boolean.valueOf(this.f29473zyhKqkFVOX.getBoolean(str, z));
        } catch (ClassCastException unused) {
            return Boolean.valueOf(this.f29473zyhKqkFVOX.getString(str, String.valueOf(z)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzblg
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Double mo31374ixm(String str, double d) {
        try {
            return Double.valueOf(this.f29473zyhKqkFVOX.getFloat(str, (float) d));
        } catch (ClassCastException unused) {
            return Double.valueOf(this.f29473zyhKqkFVOX.getString(str, String.valueOf(d)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzblg
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String mo31375zyhKqkFVOX(String str, String str2) {
        return this.f29473zyhKqkFVOX.getString(str, str2);
    }
}
