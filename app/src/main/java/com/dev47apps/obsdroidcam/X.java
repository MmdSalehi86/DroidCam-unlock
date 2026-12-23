package com.dev47apps.obsdroidcam;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public abstract class X {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Collection m19296EcrQTnpuWeUzy(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : AbstractC0870l3.m20675puWeUzyhK(iterable.iterator());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Object m19297RSAaYb(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return Y.m19377lCixm(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return m19304jtfZsNJMlC(list);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m19298fZsNJMl(List list, InterfaceC0363Yc interfaceC0363Yc, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (interfaceC0363Yc.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m19299lCixm(List list, InterfaceC0363Yc interfaceC0363Yc) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            if (!interfaceC0363Yc.apply(obj)) {
                if (i > i2) {
                    try {
                        list.set(i2, obj);
                    } catch (IllegalArgumentException unused) {
                        m19298fZsNJMl(list, interfaceC0363Yc, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m19298fZsNJMl(list, interfaceC0363Yc, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Object m19300ixm(Iterable iterable, Object obj) {
        return Y.m19383YbLdHgwGPDjtfZsN(iterable.iterator(), obj);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m19301puWeUzyhK(Iterable iterable, InterfaceC0363Yc interfaceC0363Yc) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m19299lCixm((List) iterable, (InterfaceC0363Yc) AbstractC0342Vc.m19211fZsNJMl(interfaceC0363Yc)) : Y.m19376EcrQTnpuWeU(iterable.iterator(), interfaceC0363Yc);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m19302zyhKqkFVOX(Iterable iterable, InterfaceC0363Yc interfaceC0363Yc) {
        return Y.m19372EcrQTnpuWeUzy(iterable.iterator(), interfaceC0363Yc);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Object[] m19303YbLdHgwGPDjtfZsN(Iterable iterable) {
        return m19296EcrQTnpuWeUzy(iterable).toArray();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Object m19304jtfZsNJMlC(List list) {
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Object m19305qkFVOXoBRSAaY(Iterable iterable) {
        return Y.m19373DjtfZs(iterable.iterator());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Object m19306oBRSAaY(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return obj;
            }
            if (iterable instanceof List) {
                return m19304jtfZsNJMlC(AbstractC0870l3.m20676zyhKqkFVOX(iterable));
            }
        }
        return Y.m19375fZsNJMl(iterable.iterator(), obj);
    }
}
