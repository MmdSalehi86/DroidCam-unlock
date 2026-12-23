package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhxt implements zzhek {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final zzhli f43033fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final zzhli f43034lCixm;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final zzhli f43036YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f43038EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f43039RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhzs f43040ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ECPublicKey f43041zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Provider f43042jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final byte[] f43043oBRSAaY;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final byte[] f43037qkFVOXoBRSAaY = new byte[0];

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final byte[] f43035puWeUzyhK = {0};

    static {
        zzhlh zzhlhVarM38203zyhKqkFVOX = zzhli.m38203zyhKqkFVOX();
        zzhlhVarM38203zyhKqkFVOX.m38202zyhKqkFVOX(zziai.SHA256, zzhur.f42797EcrQTnpuWeUzy);
        zzhlhVarM38203zyhKqkFVOX.m38202zyhKqkFVOX(zziai.SHA384, zzhur.f42799ixm);
        zzhlhVarM38203zyhKqkFVOX.m38202zyhKqkFVOX(zziai.SHA512, zzhur.f42798RSAaYb);
        f43034lCixm = zzhlhVarM38203zyhKqkFVOX.m38201EcrQTnpuWeUzy();
        zzhlh zzhlhVarM38203zyhKqkFVOX2 = zzhli.m38203zyhKqkFVOX();
        zzhlhVarM38203zyhKqkFVOX2.m38202zyhKqkFVOX(zzhzs.IEEE_P1363, zzhus.f42801EcrQTnpuWeUzy);
        zzhlhVarM38203zyhKqkFVOX2.m38202zyhKqkFVOX(zzhzs.DER, zzhus.f42802ixm);
        f43033fZsNJMl = zzhlhVarM38203zyhKqkFVOX2.m38201EcrQTnpuWeUzy();
        zzhlh zzhlhVarM38203zyhKqkFVOX3 = zzhli.m38203zyhKqkFVOX();
        zzhlhVarM38203zyhKqkFVOX3.m38202zyhKqkFVOX(zzhzr.NIST_P256, zzhuq.f42793ixm);
        zzhlhVarM38203zyhKqkFVOX3.m38202zyhKqkFVOX(zzhzr.NIST_P384, zzhuq.f42792RSAaYb);
        zzhlhVarM38203zyhKqkFVOX3.m38202zyhKqkFVOX(zzhzr.NIST_P521, zzhuq.f42794oBRSAaY);
        f43036YbLdHgwGPDjtfZsN = zzhlhVarM38203zyhKqkFVOX3.m38201EcrQTnpuWeUzy();
    }

    public zzhxt(ECPublicKey eCPublicKey, zziai zziaiVar, zzhzs zzhzsVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(2)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        this.f43038EcrQTnpuWeUzy = zziaw.m39173zyhKqkFVOX(zziaiVar);
        this.f43041zyhKqkFVOX = eCPublicKey;
        this.f43040ixm = zzhzsVar;
        this.f43039RSAaYb = bArr;
        this.f43043oBRSAaY = bArr2;
        this.f43042jtfZsNJMlC = provider;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhek m39071EcrQTnpuWeUzy(zzhuy zzhuyVar, Provider provider) {
        return new zzhxt((ECPublicKey) (provider != null ? KeyFactory.getInstance("EC", provider) : (KeyFactory) zzhzz.f43174qkFVOXoBRSAaY.m39144EcrQTnpuWeUzy("EC")).generatePublic(new ECPublicKeySpec(zzhuyVar.m38960oBRSAaY(), zzhzt.m39138EcrQTnpuWeUzy((zzhzr) f43036YbLdHgwGPDjtfZsN.m38204EcrQTnpuWeUzy(zzhuyVar.m38959jtfZsNJMlC().m38941RSAaYb())))), (zziai) f43034lCixm.m38204EcrQTnpuWeUzy(zzhuyVar.m38959jtfZsNJMlC().m38944oBRSAaY()), (zzhzs) f43033fZsNJMl.m38204EcrQTnpuWeUzy(zzhuyVar.m38959jtfZsNJMlC().m38942ixm()), zzhuyVar.mo38958ixm().m39183ixm(), zzhuyVar.m38959jtfZsNJMlC().m38943jtfZsNJMlC().equals(zzhut.f42805RSAaYb) ? f43035puWeUzyhK : f43037qkFVOXoBRSAaY, provider);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1 A[RETURN] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m39072ixm(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b;
        int i6;
        byte b2;
        String str;
        Provider provider;
        Signature signature;
        byte[] bArr3;
        if (this.f43040ixm == zzhzs.IEEE_P1363) {
            EllipticCurve curve = this.f43041zyhKqkFVOX.getParams().getCurve();
            int length = bArr.length;
            int iBitLength = (zzhlg.m38195ixm(curve).subtract(BigInteger.ONE).bitLength() + 7) / 8;
            if (length != iBitLength + iBitLength) {
                throw new GeneralSecurityException("Invalid signature");
            }
            bArr = zzhzt.m39140zyhKqkFVOX(bArr);
        }
        int length2 = bArr.length;
        if (length2 >= 8 && bArr[0] == 48) {
            int i7 = bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i7 == 129) {
                i7 = bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i7 >= 128) {
                    i = 2;
                    if (i7 == (length2 - 1) - i && bArr[i + 1] == 2 && (i5 = (i4 = (i3 = i + 3) + (i2 = bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) + 1) < length2 && i2 != 0) {
                        b = bArr[i3];
                        if ((b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 128 && ((i2 <= 1 || b != 0 || (bArr[i + 4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >= 128) && bArr[i4] == 2)) {
                            i6 = bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            if (i4 + 2 + i6 == length2 && i6 != 0) {
                                b2 = bArr[i + 5 + i2];
                                if ((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 128 && (i6 <= 1 || b2 != 0 || (bArr[i + 6 + i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >= 128)) {
                                    str = this.f43038EcrQTnpuWeUzy;
                                    provider = this.f43042jtfZsNJMlC;
                                    if (provider != null) {
                                        signature = Signature.getInstance(str, provider);
                                    } else {
                                        signature = (Signature) zzhzz.f43171RSAaYb.m39144EcrQTnpuWeUzy(str);
                                    }
                                    signature.initVerify(this.f43041zyhKqkFVOX);
                                    signature.update(bArr2);
                                    bArr3 = this.f43043oBRSAaY;
                                    if (bArr3.length > 0) {
                                        signature.update(bArr3);
                                    }
                                    try {
                                        if (signature.verify(bArr)) {
                                            return;
                                        }
                                    } catch (RuntimeException unused) {
                                    }
                                    throw new GeneralSecurityException("Invalid signature");
                                }
                            }
                        }
                    }
                }
            } else if (i7 != 128 && i7 <= 129) {
                i = 1;
                if (i7 == (length2 - 1) - i) {
                    b = bArr[i3];
                    if ((b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 128) {
                        i6 = bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        if (i4 + 2 + i6 == length2) {
                            b2 = bArr[i + 5 + i2];
                            if ((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 128) {
                                str = this.f43038EcrQTnpuWeUzy;
                                provider = this.f43042jtfZsNJMlC;
                                if (provider != null) {
                                    signature = Signature.getInstance(str, provider);
                                } else {
                                    signature = (Signature) zzhzz.f43171RSAaYb.m39144EcrQTnpuWeUzy(str);
                                }
                                signature.initVerify(this.f43041zyhKqkFVOX);
                                signature.update(bArr2);
                                bArr3 = this.f43043oBRSAaY;
                                if (bArr3.length > 0) {
                                    signature.update(bArr3);
                                }
                                if (signature.verify(bArr)) {
                                    return;
                                }
                                throw new GeneralSecurityException("Invalid signature");
                            }
                        }
                    }
                }
            }
        }
        throw new GeneralSecurityException("Invalid signature");
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37922zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f43039RSAaYb;
        int length = bArr3.length;
        if (length == 0) {
            m39072ixm(bArr, bArr2);
        } else {
            if (!zzhnz.m38338oBRSAaY(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            m39072ixm(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }
}
