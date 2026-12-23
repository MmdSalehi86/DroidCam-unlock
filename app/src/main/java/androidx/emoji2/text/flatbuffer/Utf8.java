package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class Utf8 {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Utf8 f6180zyhKqkFVOX;

    public static class DecodeUtil {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m6277EcrQTnpuWeUzy(byte b, char[] cArr, int i) {
            cArr[i] = (char) b;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static void m6278RSAaYb(byte b, byte b2, char[] cArr, int i) {
            if (b < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            }
            if (m6285jtfZsNJMlC(b2)) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
            cArr[i] = (char) (((b & 31) << 6) | m6284YbLdHgwGPDjtfZsN(b2));
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static char m6279fZsNJMl(int i) {
            return (char) ((i & 1023) + com.applovin.shadow.okio.Utf8.LOG_SURROGATE_HEADER);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static boolean m6280lCixm(byte b) {
            return b < -32;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static void m6281ixm(byte b, byte b2, byte b3, char[] cArr, int i) {
            if (m6285jtfZsNJMlC(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || m6285jtfZsNJMlC(b3)))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i] = (char) (((b & 15) << 12) | (m6284YbLdHgwGPDjtfZsN(b2) << 6) | m6284YbLdHgwGPDjtfZsN(b3));
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static boolean m6282puWeUzyhK(byte b) {
            return b < -16;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m6283zyhKqkFVOX(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) {
            if (m6285jtfZsNJMlC(b2) || (((b << 28) + (b2 + 112)) >> 30) != 0 || m6285jtfZsNJMlC(b3) || m6285jtfZsNJMlC(b4)) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            int iM6284YbLdHgwGPDjtfZsN = ((b & 7) << 18) | (m6284YbLdHgwGPDjtfZsN(b2) << 12) | (m6284YbLdHgwGPDjtfZsN(b3) << 6) | m6284YbLdHgwGPDjtfZsN(b4);
            cArr[i] = m6287oBRSAaY(iM6284YbLdHgwGPDjtfZsN);
            cArr[i + 1] = m6279fZsNJMl(iM6284YbLdHgwGPDjtfZsN);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static int m6284YbLdHgwGPDjtfZsN(byte b) {
            return b & com.applovin.shadow.okio.Utf8.REPLACEMENT_BYTE;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static boolean m6285jtfZsNJMlC(byte b) {
            return b > -65;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static boolean m6286qkFVOXoBRSAaY(byte b) {
            return b >= 0;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static char m6287oBRSAaY(int i) {
            return (char) ((i >>> 10) + com.applovin.shadow.okio.Utf8.HIGH_SURROGATE_HEADER);
        }
    }

    public static class UnpairedSurrogateException extends IllegalArgumentException {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Utf8 m6276zyhKqkFVOX() {
        if (f6180zyhKqkFVOX == null) {
            f6180zyhKqkFVOX = new Utf8Safe();
        }
        return f6180zyhKqkFVOX;
    }
}
