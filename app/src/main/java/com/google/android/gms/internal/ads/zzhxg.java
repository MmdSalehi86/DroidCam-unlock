package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.internal.Buffer;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhxg {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhnf f43014zyhKqkFVOX = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhxd
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            return zziat.m39169EcrQTnpuWeUzy((zzhxa) zzhdqVar);
        }
    }, zzhxa.class, zzhej.class);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhnf f43011EcrQTnpuWeUzy = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhxf
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            return zziav.m39171EcrQTnpuWeUzy((zzhxc) zzhdqVar);
        }
    }, zzhxc.class, zzhek.class);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhei f43013ixm = zzhlw.m38237oBRSAaY("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", zzhej.class, zzhuc.m38863AaYbLdH());

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhdr f43012RSAaYb = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", zzhek.class, zzhsp.ASYMMETRIC_PUBLIC, zzhue.m38886hKqkFVOXoB());

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzhln f43016oBRSAaY = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhxe
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) throws GeneralSecurityException {
            zzhwy zzhwyVar = (zzhwy) zzhehVar;
            zzhnf zzhnfVar = zzhxg.f43014zyhKqkFVOX;
            KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zzhzz.f43173jtfZsNJMlC.m39144EcrQTnpuWeUzy("RSA");
            keyPairGenerator.initialize(new RSAKeyGenParameterSpec(zzhwyVar.m39026ixm(), new BigInteger(1, zzhwyVar.m39025RSAaYb().toByteArray())));
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
            zzhxb zzhxbVar = new zzhxb(null);
            zzhxbVar.m39049zyhKqkFVOX(zzhwyVar);
            zzhxbVar.m39046EcrQTnpuWeUzy(rSAPublicKey.getModulus());
            zzhxbVar.m39048ixm(num);
            zzhxc zzhxcVarM39047RSAaYb = zzhxbVar.m39047RSAaYb();
            zzhwz zzhwzVar = new zzhwz(null);
            zzhwzVar.m39034zyhKqkFVOX(zzhxcVarM39047RSAaYb);
            zzhwzVar.m39031EcrQTnpuWeUzy(zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrimeP(), zzhdo.m37865zyhKqkFVOX()), zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrimeQ(), zzhdo.m37865zyhKqkFVOX()));
            zzhwzVar.m39033ixm(zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrivateExponent(), zzhdo.m37865zyhKqkFVOX()));
            zzhwzVar.m39032RSAaYb(zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrimeExponentP(), zzhdo.m37865zyhKqkFVOX()), zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrimeExponentQ(), zzhdo.m37865zyhKqkFVOX()));
            zzhwzVar.m39036oBRSAaY(zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getCrtCoefficient(), zzhdo.m37865zyhKqkFVOX()));
            return zzhwzVar.m39035jtfZsNJMlC();
        }
    };

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int f43015jtfZsNJMlC = 2;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m39053zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        int i = f43015jtfZsNJMlC;
        if (!zzhkr.m38156zyhKqkFVOX(i)) {
            throw new GeneralSecurityException("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        zziaz zziazVar = zzhyu.f43113zyhKqkFVOX;
        zzhyu.m39108zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmn zzhmnVarM38254zyhKqkFVOX = zzhmn.m38254zyhKqkFVOX();
        HashMap map = new HashMap();
        BigInteger bigInteger = zzhwy.f42979qkFVOXoBRSAaY;
        zzhwv zzhwvVar = new zzhwv(null);
        zzhww zzhwwVar = zzhww.f42970EcrQTnpuWeUzy;
        zzhwvVar.m39018RSAaYb(zzhwwVar);
        zzhwvVar.m39023oBRSAaY(zzhwwVar);
        zzhwvVar.m39021jtfZsNJMlC(32);
        zzhwvVar.m39020zyhKqkFVOX(3072);
        BigInteger bigInteger2 = zzhwy.f42979qkFVOXoBRSAaY;
        zzhwvVar.m39017EcrQTnpuWeUzy(bigInteger2);
        zzhwx zzhwxVar = zzhwx.f42974EcrQTnpuWeUzy;
        zzhwvVar.m39019ixm(zzhwxVar);
        map.put("RSA_SSA_PSS_3072_SHA256_F4", zzhwvVar.m39022qkFVOXoBRSAaY());
        zzhwv zzhwvVar2 = new zzhwv(null);
        zzhwvVar2.m39018RSAaYb(zzhwwVar);
        zzhwvVar2.m39023oBRSAaY(zzhwwVar);
        zzhwvVar2.m39021jtfZsNJMlC(32);
        zzhwvVar2.m39020zyhKqkFVOX(3072);
        zzhwvVar2.m39017EcrQTnpuWeUzy(bigInteger2);
        zzhwx zzhwxVar2 = zzhwx.f42977oBRSAaY;
        zzhwvVar2.m39019ixm(zzhwxVar2);
        map.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", zzhwvVar2.m39022qkFVOXoBRSAaY());
        map.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", zzhwe.f42902YbLdHgwGPDjtfZsN);
        zzhwv zzhwvVar3 = new zzhwv(null);
        zzhww zzhwwVar2 = zzhww.f42971RSAaYb;
        zzhwvVar3.m39018RSAaYb(zzhwwVar2);
        zzhwvVar3.m39023oBRSAaY(zzhwwVar2);
        zzhwvVar3.m39021jtfZsNJMlC(64);
        zzhwvVar3.m39020zyhKqkFVOX(Buffer.SEGMENTING_THRESHOLD);
        zzhwvVar3.m39017EcrQTnpuWeUzy(bigInteger2);
        zzhwvVar3.m39019ixm(zzhwxVar);
        map.put("RSA_SSA_PSS_4096_SHA512_F4", zzhwvVar3.m39022qkFVOXoBRSAaY());
        zzhwv zzhwvVar4 = new zzhwv(null);
        zzhwvVar4.m39018RSAaYb(zzhwwVar2);
        zzhwvVar4.m39023oBRSAaY(zzhwwVar2);
        zzhwvVar4.m39021jtfZsNJMlC(64);
        zzhwvVar4.m39020zyhKqkFVOX(Buffer.SEGMENTING_THRESHOLD);
        zzhwvVar4.m39017EcrQTnpuWeUzy(bigInteger2);
        zzhwvVar4.m39019ixm(zzhwxVar2);
        map.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", zzhwvVar4.m39022qkFVOXoBRSAaY());
        map.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", zzhwe.f42895DjtfZs);
        zzhmnVarM38254zyhKqkFVOX.m38256RSAaYb(Collections.unmodifiableMap(map));
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f43014zyhKqkFVOX);
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f43011EcrQTnpuWeUzy);
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f43016oBRSAaY, zzhwy.class);
        zzhlo.m38220zyhKqkFVOX().m38225jtfZsNJMlC(f43013ixm, i, true);
        zzhlo.m38220zyhKqkFVOX().m38225jtfZsNJMlC(f43012RSAaYb, i, false);
    }
}
