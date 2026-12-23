package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2416oBRSAaY {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final oBRSAaYbLdH.zyhKqkFVOX f23321zyhKqkFVOX = new oBRSAaYbLdH.zyhKqkFVOX();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int f23320EcrQTnpuWeUzy = -1234567890;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final void m25733EcrQTnpuWeUzy(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int m25734RSAaYb(C0100 c0100, int i) {
        N.m18278jtfZsNJMlC(c0100, "<this>");
        return i == f23320EcrQTnpuWeUzy ? c0100.m25763EcrQTnpuWeUz() : i;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final String m25735lCixm(int i) {
        if (i == 0) {
            return "0";
        }
        int i2 = 0;
        char[] cArr = {AbstractC1968ixm.m24284jtfZsNJMlC()[(i >> 28) & 15], AbstractC1968ixm.m24284jtfZsNJMlC()[(i >> 24) & 15], AbstractC1968ixm.m24284jtfZsNJMlC()[(i >> 20) & 15], AbstractC1968ixm.m24284jtfZsNJMlC()[(i >> 16) & 15], AbstractC1968ixm.m24284jtfZsNJMlC()[(i >> 12) & 15], AbstractC1968ixm.m24284jtfZsNJMlC()[(i >> 8) & 15], AbstractC1968ixm.m24284jtfZsNJMlC()[(i >> 4) & 15], AbstractC1968ixm.m24284jtfZsNJMlC()[i & 15]};
        while (i2 < 8 && cArr[i2] == '0') {
            i2++;
        }
        return Mk.m18208xm(cArr, i2, 8);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int m25736ixm() {
        return f23320EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final String m25737puWeUzyhK(byte b) {
        return Mk.m18199lCixm(new char[]{AbstractC1968ixm.m24284jtfZsNJMlC()[(b >> 4) & 15], AbstractC1968ixm.m24284jtfZsNJMlC()[b & 15]});
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final boolean m25738zyhKqkFVOX(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        N.m18278jtfZsNJMlC(bArr, "a");
        N.m18278jtfZsNJMlC(bArr2, "b");
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int m25739jtfZsNJMlC(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final short m25740qkFVOXoBRSAaY(short s) {
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int m25741oBRSAaY(byte[] bArr, int i) {
        N.m18278jtfZsNJMlC(bArr, "<this>");
        return i == f23320EcrQTnpuWeUzy ? bArr.length : i;
    }
}
