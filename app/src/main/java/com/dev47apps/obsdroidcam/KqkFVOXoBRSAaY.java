package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.graphics.Color;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㛫KᵭÏᑰÂ㹷q㝠Í㨅kᮠFⴒV㱐ç㤱OᴔÕớØᦐXᄟÞឯö㽭Òᮾäℙo㕧B㘿í㒑üᒚÎ㲰Ô㨸ý㞜R㿱S㟚A㒠Ñ㟐aᣀê㰠ã㷈æᄖYጔÐ, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class KqkFVOXoBRSAaY {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int f22858jtfZsNJMlC = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f22859EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f22860RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f22861ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f22862zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final float f22863oBRSAaY;

    public KqkFVOXoBRSAaY(Context context) {
        this(X4.m19320EcrQTnpuWeUzy(context, AbstractC0844ke.elevationOverlayEnabled, false), AbstractC0827k5.m20603EcrQTnpuWeUzy(context, AbstractC0844ke.elevationOverlayColor, 0), AbstractC0827k5.m20603EcrQTnpuWeUzy(context, AbstractC0844ke.elevationOverlayAccentColor, 0), AbstractC0827k5.m20603EcrQTnpuWeUzy(context, AbstractC0844ke.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m25254EcrQTnpuWeUzy(int i, float f) {
        int i2;
        float fM25257zyhKqkFVOX = m25257zyhKqkFVOX(f);
        int iAlpha = Color.alpha(i);
        int iM20606fZsNJMl = AbstractC0827k5.m20606fZsNJMl(ColorUtils.m4234YbLdHgwGPDjtfZsN(i, 255), this.f22859EcrQTnpuWeUzy, fM25257zyhKqkFVOX);
        if (fM25257zyhKqkFVOX > 0.0f && (i2 = this.f22861ixm) != 0) {
            iM20606fZsNJMl = AbstractC0827k5.m20607lCixm(iM20606fZsNJMl, ColorUtils.m4234YbLdHgwGPDjtfZsN(i2, f22858jtfZsNJMlC));
        }
        return ColorUtils.m4234YbLdHgwGPDjtfZsN(iM20606fZsNJMl, iAlpha);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m25255RSAaYb() {
        return this.f22862zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m25256ixm(int i, float f) {
        return (this.f22862zyhKqkFVOX && m25258oBRSAaY(i)) ? m25254EcrQTnpuWeUzy(i, f) : i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float m25257zyhKqkFVOX(float f) {
        float f2 = this.f22863oBRSAaY;
        if (f2 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m25258oBRSAaY(int i) {
        return ColorUtils.m4234YbLdHgwGPDjtfZsN(i, 255) == this.f22860RSAaYb;
    }

    public KqkFVOXoBRSAaY(boolean z, int i, int i2, int i3, float f) {
        this.f22862zyhKqkFVOX = z;
        this.f22859EcrQTnpuWeUzy = i;
        this.f22861ixm = i2;
        this.f22860RSAaYb = i3;
        this.f22863oBRSAaY = f;
    }
}
