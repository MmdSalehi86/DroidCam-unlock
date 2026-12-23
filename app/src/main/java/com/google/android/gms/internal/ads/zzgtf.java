package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgtf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgte f41720EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzgte f41721ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f41722zyhKqkFVOX;

    public /* synthetic */ zzgtf(String str, byte[] bArr) {
        zzgte zzgteVar = new zzgte();
        this.f41720EcrQTnpuWeUzy = zzgteVar;
        this.f41721ixm = zzgteVar;
        str.getClass();
        this.f41722zyhKqkFVOX = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f41722zyhKqkFVOX);
        sb.append('{');
        zzgte zzgteVar = this.f41720EcrQTnpuWeUzy.f41718EcrQTnpuWeUzy;
        String str = "";
        while (zzgteVar != null) {
            Object obj = zzgteVar.f41719zyhKqkFVOX;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            zzgteVar = zzgteVar.f41718EcrQTnpuWeUzy;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgtf m37371zyhKqkFVOX(Object obj) {
        zzgte zzgteVar = new zzgte();
        this.f41721ixm.f41718EcrQTnpuWeUzy = zzgteVar;
        this.f41721ixm = zzgteVar;
        zzgteVar.f41719zyhKqkFVOX = obj;
        return this;
    }
}
