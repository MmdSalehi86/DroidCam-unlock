package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
final class zznt {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zznt f46679ixm = new zznt();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ConcurrentMap f46680EcrQTnpuWeUzy = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zznx f46681zyhKqkFVOX = new zznc();

    private zznt() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zznt m43515zyhKqkFVOX() {
        return f46679ixm;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zznw m43516EcrQTnpuWeUzy(Class cls) {
        zzmo.m43434zyhKqkFVOX(cls, "messageType");
        ConcurrentMap concurrentMap = this.f46680EcrQTnpuWeUzy;
        zznw zznwVarMo43450zyhKqkFVOX = (zznw) concurrentMap.get(cls);
        if (zznwVarMo43450zyhKqkFVOX == null) {
            zznwVarMo43450zyhKqkFVOX = this.f46681zyhKqkFVOX.mo43450zyhKqkFVOX(cls);
            zzmo.m43434zyhKqkFVOX(cls, "messageType");
            zznw zznwVar = (zznw) concurrentMap.putIfAbsent(cls, zznwVarMo43450zyhKqkFVOX);
            if (zznwVar != null) {
                return zznwVar;
            }
        }
        return zznwVarMo43450zyhKqkFVOX;
    }
}
