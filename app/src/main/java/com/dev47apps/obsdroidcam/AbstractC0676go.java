package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.go, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0676go {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Hn m20385EcrQTnpuWeUzy(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        return m20390ixm(str, 10);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final Xn m20386DjtfZs(String str, int i) {
        N.m18278jtfZsNJMlC(str, "<this>");
        Mn mnM20394jtfZsNJMlC = m20394jtfZsNJMlC(str, i);
        if (mnM20394jtfZsNJMlC == null) {
            return null;
        }
        int iM18246YbLdHgwGPDjtfZsN = mnM20394jtfZsNJMlC.m18246YbLdHgwGPDjtfZsN();
        if (Integer.compare(iM18246YbLdHgwGPDjtfZsN ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK, Mn.m18245oBRSAaY(com.applovin.shadow.okhttp3.internal.http2.Settings.DEFAULT_INITIAL_WINDOW_SIZE) ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK) > 0) {
            return null;
        }
        return Xn.m19362RSAaYb(Xn.m19366oBRSAaY((short) iM18246YbLdHgwGPDjtfZsN));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int m20387RSAaYb(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        Mn mnM20396oBRSAaY = m20396oBRSAaY(str);
        if (mnM20396oBRSAaY != null) {
            return mnM20396oBRSAaY.m18246YbLdHgwGPDjtfZsN();
        }
        Lk.m18042EcrQTnpuWeU(str);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final short m20388fZsNJMl(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        Xn xnM20393YbLdHgwGPDjtfZsN = m20393YbLdHgwGPDjtfZsN(str);
        if (xnM20393YbLdHgwGPDjtfZsN != null) {
            return xnM20393YbLdHgwGPDjtfZsN.m19367YbLdHgwGPDjtfZsN();
        }
        Lk.m18042EcrQTnpuWeU(str);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final Rn m20389lCixm(String str, int i) {
        N.m18278jtfZsNJMlC(str, "<this>");
        AbstractC2380oBRS.m25701zyhKqkFVOX(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (N.m18279qkFVOXoBRSAaY(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jM18727oBRSAaY = Rn.m18727oBRSAaY(i);
        long j = 0;
        long jM19773zyhKqkFVOX = 512409557603043100L;
        while (i2 < length) {
            int iM25699EcrQTnpuWeUzy = AbstractC2380oBRS.m25699EcrQTnpuWeUzy(str.charAt(i2), i);
            if (iM25699EcrQTnpuWeUzy < 0) {
                return null;
            }
            if (Long.compare(j ^ Long.MIN_VALUE, jM19773zyhKqkFVOX ^ Long.MIN_VALUE) > 0) {
                if (jM19773zyhKqkFVOX == 512409557603043100L) {
                    jM19773zyhKqkFVOX = AbstractC0497co.m19773zyhKqkFVOX(-1L, jM18727oBRSAaY);
                    if (Long.compare(j ^ Long.MIN_VALUE, jM19773zyhKqkFVOX ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jM18727oBRSAaY2 = Rn.m18727oBRSAaY(j * jM18727oBRSAaY);
            long jM18727oBRSAaY3 = Rn.m18727oBRSAaY(Rn.m18727oBRSAaY(((long) Mn.m18245oBRSAaY(iM25699EcrQTnpuWeUzy)) & 4294967295L) + jM18727oBRSAaY2);
            if (Long.compare(jM18727oBRSAaY3 ^ Long.MIN_VALUE, jM18727oBRSAaY2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            j = jM18727oBRSAaY3;
        }
        return Rn.m18723RSAaYb(j);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Hn m20390ixm(String str, int i) {
        N.m18278jtfZsNJMlC(str, "<this>");
        Mn mnM20394jtfZsNJMlC = m20394jtfZsNJMlC(str, i);
        if (mnM20394jtfZsNJMlC == null) {
            return null;
        }
        int iM18246YbLdHgwGPDjtfZsN = mnM20394jtfZsNJMlC.m18246YbLdHgwGPDjtfZsN();
        if (Integer.compare(iM18246YbLdHgwGPDjtfZsN ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK, Mn.m18245oBRSAaY(255) ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK) > 0) {
            return null;
        }
        return Hn.m17642RSAaYb(Hn.m17646oBRSAaY((byte) iM18246YbLdHgwGPDjtfZsN));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Rn m20391puWeUzyhK(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        return m20389lCixm(str, 10);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte m20392zyhKqkFVOX(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        Hn hnM20385EcrQTnpuWeUzy = m20385EcrQTnpuWeUzy(str);
        if (hnM20385EcrQTnpuWeUzy != null) {
            return hnM20385EcrQTnpuWeUzy.m17647YbLdHgwGPDjtfZsN();
        }
        Lk.m18042EcrQTnpuWeU(str);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final Xn m20393YbLdHgwGPDjtfZsN(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        return m20386DjtfZs(str, 10);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Mn m20394jtfZsNJMlC(String str, int i) {
        int i2;
        N.m18278jtfZsNJMlC(str, "<this>");
        AbstractC2380oBRS.m25701zyhKqkFVOX(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (N.m18279qkFVOXoBRSAaY(cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        int iM18245oBRSAaY = Mn.m18245oBRSAaY(i);
        int iM20309zyhKqkFVOX = 119304647;
        while (i2 < length) {
            int iM25699EcrQTnpuWeUzy = AbstractC2380oBRS.m25699EcrQTnpuWeUzy(str.charAt(i2), i);
            if (iM25699EcrQTnpuWeUzy < 0) {
                return null;
            }
            if (Integer.compare(i3 ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK, iM20309zyhKqkFVOX ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK) > 0) {
                if (iM20309zyhKqkFVOX == 119304647) {
                    iM20309zyhKqkFVOX = AbstractC0631fo.m20309zyhKqkFVOX(-1, iM18245oBRSAaY);
                    if (Integer.compare(i3 ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK, iM20309zyhKqkFVOX ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK) > 0) {
                    }
                }
                return null;
            }
            int iM18245oBRSAaY2 = Mn.m18245oBRSAaY(i3 * iM18245oBRSAaY);
            int iM18245oBRSAaY3 = Mn.m18245oBRSAaY(Mn.m18245oBRSAaY(iM25699EcrQTnpuWeUzy) + iM18245oBRSAaY2);
            if (Integer.compare(iM18245oBRSAaY3 ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK, iM18245oBRSAaY2 ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK) < 0) {
                return null;
            }
            i2++;
            i3 = iM18245oBRSAaY3;
        }
        return Mn.m18241RSAaYb(i3);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final long m20395qkFVOXoBRSAaY(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        Rn rnM20391puWeUzyhK = m20391puWeUzyhK(str);
        if (rnM20391puWeUzyhK != null) {
            return rnM20391puWeUzyhK.m18728YbLdHgwGPDjtfZsN();
        }
        Lk.m18042EcrQTnpuWeU(str);
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Mn m20396oBRSAaY(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        return m20394jtfZsNJMlC(str, 10);
    }
}
