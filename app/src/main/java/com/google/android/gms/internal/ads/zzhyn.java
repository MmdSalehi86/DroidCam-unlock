package com.google.android.gms.internal.ads;

import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhyn implements zzhek {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final byte[] f43094jtfZsNJMlC = new byte[0];

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final byte[] f43095qkFVOXoBRSAaY = {0};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f43096EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f43097RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] f43098ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RSAPublicKey f43099zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Provider f43100oBRSAaY;

    public zzhyn(RSAPublicKey rSAPublicKey, zzhwk zzhwkVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(2)) {
            throw new GeneralSecurityException("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        zziax.m39176ixm(rSAPublicKey.getModulus().bitLength());
        zziax.m39175RSAaYb(rSAPublicKey.getPublicExponent());
        this.f43099zyhKqkFVOX = rSAPublicKey;
        this.f43096EcrQTnpuWeUzy = m39100ixm(zzhwkVar);
        this.f43098ixm = bArr;
        this.f43097RSAaYb = bArr2;
        this.f43100oBRSAaY = provider;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Provider m39098EcrQTnpuWeUzy() {
        if (zzhnz.m38336ixm()) {
            zzhnz.m38335RSAaYb().getClass();
        }
        return zzhkv.m38162zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzhek m39099RSAaYb(zzhwq zzhwqVar) throws NoSuchProviderException {
        Provider providerM39098EcrQTnpuWeUzy = m39098EcrQTnpuWeUzy();
        if (providerM39098EcrQTnpuWeUzy != null) {
            return m39101oBRSAaY(zzhwqVar, providerM39098EcrQTnpuWeUzy);
        }
        throw new NoSuchProviderException("RSA-PKCS1.5 using Conscrypt is not supported.");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m39100ixm(zzhwk zzhwkVar) throws GeneralSecurityException {
        if (zzhwkVar == zzhwk.f42918EcrQTnpuWeUzy) {
            return "SHA256withRSA";
        }
        if (zzhwkVar == zzhwk.f42920ixm) {
            return "SHA384withRSA";
        }
        if (zzhwkVar == zzhwk.f42919RSAaYb) {
            return "SHA512withRSA";
        }
        throw new GeneralSecurityException("unknown hash type");
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzhek m39101oBRSAaY(zzhwq zzhwqVar, Provider provider) {
        return new zzhyn((RSAPublicKey) KeyFactory.getInstance("RSA", provider).generatePublic(new RSAPublicKeySpec(zzhwqVar.m39015oBRSAaY(), zzhwqVar.m39014jtfZsNJMlC().m38990RSAaYb())), zzhwqVar.m39014jtfZsNJMlC().m38992jtfZsNJMlC(), zzhwqVar.mo38958ixm().m39183ixm(), zzhwqVar.m39014jtfZsNJMlC().m38993oBRSAaY().equals(zzhwl.f42923RSAaYb) ? f43095qkFVOXoBRSAaY : f43094jtfZsNJMlC, provider);
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37922zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f43098ixm;
        if (!zzhnz.m38338oBRSAaY(bArr3, bArr)) {
            throw new GeneralSecurityException(OinyKsWeRKQE.PnSKibvbeixgOYG);
        }
        String str = this.f43096EcrQTnpuWeUzy;
        Provider provider = this.f43100oBRSAaY;
        RSAPublicKey rSAPublicKey = this.f43099zyhKqkFVOX;
        Signature signature = Signature.getInstance(str, provider);
        signature.initVerify(rSAPublicKey);
        signature.update(bArr2);
        byte[] bArr4 = this.f43097RSAaYb;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        try {
            if (signature.verify(Arrays.copyOfRange(bArr, bArr3.length, bArr.length))) {
                return;
            }
        } catch (RuntimeException unused) {
        }
        throw new GeneralSecurityException("Invalid signature");
    }
}
