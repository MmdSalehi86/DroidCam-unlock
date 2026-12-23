package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
final class zzaoa {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f27664EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f27665RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f27666ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f27667zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f27668jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f27669oBRSAaY;

    public zzaoa(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f27667zyhKqkFVOX = i;
        this.f27664EcrQTnpuWeUzy = i2;
        this.f27666ixm = i3;
        this.f27665RSAaYb = i4;
        this.f27669oBRSAaY = i5;
        this.f27668jtfZsNJMlC = i6;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzaoa m29789zyhKqkFVOX(String str) {
        zzgtj.m37387zyhKqkFVOX(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i = 0;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i >= length) {
                if (i3 == -1 || i4 == -1 || i6 == -1) {
                    return null;
                }
                return new zzaoa(i2, i3, i4, i5, i6, length);
            }
            String strM37360zyhKqkFVOX = zzgss.m37360zyhKqkFVOX(strArrSplit[i].trim());
            switch (strM37360zyhKqkFVOX.hashCode()) {
                case 100571:
                    if (strM37360zyhKqkFVOX.equals("end")) {
                        i4 = i;
                    }
                    break;
                case 3556653:
                    if (strM37360zyhKqkFVOX.equals("text")) {
                        i6 = i;
                    }
                    break;
                case 102749521:
                    if (strM37360zyhKqkFVOX.equals("layer")) {
                        i2 = i;
                    }
                    break;
                case 109757538:
                    if (strM37360zyhKqkFVOX.equals("start")) {
                        i3 = i;
                    }
                    break;
                case 109780401:
                    if (strM37360zyhKqkFVOX.equals("style")) {
                        i5 = i;
                    }
                    break;
            }
            i++;
        }
    }
}
