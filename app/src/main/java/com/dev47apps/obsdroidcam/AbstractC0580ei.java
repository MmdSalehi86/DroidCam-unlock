package com.dev47apps.obsdroidcam;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ei, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0580ei {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ei$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends jtfZsNJMlC {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ Set f18932EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ Set f18933hKqkFVOX;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ei$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX extends AbstractC1780lCixm {

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public final Iterator f18934VOXoBRSAa;

            public zyhKqkFVOX() {
                this.f18934VOXoBRSAa = EcrQTnpuWeUzy.this.f18933hKqkFVOX.iterator();
            }

            @Override // com.dev47apps.obsdroidcam.AbstractC1780lCixm
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public Object mo19390EcrQTnpuWeUzy() {
                while (this.f18934VOXoBRSAa.hasNext()) {
                    Object next = this.f18934VOXoBRSAa.next();
                    if (EcrQTnpuWeUzy.this.f18932EcrQTnpuWeUz.contains(next)) {
                        return next;
                    }
                }
                return m23455ixm();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EcrQTnpuWeUzy(Set set, Set set2) {
            super(null);
            this.f18933hKqkFVOX = set;
            this.f18932EcrQTnpuWeUz = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f18933hKqkFVOX.contains(obj) && this.f18932EcrQTnpuWeUz.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return this.f18933hKqkFVOX.containsAll(collection) && this.f18932EcrQTnpuWeUz.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f18932EcrQTnpuWeUz, this.f18933hKqkFVOX);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f18933hKqkFVOX.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.f18932EcrQTnpuWeUz.contains(it.next())) {
                    i++;
                }
            }
            return i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Oo iterator() {
            return new zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ei$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static class RSAaYb extends ixm implements SortedSet {
        public RSAaYb(SortedSet sortedSet, InterfaceC0363Yc interfaceC0363Yc) {
            super(sortedSet, interfaceC0363Yc);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return ((SortedSet) this.f23571hKqkFVOX).comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return Y.m19381puWeUzyhK(this.f23571hKqkFVOX.iterator(), this.f23570EcrQTnpuWeUz);
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return new RSAaYb(((SortedSet) this.f23571hKqkFVOX).headSet(obj), this.f23570EcrQTnpuWeUz);
        }

        @Override // java.util.SortedSet
        public Object last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f23571hKqkFVOX;
            while (true) {
                Object objLast = sortedSetHeadSet.last();
                if (this.f23570EcrQTnpuWeUz.apply(objLast)) {
                    return objLast;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return new RSAaYb(((SortedSet) this.f23571hKqkFVOX).subSet(obj, obj2), this.f23570EcrQTnpuWeUz);
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return new RSAaYb(((SortedSet) this.f23571hKqkFVOX).tailSet(obj), this.f23570EcrQTnpuWeUz);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ei$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm extends KqkFVOXo.zyhKqkFVOX implements Set {
        public ixm(Set set, InterfaceC0363Yc interfaceC0363Yc) {
            super(set, interfaceC0363Yc);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return AbstractC0580ei.m20236zyhKqkFVOX(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return AbstractC0580ei.m20231RSAaYb(this);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ei$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends jtfZsNJMlC {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ Set f18936EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ Set f18937hKqkFVOX;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ei$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public class C0048zyhKqkFVOX extends AbstractC1780lCixm {

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public final Iterator f18938VOXoBRSAa;

            /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
            public final Iterator f18939RSAaY;

            public C0048zyhKqkFVOX() {
                this.f18938VOXoBRSAa = zyhKqkFVOX.this.f18937hKqkFVOX.iterator();
                this.f18939RSAaY = zyhKqkFVOX.this.f18936EcrQTnpuWeUz.iterator();
            }

            @Override // com.dev47apps.obsdroidcam.AbstractC1780lCixm
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public Object mo19390EcrQTnpuWeUzy() {
                if (this.f18938VOXoBRSAa.hasNext()) {
                    return this.f18938VOXoBRSAa.next();
                }
                while (this.f18939RSAaY.hasNext()) {
                    Object next = this.f18939RSAaY.next();
                    if (!zyhKqkFVOX.this.f18937hKqkFVOX.contains(next)) {
                        return next;
                    }
                }
                return m23455ixm();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public zyhKqkFVOX(Set set, Set set2) {
            super(null);
            this.f18937hKqkFVOX = set;
            this.f18936EcrQTnpuWeUz = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f18937hKqkFVOX.contains(obj) || this.f18936EcrQTnpuWeUz.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f18937hKqkFVOX.isEmpty() && this.f18936EcrQTnpuWeUz.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f18937hKqkFVOX.size();
            Iterator it = this.f18936EcrQTnpuWeUz.iterator();
            while (it.hasNext()) {
                if (!this.f18937hKqkFVOX.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public Oo iterator() {
            return new C0048zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ei$㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: invalid class name */
    public static abstract class jtfZsNJMlC extends AbstractSet {
        public /* synthetic */ jtfZsNJMlC(zyhKqkFVOX zyhkqkfvox) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public abstract Oo iterator();

        public jtfZsNJMlC() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ei$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public static abstract class oBRSAaY extends AbstractSet {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return AbstractC0580ei.m20233lCixm(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return super.retainAll((Collection) AbstractC0342Vc.m19211fZsNJMl(collection));
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Set m20230EcrQTnpuWeUzy(Set set, InterfaceC0363Yc interfaceC0363Yc) {
        if (set instanceof SortedSet) {
            return m20234ixm((SortedSet) set, interfaceC0363Yc);
        }
        if (!(set instanceof ixm)) {
            return new ixm((Set) AbstractC0342Vc.m19211fZsNJMl(set), (InterfaceC0363Yc) AbstractC0342Vc.m19211fZsNJMl(interfaceC0363Yc));
        }
        ixm ixmVar = (ixm) set;
        return new ixm((Set) ixmVar.f23571hKqkFVOX, AbstractC0370Zc.m19507EcrQTnpuWeUzy(ixmVar.f23570EcrQTnpuWeUz, interfaceC0363Yc));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m20231RSAaYb(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m20232fZsNJMl(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static boolean m20233lCixm(Set set, Collection collection) {
        AbstractC0342Vc.m19211fZsNJMl(collection);
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m20232fZsNJMl(set, collection.iterator()) : Y.m19378RSAaYbLdHgwGP(set.iterator(), collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static SortedSet m20234ixm(SortedSet sortedSet, InterfaceC0363Yc interfaceC0363Yc) {
        if (!(sortedSet instanceof ixm)) {
            return new RSAaYb((SortedSet) AbstractC0342Vc.m19211fZsNJMl(sortedSet), (InterfaceC0363Yc) AbstractC0342Vc.m19211fZsNJMl(interfaceC0363Yc));
        }
        ixm ixmVar = (ixm) sortedSet;
        return new RSAaYb((SortedSet) ixmVar.f23571hKqkFVOX, AbstractC0370Zc.m19507EcrQTnpuWeUzy(ixmVar.f23570EcrQTnpuWeUz, interfaceC0363Yc));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Set m20235puWeUzyhK() {
        return Collections.newSetFromMap(S4.m18754oBRSAaY());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m20236zyhKqkFVOX(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static jtfZsNJMlC m20237YbLdHgwGPDjtfZsN(Set set, Set set2) {
        AbstractC0342Vc.m19219YbLdHgwGPDjtfZsN(set, "set1");
        AbstractC0342Vc.m19219YbLdHgwGPDjtfZsN(set2, "set2");
        return new zyhKqkFVOX(set, set2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static HashSet m20238jtfZsNJMlC() {
        return new HashSet();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static HashSet m20239qkFVOXoBRSAaY(int i) {
        return new HashSet(S4.m18750zyhKqkFVOX(i));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static jtfZsNJMlC m20240oBRSAaY(Set set, Set set2) {
        AbstractC0342Vc.m19219YbLdHgwGPDjtfZsN(set, "set1");
        AbstractC0342Vc.m19219YbLdHgwGPDjtfZsN(set2, "set2");
        return new EcrQTnpuWeUzy(set, set2);
    }
}
