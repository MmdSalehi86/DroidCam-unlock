package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhym implements zzhej {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f43088EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f43089RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] f43090ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RSAPrivateCrtKey f43091zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Provider f43092jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhek f43093oBRSAaY;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final byte[] f43087qkFVOXoBRSAaY = new byte[0];

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final byte[] f43086puWeUzyhK = {0};

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final byte[] f43085lCixm = {1, 2, 3};

    public zzhym(RSAPrivateCrtKey rSAPrivateCrtKey, zzhwk zzhwkVar, byte[] bArr, byte[] bArr2, zzhek zzhekVar, Provider provider) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(2)) {
            throw new GeneralSecurityException("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        if (zzhwkVar != zzhwk.f42918EcrQTnpuWeUzy && zzhwkVar != zzhwk.f42920ixm && zzhwkVar != zzhwk.f42919RSAaYb) {
            throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(zzhwkVar)));
        }
        zziax.m39176ixm(rSAPrivateCrtKey.getModulus().bitLength());
        zziax.m39175RSAaYb(rSAPrivateCrtKey.getPublicExponent());
        this.f43091zyhKqkFVOX = rSAPrivateCrtKey;
        this.f43088EcrQTnpuWeUzy = zzhyn.m39100ixm(zzhwkVar);
        this.f43090ixm = bArr;
        this.f43089RSAaYb = bArr2;
        this.f43093oBRSAaY = zzhekVar;
        this.f43092jtfZsNJMlC = provider;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhej m39097EcrQTnpuWeUzy(zzhwo zzhwoVar) {
        Provider providerM39098EcrQTnpuWeUzy = zzhyn.m39098EcrQTnpuWeUzy();
        zzhym zzhymVar = new zzhym((RSAPrivateCrtKey) (providerM39098EcrQTnpuWeUzy != null ? KeyFactory.getInstance("RSA", providerM39098EcrQTnpuWeUzy) : (KeyFactory) zzhzz.f43174qkFVOXoBRSAaY.m39144EcrQTnpuWeUzy("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(zzhwoVar.m39006jtfZsNJMlC().m39015oBRSAaY(), zzhwoVar.m39008oBRSAaY().m38990RSAaYb(), zzhwoVar.m39003lCixm().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhwoVar.m39007qkFVOXoBRSAaY().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhwoVar.m39004puWeUzyhK().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhwoVar.m39002fZsNJMl().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhwoVar.m39005YbLdHgwGPDjtfZsN().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhwoVar.m39001DjtfZs().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()))), zzhwoVar.m39008oBRSAaY().m38992jtfZsNJMlC(), zzhwoVar.m39006jtfZsNJMlC().mo38958ixm().m39183ixm(), zzhwoVar.m39008oBRSAaY().m38993oBRSAaY().equals(zzhwl.f42923RSAaYb) ? f43086puWeUzyhK : f43087qkFVOXoBRSAaY, providerM39098EcrQTnpuWeUzy != null ? zzhyn.m39101oBRSAaY(zzhwoVar.m39006jtfZsNJMlC(), providerM39098EcrQTnpuWeUzy) : zziar.m39168EcrQTnpuWeUzy(zzhwoVar.m39006jtfZsNJMlC()), providerM39098EcrQTnpuWeUzy);
        zzhymVar.mo37921zyhKqkFVOX(f43085lCixm);
        return zzhymVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhej
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo37921zyhKqkFVOX(byte[] bArr) throws GeneralSecurityException {
        Provider provider = this.f43092jtfZsNJMlC;
        Signature signature = provider != null ? Signature.getInstance(this.f43088EcrQTnpuWeUzy, provider) : (Signature) zzhzz.f43171RSAaYb.m39144EcrQTnpuWeUzy(this.f43088EcrQTnpuWeUzy);
        signature.initSign(this.f43091zyhKqkFVOX);
        signature.update(bArr);
        byte[] bArr2 = this.f43089RSAaYb;
        if (bArr2.length > 0) {
            signature.update(bArr2);
        }
        byte[] bArrSign = signature.sign();
        byte[] bArr3 = this.f43090ixm;
        if (bArr3.length > 0) {
            bArrSign = zzhzl.m39129zyhKqkFVOX(bArr3, bArrSign);
        }
        try {
            this.f43093oBRSAaY.mo37922zyhKqkFVOX(bArrSign, bArr);
            return bArrSign;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("RSA signature computation error", e);
        }
    }
}
