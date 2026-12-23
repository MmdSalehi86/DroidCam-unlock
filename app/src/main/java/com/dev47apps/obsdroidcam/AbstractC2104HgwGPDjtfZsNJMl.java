package com.dev47apps.obsdroidcam;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㓟H㣰ì㾷gㅛw㦄á㑊G㼰PᴼDᓀjၷÇ㣨tᖛâ㗹Ûὣf㕼ÁẚàḕZᅬèḯÙ㐋sᶩN㞯J㛂ÀㄦðᄊMዝéᕬú㠆lᾏþᘆùⅧòὛÿ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2104HgwGPDjtfZsNJMl extends AbstractC1959MlCi {
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m24800DjtfZs(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static List m24801fZsNJMl() {
        return C2149sNJMl.f22747hKqkFVOX;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final List m24802EcrQTnpuWeU(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : AbstractC1959MlCi.m24248RSAaYb(list.get(0));
        }
        return m24801fZsNJMl();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static /* synthetic */ int m24803lCixm(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return m24807puWeUzyhK(list, comparable, i, i2);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m24804DjtfZsNJMl() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static List m24805RSAaYbLdHgwGP(Object... objArr) {
        N.m18278jtfZsNJMlC(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C1552qkFVOX(objArr, true));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static List m24806qkFVOXoB(Object... objArr) {
        N.m18278jtfZsNJMlC(objArr, "elements");
        return objArr.length > 0 ? AbstractC2188Cixm.m25234ixm(objArr) : m24801fZsNJMl();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final int m24807puWeUzyhK(List list, Comparable comparable, int i, int i2) {
        N.m18278jtfZsNJMlC(list, "<this>");
        m24813zyhKqkFVOX(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iM23182zyhKqkFVOX = AbstractC1713RSAaYbLdHgwGPDjt.m23182zyhKqkFVOX((Comparable) list.get(i4), comparable);
            if (iM23182zyhKqkFVOX < 0) {
                i = i4 + 1;
            } else {
                if (iM23182zyhKqkFVOX <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static C1451y m24808YbLdHgwGPDjtfZsN(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "<this>");
        return new C1451y(0, collection.size() - 1);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static List m24809zyhKq(Object... objArr) {
        N.m18278jtfZsNJMlC(objArr, "elements");
        return AbstractC1803YbLdHgwGPDjtf.m23615RSAaY(objArr);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static ArrayList m24810jtfZsNJMlC(Object... objArr) {
        N.m18278jtfZsNJMlC(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C1552qkFVOX(objArr, true));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Collection m24811qkFVOXoBRSAaY(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "<this>");
        return new C1552qkFVOX(objArr, false);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m24812OXoBRSAaYbL() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final void m24813zyhKqkFVOX(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }
}
