package com.dev47apps.obsdroidcam;

import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㥖ðⱺM㵎é㫑úჰl㳲þᣓùቊò㓁ÿ㫓Cᖦµᕎñ㢉å㥥i㻸xᢹm㙧Ëᛎë㾥ⷉᕺ㡹ㄢ㱍ⶁ㲄ⳡ㻃㨘ᦗ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2303MlCixm implements Iterable, K1 {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f23048EcrQTnpuWeUz = new EcrQTnpuWeUzy(null);

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String[] f23049hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㥖ðⱺM㵎é㫑úჰl㳲þᣓùቊò㓁ÿ㫓Cᖦµᕎñ㢉å㥥i㻸xᢹm㙧Ëᛎë㾥ⷉᕺ㡹ㄢ㱍ⶁ㲄ⳡ㻃㨘ᦗ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {
        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m25486RSAaYb(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(Jp.m17827ixm("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
                }
                i = i2;
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final C2303MlCixm m25487puWeUzyhK(String... strArr) {
            N.m18278jtfZsNJMlC(strArr, "namesAndValues");
            if (strArr.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                int i3 = i2 + 1;
                String str = strArr2[i2];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr2[i2] = Pk.m18515XoBRSAaYbLdH(str).toString();
                i2 = i3;
            }
            int iM22018EcrQTnpuWeUzy = AbstractC1518zd.m22018EcrQTnpuWeUzy(0, strArr2.length - 1, 2);
            if (iM22018EcrQTnpuWeUzy >= 0) {
                while (true) {
                    int i4 = i + 2;
                    String str2 = strArr2[i];
                    String str3 = strArr2[i + 1];
                    m25486RSAaYb(str2);
                    m25490oBRSAaY(str3, str2);
                    if (i == iM22018EcrQTnpuWeUzy) {
                        break;
                    }
                    i = i4;
                }
            }
            return new C2303MlCixm(strArr2, null);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final String m25488jtfZsNJMlC(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iM22018EcrQTnpuWeUzy = AbstractC1518zd.m22018EcrQTnpuWeUzy(length, 0, -2);
            if (iM22018EcrQTnpuWeUzy > length) {
                return null;
            }
            while (true) {
                int i = length - 2;
                if (Mk.m18205EcrQTnpuWeUz(str, strArr[length], true)) {
                    return strArr[length + 1];
                }
                if (length == iM22018EcrQTnpuWeUzy) {
                    return null;
                }
                length = i;
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final C2303MlCixm m25489qkFVOXoBRSAaY(Map map) {
            N.m18278jtfZsNJMlC(map, "<this>");
            String[] strArr = new String[map.size() * 2];
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                String string = Pk.m18515XoBRSAaYbLdH(str).toString();
                String string2 = Pk.m18515XoBRSAaYbLdH(str2).toString();
                m25486RSAaYb(string);
                m25490oBRSAaY(string2, string);
                strArr[i] = string;
                strArr[i + 1] = string2;
                i += 2;
            }
            return new C2303MlCixm(strArr, null);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m25490oBRSAaY(String str, String str2) {
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    throw new IllegalArgumentException(N.m18266DjtfZs(Jp.m17827ixm("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i), str2), Jp.m17809EcrQTnpuWeU(str2) ? "" : N.m18266DjtfZs(": ", str)).toString());
                }
                i = i2;
            }
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㥖ðⱺM㵎é㫑úჰl㳲þᣓùቊò㓁ÿ㫓Cᖦµᕎñ㢉å㥥i㻸xᢹm㙧Ëᛎë㾥ⷉᕺ㡹ㄢ㱍ⶁ㲄ⳡ㻃㨘ᦗ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final List f23050zyhKqkFVOX = new ArrayList(20);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final zyhKqkFVOX m25491EcrQTnpuWeUzy(String str) {
            N.m18278jtfZsNJMlC(str, "line");
            int iM18519Cixm = Pk.m18519Cixm(str, ':', 1, false, 4, null);
            if (iM18519Cixm != -1) {
                String strSubstring = str.substring(0, iM18519Cixm);
                N.m18281oBRSAaY(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iM18519Cixm + 1);
                N.m18281oBRSAaY(strSubstring2, "this as java.lang.String).substring(startIndex)");
                m25493ixm(strSubstring, strSubstring2);
                return this;
            }
            if (str.charAt(0) != ':') {
                m25493ixm("", str);
                return this;
            }
            String strSubstring3 = str.substring(1);
            N.m18281oBRSAaY(strSubstring3, "this as java.lang.String).substring(startIndex)");
            m25493ixm("", strSubstring3);
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final C2303MlCixm m25492RSAaYb() {
            Object[] array = this.f23050zyhKqkFVOX.toArray(new String[0]);
            if (array != null) {
                return new C2303MlCixm((String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final zyhKqkFVOX m25493ixm(String str, String str2) {
            N.m18278jtfZsNJMlC(str, "name");
            N.m18278jtfZsNJMlC(str2, "value");
            m25496jtfZsNJMlC().add(str);
            m25496jtfZsNJMlC().add(Pk.m18515XoBRSAaYbLdH(str2).toString());
            return this;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final zyhKqkFVOX m25494puWeUzyhK(String str, String str2) {
            N.m18278jtfZsNJMlC(str, "name");
            N.m18278jtfZsNJMlC(str2, "value");
            EcrQTnpuWeUzy ecrQTnpuWeUzy = C2303MlCixm.f23048EcrQTnpuWeUz;
            ecrQTnpuWeUzy.m25486RSAaYb(str);
            ecrQTnpuWeUzy.m25490oBRSAaY(str2, str);
            m25497qkFVOXoBRSAaY(str);
            m25493ixm(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final zyhKqkFVOX m25495zyhKqkFVOX(String str, String str2) {
            N.m18278jtfZsNJMlC(str, "name");
            N.m18278jtfZsNJMlC(str2, "value");
            EcrQTnpuWeUzy ecrQTnpuWeUzy = C2303MlCixm.f23048EcrQTnpuWeUz;
            ecrQTnpuWeUzy.m25486RSAaYb(str);
            ecrQTnpuWeUzy.m25490oBRSAaY(str2, str);
            m25493ixm(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final List m25496jtfZsNJMlC() {
            return this.f23050zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final zyhKqkFVOX m25497qkFVOXoBRSAaY(String str) {
            N.m18278jtfZsNJMlC(str, "name");
            int i = 0;
            while (i < m25496jtfZsNJMlC().size()) {
                if (Mk.m18205EcrQTnpuWeUz(str, (String) m25496jtfZsNJMlC().get(i), true)) {
                    m25496jtfZsNJMlC().remove(i);
                    m25496jtfZsNJMlC().remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final String m25498oBRSAaY(String str) {
            N.m18278jtfZsNJMlC(str, xcsxTCsNzokgj.cUQhFHE);
            int size = this.f23050zyhKqkFVOX.size() - 2;
            int iM22018EcrQTnpuWeUzy = AbstractC1518zd.m22018EcrQTnpuWeUzy(size, 0, -2);
            if (iM22018EcrQTnpuWeUzy > size) {
                return null;
            }
            while (true) {
                int i = size - 2;
                if (Mk.m18205EcrQTnpuWeUz(str, (String) this.f23050zyhKqkFVOX.get(size), true)) {
                    return (String) this.f23050zyhKqkFVOX.get(size + 1);
                }
                if (size == iM22018EcrQTnpuWeUzy) {
                    return null;
                }
                size = i;
            }
        }
    }

    public /* synthetic */ C2303MlCixm(String[] strArr, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(strArr);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2303MlCixm) && Arrays.equals(this.f23049hKqkFVOX, ((C2303MlCixm) obj).f23049hKqkFVOX);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f23049hKqkFVOX);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        int size = size();
        C0239Ib[] c0239IbArr = new C0239Ib[size];
        for (int i = 0; i < size; i++) {
            c0239IbArr[i] = AbstractC1393wn.m21734zyhKqkFVOX(m25477RSAaYb(i), m25478qkFVOXoB(i));
        }
        return AbstractC2298HgwGPDjtfZsNJMl.m25470zyhKqkFVOX(c0239IbArr);
    }

    public final int size() {
        return this.f23049hKqkFVOX.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String strM25477RSAaYb = m25477RSAaYb(i);
            String strM25478qkFVOXoB = m25478qkFVOXoB(i);
            sb.append(strM25477RSAaYb);
            sb.append(": ");
            if (Jp.m17809EcrQTnpuWeU(strM25477RSAaYb)) {
                strM25478qkFVOXoB = "██";
            }
            sb.append(strM25478qkFVOXoB);
            sb.append("\n");
            i = i2;
        }
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m25477RSAaYb(int i) {
        return this.f23049hKqkFVOX[i * 2];
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final String m25478qkFVOXoB(int i) {
        return this.f23049hKqkFVOX[(i * 2) + 1];
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m25479ixm(String str) {
        N.m18278jtfZsNJMlC(str, "name");
        return f23048EcrQTnpuWeUz.m25488jtfZsNJMlC(this.f23049hKqkFVOX, str);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final List m25480zyhKq(String str) {
        N.m18278jtfZsNJMlC(str, "name");
        int size = size();
        ArrayList arrayList = null;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (Mk.m18205EcrQTnpuWeUz(str, m25477RSAaYb(i), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m25478qkFVOXoB(i));
            }
            i = i2;
        }
        if (arrayList == null) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        N.m18281oBRSAaY(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zyhKqkFVOX m25481jtfZsNJMlC() {
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX();
        AbstractC2273HgwGPDjt.m25435hKqkFVOX(zyhkqkfvox.m25496jtfZsNJMlC(), this.f23049hKqkFVOX);
        return zyhkqkfvox;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Map m25482qkFVOXoBRSAaY() {
        TreeMap treeMap = new TreeMap(Mk.m18195VOXoBRSAa(C1345vk.f20184zyhKqkFVOX));
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String strM25477RSAaYb = m25477RSAaYb(i);
            Locale locale = Locale.US;
            N.m18281oBRSAaY(locale, "US");
            String lowerCase = strM25477RSAaYb.toLowerCase(locale);
            N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m25478qkFVOXoB(i));
            i = i2;
        }
        return treeMap;
    }

    public C2303MlCixm(String[] strArr) {
        this.f23049hKqkFVOX = strArr;
    }
}
