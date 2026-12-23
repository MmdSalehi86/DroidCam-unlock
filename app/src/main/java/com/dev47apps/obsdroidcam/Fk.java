package com.dev47apps.obsdroidcam;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Fk extends Ck {
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static /* synthetic */ String m17466DjtfZs(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "|";
        }
        return m17472YbLdHgwGPDjtfZsN(str, str2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final InterfaceC1907DjtfZs m17467RSAaYb(final String str) {
        return str.length() == 0 ? new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Dk
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return Fk.m17475oBRSAaY((String) obj);
            }
        } : new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Ek
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return Fk.m17473jtfZsNJMlC(str, (String) obj);
            }
        };
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static String m17468fZsNJMl(String str) {
        N.m18278jtfZsNJMlC(str, "<this>");
        return m17471puWeUzyhK(str, "");
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final String m17469lCixm(String str, String str2, String str3) {
        String str4;
        String str5;
        N.m18278jtfZsNJMlC(str, "<this>");
        N.m18278jtfZsNJMlC(str2, "newIndent");
        N.m18278jtfZsNJMlC(str3, "marginPrefix");
        if (Pk.m18528zyhK(str3)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listM18547jtfZsNJMl = Pk.m18547jtfZsNJMl(str);
        int length = str.length() + (str2.length() * listM18547jtfZsNJMl.size());
        InterfaceC1907DjtfZs interfaceC1907DjtfZsM17467RSAaYb = m17467RSAaYb(str2);
        int iM24800DjtfZs = AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(listM18547jtfZsNJMl);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listM18547jtfZsNJMl) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
            }
            String str6 = (String) obj;
            String strSubstring = null;
            if ((i == 0 || i == iM24800DjtfZs) && Pk.m18528zyhK(str6)) {
                str4 = str3;
                str6 = null;
            } else {
                int length2 = str6.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!AbstractC2380oBRS.m25700ixm(str6.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 == -1) {
                    str4 = str3;
                } else {
                    int i4 = i3;
                    str4 = str3;
                    if (Mk.m18200eUzyhK(str6, str4, i4, false, 4, null)) {
                        int length3 = str4.length() + i4;
                        N.m18267RSAaYb(str6, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str6.substring(length3);
                        N.m18281oBRSAaY(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str5 = (String) interfaceC1907DjtfZsM17467RSAaYb.invoke(strSubstring)) != null) {
                    str6 = str5;
                }
            }
            if (str6 != null) {
                arrayList.add(str6);
            }
            i = i2;
            str3 = str4;
        }
        return ((StringBuilder) AbstractC2183aYbLdHgw.m25152zyhKq(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final String m17471puWeUzyhK(String str, String str2) {
        String str3;
        N.m18278jtfZsNJMlC(str, "<this>");
        N.m18278jtfZsNJMlC(str2, "newIndent");
        List listM18547jtfZsNJMl = Pk.m18547jtfZsNJMl(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM18547jtfZsNJMl) {
            if (!Pk.m18528zyhK((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(Integer.valueOf(m17474qkFVOXoBRSAaY((String) obj2)));
        }
        Integer num = (Integer) AbstractC2183aYbLdHgw.m25154LdHgwGPDjtfZ(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listM18547jtfZsNJMl.size());
        InterfaceC1907DjtfZs interfaceC1907DjtfZsM17467RSAaYb = m17467RSAaYb(str2);
        int iM24800DjtfZs = AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(listM18547jtfZsNJMl);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listM18547jtfZsNJMl) {
            int i3 = i + 1;
            if (i < 0) {
                AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
            }
            String str4 = (String) obj3;
            if ((i == 0 || i == iM24800DjtfZs) && Pk.m18528zyhK(str4)) {
                str4 = null;
            } else {
                String strM18719RSAaYbLdHgwGPDjt = Rk.m18719RSAaYbLdHgwGPDjt(str4, iIntValue);
                if (strM18719RSAaYbLdHgwGPDjt != null && (str3 = (String) interfaceC1907DjtfZsM17467RSAaYb.invoke(strM18719RSAaYbLdHgwGPDjt)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i = i3;
        }
        return ((StringBuilder) AbstractC2183aYbLdHgw.m25152zyhKq(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final String m17472YbLdHgwGPDjtfZsN(String str, String str2) {
        N.m18278jtfZsNJMlC(str, "<this>");
        N.m18278jtfZsNJMlC(str2, "marginPrefix");
        return m17469lCixm(str, "", str2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String m17473jtfZsNJMlC(String str, String str2) {
        N.m18278jtfZsNJMlC(str2, "line");
        return str + str2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final int m17474qkFVOXoBRSAaY(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (!AbstractC2380oBRS.m25700ixm(str.charAt(i))) {
                if (i == -1) {
                    return str.length();
                }
                return i;
            }
            i++;
        }
        i = -1;
        if (i == -1) {
            return str.length();
        }
        return i;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String m17475oBRSAaY(String str) {
        N.m18278jtfZsNJMlC(str, "line");
        return str;
    }
}
