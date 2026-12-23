package com.dev47apps.obsdroidcam;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class V4 extends U4 {
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final void m19175DjtfZs(Map map, Iterable iterable) {
        N.m18278jtfZsNJMlC(map, "<this>");
        N.m18278jtfZsNJMlC(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C0239Ib c0239Ib = (C0239Ib) it.next();
            map.put(c0239Ib.m17687zyhKqkFVOX(), c0239Ib.m17684EcrQTnpuWeUzy());
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final Map m19176fZsNJMl(Map map) {
        N.m18278jtfZsNJMlC(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : U4.m18933RSAaYb(map);
        }
        return m19188oBRSAaY();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static Map m19177EcrQTnpuWeU(Map map) {
        N.m18278jtfZsNJMlC(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? m19186OXoBRSAaYbL(map) : U4.m18933RSAaYb(map);
        }
        return m19188oBRSAaY();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Map m19178lCixm(C0239Ib... c0239IbArr) {
        N.m18278jtfZsNJMlC(c0239IbArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(U4.m18932EcrQTnpuWeUzy(c0239IbArr.length));
        m19180qkFVOXoB(linkedHashMap, c0239IbArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final Map m19179RSAaYbLdHgwGP(Iterable iterable, Map map) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        N.m18278jtfZsNJMlC(map, "destination");
        m19175DjtfZs(map, iterable);
        return map;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final void m19180qkFVOXoB(Map map, C0239Ib[] c0239IbArr) {
        N.m18278jtfZsNJMlC(map, "<this>");
        N.m18278jtfZsNJMlC(c0239IbArr, "pairs");
        for (C0239Ib c0239Ib : c0239IbArr) {
            map.put(c0239Ib.m17687zyhKqkFVOX(), c0239Ib.m17684EcrQTnpuWeUzy());
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Map m19181puWeUzyhK(C0239Ib... c0239IbArr) {
        N.m18278jtfZsNJMlC(c0239IbArr, "pairs");
        return c0239IbArr.length > 0 ? m19187zyhKqkFVOX(c0239IbArr, new LinkedHashMap(U4.m18932EcrQTnpuWeUzy(c0239IbArr.length))) : m19188oBRSAaY();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Map m19182YbLdHgwGPDjtfZsN(Map map, Map map2) {
        N.m18278jtfZsNJMlC(map, "<this>");
        N.m18278jtfZsNJMlC(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static Map m19183zyhKq(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m19176fZsNJMl(m19179RSAaYbLdHgwGP(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return m19188oBRSAaY();
        }
        if (size != 1) {
            return m19179RSAaYbLdHgwGP(iterable, new LinkedHashMap(U4.m18932EcrQTnpuWeUzy(collection.size())));
        }
        return U4.m18934ixm((C0239Ib) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Object m19184jtfZsNJMlC(Map map, Object obj) {
        N.m18278jtfZsNJMlC(map, "<this>");
        return T4.m18899zyhKqkFVOX(map, obj);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static HashMap m19185qkFVOXoBRSAaY(C0239Ib... c0239IbArr) {
        N.m18278jtfZsNJMlC(c0239IbArr, "pairs");
        HashMap map = new HashMap(U4.m18932EcrQTnpuWeUzy(c0239IbArr.length));
        m19180qkFVOXoB(map, c0239IbArr);
        return map;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static Map m19186OXoBRSAaYbL(Map map) {
        N.m18278jtfZsNJMlC(map, "<this>");
        return new LinkedHashMap(map);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final Map m19187zyhKqkFVOX(C0239Ib[] c0239IbArr, Map map) {
        N.m18278jtfZsNJMlC(c0239IbArr, "<this>");
        N.m18278jtfZsNJMlC(map, "destination");
        m19180qkFVOXoB(map, c0239IbArr);
        return map;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Map m19188oBRSAaY() {
        npuWeUz npuweuz = npuWeUz.f22809hKqkFVOX;
        N.m18267RSAaYb(npuweuz, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return npuweuz;
    }
}
