package com.google.android.gms.internal.ads;

import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhyw implements zzhek {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f43121EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f43122RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final PSSParameterSpec f43123ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RSAPublicKey f43124zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Provider f43125jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final byte[] f43126oBRSAaY;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final byte[] f43120qkFVOXoBRSAaY = new byte[0];

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final byte[] f43119puWeUzyhK = {0};

    public zzhyw(RSAPublicKey rSAPublicKey, zzhww zzhwwVar, zzhww zzhwwVar2, int i, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(2)) {
            throw new GeneralSecurityException("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        if (!zzhwwVar.equals(zzhwwVar2)) {
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        zziax.m39176ixm(rSAPublicKey.getModulus().bitLength());
        zziax.m39175RSAaYb(rSAPublicKey.getPublicExponent());
        this.f43124zyhKqkFVOX = rSAPublicKey;
        this.f43121EcrQTnpuWeUzy = m39115ixm(zzhwwVar);
        this.f43123ixm = m39114RSAaYb(zzhwwVar, zzhwwVar2, i);
        this.f43122RSAaYb = bArr;
        this.f43126oBRSAaY = bArr2;
        this.f43125jtfZsNJMlC = provider;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Provider m39113EcrQTnpuWeUzy() {
        if (!zzhnz.m38336ixm() || zzhnz.m38335RSAaYb().intValue() > 23) {
            return zzhkv.m38162zyhKqkFVOX();
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m39115ixm(zzhww zzhwwVar) {
        if (zzhwwVar == zzhww.f42970EcrQTnpuWeUzy) {
            return "SHA256withRSA/PSS";
        }
        if (zzhwwVar == zzhww.f42972ixm) {
            return "SHA384withRSA/PSS";
        }
        if (zzhwwVar == zzhww.f42971RSAaYb) {
            return "SHA512withRSA/PSS";
        }
        throw new IllegalArgumentException("Unsupported hash: ".concat(String.valueOf(zzhwwVar)));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzhek m39116oBRSAaY(zzhxc zzhxcVar) throws NoSuchProviderException {
        Provider providerM39113EcrQTnpuWeUzy = m39113EcrQTnpuWeUzy();
        if (providerM39113EcrQTnpuWeUzy == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA", providerM39113EcrQTnpuWeUzy).generatePublic(new RSAPublicKeySpec(zzhxcVar.m39052oBRSAaY(), zzhxcVar.m39051jtfZsNJMlC().m39025RSAaYb()));
        zzhwy zzhwyVarM39051jtfZsNJMlC = zzhxcVar.m39051jtfZsNJMlC();
        return new zzhyw(rSAPublicKey, zzhwyVarM39051jtfZsNJMlC.m39028jtfZsNJMlC(), zzhwyVarM39051jtfZsNJMlC.m39029qkFVOXoBRSAaY(), zzhwyVarM39051jtfZsNJMlC.m39027puWeUzyhK(), zzhxcVar.mo38958ixm().m39183ixm(), zzhxcVar.m39051jtfZsNJMlC().m39030oBRSAaY().equals(zzhwx.f42975RSAaYb) ? f43119puWeUzyhK : f43120qkFVOXoBRSAaY, providerM39113EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static PSSParameterSpec m39114RSAaYb(zzhww zzhwwVar, zzhww zzhwwVar2, int i) {
        String str;
        MGF1ParameterSpec mGF1ParameterSpec;
        zzhww zzhwwVar3 = zzhww.f42970EcrQTnpuWeUzy;
        if (zzhwwVar == zzhwwVar3) {
            str = "SHA-256";
        } else if (zzhwwVar == zzhww.f42972ixm) {
            str = heJnkK.mgtdvkWNNTSeI;
        } else {
            if (zzhwwVar != zzhww.f42971RSAaYb) {
                throw new IllegalArgumentException("Unsupported MD hash: ".concat(String.valueOf(zzhwwVar)));
            }
            str = "SHA-512";
        }
        if (zzhwwVar2 == zzhwwVar3) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
        } else if (zzhwwVar2 == zzhww.f42972ixm) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA384;
        } else {
            if (zzhwwVar2 != zzhww.f42971RSAaYb) {
                throw new IllegalArgumentException("Unsupported MGF1 hash: ".concat(String.valueOf(zzhwwVar2)));
            }
            mGF1ParameterSpec = MGF1ParameterSpec.SHA512;
        }
        return new PSSParameterSpec(str, "MGF1", mGF1ParameterSpec, i, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37922zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f43122RSAaYb;
        if (!zzhnz.m38338oBRSAaY(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        String str = this.f43121EcrQTnpuWeUzy;
        Provider provider = this.f43125jtfZsNJMlC;
        RSAPublicKey rSAPublicKey = this.f43124zyhKqkFVOX;
        Signature signature = Signature.getInstance(str, provider);
        signature.initVerify(rSAPublicKey);
        signature.setParameter(this.f43123ixm);
        signature.update(bArr2);
        byte[] bArr4 = this.f43126oBRSAaY;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        int length = bArr.length;
        int length2 = bArr3.length;
        if (!signature.verify(bArr, length2, length - length2)) {
            throw new GeneralSecurityException(RUOsaeAVubb.OXhRXv);
        }
    }
}
