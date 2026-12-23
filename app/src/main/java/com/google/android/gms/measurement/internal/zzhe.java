package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhe {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f48142EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f48143RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f48144ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f48145zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzhg f48146oBRSAaY;

    public /* synthetic */ zzhe(zzhg zzhgVar, String str, long j, byte[] bArr) {
        Objects.requireNonNull(zzhgVar);
        this.f48146oBRSAaY = zzhgVar;
        Preconditions.m28491qkFVOXoBRSAaY("health_monitor");
        Preconditions.m28487zyhKqkFVOX(j > 0);
        this.f48145zyhKqkFVOX = "health_monitor:start";
        this.f48142EcrQTnpuWeUzy = "health_monitor:count";
        this.f48144ixm = "health_monitor:value";
        this.f48143RSAaYb = j;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Pair m45037EcrQTnpuWeUzy() {
        long jAbs;
        zzhg zzhgVar = this.f48146oBRSAaY;
        zzhgVar.mo44836puWeUzyhK();
        zzhgVar.mo44836puWeUzyhK();
        long jM45038RSAaYb = m45038RSAaYb();
        if (jM45038RSAaYb == 0) {
            m45039ixm();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jM45038RSAaYb - zzhgVar.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
        }
        long j = this.f48143RSAaYb;
        if (jAbs < j) {
            return null;
        }
        if (jAbs > j + j) {
            m45039ixm();
            return null;
        }
        String string = zzhgVar.m45044EcrQTnpuWeU().getString(this.f48144ixm, null);
        long j2 = zzhgVar.m45044EcrQTnpuWeU().getLong(this.f48142EcrQTnpuWeUzy, 0L);
        m45039ixm();
        return (string == null || j2 <= 0) ? zzhg.f48151VOXoBRSAa : new Pair(string, Long.valueOf(j2));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m45038RSAaYb() {
        return this.f48146oBRSAaY.m45044EcrQTnpuWeU().getLong(this.f48145zyhKqkFVOX, 0L);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m45039ixm() {
        zzhg zzhgVar = this.f48146oBRSAaY;
        zzhgVar.mo44836puWeUzyhK();
        long jMo28736zyhKqkFVOX = zzhgVar.f48345zyhKqkFVOX.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
        SharedPreferences.Editor editorEdit = zzhgVar.m45044EcrQTnpuWeU().edit();
        editorEdit.remove(this.f48142EcrQTnpuWeUzy);
        editorEdit.remove(this.f48144ixm);
        editorEdit.putLong(this.f48145zyhKqkFVOX, jMo28736zyhKqkFVOX);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45040zyhKqkFVOX(String str, long j) {
        zzhg zzhgVar = this.f48146oBRSAaY;
        zzhgVar.mo44836puWeUzyhK();
        if (m45038RSAaYb() == 0) {
            m45039ixm();
        }
        if (str == null) {
            str = "";
        }
        SharedPreferences sharedPreferencesM45044EcrQTnpuWeU = zzhgVar.m45044EcrQTnpuWeU();
        String str2 = this.f48142EcrQTnpuWeUzy;
        long j2 = sharedPreferencesM45044EcrQTnpuWeU.getLong(str2, 0L);
        if (j2 <= 0) {
            SharedPreferences.Editor editorEdit = zzhgVar.m45044EcrQTnpuWeU().edit();
            editorEdit.putString(this.f48144ixm, str);
            editorEdit.putLong(str2, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = zzhgVar.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45633xm().nextLong() & Long.MAX_VALUE;
        long j3 = j2 + 1;
        long j4 = Long.MAX_VALUE / j3;
        SharedPreferences.Editor editorEdit2 = zzhgVar.m45044EcrQTnpuWeU().edit();
        if (jNextLong < j4) {
            editorEdit2.putString(this.f48144ixm, str);
        }
        editorEdit2.putLong(str2, j3);
        editorEdit2.apply();
    }
}
