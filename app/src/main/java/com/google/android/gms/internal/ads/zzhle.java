package com.google.android.gms.internal.ads;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
final class zzhle {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final long[] f42518EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhkx[][] f42519RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final BigInteger f42520lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final long[] f42521ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final BigInteger f42522puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final long[] f42523zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final BigInteger f42524jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final BigInteger f42525qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzhkx[] f42526oBRSAaY;

    static {
        BigInteger bigIntegerSubtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        f42524jtfZsNJMlC = bigIntegerSubtract;
        BigInteger bigIntegerMod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        f42525qkFVOXoBRSAaY = bigIntegerMod;
        BigInteger bigIntegerMod2 = BigInteger.valueOf(2L).multiply(bigIntegerMod).mod(bigIntegerSubtract);
        f42522puWeUzyhK = bigIntegerMod2;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerModPow = bigIntegerValueOf.modPow(bigIntegerSubtract.subtract(bigInteger).divide(BigInteger.valueOf(4L)), bigIntegerSubtract);
        f42520lCixm = bigIntegerModPow;
        zzhld zzhldVar = new zzhld(null);
        zzhldVar.m38186RSAaYb(BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract));
        BigInteger bigIntegerM38187ixm = zzhldVar.m38187ixm();
        BigInteger bigIntegerMultiply = bigIntegerM38187ixm.pow(2).subtract(bigInteger).multiply(bigIntegerMod.multiply(bigIntegerM38187ixm.pow(2)).add(bigInteger).modInverse(bigIntegerSubtract));
        BigInteger bigIntegerModPow2 = bigIntegerMultiply.modPow(bigIntegerSubtract.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), bigIntegerSubtract);
        if (!bigIntegerModPow2.pow(2).subtract(bigIntegerMultiply).mod(bigIntegerSubtract).equals(BigInteger.ZERO)) {
            bigIntegerModPow2 = bigIntegerModPow2.multiply(bigIntegerModPow).mod(bigIntegerSubtract);
        }
        if (bigIntegerModPow2.testBit(0)) {
            bigIntegerModPow2 = bigIntegerSubtract.subtract(bigIntegerModPow2);
        }
        zzhldVar.m38185EcrQTnpuWeUzy(bigIntegerModPow2);
        f42523zyhKqkFVOX = zzhlj.m38212qkFVOXoBRSAaY(m38189EcrQTnpuWeUzy(bigIntegerMod));
        f42518EcrQTnpuWeUzy = zzhlj.m38212qkFVOXoBRSAaY(m38189EcrQTnpuWeUzy(bigIntegerMod2));
        f42521ixm = zzhlj.m38212qkFVOXoBRSAaY(m38189EcrQTnpuWeUzy(bigIntegerModPow));
        f42519RSAaYb = (zzhkx[][]) Array.newInstance((Class<?>) zzhkx.class, 32, 8);
        zzhld zzhldVarM38191zyhKqkFVOX = zzhldVar;
        for (int i = 0; i < 32; i++) {
            zzhld zzhldVarM38191zyhKqkFVOX2 = zzhldVarM38191zyhKqkFVOX;
            for (int i2 = 0; i2 < 8; i2++) {
                f42519RSAaYb[i][i2] = m38190ixm(zzhldVarM38191zyhKqkFVOX2);
                zzhldVarM38191zyhKqkFVOX2 = m38191zyhKqkFVOX(zzhldVarM38191zyhKqkFVOX2, zzhldVarM38191zyhKqkFVOX);
            }
            for (int i3 = 0; i3 < 8; i3++) {
                zzhldVarM38191zyhKqkFVOX = m38191zyhKqkFVOX(zzhldVarM38191zyhKqkFVOX, zzhldVarM38191zyhKqkFVOX);
            }
        }
        zzhld zzhldVarM38191zyhKqkFVOX3 = m38191zyhKqkFVOX(zzhldVar, zzhldVar);
        f42526oBRSAaY = new zzhkx[8];
        for (int i4 = 0; i4 < 8; i4++) {
            f42526oBRSAaY[i4] = m38190ixm(zzhldVar);
            zzhldVar = m38191zyhKqkFVOX(zzhldVar, zzhldVarM38191zyhKqkFVOX3);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static byte[] m38189EcrQTnpuWeUzy(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        System.arraycopy(byteArray, 0, bArr, 32 - length, length);
        for (int i = 0; i < 16; i++) {
            byte b = bArr[i];
            int i2 = 31 - i;
            bArr[i] = bArr[i2];
            bArr[i2] = b;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzhkx m38190ixm(zzhld zzhldVar) {
        BigInteger bigIntegerAdd = zzhldVar.m38187ixm().add(zzhldVar.m38188zyhKqkFVOX());
        BigInteger bigInteger = f42524jtfZsNJMlC;
        return new zzhkx(zzhlj.m38212qkFVOXoBRSAaY(m38189EcrQTnpuWeUzy(bigIntegerAdd.mod(bigInteger))), zzhlj.m38212qkFVOXoBRSAaY(m38189EcrQTnpuWeUzy(zzhldVar.m38187ixm().subtract(zzhldVar.m38188zyhKqkFVOX()).mod(bigInteger))), zzhlj.m38212qkFVOXoBRSAaY(m38189EcrQTnpuWeUzy(f42522puWeUzyhK.multiply(zzhldVar.m38188zyhKqkFVOX()).multiply(zzhldVar.m38187ixm()).mod(bigInteger))));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzhld m38191zyhKqkFVOX(zzhld zzhldVar, zzhld zzhldVar2) {
        zzhld zzhldVar3 = new zzhld(null);
        BigInteger bigIntegerMultiply = f42525qkFVOXoBRSAaY.multiply(zzhldVar.m38188zyhKqkFVOX().multiply(zzhldVar2.m38188zyhKqkFVOX()).multiply(zzhldVar.m38187ixm()).multiply(zzhldVar2.m38187ixm()));
        BigInteger bigInteger = f42524jtfZsNJMlC;
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigInteger);
        BigInteger bigIntegerAdd = zzhldVar.m38188zyhKqkFVOX().multiply(zzhldVar2.m38187ixm()).add(zzhldVar2.m38188zyhKqkFVOX().multiply(zzhldVar.m38187ixm()));
        BigInteger bigInteger2 = BigInteger.ONE;
        zzhldVar3.m38185EcrQTnpuWeUzy(bigIntegerAdd.multiply(bigInteger2.add(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger));
        zzhldVar3.m38186RSAaYb(zzhldVar.m38187ixm().multiply(zzhldVar2.m38187ixm()).add(zzhldVar.m38188zyhKqkFVOX().multiply(zzhldVar2.m38188zyhKqkFVOX())).multiply(bigInteger2.subtract(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger));
        return zzhldVar3;
    }
}
