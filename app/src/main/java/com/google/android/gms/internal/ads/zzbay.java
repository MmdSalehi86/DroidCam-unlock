package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbay extends zzazh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f28980EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f28981ixm;

    public zzbay() {
        this.f28980EcrQTnpuWeUzy = -1L;
        this.f28981ixm = -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzazh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final HashMap mo30635zyhKqkFVOX() {
        HashMap map = new HashMap();
        map.put(0, Long.valueOf(this.f28980EcrQTnpuWeUzy));
        map.put(1, Long.valueOf(this.f28981ixm));
        return map;
    }

    public zzbay(String str) {
        this.f28980EcrQTnpuWeUzy = -1L;
        this.f28981ixm = -1L;
        HashMap mapM30634EcrQTnpuWeUzy = zzazh.m30634EcrQTnpuWeUzy(str);
        if (mapM30634EcrQTnpuWeUzy != null) {
            this.f28980EcrQTnpuWeUzy = ((Long) mapM30634EcrQTnpuWeUzy.get(0)).longValue();
            this.f28981ixm = ((Long) mapM30634EcrQTnpuWeUzy.get(1)).longValue();
        }
    }
}
