package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzido {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static volatile zzido f43381EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzido f43382ixm = new zzido(true);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f43383zyhKqkFVOX;

    public zzido() {
        this.f43383zyhKqkFVOX = new HashMap();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzido m39542EcrQTnpuWeUzy() {
        zzido zzidoVar = f43381EcrQTnpuWeUzy;
        if (zzidoVar != null) {
            return zzidoVar;
        }
        synchronized (zzido.class) {
            try {
                zzido zzidoVar2 = f43381EcrQTnpuWeUzy;
                if (zzidoVar2 != null) {
                    return zzidoVar2;
                }
                int i = zzicn.f43314zyhKqkFVOX;
                zzido zzidoVarM39574EcrQTnpuWeUzy = zzidw.m39574EcrQTnpuWeUzy(zzido.class);
                f43381EcrQTnpuWeUzy = zzidoVarM39574EcrQTnpuWeUzy;
                return zzidoVarM39574EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzido m39543zyhKqkFVOX() {
        int i = zzicn.f43314zyhKqkFVOX;
        return f43382ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zziec m39544ixm(zzifp zzifpVar, int i) {
        return (zziec) this.f43383zyhKqkFVOX.get(new zzidn(zzifpVar, i));
    }

    public zzido(boolean z) {
        this.f43383zyhKqkFVOX = Collections.EMPTY_MAP;
    }
}
