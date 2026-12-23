package com.dev47apps.obsdroidcam;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0870l3 {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l3$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy extends AbstractSequentialList implements Serializable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final InterfaceC1631oBRSAaYbLdHgw f19388EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final List f19389hKqkFVOX;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l3$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX extends Wm {
            public zyhKqkFVOX(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.dev47apps.obsdroidcam.Vm
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public Object mo18760EcrQTnpuWeUzy(Object obj) {
                return EcrQTnpuWeUzy.this.f19388EcrQTnpuWeUz.apply(obj);
            }
        }

        public EcrQTnpuWeUzy(List list, InterfaceC1631oBRSAaYbLdHgw interfaceC1631oBRSAaYbLdHgw) {
            this.f19389hKqkFVOX = (List) AbstractC0342Vc.m19211fZsNJMl(list);
            this.f19388EcrQTnpuWeUz = (InterfaceC1631oBRSAaYbLdHgw) AbstractC0342Vc.m19211fZsNJMl(interfaceC1631oBRSAaYbLdHgw);
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            return new zyhKqkFVOX(this.f19389hKqkFVOX.listIterator(i));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i, int i2) {
            this.f19389hKqkFVOX.subList(i, i2).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f19389hKqkFVOX.size();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l3$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX extends AbstractList implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final InterfaceC1631oBRSAaYbLdHgw f19391EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final List f19392hKqkFVOX;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.l3$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public class C0049zyhKqkFVOX extends Wm {
            public C0049zyhKqkFVOX(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.dev47apps.obsdroidcam.Vm
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public Object mo18760EcrQTnpuWeUzy(Object obj) {
                return zyhKqkFVOX.this.f19391EcrQTnpuWeUz.apply(obj);
            }
        }

        public zyhKqkFVOX(List list, InterfaceC1631oBRSAaYbLdHgw interfaceC1631oBRSAaYbLdHgw) {
            this.f19392hKqkFVOX = (List) AbstractC0342Vc.m19211fZsNJMl(list);
            this.f19391EcrQTnpuWeUz = (InterfaceC1631oBRSAaYbLdHgw) AbstractC0342Vc.m19211fZsNJMl(interfaceC1631oBRSAaYbLdHgw);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i) {
            return this.f19391EcrQTnpuWeUz.apply(this.f19392hKqkFVOX.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f19392hKqkFVOX.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            return new C0049zyhKqkFVOX(this.f19392hKqkFVOX.listIterator(i));
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i) {
            return this.f19391EcrQTnpuWeUz.apply(this.f19392hKqkFVOX.remove(i));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i, int i2) {
            this.f19392hKqkFVOX.subList(i, i2).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f19392hKqkFVOX.size();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m20671EcrQTnpuWeUzy(List list, Object obj) {
        if (obj == AbstractC0342Vc.m19211fZsNJMl(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return Y.m19388oBRSAaY(list.iterator(), list2.iterator());
        }
        for (int i = 0; i < size; i++) {
            if (!AbstractC0254Ka.m17897zyhKqkFVOX(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m20672RSAaYb(List list, Object obj) {
        int size = list.size();
        int i = 0;
        if (obj == null) {
            while (i < size) {
                if (list.get(i) == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        while (i < size) {
            if (obj.equals(list.get(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static List m20673lCixm(List list, InterfaceC1631oBRSAaYbLdHgw interfaceC1631oBRSAaYbLdHgw) {
        return list instanceof RandomAccess ? new zyhKqkFVOX(list, interfaceC1631oBRSAaYbLdHgw) : new EcrQTnpuWeUzy(list, interfaceC1631oBRSAaYbLdHgw);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m20674ixm(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m20672RSAaYb(list, obj);
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (AbstractC0254Ka.m17897zyhKqkFVOX(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static ArrayList m20675puWeUzyhK(Iterator it) {
        ArrayList arrayListM20678qkFVOXoBRSAaY = m20678qkFVOXoBRSAaY();
        Y.m19382zyhKqkFVOX(arrayListM20678qkFVOXoBRSAaY, it);
        return arrayListM20678qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static List m20676zyhKqkFVOX(Iterable iterable) {
        return (List) iterable;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m20677jtfZsNJMlC(List list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static ArrayList m20678qkFVOXoBRSAaY() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m20679oBRSAaY(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m20677jtfZsNJMlC(list, obj);
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (AbstractC0254Ka.m17897zyhKqkFVOX(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }
}
