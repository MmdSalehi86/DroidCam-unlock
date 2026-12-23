package com.google.android.gms.internal.ads;

import androidx.fragment.app.zb.TmKfQlOa;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhwj {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final BigInteger f42912jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final BigInteger f42913oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Integer f42917zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public BigInteger f42914EcrQTnpuWeUzy = zzhwm.f42927oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzhwk f42916ixm = null;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzhwl f42915RSAaYb = zzhwl.f42925oBRSAaY;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        f42913oBRSAaY = bigIntegerValueOf;
        f42912jtfZsNJMlC = bigIntegerValueOf.pow(256);
    }

    private zzhwj() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhwj m38984EcrQTnpuWeUzy(BigInteger bigInteger) {
        this.f42914EcrQTnpuWeUzy = bigInteger;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhwj m38985RSAaYb(zzhwk zzhwkVar) {
        this.f42916ixm = zzhwkVar;
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhwj m38986ixm(zzhwl zzhwlVar) {
        this.f42915RSAaYb = zzhwlVar;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhwj m38987zyhKqkFVOX(int i) {
        this.f42917zyhKqkFVOX = Integer.valueOf(i);
        return this;
    }

    public /* synthetic */ zzhwj(byte[] bArr) {
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhwm m38988oBRSAaY() throws GeneralSecurityException {
        Integer num = this.f42917zyhKqkFVOX;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (this.f42914EcrQTnpuWeUzy == null) {
            throw new GeneralSecurityException("publicExponent is not set");
        }
        if (this.f42916ixm == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (this.f42915RSAaYb == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.f42917zyhKqkFVOX));
        }
        BigInteger bigInteger = this.f42914EcrQTnpuWeUzy;
        int iCompareTo = bigInteger.compareTo(zzhwm.f42927oBRSAaY);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(f42913oBRSAaY).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException(TmKfQlOa.FJueamLisurf);
            }
            if (bigInteger.compareTo(f42912jtfZsNJMlC) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new zzhwm(this.f42917zyhKqkFVOX.intValue(), this.f42914EcrQTnpuWeUzy, this.f42915RSAaYb, this.f42916ixm, null);
    }
}
