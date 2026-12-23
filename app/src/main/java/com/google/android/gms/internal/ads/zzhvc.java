package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhvc {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhnf f42841zyhKqkFVOX = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhuz
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            return zzhxs.m39070EcrQTnpuWeUzy((zzhuw) zzhdqVar);
        }
    }, zzhuw.class, zzhej.class);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhnf f42838EcrQTnpuWeUzy = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhvb
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            byte[] bArr = zzhxt.f43037qkFVOXoBRSAaY;
            return zzhxt.m39071EcrQTnpuWeUzy((zzhuy) zzhdqVar, zzhkv.m38162zyhKqkFVOX());
        }
    }, zzhuy.class, zzhek.class);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhei f42840ixm = zzhlw.m38237oBRSAaY("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", zzhej.class, zzhrw.m38574JMlC());

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhdr f42839RSAaYb = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", zzhek.class, zzhsp.ASYMMETRIC_PUBLIC, zzhry.m38584hKqkFVOXoB());

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzhln f42843oBRSAaY = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhva
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) throws GeneralSecurityException {
            zzhuu zzhuuVar = (zzhuu) zzhehVar;
            zzhnf zzhnfVar = zzhvc.f42841zyhKqkFVOX;
            ECParameterSpec eCParameterSpecM38939zyhKqkFVOX = zzhuuVar.m38941RSAaYb().m38939zyhKqkFVOX();
            KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zzhzz.f43173jtfZsNJMlC.m39144EcrQTnpuWeUzy("EC");
            keyPairGenerator.initialize(eCParameterSpecM38939zyhKqkFVOX);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
            ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairGenerateKeyPair.getPrivate();
            zzhux zzhuxVar = new zzhux(null);
            zzhuxVar.m38956zyhKqkFVOX(zzhuuVar);
            zzhuxVar.m38955ixm(num);
            zzhuxVar.m38953EcrQTnpuWeUzy(eCPublicKey.getW());
            zzhuy zzhuyVarM38954RSAaYb = zzhuxVar.m38954RSAaYb();
            zzhuv zzhuvVar = new zzhuv(null);
            zzhuvVar.m38947zyhKqkFVOX(zzhuyVarM38954RSAaYb);
            zzhuvVar.m38945EcrQTnpuWeUzy(zziba.m39184zyhKqkFVOX(eCPrivateKey.getS(), zzhdo.m37865zyhKqkFVOX()));
            return zzhuvVar.m38946ixm();
        }
    };

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int f42842jtfZsNJMlC = 2;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m38964zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        int i = f42842jtfZsNJMlC;
        if (!zzhkr.m38156zyhKqkFVOX(i)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
        }
        zziaz zziazVar = zzhxr.f43027zyhKqkFVOX;
        zzhxr.m39064zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmn zzhmnVarM38254zyhKqkFVOX = zzhmn.m38254zyhKqkFVOX();
        HashMap map = new HashMap();
        map.put("ECDSA_P256", zzhwe.f42901zyhKqkFVOX);
        map.put("ECDSA_P256_IEEE_P1363", zzhwe.f42896RSAaYb);
        zzhup zzhupVar = new zzhup(null);
        zzhupVar.m38936ixm(zzhur.f42797EcrQTnpuWeUzy);
        zzhupVar.m38934EcrQTnpuWeUzy(zzhuq.f42793ixm);
        zzhupVar.m38937zyhKqkFVOX(zzhus.f42801EcrQTnpuWeUzy);
        zzhupVar.m38935RSAaYb(zzhut.f42807oBRSAaY);
        map.put("ECDSA_P256_RAW", zzhupVar.m38938oBRSAaY());
        map.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", zzhwe.f42903jtfZsNJMlC);
        map.put("ECDSA_P384", zzhwe.f42894EcrQTnpuWeUzy);
        map.put("ECDSA_P384_IEEE_P1363", zzhwe.f42905oBRSAaY);
        zzhup zzhupVar2 = new zzhup(null);
        zzhupVar2.m38936ixm(zzhur.f42798RSAaYb);
        zzhuq zzhuqVar = zzhuq.f42792RSAaYb;
        zzhupVar2.m38934EcrQTnpuWeUzy(zzhuqVar);
        zzhus zzhusVar = zzhus.f42802ixm;
        zzhupVar2.m38937zyhKqkFVOX(zzhusVar);
        zzhut zzhutVar = zzhut.f42804EcrQTnpuWeUzy;
        zzhupVar2.m38935RSAaYb(zzhutVar);
        map.put("ECDSA_P384_SHA512", zzhupVar2.m38938oBRSAaY());
        zzhup zzhupVar3 = new zzhup(null);
        zzhupVar3.m38936ixm(zzhur.f42799ixm);
        zzhupVar3.m38934EcrQTnpuWeUzy(zzhuqVar);
        zzhupVar3.m38937zyhKqkFVOX(zzhusVar);
        zzhupVar3.m38935RSAaYb(zzhutVar);
        map.put("ECDSA_P384_SHA384", zzhupVar3.m38938oBRSAaY());
        map.put("ECDSA_P521", zzhwe.f42899ixm);
        map.put("ECDSA_P521_IEEE_P1363", zzhwe.f42904qkFVOXoBRSAaY);
        zzhmnVarM38254zyhKqkFVOX.m38256RSAaYb(Collections.unmodifiableMap(map));
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42841zyhKqkFVOX);
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42838EcrQTnpuWeUzy);
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f42843oBRSAaY, zzhuu.class);
        zzhlo.m38220zyhKqkFVOX().m38225jtfZsNJMlC(f42840ixm, i, true);
        zzhlo.m38220zyhKqkFVOX().m38225jtfZsNJMlC(f42839RSAaYb, i, false);
    }
}
