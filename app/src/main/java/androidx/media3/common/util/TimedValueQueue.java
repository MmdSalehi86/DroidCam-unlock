package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class TimedValueQueue<V> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Object[] f8221EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f8222RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f8223ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long[] f8224zyhKqkFVOX;

    public TimedValueQueue() {
        this(10);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Object[] m8288jtfZsNJMlC(int i) {
        return new Object[i];
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m8289EcrQTnpuWeUzy(long j, Object obj) {
        int i = this.f8223ixm;
        int i2 = this.f8222RSAaYb;
        Object[] objArr = this.f8221EcrQTnpuWeUzy;
        int length = (i + i2) % objArr.length;
        this.f8224zyhKqkFVOX[length] = j;
        objArr[length] = obj;
        this.f8222RSAaYb = i2 + 1;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public synchronized int m8290DjtfZs() {
        return this.f8222RSAaYb;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m8291RSAaYb(long j) {
        int i = this.f8222RSAaYb;
        if (i > 0) {
            if (j <= this.f8224zyhKqkFVOX[((this.f8223ixm + i) - 1) % this.f8221EcrQTnpuWeUzy.length]) {
                m8294ixm();
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public synchronized Object m8292fZsNJMl(long j) {
        return m8295puWeUzyhK(j, true);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public synchronized Object m8293lCixm() {
        return this.f8222RSAaYb == 0 ? null : m8297YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public synchronized void m8294ixm() {
        this.f8223ixm = 0;
        this.f8222RSAaYb = 0;
        Arrays.fill(this.f8221EcrQTnpuWeUzy, (Object) null);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Object m8295puWeUzyhK(long j, boolean z) {
        Object objM8297YbLdHgwGPDjtfZsN = null;
        long j2 = Long.MAX_VALUE;
        while (this.f8222RSAaYb > 0) {
            long j3 = j - this.f8224zyhKqkFVOX[this.f8223ixm];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            objM8297YbLdHgwGPDjtfZsN = m8297YbLdHgwGPDjtfZsN();
            j2 = j3;
        }
        return objM8297YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public synchronized void m8296zyhKqkFVOX(long j, Object obj) {
        m8291RSAaYb(j);
        m8299oBRSAaY();
        m8289EcrQTnpuWeUzy(j, obj);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Object m8297YbLdHgwGPDjtfZsN() {
        Assertions.m8065qkFVOXoBRSAaY(this.f8222RSAaYb > 0);
        Object[] objArr = this.f8221EcrQTnpuWeUzy;
        int i = this.f8223ixm;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f8223ixm = (i + 1) % objArr.length;
        this.f8222RSAaYb--;
        return obj;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public synchronized Object m8298qkFVOXoBRSAaY(long j) {
        return m8295puWeUzyhK(j, false);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m8299oBRSAaY() {
        int length = this.f8221EcrQTnpuWeUzy.length;
        if (this.f8222RSAaYb < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        Object[] objArrM8288jtfZsNJMlC = m8288jtfZsNJMlC(i);
        int i2 = this.f8223ixm;
        int i3 = length - i2;
        System.arraycopy(this.f8224zyhKqkFVOX, i2, jArr, 0, i3);
        System.arraycopy(this.f8221EcrQTnpuWeUzy, this.f8223ixm, objArrM8288jtfZsNJMlC, 0, i3);
        int i4 = this.f8223ixm;
        if (i4 > 0) {
            System.arraycopy(this.f8224zyhKqkFVOX, 0, jArr, i3, i4);
            System.arraycopy(this.f8221EcrQTnpuWeUzy, 0, objArrM8288jtfZsNJMlC, i3, this.f8223ixm);
        }
        this.f8224zyhKqkFVOX = jArr;
        this.f8221EcrQTnpuWeUzy = objArrM8288jtfZsNJMlC;
        this.f8223ixm = 0;
    }

    public TimedValueQueue(int i) {
        this.f8224zyhKqkFVOX = new long[i];
        this.f8221EcrQTnpuWeUzy = m8288jtfZsNJMlC(i);
    }
}
