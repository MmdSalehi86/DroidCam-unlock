package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeiz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhcg f37408EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzeiv f37409zyhKqkFVOX;

    public zzeiz(zzeiv zzeivVar, zzhcg zzhcgVar) {
        this.f37409zyhKqkFVOX = zzeivVar;
        this.f37408EcrQTnpuWeUzy = zzhcgVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34811zyhKqkFVOX(zzfok zzfokVar) {
        final zzeiv zzeivVar = this.f37409zyhKqkFVOX;
        Objects.requireNonNull(zzeivVar);
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzeiy
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzeivVar.getWritableDatabase();
            }
        };
        zzhcg zzhcgVar = this.f37408EcrQTnpuWeUzy;
        zzhbw.m37812OXoBRSAaYbL(zzhcgVar.mo37761MlCixm(callable), new zzeix(this, zzfokVar), zzhcgVar);
    }
}
