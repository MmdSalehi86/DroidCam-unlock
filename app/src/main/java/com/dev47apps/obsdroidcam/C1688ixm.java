package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.applovin.shadow.okhttp3.internal.http2.Http2;
import com.applovin.shadow.okio.internal.Buffer;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᙫñ㤏å㵫iᅩxṦmᱲËኢëᑾᆣ㽿ᡶ㶁ᥔᬭέⵥⵕᎰⳖⱐኵ㝦ᕋ㛦プᙔ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1688ixm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C2466YbLdHgwGP[] f21078EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Map f21079ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C1688ixm f21080zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map m22916EcrQTnpuWeUzy() {
        return f21079ixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map m22917RSAaYb() {
        C2466YbLdHgwGP[] c2466YbLdHgwGPArr = f21078EcrQTnpuWeUzy;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c2466YbLdHgwGPArr.length);
        int length = c2466YbLdHgwGPArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            C2466YbLdHgwGP[] c2466YbLdHgwGPArr2 = f21078EcrQTnpuWeUzy;
            if (!linkedHashMap.containsKey(c2466YbLdHgwGPArr2[i].f23438zyhKqkFVOX)) {
                linkedHashMap.put(c2466YbLdHgwGPArr2[i].f23438zyhKqkFVOX, Integer.valueOf(i));
            }
            i = i2;
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        N.m18281oBRSAaY(mapUnmodifiableMap, "unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final C2466YbLdHgwGP[] m22918ixm() {
        return f21078EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C0100 m22919zyhKqkFVOX(C0100 c0100) throws IOException {
        N.m18278jtfZsNJMlC(c0100, "name");
        int iM25763EcrQTnpuWeUz = c0100.m25763EcrQTnpuWeUz();
        int i = 0;
        while (i < iM25763EcrQTnpuWeUz) {
            int i2 = i + 1;
            byte bM25757fZsNJMl = c0100.m25757fZsNJMl(i);
            if (65 <= bM25757fZsNJMl && bM25757fZsNJMl <= 90) {
                throw new IOException(N.m18266DjtfZs("PROTOCOL_ERROR response malformed: mixed case name: ", c0100.m25760zyhKqkFVO()));
            }
            i = i2;
        }
        return c0100;
    }

    static {
        C1688ixm c1688ixm = new C1688ixm();
        f21080zyhKqkFVOX = c1688ixm;
        C2466YbLdHgwGP c2466YbLdHgwGP = new C2466YbLdHgwGP(C2466YbLdHgwGP.f23430fZsNJMl, "");
        C0100 c0100 = C2466YbLdHgwGP.f23434qkFVOXoBRSAaY;
        C2466YbLdHgwGP c2466YbLdHgwGP2 = new C2466YbLdHgwGP(c0100, "GET");
        C2466YbLdHgwGP c2466YbLdHgwGP3 = new C2466YbLdHgwGP(c0100, "POST");
        C0100 c0101 = C2466YbLdHgwGP.f23432puWeUzyhK;
        C2466YbLdHgwGP c2466YbLdHgwGP4 = new C2466YbLdHgwGP(c0101, "/");
        C2466YbLdHgwGP c2466YbLdHgwGP5 = new C2466YbLdHgwGP(c0101, "/index.html");
        C0100 c0102 = C2466YbLdHgwGP.f23431lCixm;
        C2466YbLdHgwGP c2466YbLdHgwGP6 = new C2466YbLdHgwGP(c0102, "http");
        C2466YbLdHgwGP c2466YbLdHgwGP7 = new C2466YbLdHgwGP(c0102, "https");
        C0100 c0103 = C2466YbLdHgwGP.f23433jtfZsNJMlC;
        f21078EcrQTnpuWeUzy = new C2466YbLdHgwGP[]{c2466YbLdHgwGP, c2466YbLdHgwGP2, c2466YbLdHgwGP3, c2466YbLdHgwGP4, c2466YbLdHgwGP5, c2466YbLdHgwGP6, c2466YbLdHgwGP7, new C2466YbLdHgwGP(c0103, "200"), new C2466YbLdHgwGP(c0103, "204"), new C2466YbLdHgwGP(c0103, "206"), new C2466YbLdHgwGP(c0103, "304"), new C2466YbLdHgwGP(c0103, "400"), new C2466YbLdHgwGP(c0103, "404"), new C2466YbLdHgwGP(c0103, "500"), new C2466YbLdHgwGP("accept-charset", ""), new C2466YbLdHgwGP("accept-encoding", "gzip, deflate"), new C2466YbLdHgwGP("accept-language", ""), new C2466YbLdHgwGP("accept-ranges", ""), new C2466YbLdHgwGP("accept", ""), new C2466YbLdHgwGP("access-control-allow-origin", ""), new C2466YbLdHgwGP("age", ""), new C2466YbLdHgwGP("allow", ""), new C2466YbLdHgwGP(RUOsaeAVubb.IOjSMDmpNECLNa, ""), new C2466YbLdHgwGP("cache-control", ""), new C2466YbLdHgwGP("content-disposition", ""), new C2466YbLdHgwGP("content-encoding", ""), new C2466YbLdHgwGP("content-language", ""), new C2466YbLdHgwGP("content-length", ""), new C2466YbLdHgwGP("content-location", ""), new C2466YbLdHgwGP("content-range", ""), new C2466YbLdHgwGP("content-type", ""), new C2466YbLdHgwGP("cookie", ""), new C2466YbLdHgwGP("date", ""), new C2466YbLdHgwGP("etag", ""), new C2466YbLdHgwGP("expect", ""), new C2466YbLdHgwGP("expires", ""), new C2466YbLdHgwGP("from", ""), new C2466YbLdHgwGP("host", ""), new C2466YbLdHgwGP("if-match", ""), new C2466YbLdHgwGP("if-modified-since", ""), new C2466YbLdHgwGP("if-none-match", ""), new C2466YbLdHgwGP("if-range", ""), new C2466YbLdHgwGP("if-unmodified-since", ""), new C2466YbLdHgwGP("last-modified", ""), new C2466YbLdHgwGP("link", ""), new C2466YbLdHgwGP("location", ""), new C2466YbLdHgwGP("max-forwards", ""), new C2466YbLdHgwGP("proxy-authenticate", ""), new C2466YbLdHgwGP("proxy-authorization", ""), new C2466YbLdHgwGP("range", ""), new C2466YbLdHgwGP(IYMZFCeqcg.XjQqrGFBUmQ, ""), new C2466YbLdHgwGP("refresh", ""), new C2466YbLdHgwGP("retry-after", ""), new C2466YbLdHgwGP("server", ""), new C2466YbLdHgwGP("set-cookie", ""), new C2466YbLdHgwGP("strict-transport-security", ""), new C2466YbLdHgwGP("transfer-encoding", ""), new C2466YbLdHgwGP("user-agent", ""), new C2466YbLdHgwGP("vary", ""), new C2466YbLdHgwGP("via", ""), new C2466YbLdHgwGP("www-authenticate", "")};
        f21079ixm = c1688ixm.m22917RSAaYb();
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᙫñ㤏å㵫iᅩxṦmᱲËኢëᑾᆣ㽿ᡶ㶁ᥔᬭέⵥⵕᎰⳖⱐኵ㝦ᕋ㛦プᙔ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f21091EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final AaYbLdHgwGP f21092RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final List f21093ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f21094puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f21095zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f21096jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f21097qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public C2466YbLdHgwGP[] f21098oBRSAaY;

        public zyhKqkFVOX(Rj rj, int i, int i2) {
            N.m18278jtfZsNJMlC(rj, "source");
            this.f21095zyhKqkFVOX = i;
            this.f21091EcrQTnpuWeUzy = i2;
            this.f21093ixm = new ArrayList();
            this.f21092RSAaYb = AbstractC0340Va.m19196RSAaYb(rj);
            C2466YbLdHgwGP[] c2466YbLdHgwGPArr = new C2466YbLdHgwGP[8];
            this.f21098oBRSAaY = c2466YbLdHgwGPArr;
            this.f21096jtfZsNJMlC = c2466YbLdHgwGPArr.length - 1;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m22928EcrQTnpuWeUzy() {
            AbstractC2188Cixm.m25230DjtfZsNJMl(this.f21098oBRSAaY, null, 0, 0, 6, null);
            this.f21096jtfZsNJMlC = this.f21098oBRSAaY.length - 1;
            this.f21097qkFVOXoBRSAaY = 0;
            this.f21094puWeUzyhK = 0;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final void m22929DjtfZs(int i) throws IOException {
            if (m22937puWeUzyhK(i)) {
                this.f21093ixm.add(C1688ixm.f21080zyhKqkFVOX.m22918ixm()[i]);
                return;
            }
            int iM22936ixm = m22936ixm(i - C1688ixm.f21080zyhKqkFVOX.m22918ixm().length);
            if (iM22936ixm >= 0) {
                C2466YbLdHgwGP[] c2466YbLdHgwGPArr = this.f21098oBRSAaY;
                if (iM22936ixm < c2466YbLdHgwGPArr.length) {
                    List list = this.f21093ixm;
                    C2466YbLdHgwGP c2466YbLdHgwGP = c2466YbLdHgwGPArr[iM22936ixm];
                    N.m18273ixm(c2466YbLdHgwGP);
                    list.add(c2466YbLdHgwGP);
                    return;
                }
            }
            throw new IOException(N.m18266DjtfZs("Header index too large ", Integer.valueOf(i + 1)));
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int m22930RSAaYb(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f21098oBRSAaY.length;
                while (true) {
                    length--;
                    i2 = this.f21096jtfZsNJMlC;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C2466YbLdHgwGP c2466YbLdHgwGP = this.f21098oBRSAaY[length];
                    N.m18273ixm(c2466YbLdHgwGP);
                    int i4 = c2466YbLdHgwGP.f23437ixm;
                    i -= i4;
                    this.f21094puWeUzyhK -= i4;
                    this.f21097qkFVOXoBRSAaY--;
                    i3++;
                }
                C2466YbLdHgwGP[] c2466YbLdHgwGPArr = this.f21098oBRSAaY;
                System.arraycopy(c2466YbLdHgwGPArr, i2 + 1, c2466YbLdHgwGPArr, i2 + 1 + i3, this.f21097qkFVOXoBRSAaY);
                this.f21096jtfZsNJMlC += i3;
            }
            return i3;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final C0100 m22931fZsNJMl() {
            int iM22933lCixm = m22933lCixm();
            boolean z = (iM22933lCixm & 128) == 128;
            long jM22935qkFVOXoB = m22935qkFVOXoB(iM22933lCixm, 127);
            if (!z) {
                return this.f21092RSAaYb.readByteString(jM22935qkFVOXoB);
            }
            oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
            C0081.f22137zyhKqkFVOX.m24395EcrQTnpuWeUzy(this.f21092RSAaYb, jM22935qkFVOXoB, obrsaaybldh);
            return obrsaaybldh.readByteString();
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final void m22932EcrQTnpuWeU(int i) throws IOException {
            this.f21093ixm.add(new C2466YbLdHgwGP(m22941jtfZsNJMlC(i), m22931fZsNJMl()));
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int m22933lCixm() {
            return Jp.m17802RSAaYb(this.f21092RSAaYb.readByte(), 255);
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final void m22934RSAaYbLdHgwGP() {
            m22942qkFVOXoBRSAaY(-1, new C2466YbLdHgwGP(C1688ixm.f21080zyhKqkFVOX.m22919zyhKqkFVOX(m22931fZsNJMl()), m22931fZsNJMl()));
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final int m22935qkFVOXoB(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int iM22933lCixm = m22933lCixm();
                if ((iM22933lCixm & 128) == 0) {
                    return i2 + (iM22933lCixm << i4);
                }
                i2 += (iM22933lCixm & 127) << i4;
                i4 += 7;
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int m22936ixm(int i) {
            return this.f21096jtfZsNJMlC + 1 + i;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final boolean m22937puWeUzyhK(int i) {
            return i >= 0 && i <= C1688ixm.f21080zyhKqkFVOX.m22918ixm().length - 1;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m22938zyhKqkFVOX() {
            int i = this.f21091EcrQTnpuWeUzy;
            int i2 = this.f21094puWeUzyhK;
            if (i < i2) {
                if (i == 0) {
                    m22928EcrQTnpuWeUzy();
                } else {
                    m22930RSAaYb(i2 - i);
                }
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final void m22939YbLdHgwGPDjtfZsN() throws IOException {
            while (!this.f21092RSAaYb.exhausted()) {
                int iM17802RSAaYb = Jp.m17802RSAaYb(this.f21092RSAaYb.readByte(), 255);
                if (iM17802RSAaYb == 128) {
                    throw new IOException("index == 0");
                }
                if ((iM17802RSAaYb & 128) == 128) {
                    m22929DjtfZs(m22935qkFVOXoB(iM17802RSAaYb, 127) - 1);
                } else if (iM17802RSAaYb == 64) {
                    m22934RSAaYbLdHgwGP();
                } else if ((iM17802RSAaYb & 64) == 64) {
                    m22940zyhKq(m22935qkFVOXoB(iM17802RSAaYb, 63) - 1);
                } else if ((iM17802RSAaYb & 32) == 32) {
                    int iM22935qkFVOXoB = m22935qkFVOXoB(iM17802RSAaYb, 31);
                    this.f21091EcrQTnpuWeUzy = iM22935qkFVOXoB;
                    if (iM22935qkFVOXoB < 0 || iM22935qkFVOXoB > this.f21095zyhKqkFVOX) {
                        throw new IOException(N.m18266DjtfZs("Invalid dynamic table size update ", Integer.valueOf(this.f21091EcrQTnpuWeUzy)));
                    }
                    m22938zyhKqkFVOX();
                } else if (iM17802RSAaYb == 16 || iM17802RSAaYb == 0) {
                    m22943zyhKqkFVOX();
                } else {
                    m22932EcrQTnpuWeU(m22935qkFVOXoB(iM17802RSAaYb, 15) - 1);
                }
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final void m22940zyhKq(int i) {
            m22942qkFVOXoBRSAaY(-1, new C2466YbLdHgwGP(m22941jtfZsNJMlC(i), m22931fZsNJMl()));
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final C0100 m22941jtfZsNJMlC(int i) throws IOException {
            if (m22937puWeUzyhK(i)) {
                return C1688ixm.f21080zyhKqkFVOX.m22918ixm()[i].f23438zyhKqkFVOX;
            }
            int iM22936ixm = m22936ixm(i - C1688ixm.f21080zyhKqkFVOX.m22918ixm().length);
            if (iM22936ixm >= 0) {
                C2466YbLdHgwGP[] c2466YbLdHgwGPArr = this.f21098oBRSAaY;
                if (iM22936ixm < c2466YbLdHgwGPArr.length) {
                    C2466YbLdHgwGP c2466YbLdHgwGP = c2466YbLdHgwGPArr[iM22936ixm];
                    N.m18273ixm(c2466YbLdHgwGP);
                    return c2466YbLdHgwGP.f23438zyhKqkFVOX;
                }
            }
            throw new IOException(N.m18266DjtfZs("Header index too large ", Integer.valueOf(i + 1)));
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m22942qkFVOXoBRSAaY(int i, C2466YbLdHgwGP c2466YbLdHgwGP) {
            this.f21093ixm.add(c2466YbLdHgwGP);
            int i2 = c2466YbLdHgwGP.f23437ixm;
            if (i != -1) {
                C2466YbLdHgwGP c2466YbLdHgwGP2 = this.f21098oBRSAaY[m22936ixm(i)];
                N.m18273ixm(c2466YbLdHgwGP2);
                i2 -= c2466YbLdHgwGP2.f23437ixm;
            }
            int i3 = this.f21091EcrQTnpuWeUzy;
            if (i2 > i3) {
                m22928EcrQTnpuWeUzy();
                return;
            }
            int iM22930RSAaYb = m22930RSAaYb((this.f21094puWeUzyhK + i2) - i3);
            if (i == -1) {
                int i4 = this.f21097qkFVOXoBRSAaY + 1;
                C2466YbLdHgwGP[] c2466YbLdHgwGPArr = this.f21098oBRSAaY;
                if (i4 > c2466YbLdHgwGPArr.length) {
                    C2466YbLdHgwGP[] c2466YbLdHgwGPArr2 = new C2466YbLdHgwGP[c2466YbLdHgwGPArr.length * 2];
                    System.arraycopy(c2466YbLdHgwGPArr, 0, c2466YbLdHgwGPArr2, c2466YbLdHgwGPArr.length, c2466YbLdHgwGPArr.length);
                    this.f21096jtfZsNJMlC = this.f21098oBRSAaY.length - 1;
                    this.f21098oBRSAaY = c2466YbLdHgwGPArr2;
                }
                int i5 = this.f21096jtfZsNJMlC;
                this.f21096jtfZsNJMlC = i5 - 1;
                this.f21098oBRSAaY[i5] = c2466YbLdHgwGP;
                this.f21097qkFVOXoBRSAaY++;
            } else {
                this.f21098oBRSAaY[i + m22936ixm(i) + iM22930RSAaYb] = c2466YbLdHgwGP;
            }
            this.f21094puWeUzyhK += i2;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final void m22943zyhKqkFVOX() throws IOException {
            this.f21093ixm.add(new C2466YbLdHgwGP(C1688ixm.f21080zyhKqkFVOX.m22919zyhKqkFVOX(m22931fZsNJMl()), m22931fZsNJMl()));
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final List m22944oBRSAaY() {
            List listM25145EcrQTnpuW = AbstractC2183aYbLdHgw.m25145EcrQTnpuW(this.f21093ixm);
            this.f21093ixm.clear();
            return listM25145EcrQTnpuW;
        }

        public /* synthetic */ zyhKqkFVOX(Rj rj, int i, int i2, int i3, AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this(rj, i, (i3 & 4) != 0 ? i : i2);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᙫñ㤏å㵫iᅩxṦmᱲËኢëᑾᆣ㽿ᡶ㶁ᥔᬭέⵥⵕᎰⳖⱐኵ㝦ᕋ㛦プᙔ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f21081EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f21082RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f21083fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f21084lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final oBRSAaYbLdH f21085ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f21086puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f21087zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f21088jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public C2466YbLdHgwGP[] f21089qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f21090oBRSAaY;

        public EcrQTnpuWeUzy(int i, boolean z, oBRSAaYbLdH obrsaaybldh) {
            N.m18278jtfZsNJMlC(obrsaaybldh, "out");
            this.f21087zyhKqkFVOX = i;
            this.f21081EcrQTnpuWeUzy = z;
            this.f21085ixm = obrsaaybldh;
            this.f21082RSAaYb = Integer.MAX_VALUE;
            this.f21088jtfZsNJMlC = i;
            C2466YbLdHgwGP[] c2466YbLdHgwGPArr = new C2466YbLdHgwGP[8];
            this.f21089qkFVOXoBRSAaY = c2466YbLdHgwGPArr;
            this.f21086puWeUzyhK = c2466YbLdHgwGPArr.length - 1;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m22920EcrQTnpuWeUzy() {
            AbstractC2188Cixm.m25230DjtfZsNJMl(this.f21089qkFVOXoBRSAaY, null, 0, 0, 6, null);
            this.f21086puWeUzyhK = this.f21089qkFVOXoBRSAaY.length - 1;
            this.f21084lCixm = 0;
            this.f21083fZsNJMl = 0;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m22921RSAaYb(C2466YbLdHgwGP c2466YbLdHgwGP) {
            int i = c2466YbLdHgwGP.f23437ixm;
            int i2 = this.f21088jtfZsNJMlC;
            if (i > i2) {
                m22920EcrQTnpuWeUzy();
                return;
            }
            m22922ixm((this.f21083fZsNJMl + i) - i2);
            int i3 = this.f21084lCixm + 1;
            C2466YbLdHgwGP[] c2466YbLdHgwGPArr = this.f21089qkFVOXoBRSAaY;
            if (i3 > c2466YbLdHgwGPArr.length) {
                C2466YbLdHgwGP[] c2466YbLdHgwGPArr2 = new C2466YbLdHgwGP[c2466YbLdHgwGPArr.length * 2];
                System.arraycopy(c2466YbLdHgwGPArr, 0, c2466YbLdHgwGPArr2, c2466YbLdHgwGPArr.length, c2466YbLdHgwGPArr.length);
                this.f21086puWeUzyhK = this.f21089qkFVOXoBRSAaY.length - 1;
                this.f21089qkFVOXoBRSAaY = c2466YbLdHgwGPArr2;
            }
            int i4 = this.f21086puWeUzyhK;
            this.f21086puWeUzyhK = i4 - 1;
            this.f21089qkFVOXoBRSAaY[i4] = c2466YbLdHgwGP;
            this.f21084lCixm++;
            this.f21083fZsNJMl += i;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int m22922ixm(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f21089qkFVOXoBRSAaY.length;
                while (true) {
                    length--;
                    i2 = this.f21086puWeUzyhK;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    C2466YbLdHgwGP c2466YbLdHgwGP = this.f21089qkFVOXoBRSAaY[length];
                    N.m18273ixm(c2466YbLdHgwGP);
                    i -= c2466YbLdHgwGP.f23437ixm;
                    int i4 = this.f21083fZsNJMl;
                    C2466YbLdHgwGP c2466YbLdHgwGP2 = this.f21089qkFVOXoBRSAaY[length];
                    N.m18273ixm(c2466YbLdHgwGP2);
                    this.f21083fZsNJMl = i4 - c2466YbLdHgwGP2.f23437ixm;
                    this.f21084lCixm--;
                    i3++;
                }
                C2466YbLdHgwGP[] c2466YbLdHgwGPArr = this.f21089qkFVOXoBRSAaY;
                System.arraycopy(c2466YbLdHgwGPArr, i2 + 1, c2466YbLdHgwGPArr, i2 + 1 + i3, this.f21084lCixm);
                C2466YbLdHgwGP[] c2466YbLdHgwGPArr2 = this.f21089qkFVOXoBRSAaY;
                int i5 = this.f21086puWeUzyhK;
                Arrays.fill(c2466YbLdHgwGPArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.f21086puWeUzyhK += i3;
            }
            return i3;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m22923puWeUzyhK(int i, int i2, int i3) {
            if (i < i2) {
                this.f21085ixm.writeByte(i | i3);
                return;
            }
            this.f21085ixm.writeByte(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f21085ixm.writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f21085ixm.writeByte(i4);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m22924zyhKqkFVOX() {
            int i = this.f21088jtfZsNJMlC;
            int i2 = this.f21083fZsNJMl;
            if (i < i2) {
                if (i == 0) {
                    m22920EcrQTnpuWeUzy();
                } else {
                    m22922ixm(i2 - i);
                }
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m22925jtfZsNJMlC(C0100 c0100) {
            N.m18278jtfZsNJMlC(c0100, "data");
            if (this.f21081EcrQTnpuWeUzy) {
                C0081 c0081 = C0081.f22137zyhKqkFVOX;
                if (c0081.m24396RSAaYb(c0100) < c0100.m25763EcrQTnpuWeUz()) {
                    oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
                    c0081.m24397ixm(c0100, obrsaaybldh);
                    C0100 byteString = obrsaaybldh.readByteString();
                    m22923puWeUzyhK(byteString.m25763EcrQTnpuWeUz(), 127, 128);
                    this.f21085ixm.mo18306eUzyhK(byteString);
                    return;
                }
            }
            m22923puWeUzyhK(c0100.m25763EcrQTnpuWeUz(), 127, 0);
            this.f21085ixm.mo18306eUzyhK(c0100);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0079  */
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m22926qkFVOXoBRSAaY(List list) {
            int length;
            int length2;
            N.m18278jtfZsNJMlC(list, "headerBlock");
            if (this.f21090oBRSAaY) {
                int i = this.f21082RSAaYb;
                if (i < this.f21088jtfZsNJMlC) {
                    m22923puWeUzyhK(i, 31, 32);
                }
                this.f21090oBRSAaY = false;
                this.f21082RSAaYb = Integer.MAX_VALUE;
                m22923puWeUzyhK(this.f21088jtfZsNJMlC, 31, 32);
            }
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                C2466YbLdHgwGP c2466YbLdHgwGP = (C2466YbLdHgwGP) list.get(i2);
                C0100 c0100Mo20797LdHgwGPDjtfZsNJM = c2466YbLdHgwGP.f23438zyhKqkFVOX.mo20797LdHgwGPDjtfZsNJM();
                C0100 c0100 = c2466YbLdHgwGP.f23436EcrQTnpuWeUzy;
                C1688ixm c1688ixm = C1688ixm.f21080zyhKqkFVOX;
                Integer num = (Integer) c1688ixm.m22916EcrQTnpuWeUzy().get(c0100Mo20797LdHgwGPDjtfZsNJM);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (N.m18265EcrQTnpuWeUzy(c1688ixm.m22918ixm()[iIntValue].f23436EcrQTnpuWeUzy, c0100)) {
                        length = length2;
                    } else if (N.m18265EcrQTnpuWeUzy(c1688ixm.m22918ixm()[length2].f23436EcrQTnpuWeUzy, c0100)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int i4 = this.f21086puWeUzyhK + 1;
                    int length3 = this.f21089qkFVOXoBRSAaY.length;
                    while (i4 < length3) {
                        int i5 = i4 + 1;
                        C2466YbLdHgwGP c2466YbLdHgwGP2 = this.f21089qkFVOXoBRSAaY[i4];
                        N.m18273ixm(c2466YbLdHgwGP2);
                        if (N.m18265EcrQTnpuWeUzy(c2466YbLdHgwGP2.f23438zyhKqkFVOX, c0100Mo20797LdHgwGPDjtfZsNJM)) {
                            C2466YbLdHgwGP c2466YbLdHgwGP3 = this.f21089qkFVOXoBRSAaY[i4];
                            N.m18273ixm(c2466YbLdHgwGP3);
                            if (N.m18265EcrQTnpuWeUzy(c2466YbLdHgwGP3.f23436EcrQTnpuWeUzy, c0100)) {
                                length2 = C1688ixm.f21080zyhKqkFVOX.m22918ixm().length + (i4 - this.f21086puWeUzyhK);
                                break;
                            } else if (length == -1) {
                                length = C1688ixm.f21080zyhKqkFVOX.m22918ixm().length + (i4 - this.f21086puWeUzyhK);
                            }
                        }
                        i4 = i5;
                    }
                }
                if (length2 != -1) {
                    m22923puWeUzyhK(length2, 127, 128);
                } else if (length == -1) {
                    this.f21085ixm.writeByte(64);
                    m22925jtfZsNJMlC(c0100Mo20797LdHgwGPDjtfZsNJM);
                    m22925jtfZsNJMlC(c0100);
                    m22921RSAaYb(c2466YbLdHgwGP);
                } else if (!c0100Mo20797LdHgwGPDjtfZsNJM.m25759VOXoBRSAa(C2466YbLdHgwGP.f23435oBRSAaY) || N.m18265EcrQTnpuWeUzy(C2466YbLdHgwGP.f23430fZsNJMl, c0100Mo20797LdHgwGPDjtfZsNJM)) {
                    m22923puWeUzyhK(length, 63, 64);
                    m22925jtfZsNJMlC(c0100);
                    m22921RSAaYb(c2466YbLdHgwGP);
                } else {
                    m22923puWeUzyhK(length, 15, 0);
                    m22925jtfZsNJMlC(c0100);
                }
                i2 = i3;
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m22927oBRSAaY(int i) {
            this.f21087zyhKqkFVOX = i;
            int iMin = Math.min(i, Http2.INITIAL_MAX_FRAME_SIZE);
            int i2 = this.f21088jtfZsNJMlC;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.f21082RSAaYb = Math.min(this.f21082RSAaYb, iMin);
            }
            this.f21090oBRSAaY = true;
            this.f21088jtfZsNJMlC = iMin;
            m22924zyhKqkFVOX();
        }

        public /* synthetic */ EcrQTnpuWeUzy(int i, boolean z, oBRSAaYbLdH obrsaaybldh, int i2, AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this((i2 & 1) != 0 ? Buffer.SEGMENTING_THRESHOLD : i, (i2 & 2) != 0 ? true : z, obrsaaybldh);
        }
    }
}
