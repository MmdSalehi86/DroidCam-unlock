package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public final class zzno {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SparseArray f44257EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzs f44258zyhKqkFVOX;

    public zzno(zzs zzsVar, SparseArray sparseArray) {
        this.f44258zyhKqkFVOX = zzsVar;
        SparseArray sparseArray2 = new SparseArray(zzsVar.m40760EcrQTnpuWeUzy());
        for (int i = 0; i < zzsVar.m40760EcrQTnpuWeUzy(); i++) {
            int iM40761ixm = zzsVar.m40761ixm(i);
            zznn zznnVar = (zznn) sparseArray.get(iM40761ixm);
            zznnVar.getClass();
            sparseArray2.append(iM40761ixm, zznnVar);
        }
        this.f44257EcrQTnpuWeUzy = sparseArray2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m40556EcrQTnpuWeUzy(int i) {
        return this.f44258zyhKqkFVOX.m40762zyhKqkFVOX(i);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m40557RSAaYb(int i) {
        return this.f44258zyhKqkFVOX.m40761ixm(i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m40558ixm() {
        return this.f44258zyhKqkFVOX.m40760EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zznn m40559zyhKqkFVOX(int i) {
        zznn zznnVar = (zznn) this.f44257EcrQTnpuWeUzy.get(i);
        zznnVar.getClass();
        return zznnVar;
    }
}
