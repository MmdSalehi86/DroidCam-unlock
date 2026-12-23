package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㢢H㱚ìἧg㰷w㶦áኩG㥭P㨈D㖮jᒲÇ㚂t㓑â, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2273HgwGPDjt extends AbstractC1738EcrQTnpuWeUzy {
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final boolean m25429VOXoBRSAa(List list, InterfaceC1907DjtfZs interfaceC1907DjtfZs, boolean z) {
        int i;
        if (!(list instanceof RandomAccess)) {
            N.m18267RSAaYb(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return m25431EcrQTnpuWeUz(AbstractC1438xn.m21908zyhKqkFVOX(list), interfaceC1907DjtfZs, z);
        }
        int iM24800DjtfZs = AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(list);
        if (iM24800DjtfZs >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                Object obj = list.get(i2);
                if (((Boolean) interfaceC1907DjtfZs.invoke(obj)).booleanValue() != z) {
                    if (i != i2) {
                        list.set(i, obj);
                    }
                    i++;
                }
                if (i2 == iM24800DjtfZs) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int iM24800DjtfZs2 = AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(list);
        if (i > iM24800DjtfZs2) {
            return true;
        }
        while (true) {
            list.remove(iM24800DjtfZs2);
            if (iM24800DjtfZs2 == i) {
                return true;
            }
            iM24800DjtfZs2--;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static boolean m25430RSAaY(List list, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(list, "<this>");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "predicate");
        return m25429VOXoBRSAa(list, interfaceC1907DjtfZs, true);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final boolean m25431EcrQTnpuWeUz(Iterable iterable, InterfaceC1907DjtfZs interfaceC1907DjtfZs, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) interfaceC1907DjtfZs.invoke(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static Object m25432LdHgwGPDjtfZsNJM(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(list));
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static boolean m25433AaYbLdHgwGPDjtfZ(Collection collection, Iterable iterable) {
        N.m18278jtfZsNJMlC(collection, "<this>");
        N.m18278jtfZsNJMlC(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static boolean m25435hKqkFVOX(Collection collection, Object[] objArr) {
        N.m18278jtfZsNJMlC(collection, "<this>");
        N.m18278jtfZsNJMlC(objArr, "elements");
        return collection.addAll(AbstractC2188Cixm.m25234ixm(objArr));
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static Object m25434jtfZsNJMlC(List list) {
        N.m18278jtfZsNJMlC(list, wpHIHuNE.LxKFwkyAiJWSKE);
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(list));
    }
}
