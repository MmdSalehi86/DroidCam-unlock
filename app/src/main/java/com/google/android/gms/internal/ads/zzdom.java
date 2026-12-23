package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzdom implements zzbpq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfsc f35833EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfqg f35834RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.client.zzv f35835ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final WeakReference f35836zyhKqkFVOX;

    public /* synthetic */ zzdom(zzdon zzdonVar, zzfsc zzfscVar, com.google.android.gms.ads.internal.util.client.zzv zzvVar, zzfqg zzfqgVar, byte[] bArr) {
        this.f35836zyhKqkFVOX = new WeakReference(zzdonVar);
        this.f35833EcrQTnpuWeUzy = zzfscVar;
        this.f35835ixm = zzvVar;
        this.f35834RSAaYb = zzfqgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzdon zzdonVar = (zzdon) this.f35836zyhKqkFVOX.get();
        String str = (String) map.get("u");
        if (zzdonVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f35833EcrQTnpuWeUzy.m36125EcrQTnpuWeUzy(str, this.f35835ixm, this.f35834RSAaYb, zzdonVar.m33899EcrQTnpuWeUz());
    }
}
