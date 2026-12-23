package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzbg f30678EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int[] f30679RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f30680ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f30681zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean[] f30682oBRSAaY;

    static {
        String str = zzfl.f39469zyhKqkFVOX;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public zzbm(zzbg zzbgVar, boolean z, int[] iArr, boolean[] zArr) {
        int i = zzbgVar.f29292zyhKqkFVOX;
        this.f30681zyhKqkFVOX = i;
        zzgtj.m37387zyhKqkFVOX(i == iArr.length && i == zArr.length);
        this.f30678EcrQTnpuWeUzy = zzbgVar;
        this.f30680ixm = z && i > 1;
        this.f30679RSAaYb = (int[]) iArr.clone();
        this.f30682oBRSAaY = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbm.class == obj.getClass()) {
            zzbm zzbmVar = (zzbm) obj;
            if (this.f30680ixm == zzbmVar.f30680ixm && this.f30678EcrQTnpuWeUzy.equals(zzbmVar.f30678EcrQTnpuWeUzy) && Arrays.equals(this.f30679RSAaYb, zzbmVar.f30679RSAaYb) && Arrays.equals(this.f30682oBRSAaY, zzbmVar.f30682oBRSAaY)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f30678EcrQTnpuWeUzy.hashCode() * 31) + (this.f30680ixm ? 1 : 0)) * 31) + Arrays.hashCode(this.f30679RSAaYb)) * 31) + Arrays.hashCode(this.f30682oBRSAaY);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m31511EcrQTnpuWeUzy() {
        for (boolean z : this.f30682oBRSAaY) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m31512RSAaYb() {
        return this.f30678EcrQTnpuWeUzy.f29291ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m31513ixm(int i) {
        return this.f30682oBRSAaY[i];
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzv m31514zyhKqkFVOX(int i) {
        return this.f30678EcrQTnpuWeUzy.m31014zyhKqkFVOX(i);
    }
}
