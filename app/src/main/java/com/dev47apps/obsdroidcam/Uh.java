package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class Uh {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final S1 m19059EcrQTnpuWeUzy(F1 f1, List list) {
        Object[] array = list.toArray(new S1[0]);
        N.m18267RSAaYb(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        S1[] s1Arr = (S1[]) array;
        return AbstractC1067pc.m21135ixm(f1, (S1[]) Arrays.copyOf(s1Arr, s1Arr.length));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final List m19061lCixm(Vh vh, List list, boolean z) {
        N.m18278jtfZsNJMlC(vh, "<this>");
        N.m18278jtfZsNJMlC(list, "typeArguments");
        if (z) {
            ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Th.m18910EcrQTnpuWeUzy(vh, (T1) it.next()));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            S1 s1M18911RSAaYb = Th.m18911RSAaYb(vh, (T1) it2.next());
            if (s1M18911RSAaYb == null) {
                return null;
            }
            arrayList2.add(s1M18911RSAaYb);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final S1 m19062ixm(S1 s1, boolean z) {
        if (z) {
            return vIEcrQTnpu.m22610DjtfZsNJMl(s1);
        }
        N.m18267RSAaYb(s1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return s1;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final S1 m19063puWeUzyhK(Vh vh, T1 t1) {
        N.m18278jtfZsNJMlC(vh, "<this>");
        N.m18278jtfZsNJMlC(t1, "type");
        return m19065jtfZsNJMlC(vh, t1, false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final S1 m19064zyhKqkFVOX(F1 f1, List list, List list2) {
        if (N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(Collection.class)) ? true : N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(List.class)) ? true : N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(List.class)) ? true : N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(ArrayList.class))) {
            return new C1805ixm((S1) list2.get(0));
        }
        if (N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(HashSet.class))) {
            return new C2181gwGPDjtfZsNJM((S1) list2.get(0));
        }
        if (N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(Set.class)) ? true : N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(Set.class)) ? true : N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(LinkedHashSet.class))) {
            return new Z2((S1) list2.get(0));
        }
        if (N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(HashMap.class))) {
            return new puWeUzy((S1) list2.get(0), (S1) list2.get(1));
        }
        if (N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(Map.class)) ? true : N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(Map.class)) ? true : N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(LinkedHashMap.class))) {
            return new X2((S1) list2.get(0), (S1) list2.get(1));
        }
        if (N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(Map.Entry.class))) {
            return vIEcrQTnpu.m22600fZsNJMl((S1) list2.get(0), (S1) list2.get(1));
        }
        if (N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(C0239Ib.class))) {
            return vIEcrQTnpu.m22597DjtfZs((S1) list2.get(0), (S1) list2.get(1));
        }
        if (N.m18265EcrQTnpuWeUzy(f1, AbstractC0399af.m19654EcrQTnpuWeUzy(C1123qn.class))) {
            return vIEcrQTnpu.m22620zyhKq((S1) list2.get(0), (S1) list2.get(1), (S1) list2.get(2));
        }
        if (!AbstractC1067pc.m21130DjtfZs(f1)) {
            return null;
        }
        H1 h1Mo18893qkFVOXoBRSAaY = ((T1) list.get(0)).mo18893qkFVOXoBRSAaY();
        N.m18267RSAaYb(h1Mo18893qkFVOXoBRSAaY, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return vIEcrQTnpu.m22617zyhKqkFVOX((F1) h1Mo18893qkFVOXoBRSAaY, (S1) list2.get(0));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final S1 m19065jtfZsNJMlC(Vh vh, T1 t1, boolean z) {
        S1 s1M18836zyhKqkFVOX;
        S1 s1Mo18037EcrQTnpuWeUzy;
        F1 f1M21364ixm = AbstractC1202sc.m21364ixm(t1);
        boolean zMo18891EcrQTnpuWeUzy = t1.mo18891EcrQTnpuWeUzy();
        List listMo18892jtfZsNJMlC = t1.mo18892jtfZsNJMlC();
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(listMo18892jtfZsNJMlC, 10));
        Iterator it = listMo18892jtfZsNJMlC.iterator();
        while (it.hasNext()) {
            T1 t1M18927zyhKqkFVOX = ((U1) it.next()).m18927zyhKqkFVOX();
            if (t1M18927zyhKqkFVOX == null) {
                throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + t1).toString());
            }
            arrayList.add(t1M18927zyhKqkFVOX);
        }
        if (arrayList.isEmpty()) {
            s1M18836zyhKqkFVOX = AbstractC0325Sh.m18836zyhKqkFVOX(f1M21364ixm, zMo18891EcrQTnpuWeUzy);
        } else {
            Object objM18835EcrQTnpuWeUzy = AbstractC0325Sh.m18835EcrQTnpuWeUzy(f1M21364ixm, arrayList, zMo18891EcrQTnpuWeUzy);
            if (!z) {
                if (C0227Gf.m17583oBRSAaY(objM18835EcrQTnpuWeUzy) == null) {
                    s1M18836zyhKqkFVOX = (S1) objM18835EcrQTnpuWeUzy;
                }
                return null;
            }
            if (C0227Gf.m17582qkFVOXoBRSAaY(objM18835EcrQTnpuWeUzy)) {
                objM18835EcrQTnpuWeUzy = null;
            }
            s1M18836zyhKqkFVOX = (S1) objM18835EcrQTnpuWeUzy;
        }
        if (s1M18836zyhKqkFVOX != null) {
            return s1M18836zyhKqkFVOX;
        }
        if (arrayList.isEmpty()) {
            s1Mo18037EcrQTnpuWeUzy = Vh.m19240ixm(vh, f1M21364ixm, null, 2, null);
        } else {
            List listM18914oBRSAaY = Th.m18914oBRSAaY(vh, arrayList, z);
            if (listM18914oBRSAaY == null) {
                return null;
            }
            S1 s1M18913zyhKqkFVOX = Th.m18913zyhKqkFVOX(f1M21364ixm, arrayList, listM18914oBRSAaY);
            s1Mo18037EcrQTnpuWeUzy = s1M18913zyhKqkFVOX == null ? vh.mo18037EcrQTnpuWeUzy(f1M21364ixm, listM18914oBRSAaY) : s1M18913zyhKqkFVOX;
        }
        if (s1Mo18037EcrQTnpuWeUzy != null) {
            return m19062ixm(s1Mo18037EcrQTnpuWeUzy, zMo18891EcrQTnpuWeUzy);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final S1 m19066qkFVOXoBRSAaY(F1 f1) {
        N.m18278jtfZsNJMlC(f1, "<this>");
        S1 s1M21129EcrQTnpuWeUzy = AbstractC1067pc.m21129EcrQTnpuWeUzy(f1);
        return s1M21129EcrQTnpuWeUzy == null ? AbstractC0843kd.m20625EcrQTnpuWeUzy(f1) : s1M21129EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final S1 m19067oBRSAaY(Vh vh, T1 t1) {
        N.m18278jtfZsNJMlC(vh, "<this>");
        N.m18278jtfZsNJMlC(t1, "type");
        S1 s1M19065jtfZsNJMlC = m19065jtfZsNJMlC(vh, t1, true);
        if (s1M19065jtfZsNJMlC != null) {
            return s1M19065jtfZsNJMlC;
        }
        AbstractC1067pc.m21134qkFVOXoB(AbstractC1202sc.m21364ixm(t1));
        throw new C0691h2();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final S1 m19060RSAaYb(F1 f1, List list, List list2) {
        N.m18278jtfZsNJMlC(f1, "<this>");
        N.m18278jtfZsNJMlC(list, "types");
        N.m18278jtfZsNJMlC(list2, SpZuYIVeht.NTyAsAojkcEZmx);
        S1 s1M19064zyhKqkFVOX = m19064zyhKqkFVOX(f1, list, list2);
        return s1M19064zyhKqkFVOX == null ? m19059EcrQTnpuWeUzy(f1, list2) : s1M19064zyhKqkFVOX;
    }
}
