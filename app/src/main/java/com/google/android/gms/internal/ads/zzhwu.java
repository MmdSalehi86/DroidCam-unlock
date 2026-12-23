package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.internal.Buffer;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhwu {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhnf f42959zyhKqkFVOX = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhwr
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            return zzhym.m39097EcrQTnpuWeUzy((zzhwo) zzhdqVar);
        }
    }, zzhwo.class, zzhej.class);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhnf f42956EcrQTnpuWeUzy = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhwt
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            return zziar.m39168EcrQTnpuWeUzy((zzhwq) zzhdqVar);
        }
    }, zzhwq.class, zzhek.class);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhei f42958ixm = zzhlw.m38237oBRSAaY("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", zzhej.class, zzhtu.m38796AaYbLdH());

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhdr f42957RSAaYb = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", zzhek.class, zzhsp.ASYMMETRIC_PUBLIC, zzhtw.m38818hKqkFVOXoB());

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzhln f42961oBRSAaY = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhws
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) throws GeneralSecurityException {
            zzhwm zzhwmVar = (zzhwm) zzhehVar;
            zzhnf zzhnfVar = zzhwu.f42959zyhKqkFVOX;
            KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zzhzz.f43173jtfZsNJMlC.m39144EcrQTnpuWeUzy("RSA");
            keyPairGenerator.initialize(new RSAKeyGenParameterSpec(zzhwmVar.m38991ixm(), new BigInteger(1, zzhwmVar.m38990RSAaYb().toByteArray())));
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
            zzhwp zzhwpVar = new zzhwp(null);
            zzhwpVar.m39012zyhKqkFVOX(zzhwmVar);
            zzhwpVar.m39009EcrQTnpuWeUzy(rSAPublicKey.getModulus());
            zzhwpVar.m39011ixm(num);
            zzhwq zzhwqVarM39010RSAaYb = zzhwpVar.m39010RSAaYb();
            zzhwn zzhwnVar = new zzhwn(null);
            zzhwnVar.m38997zyhKqkFVOX(zzhwqVarM39010RSAaYb);
            zzhwnVar.m38994EcrQTnpuWeUzy(zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrimeP(), zzhdo.m37865zyhKqkFVOX()), zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrimeQ(), zzhdo.m37865zyhKqkFVOX()));
            zzhwnVar.m38996ixm(zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrivateExponent(), zzhdo.m37865zyhKqkFVOX()));
            zzhwnVar.m38995RSAaYb(zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrimeExponentP(), zzhdo.m37865zyhKqkFVOX()), zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getPrimeExponentQ(), zzhdo.m37865zyhKqkFVOX()));
            zzhwnVar.m38999oBRSAaY(zziba.m39184zyhKqkFVOX(rSAPrivateCrtKey.getCrtCoefficient(), zzhdo.m37865zyhKqkFVOX()));
            return zzhwnVar.m38998jtfZsNJMlC();
        }
    };

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int f42960jtfZsNJMlC = 2;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m39016zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        int i = f42960jtfZsNJMlC;
        if (!zzhkr.m38156zyhKqkFVOX(i)) {
            throw new GeneralSecurityException("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
        }
        zziaz zziazVar = zzhyl.f43081zyhKqkFVOX;
        zzhyl.m39093zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmn zzhmnVarM38254zyhKqkFVOX = zzhmn.m38254zyhKqkFVOX();
        HashMap map = new HashMap();
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4", zzhwe.f42900puWeUzyhK);
        BigInteger bigInteger = zzhwm.f42927oBRSAaY;
        zzhwj zzhwjVar = new zzhwj(null);
        zzhwjVar.m38985RSAaYb(zzhwk.f42918EcrQTnpuWeUzy);
        zzhwjVar.m38987zyhKqkFVOX(3072);
        BigInteger bigInteger2 = zzhwm.f42927oBRSAaY;
        zzhwjVar.m38984EcrQTnpuWeUzy(bigInteger2);
        zzhwl zzhwlVar = zzhwl.f42925oBRSAaY;
        zzhwjVar.m38986ixm(zzhwlVar);
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", zzhwjVar.m38988oBRSAaY());
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", zzhwe.f42898lCixm);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4", zzhwe.f42897fZsNJMl);
        zzhwj zzhwjVar2 = new zzhwj(null);
        zzhwjVar2.m38985RSAaYb(zzhwk.f42919RSAaYb);
        zzhwjVar2.m38987zyhKqkFVOX(Buffer.SEGMENTING_THRESHOLD);
        zzhwjVar2.m38984EcrQTnpuWeUzy(bigInteger2);
        zzhwjVar2.m38986ixm(zzhwlVar);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", zzhwjVar2.m38988oBRSAaY());
        zzhmnVarM38254zyhKqkFVOX.m38256RSAaYb(map);
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42959zyhKqkFVOX);
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42956EcrQTnpuWeUzy);
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f42961oBRSAaY, zzhwm.class);
        zzhlo.m38220zyhKqkFVOX().m38225jtfZsNJMlC(f42958ixm, i, true);
        zzhlo.m38220zyhKqkFVOX().m38225jtfZsNJMlC(f42957RSAaYb, i, false);
    }
}
