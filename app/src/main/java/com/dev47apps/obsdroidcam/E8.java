package com.dev47apps.obsdroidcam;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public class E8 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f16753EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f16754RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TimeInterpolator f16755ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long f16756zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f16757oBRSAaY;

    public E8(long j, long j2) {
        this.f16755ixm = null;
        this.f16754RSAaYb = 0;
        this.f16757oBRSAaY = 1;
        this.f16756zyhKqkFVOX = j;
        this.f16753EcrQTnpuWeUzy = j2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static E8 m17310zyhKqkFVOX(ValueAnimator valueAnimator) {
        E8 e8 = new E8(valueAnimator.getStartDelay(), valueAnimator.getDuration(), valueAnimator.getInterpolator());
        e8.f16754RSAaYb = valueAnimator.getRepeatCount();
        e8.f16757oBRSAaY = valueAnimator.getRepeatMode();
        return e8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E8)) {
            return false;
        }
        E8 e8 = (E8) obj;
        if (m17311EcrQTnpuWeUzy() == e8.m17311EcrQTnpuWeUzy() && m17313ixm() == e8.m17313ixm() && m17315oBRSAaY() == e8.m17315oBRSAaY() && m17314jtfZsNJMlC() == e8.m17314jtfZsNJMlC()) {
            return m17312RSAaYb().getClass().equals(e8.m17312RSAaYb().getClass());
        }
        return false;
    }

    public int hashCode() {
        return (((((((((int) (m17311EcrQTnpuWeUzy() ^ (m17311EcrQTnpuWeUzy() >>> 32))) * 31) + ((int) (m17313ixm() ^ (m17313ixm() >>> 32)))) * 31) + m17312RSAaYb().getClass().hashCode()) * 31) + m17315oBRSAaY()) * 31) + m17314jtfZsNJMlC();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m17311EcrQTnpuWeUzy() + " duration: " + m17313ixm() + " interpolator: " + m17312RSAaYb().getClass() + " repeatCount: " + m17315oBRSAaY() + " repeatMode: " + m17314jtfZsNJMlC() + "}\n";
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m17311EcrQTnpuWeUzy() {
        return this.f16756zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public TimeInterpolator m17312RSAaYb() {
        TimeInterpolator timeInterpolator = this.f16755ixm;
        return timeInterpolator != null ? timeInterpolator : AbstractC2237xd714511d.f22985EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long m17313ixm() {
        return this.f16753EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int m17314jtfZsNJMlC() {
        return this.f16757oBRSAaY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m17315oBRSAaY() {
        return this.f16754RSAaYb;
    }

    public E8(long j, long j2, TimeInterpolator timeInterpolator) {
        this.f16754RSAaYb = 0;
        this.f16757oBRSAaY = 1;
        this.f16756zyhKqkFVOX = j;
        this.f16753EcrQTnpuWeUzy = j2;
        this.f16755ixm = timeInterpolator;
    }
}
