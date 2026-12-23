package com.google.android.gms.internal.ads;

import androidx.coordinatorlayout.vvWU.tyUi;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
final class zzglz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f41323EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f41324RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f41325ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzaux f41326zyhKqkFVOX;

    public zzglz(zzaux zzauxVar, long j, long j2, String str) {
        this.f41326zyhKqkFVOX = zzauxVar;
        this.f41323EcrQTnpuWeUzy = j;
        this.f41325ixm = j2;
        this.f41324RSAaYb = str;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ String m37103EcrQTnpuWeUzy(Map map) {
        return zzgea.m36907zyhKqkFVOX((byte[]) this.f41326zyhKqkFVOX.mo30215RSAaYb(this.f41323EcrQTnpuWeUzy, Optional.of(map)), true);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ String m37104RSAaYb() {
        return this.f41324RSAaYb;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m37105ixm(Map map) {
        this.f41326zyhKqkFVOX.mo30215RSAaYb(this.f41325ixm, Optional.of(map));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ zzglz m37102zyhKqkFVOX(zzaux zzauxVar, byte[] bArr, boolean z) {
        zzauxVar.mo30217zyhKqkFVOX();
        zzauxVar.mo30216ixm(bArr);
        List list = (List) zzauxVar.mo30214EcrQTnpuWeUzy(Optional.empty());
        long jLongValue = ((Long) list.get(0)).longValue();
        long jLongValue2 = ((Long) list.get(1)).longValue();
        long jLongValue3 = ((Long) list.get(2)).longValue();
        zzauxVar.mo30215RSAaYb(jLongValue, Optional.empty());
        String strM36907zyhKqkFVOX = zzgea.m36907zyhKqkFVOX(zzava.m30220zyhKqkFVOX(), false);
        int length = strM36907zyhKqkFVOX.length();
        String str = true != z ? "" : tyUi.EGjVPrfIKOQQ;
        StringBuilder sb = new StringBuilder(length + 12 + str.length());
        sb.append("3.878096153.");
        sb.append(strM36907zyhKqkFVOX);
        sb.append(str);
        return new zzglz(zzauxVar, jLongValue2, jLongValue3, sb.toString());
    }
}
