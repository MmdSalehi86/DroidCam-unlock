package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgla {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfxb f41264EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgqh f41265ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final File f41266zyhKqkFVOX;

    public zzgla(File file, zzfxb zzfxbVar, zzgqh zzgqhVar) {
        this.f41266zyhKqkFVOX = file;
        this.f41264EcrQTnpuWeUzy = zzfxbVar;
        this.f41265ixm = zzgqhVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m37086zyhKqkFVOX(byte[] bArr) {
        boolean zM36485zyhKqkFVOX;
        try {
            File file = this.f41266zyhKqkFVOX;
            zzgzt.m37678EcrQTnpuWeUzy(file);
            zzgzt.m37680zyhKqkFVOX(bArr, file);
            zM36485zyhKqkFVOX = this.f41264EcrQTnpuWeUzy.m36485zyhKqkFVOX(file);
        } catch (IOException | GeneralSecurityException e) {
            this.f41265ixm.m37253RSAaYb(2027, e);
            zM36485zyhKqkFVOX = false;
        }
        try {
            this.f41266zyhKqkFVOX.delete();
        } catch (SecurityException unused) {
        }
        return zM36485zyhKqkFVOX;
    }
}
