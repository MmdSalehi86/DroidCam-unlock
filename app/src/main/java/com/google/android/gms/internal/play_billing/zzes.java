package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzes {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static volatile zzes f47077EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzes f47078ixm = new zzes(true);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f47079zyhKqkFVOX;

    public zzes() {
        this.f47079zyhKqkFVOX = new HashMap();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzes m44185zyhKqkFVOX() {
        zzes zzesVar = f47077EcrQTnpuWeUzy;
        if (zzesVar != null) {
            return zzesVar;
        }
        synchronized (zzes.class) {
            try {
                zzes zzesVar2 = f47077EcrQTnpuWeUzy;
                if (zzesVar2 != null) {
                    return zzesVar2;
                }
                int i = zzdt.f47039zyhKqkFVOX;
                zzes zzesVarM44213EcrQTnpuWeUzy = zzfa.m44213EcrQTnpuWeUzy(zzes.class);
                f47077EcrQTnpuWeUzy = zzesVarM44213EcrQTnpuWeUzy;
                return zzesVarM44213EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzff m44186EcrQTnpuWeUzy(zzgj zzgjVar, int i) {
        return (zzff) this.f47079zyhKqkFVOX.get(new zzer(zzgjVar, i));
    }

    public zzes(boolean z) {
        this.f47079zyhKqkFVOX = Collections.EMPTY_MAP;
    }
}
