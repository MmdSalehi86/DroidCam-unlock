package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzlq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static volatile zzlq f46552EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzlq f46553ixm = new zzlq(true);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f46554zyhKqkFVOX;

    public zzlq() {
        this.f46554zyhKqkFVOX = new HashMap();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzlq m43354zyhKqkFVOX() {
        zzlq zzlqVar = f46552EcrQTnpuWeUzy;
        if (zzlqVar != null) {
            return zzlqVar;
        }
        synchronized (zzlq.class) {
            try {
                zzlq zzlqVar2 = f46552EcrQTnpuWeUzy;
                if (zzlqVar2 != null) {
                    return zzlqVar2;
                }
                zznt zzntVar = zznt.f46679ixm;
                zzlq zzlqVarM43384EcrQTnpuWeUzy = zzly.m43384EcrQTnpuWeUzy(zzlq.class);
                f46552EcrQTnpuWeUzy = zzlqVarM43384EcrQTnpuWeUzy;
                return zzlqVarM43384EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzmd m43355EcrQTnpuWeUzy(zznl zznlVar, int i) {
        return (zzmd) this.f46554zyhKqkFVOX.get(new zzlp(zznlVar, i));
    }

    public zzlq(boolean z) {
        this.f46554zyhKqkFVOX = Collections.EMPTY_MAP;
    }
}
