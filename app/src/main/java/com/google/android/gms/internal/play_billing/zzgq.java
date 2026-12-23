package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzgq {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzgq f47198ixm = new zzgq();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ConcurrentMap f47199EcrQTnpuWeUzy = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgu f47200zyhKqkFVOX = new zzgb();

    private zzgq() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzgq m44333zyhKqkFVOX() {
        return f47198ixm;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgt m44334EcrQTnpuWeUzy(Class cls) {
        Charset charset = zzfm.f47150zyhKqkFVOX;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentMap concurrentMap = this.f47199EcrQTnpuWeUzy;
        zzgt zzgtVarMo44274zyhKqkFVOX = (zzgt) concurrentMap.get(cls);
        if (zzgtVarMo44274zyhKqkFVOX == null) {
            zzgtVarMo44274zyhKqkFVOX = this.f47200zyhKqkFVOX.mo44274zyhKqkFVOX(cls);
            zzgt zzgtVar = (zzgt) concurrentMap.putIfAbsent(cls, zzgtVarMo44274zyhKqkFVOX);
            if (zzgtVar != null) {
                return zzgtVar;
            }
        }
        return zzgtVarMo44274zyhKqkFVOX;
    }
}
