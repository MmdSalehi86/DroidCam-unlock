package com.dev47apps.obsdroidcam;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1250tf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f20038EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AbstractC1295uf f20039RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final C2303MlCixm f20040ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C2102zyhKqkFVOXoB f20041zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public UzyhKqkFVOXo f20042jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Map f20043oBRSAaY;

    public C1250tf(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB, String str, C2303MlCixm c2303MlCixm, AbstractC1295uf abstractC1295uf, Map map) {
        N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "url");
        N.m18278jtfZsNJMlC(str, "method");
        N.m18278jtfZsNJMlC(c2303MlCixm, "headers");
        N.m18278jtfZsNJMlC(map, "tags");
        this.f20041zyhKqkFVOX = c2102zyhKqkFVOXoB;
        this.f20038EcrQTnpuWeUzy = str;
        this.f20040ixm = c2303MlCixm;
        this.f20039RSAaYb = abstractC1295uf;
        this.f20043oBRSAaY = map;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(m21458puWeUzyhK());
        sb.append(", url=");
        sb.append(m21453DjtfZs());
        if (m21463oBRSAaY().size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : m21463oBRSAaY()) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
                }
                C0239Ib c0239Ib = (C0239Ib) obj;
                String str = (String) c0239Ib.m17687zyhKqkFVOX();
                String str2 = (String) c0239Ib.m17684EcrQTnpuWeUzy();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        if (!m21457ixm().isEmpty()) {
            sb.append(", tags=");
            sb.append(m21457ixm());
        }
        sb.append('}');
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final UzyhKqkFVOXo m21452EcrQTnpuWeUzy() {
        UzyhKqkFVOXo uzyhKqkFVOXo = this.f20042jtfZsNJMlC;
        if (uzyhKqkFVOXo != null) {
            return uzyhKqkFVOXo;
        }
        UzyhKqkFVOXo uzyhKqkFVOXoM24858EcrQTnpuWeUzy = UzyhKqkFVOXo.f22542zyhKq.m24858EcrQTnpuWeUzy(this.f20040ixm);
        this.f20042jtfZsNJMlC = uzyhKqkFVOXoM24858EcrQTnpuWeUzy;
        return uzyhKqkFVOXoM24858EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final C2102zyhKqkFVOXoB m21453DjtfZs() {
        return this.f20041zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m21454RSAaYb(String str) {
        N.m18278jtfZsNJMlC(str, "name");
        return this.f20040ixm.m25479ixm(str);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Object m21455fZsNJMl() {
        return m21460YbLdHgwGPDjtfZsN(Object.class);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zyhKqkFVOX m21456lCixm() {
        return new zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map m21457ixm() {
        return this.f20043oBRSAaY;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String m21458puWeUzyhK() {
        return this.f20038EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AbstractC1295uf m21459zyhKqkFVOX() {
        return this.f20039RSAaYb;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Object m21460YbLdHgwGPDjtfZsN(Class cls) {
        N.m18278jtfZsNJMlC(cls, "type");
        return cls.cast(this.f20043oBRSAaY.get(cls));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final List m21461jtfZsNJMlC(String str) {
        N.m18278jtfZsNJMlC(str, "name");
        return this.f20040ixm.m25480zyhKq(str);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m21462qkFVOXoBRSAaY() {
        return this.f20041zyhKqkFVOX.m24733lCixm();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final C2303MlCixm m21463oBRSAaY() {
        return this.f20040ixm;
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.tf$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public String f20044EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public AbstractC1295uf f20045RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public C2303MlCixm.zyhKqkFVOX f20046ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public C2102zyhKqkFVOXoB f20047zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Map f20048oBRSAaY;

        public zyhKqkFVOX() {
            this.f20048oBRSAaY = new LinkedHashMap();
            this.f20044EcrQTnpuWeUzy = "GET";
            this.f20046ixm = new C2303MlCixm.zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public C1250tf m21464EcrQTnpuWeUzy() {
            C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB = this.f20047zyhKqkFVOX;
            if (c2102zyhKqkFVOXoB != null) {
                return new C1250tf(c2102zyhKqkFVOXoB, this.f20044EcrQTnpuWeUzy, this.f20046ixm.m25492RSAaYb(), this.f20045RSAaYb, Jp.m17820x6428a58a(this.f20048oBRSAaY));
            }
            throw new IllegalStateException("url == null");
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public zyhKqkFVOX m21465DjtfZs(String str) {
            N.m18278jtfZsNJMlC(str, "name");
            m21484oBRSAaY().m25497qkFVOXoBRSAaY(str);
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public zyhKqkFVOX m21466RSAaYb() {
            return m21467fZsNJMl("GET", null);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public zyhKqkFVOX m21467fZsNJMl(String str, AbstractC1295uf abstractC1295uf) {
            N.m18278jtfZsNJMlC(str, "method");
            if (str.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (abstractC1295uf == null) {
                if (C1986qkFVOXoB.m24388oBRSAaY(str)) {
                    throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                }
            } else if (!C1986qkFVOXoB.m24387EcrQTnpuWeUzy(str)) {
                throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
            }
            m21472RSAaYbLdHgwGP(str);
            m21473qkFVOXoB(abstractC1295uf);
            return this;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final void m21468EcrQTnpuWeU(Map map) {
            N.m18278jtfZsNJMlC(map, "<set-?>");
            this.f20048oBRSAaY = map;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public zyhKqkFVOX m21469lCixm(C2303MlCixm c2303MlCixm) {
            N.m18278jtfZsNJMlC(c2303MlCixm, "headers");
            m21479zyhKq(c2303MlCixm.m25481jtfZsNJMlC());
            return this;
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public zyhKqkFVOX m21470lCixm(String str) {
            N.m18278jtfZsNJMlC(str, "url");
            if (Mk.m18197XoBRSAaYbLdHgw(str, "ws:", true)) {
                String strSubstring = str.substring(3);
                N.m18281oBRSAaY(strSubstring, "this as java.lang.String).substring(startIndex)");
                str = N.m18266DjtfZs("http:", strSubstring);
            } else if (Mk.m18197XoBRSAaYbLdHgw(str, "wss:", true)) {
                String strSubstring2 = str.substring(4);
                N.m18281oBRSAaY(strSubstring2, "this as java.lang.String).substring(startIndex)");
                str = N.m18266DjtfZs("https:", strSubstring2);
            }
            return m21474ixm(C2102zyhKqkFVOXoB.f22505YbLdHgwGPDjtfZsN.m24749RSAaYb(str));
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public zyhKqkFVOX m21471DjtfZsNJMl(Object obj) {
            return m21482OXoBRSAaYbL(Object.class, obj);
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final void m21472RSAaYbLdHgwGP(String str) {
            N.m18278jtfZsNJMlC(str, "<set-?>");
            this.f20044EcrQTnpuWeUzy = str;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final void m21473qkFVOXoB(AbstractC1295uf abstractC1295uf) {
            this.f20045RSAaYb = abstractC1295uf;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public zyhKqkFVOX m21474ixm(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB) {
            N.m18278jtfZsNJMlC(c2102zyhKqkFVOXoB, "url");
            m21483zyhKqkFVOX(c2102zyhKqkFVOXoB);
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public zyhKqkFVOX m21475ixm(UzyhKqkFVOXo uzyhKqkFVOXo) {
            N.m18278jtfZsNJMlC(uzyhKqkFVOXo, "cacheControl");
            String string = uzyhKqkFVOXo.toString();
            return string.length() == 0 ? m21465DjtfZs("Cache-Control") : m21476puWeUzyhK("Cache-Control", string);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public zyhKqkFVOX m21476puWeUzyhK(String str, String str2) {
            N.m18278jtfZsNJMlC(str, "name");
            N.m18278jtfZsNJMlC(str2, "value");
            m21484oBRSAaY().m25494puWeUzyhK(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public zyhKqkFVOX m21477zyhKqkFVOX(String str, String str2) {
            N.m18278jtfZsNJMlC(str, "name");
            N.m18278jtfZsNJMlC(str2, "value");
            m21484oBRSAaY().m25495zyhKqkFVOX(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public zyhKqkFVOX m21478YbLdHgwGPDjtfZsN(AbstractC1295uf abstractC1295uf) {
            N.m18278jtfZsNJMlC(abstractC1295uf, "body");
            return m21467fZsNJMl("POST", abstractC1295uf);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final void m21479zyhKq(C2303MlCixm.zyhKqkFVOX zyhkqkfvox) {
            N.m18278jtfZsNJMlC(zyhkqkfvox, "<set-?>");
            this.f20046ixm = zyhkqkfvox;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Map m21480jtfZsNJMlC() {
            return this.f20048oBRSAaY;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public zyhKqkFVOX m21481qkFVOXoBRSAaY() {
            return m21467fZsNJMl("HEAD", null);
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public zyhKqkFVOX m21482OXoBRSAaYbL(Class cls, Object obj) {
            N.m18278jtfZsNJMlC(cls, "type");
            if (obj == null) {
                m21480jtfZsNJMlC().remove(cls);
                return this;
            }
            if (m21480jtfZsNJMlC().isEmpty()) {
                m21468EcrQTnpuWeU(new LinkedHashMap());
            }
            Map mapM21480jtfZsNJMlC = m21480jtfZsNJMlC();
            Object objCast = cls.cast(obj);
            N.m18273ixm(objCast);
            mapM21480jtfZsNJMlC.put(cls, objCast);
            return this;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final void m21483zyhKqkFVOX(C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB) {
            this.f20047zyhKqkFVOX = c2102zyhKqkFVOXoB;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final C2303MlCixm.zyhKqkFVOX m21484oBRSAaY() {
            return this.f20046ixm;
        }

        public zyhKqkFVOX(C1250tf c1250tf) {
            Map mapM19186OXoBRSAaYbL;
            N.m18278jtfZsNJMlC(c1250tf, "request");
            this.f20048oBRSAaY = new LinkedHashMap();
            this.f20047zyhKqkFVOX = c1250tf.m21453DjtfZs();
            this.f20044EcrQTnpuWeUzy = c1250tf.m21458puWeUzyhK();
            this.f20045RSAaYb = c1250tf.m21459zyhKqkFVOX();
            if (c1250tf.m21457ixm().isEmpty()) {
                mapM19186OXoBRSAaYbL = new LinkedHashMap();
            } else {
                mapM19186OXoBRSAaYbL = V4.m19186OXoBRSAaYbL(c1250tf.m21457ixm());
            }
            this.f20048oBRSAaY = mapM19186OXoBRSAaYbL;
            this.f20046ixm = c1250tf.m21463oBRSAaY().m25481jtfZsNJMlC();
        }
    }
}
