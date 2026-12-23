package com.dev47apps.obsdroidcam;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1695EcrQTnpuWeU extends AbstractC1790eUzyhK implements Serializable {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public transient Map f21148LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public transient int f21149jtfZsNJMlC;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends RSAaYb {
        public EcrQTnpuWeUzy(AbstractC1695EcrQTnpuWeU abstractC1695EcrQTnpuWeU) {
            super();
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.RSAaYb
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map.Entry mo23009EcrQTnpuWeUzy(Object obj, Object obj2) {
            return S4.m18745RSAaYb(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public abstract class RSAaYb implements Iterator {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Iterator f21156hKqkFVOX;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public Object f21154EcrQTnpuWeUz = null;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public Collection f21152VOXoBRSAa = null;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public Iterator f21153RSAaY = Y.m19385jtfZsNJMlC();

        public RSAaYb() {
            this.f21156hKqkFVOX = AbstractC1695EcrQTnpuWeU.this.f21148LdHgwGPDjtfZsNJM.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f21156hKqkFVOX.hasNext() || this.f21153RSAaY.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f21153RSAaY.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f21156hKqkFVOX.next();
                this.f21154EcrQTnpuWeUz = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f21152VOXoBRSAa = collection;
                this.f21153RSAaY = collection.iterator();
            }
            return mo23009EcrQTnpuWeUzy(AbstractC0198Da.m17235zyhKqkFVOX(this.f21154EcrQTnpuWeUz), this.f21153RSAaY.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f21153RSAaY.remove();
            Collection collection = this.f21152VOXoBRSAa;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f21156hKqkFVOX.remove();
            }
            AbstractC1695EcrQTnpuWeU.m22995RSAaYbLdHgwGP(AbstractC1695EcrQTnpuWeU.this);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public abstract Object mo23009EcrQTnpuWeUzy(Object obj, Object obj2);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: invalid class name */
    public class fZsNJMl extends oBRSAaY implements SortedSet {
        public fZsNJMl(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo23013RSAaYb().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo23013RSAaYb().firstKey();
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return AbstractC1695EcrQTnpuWeU.this.new fZsNJMl(mo23013RSAaYb().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo23013RSAaYb().lastKey();
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return AbstractC1695EcrQTnpuWeU.this.new fZsNJMl(mo23013RSAaYb().subMap(obj, obj2));
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return AbstractC1695EcrQTnpuWeU.this.new fZsNJMl(mo23013RSAaYb().tailMap(obj));
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public SortedMap mo23013RSAaYb() {
            return (SortedMap) super.m18758ixm();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: invalid class name */
    public class lCixm extends ixm implements SortedMap {

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public SortedSet f21158LdHgwGPDjtfZsNJM;

        public lCixm(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return mo23014puWeUzyhK().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo23014puWeUzyhK().firstKey();
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return AbstractC1695EcrQTnpuWeU.this.new lCixm(mo23014puWeUzyhK().headMap(obj));
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo23014puWeUzyhK().lastKey();
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return AbstractC1695EcrQTnpuWeU.this.new lCixm(mo23014puWeUzyhK().subMap(obj, obj2));
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return AbstractC1695EcrQTnpuWeU.this.new lCixm(mo23014puWeUzyhK().tailMap(obj));
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public SortedMap mo23014puWeUzyhK() {
            return (SortedMap) this.f21160VOXoBRSAa;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public SortedSet mo23015jtfZsNJMlC() {
            return AbstractC1695EcrQTnpuWeU.this.new fZsNJMl(mo23014puWeUzyhK());
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.ixm, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SortedSet keySet() {
            SortedSet sortedSet = this.f21158LdHgwGPDjtfZsNJM;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetMo23015jtfZsNJMlC = mo23015jtfZsNJMlC();
            this.f21158LdHgwGPDjtfZsNJM = sortedSetMo23015jtfZsNJMlC;
            return sortedSetMo23015jtfZsNJMlC;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm extends S4.jtfZsNJMlC {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final transient Map f21160VOXoBRSAa;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
        public class EcrQTnpuWeUzy implements Iterator {

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public Collection f21163EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final Iterator f21164hKqkFVOX;

            public EcrQTnpuWeUzy() {
                this.f21164hKqkFVOX = ixm.this.f21160VOXoBRSAa.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f21164hKqkFVOX.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC0342Vc.m19212EcrQTnpuWeU(this.f21163EcrQTnpuWeUz != null, "no calls to next() since the last call to remove()");
                this.f21164hKqkFVOX.remove();
                AbstractC1695EcrQTnpuWeU.m22999zyhKqkFVOX(AbstractC1695EcrQTnpuWeU.this, this.f21163EcrQTnpuWeUz.size());
                this.f21163EcrQTnpuWeUz.clear();
                this.f21163EcrQTnpuWeUz = null;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.f21164hKqkFVOX.next();
                this.f21163EcrQTnpuWeUz = (Collection) entry.getValue();
                return ixm.this.m23019oBRSAaY(entry);
            }
        }

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX extends S4.ixm {
            public zyhKqkFVOX() {
            }

            @Override // com.dev47apps.obsdroidcam.S4.ixm, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return KqkFVOXo.m26051ixm(ixm.this.f21160VOXoBRSAa.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return ixm.this.new EcrQTnpuWeUzy();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC1695EcrQTnpuWeU.this.m23006AaYbLdHgwGPDjtfZ(entry.getKey());
                return true;
            }

            @Override // com.dev47apps.obsdroidcam.S4.ixm
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public Map mo18759ixm() {
                return ixm.this;
            }
        }

        public ixm(Map map) {
            this.f21160VOXoBRSAa = map;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f21160VOXoBRSAa == AbstractC1695EcrQTnpuWeU.this.f21148LdHgwGPDjtfZsNJM) {
                AbstractC1695EcrQTnpuWeU.this.clear();
            } else {
                Y.m19380ixm(new EcrQTnpuWeUzy());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return S4.m18752jtfZsNJMlC(this.f21160VOXoBRSAa, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f21160VOXoBRSAa.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f21160VOXoBRSAa.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set keySet() {
            return AbstractC1695EcrQTnpuWeU.this.m23471fZsNJMl();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f21160VOXoBRSAa.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f21160VOXoBRSAa.toString();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection collection = (Collection) this.f21160VOXoBRSAa.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionMo18298DjtfZsNJMl = AbstractC1695EcrQTnpuWeU.this.mo18298DjtfZsNJMl();
            collectionMo18298DjtfZsNJMl.addAll(collection);
            AbstractC1695EcrQTnpuWeU.m22999zyhKqkFVOX(AbstractC1695EcrQTnpuWeU.this, collection.size());
            collection.clear();
            return collectionMo18298DjtfZsNJMl;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection collection = (Collection) S4.m18753qkFVOXoBRSAaY(this.f21160VOXoBRSAa, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC1695EcrQTnpuWeU.this.mo22546EcrQTnpuWeUz(obj, collection);
        }

        @Override // com.dev47apps.obsdroidcam.S4.jtfZsNJMlC
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Set mo18763zyhKqkFVOX() {
            return new zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Map.Entry m23019oBRSAaY(Map.Entry entry) {
            Object key = entry.getKey();
            return S4.m18745RSAaYb(key, AbstractC1695EcrQTnpuWeU.this.mo22546EcrQTnpuWeUz(key, (Collection) entry.getValue()));
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: invalid class name */
    public class puWeUzyhK extends DjtfZs implements RandomAccess {
        public puWeUzyhK(AbstractC1695EcrQTnpuWeU abstractC1695EcrQTnpuWeU, Object obj, List list, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN) {
            super(obj, list, ybLdHgwGPDjtfZsN);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: invalid class name */
    public final class jtfZsNJMlC extends lCixm implements NavigableMap {
        public jtfZsNJMlC(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryCeilingEntry = mo23014puWeUzyhK().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m23019oBRSAaY(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo23014puWeUzyhK().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return AbstractC1695EcrQTnpuWeU.this.new jtfZsNJMlC(mo23014puWeUzyhK().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryFirstEntry = mo23014puWeUzyhK().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m23019oBRSAaY(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryFloorEntry = mo23014puWeUzyhK().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return m23019oBRSAaY(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo23014puWeUzyhK().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryHigherEntry = mo23014puWeUzyhK().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return m23019oBRSAaY(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo23014puWeUzyhK().higherKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryLastEntry = mo23014puWeUzyhK().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m23019oBRSAaY(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryLowerEntry = mo23014puWeUzyhK().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return m23019oBRSAaY(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo23014puWeUzyhK().lowerKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return m23033qkFVOXoB(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return m23033qkFVOXoB(descendingMap().entrySet().iterator());
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.lCixm, java.util.SortedMap
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.lCixm, java.util.SortedMap
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.lCixm
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet mo23015jtfZsNJMlC() {
            return AbstractC1695EcrQTnpuWeU.this.new qkFVOXoBRSAaY(mo23014puWeUzyhK());
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.lCixm, java.util.SortedMap
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public Map.Entry m23033qkFVOXoB(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionMo18298DjtfZsNJMl = AbstractC1695EcrQTnpuWeU.this.mo18298DjtfZsNJMl();
            collectionMo18298DjtfZsNJMl.addAll((Collection) entry.getValue());
            it.remove();
            return S4.m18745RSAaYb(entry.getKey(), AbstractC1695EcrQTnpuWeU.this.mo22547hKqkFVOX(collectionMo18298DjtfZsNJMl));
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.lCixm
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.lCixm
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap mo23014puWeUzyhK() {
            return (NavigableMap) super.mo23014puWeUzyhK();
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z) {
            return AbstractC1695EcrQTnpuWeU.this.new jtfZsNJMlC(mo23014puWeUzyhK().headMap(obj, z));
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
            return AbstractC1695EcrQTnpuWeU.this.new jtfZsNJMlC(mo23014puWeUzyhK().subMap(obj, z, obj2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z) {
            return AbstractC1695EcrQTnpuWeU.this.new jtfZsNJMlC(mo23014puWeUzyhK().tailMap(obj, z));
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: invalid class name */
    public final class qkFVOXoBRSAaY extends fZsNJMl implements NavigableSet {
        public qkFVOXoBRSAaY(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo23013RSAaYb().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return AbstractC1695EcrQTnpuWeU.this.new qkFVOXoBRSAaY(mo23013RSAaYb().descendingMap());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo23013RSAaYb().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo23013RSAaYb().higherKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo23013RSAaYb().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Y.m19384zyhKq(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Y.m19384zyhKq(descendingIterator());
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.fZsNJMl, java.util.SortedSet
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.fZsNJMl, java.util.SortedSet
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.fZsNJMl, java.util.SortedSet
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.fZsNJMl
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap mo23013RSAaYb() {
            return (NavigableMap) super.mo23013RSAaYb();
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z) {
            return AbstractC1695EcrQTnpuWeU.this.new qkFVOXoBRSAaY(mo23013RSAaYb().headMap(obj, z));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            return AbstractC1695EcrQTnpuWeU.this.new qkFVOXoBRSAaY(mo23013RSAaYb().subMap(obj, z, obj2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z) {
            return AbstractC1695EcrQTnpuWeU.this.new qkFVOXoBRSAaY(mo23013RSAaYb().tailMap(obj, z));
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public class oBRSAaY extends S4.RSAaYb {

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Iterator {

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final /* synthetic */ Iterator f21178EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public Map.Entry f21179hKqkFVOX;

            public zyhKqkFVOX(Iterator it) {
                this.f21178EcrQTnpuWeUz = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f21178EcrQTnpuWeUz.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.f21178EcrQTnpuWeUz.next();
                this.f21179hKqkFVOX = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC0342Vc.m19212EcrQTnpuWeU(this.f21179hKqkFVOX != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) this.f21179hKqkFVOX.getValue();
                this.f21178EcrQTnpuWeUz.remove();
                AbstractC1695EcrQTnpuWeU.m22999zyhKqkFVOX(AbstractC1695EcrQTnpuWeU.this, collection.size());
                collection.clear();
                this.f21179hKqkFVOX = null;
            }
        }

        public oBRSAaY(Map map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Y.m19380ixm(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return m18758ixm().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || m18758ixm().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return m18758ixm().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new zyhKqkFVOX(m18758ixm().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) m18758ixm().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractC1695EcrQTnpuWeU.m22999zyhKqkFVOX(AbstractC1695EcrQTnpuWeU.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    public AbstractC1695EcrQTnpuWeU(Map map) {
        AbstractC0342Vc.m19210RSAaYb(map.isEmpty());
        this.f21148LdHgwGPDjtfZsNJM = map;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static /* synthetic */ int m22993EcrQTnpuWeU(AbstractC1695EcrQTnpuWeU abstractC1695EcrQTnpuWeU, int i) {
        int i2 = abstractC1695EcrQTnpuWeU.f21149jtfZsNJMlC + i;
        abstractC1695EcrQTnpuWeU.f21149jtfZsNJMlC = i2;
        return i2;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static Iterator m22994sNJMlCixm(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static /* synthetic */ int m22995RSAaYbLdHgwGP(AbstractC1695EcrQTnpuWeU abstractC1695EcrQTnpuWeU) {
        int i = abstractC1695EcrQTnpuWeU.f21149jtfZsNJMlC;
        abstractC1695EcrQTnpuWeU.f21149jtfZsNJMlC = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static /* synthetic */ int m22997zyhKq(AbstractC1695EcrQTnpuWeU abstractC1695EcrQTnpuWeU) {
        int i = abstractC1695EcrQTnpuWeU.f21149jtfZsNJMlC;
        abstractC1695EcrQTnpuWeU.f21149jtfZsNJMlC = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static /* synthetic */ int m22999zyhKqkFVOX(AbstractC1695EcrQTnpuWeU abstractC1695EcrQTnpuWeU, int i) {
        int i2 = abstractC1695EcrQTnpuWeU.f21149jtfZsNJMlC - i;
        abstractC1695EcrQTnpuWeU.f21149jtfZsNJMlC = i2;
        return i2;
    }

    @Override // com.dev47apps.obsdroidcam.L8
    public void clear() {
        Iterator it = this.f21148LdHgwGPDjtfZsNJM.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f21148LdHgwGPDjtfZsNJM.clear();
        this.f21149jtfZsNJMlC = 0;
    }

    @Override // com.dev47apps.obsdroidcam.L8
    public Collection get(Object obj) {
        Collection collectionM23003ixm = (Collection) this.f21148LdHgwGPDjtfZsNJM.get(obj);
        if (collectionM23003ixm == null) {
            collectionM23003ixm = m23003ixm(obj);
        }
        return mo22546EcrQTnpuWeUz(obj, collectionM23003ixm);
    }

    @Override // com.dev47apps.obsdroidcam.L8
    public boolean put(Object obj, Object obj2) {
        Collection collection = (Collection) this.f21148LdHgwGPDjtfZsNJM.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f21149jtfZsNJMlC++;
            return true;
        }
        Collection collectionM23003ixm = m23003ixm(obj);
        if (!collectionM23003ixm.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f21149jtfZsNJMlC++;
        this.f21148LdHgwGPDjtfZsNJM.put(obj, collectionM23003ixm);
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.L8
    public int size() {
        return this.f21149jtfZsNJMlC;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1790eUzyhK, com.dev47apps.obsdroidcam.L8
    public Collection values() {
        return super.values();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1790eUzyhK
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Iterator mo23000lCixm() {
        return new EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final List m23001VOXoBRSAa(Object obj, List list, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN) {
        return list instanceof RandomAccess ? new puWeUzyhK(this, obj, list, ybLdHgwGPDjtfZsN) : new DjtfZs(obj, list, ybLdHgwGPDjtfZsN);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final Map m23002lCixm() {
        Map map = this.f21148LdHgwGPDjtfZsNJM;
        if (map instanceof NavigableMap) {
            return new jtfZsNJMlC((NavigableMap) this.f21148LdHgwGPDjtfZsNJM);
        }
        return map instanceof SortedMap ? new lCixm((SortedMap) this.f21148LdHgwGPDjtfZsNJM) : new ixm(this.f21148LdHgwGPDjtfZsNJM);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public abstract Collection mo18298DjtfZsNJMl();

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public Collection m23003ixm(Object obj) {
        return mo18298DjtfZsNJMl();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public abstract Collection mo22546EcrQTnpuWeUz(Object obj, Collection collection);

    @Override // com.dev47apps.obsdroidcam.AbstractC1790eUzyhK
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Collection mo23004puWeUzyhK() {
        return new AbstractC1790eUzyhK.EcrQTnpuWeUzy();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1790eUzyhK, com.dev47apps.obsdroidcam.L8
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Collection mo18011zyhKqkFVOX() {
        return super.mo18011zyhKqkFVOX();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1790eUzyhK
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Iterator mo23005YbLdHgwGPDjtfZsN() {
        return new zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m23006AaYbLdHgwGPDjtfZ(Object obj) {
        Collection collection = (Collection) S4.m18749puWeUzyhK(this.f21148LdHgwGPDjtfZsNJM, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f21149jtfZsNJMlC -= size;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1790eUzyhK
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Collection mo23007jtfZsNJMlC() {
        return new AbstractC1790eUzyhK.zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final Set m23008xm() {
        Map map = this.f21148LdHgwGPDjtfZsNJM;
        if (map instanceof NavigableMap) {
            return new qkFVOXoBRSAaY((NavigableMap) this.f21148LdHgwGPDjtfZsNJM);
        }
        return map instanceof SortedMap ? new fZsNJMl((SortedMap) this.f21148LdHgwGPDjtfZsNJM) : new oBRSAaY(this.f21148LdHgwGPDjtfZsNJM);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public abstract Collection mo22547hKqkFVOX(Collection collection);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: invalid class name */
    public class DjtfZs extends YbLdHgwGPDjtfZsN implements List {

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX extends YbLdHgwGPDjtfZsN.zyhKqkFVOX implements ListIterator {
            public zyhKqkFVOX() {
                super();
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = DjtfZs.this.isEmpty();
                m23012RSAaYb().add(obj);
                AbstractC1695EcrQTnpuWeU.m22997zyhKq(AbstractC1695EcrQTnpuWeU.this);
                if (zIsEmpty) {
                    DjtfZs.this.m23024ixm();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m23012RSAaYb().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m23012RSAaYb().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return m23012RSAaYb().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m23012RSAaYb().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                m23012RSAaYb().set(obj);
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public final ListIterator m23012RSAaYb() {
                return (ListIterator) m23027EcrQTnpuWeUzy();
            }

            public zyhKqkFVOX(int i) {
                super(DjtfZs.this.m23011zyhKq().listIterator(i));
            }
        }

        public DjtfZs(Object obj, List list, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN) {
            super(obj, list, ybLdHgwGPDjtfZsN);
        }

        @Override // java.util.List
        public void add(int i, Object obj) {
            m23021DjtfZs();
            boolean zIsEmpty = m23025jtfZsNJMlC().isEmpty();
            m23011zyhKq().add(i, obj);
            AbstractC1695EcrQTnpuWeU.m22997zyhKq(AbstractC1695EcrQTnpuWeU.this);
            if (zIsEmpty) {
                m23024ixm();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = m23011zyhKq().addAll(i, collection);
            if (zAddAll) {
                AbstractC1695EcrQTnpuWeU.m22993EcrQTnpuWeU(AbstractC1695EcrQTnpuWeU.this, m23025jtfZsNJMlC().size() - size);
                if (size == 0) {
                    m23024ixm();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object get(int i) {
            m23021DjtfZs();
            return m23011zyhKq().get(i);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m23021DjtfZs();
            return m23011zyhKq().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m23021DjtfZs();
            return m23011zyhKq().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            m23021DjtfZs();
            return new zyhKqkFVOX();
        }

        @Override // java.util.List
        public Object remove(int i) {
            m23021DjtfZs();
            Object objRemove = m23011zyhKq().remove(i);
            AbstractC1695EcrQTnpuWeU.m22995RSAaYbLdHgwGP(AbstractC1695EcrQTnpuWeU.this);
            m23023qkFVOXoB();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i, Object obj) {
            m23021DjtfZs();
            return m23011zyhKq().set(i, obj);
        }

        @Override // java.util.List
        public List subList(int i, int i2) {
            m23021DjtfZs();
            return AbstractC1695EcrQTnpuWeU.this.m23001VOXoBRSAa(m23026qkFVOXoBRSAaY(), m23011zyhKq().subList(i, i2), m23022RSAaYb() == null ? this : m23022RSAaYb());
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public List m23011zyhKq() {
            return (List) m23025jtfZsNJMlC();
        }

        @Override // java.util.List
        public ListIterator listIterator(int i) {
            m23021DjtfZs();
            return new zyhKqkFVOX(i);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: invalid class name */
    public class YbLdHgwGPDjtfZsN extends AbstractCollection {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final YbLdHgwGPDjtfZsN f21166VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final Collection f21167RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public Collection f21168EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Object f21170hKqkFVOX;

        public YbLdHgwGPDjtfZsN(Object obj, Collection collection, YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN) {
            this.f21170hKqkFVOX = obj;
            this.f21168EcrQTnpuWeUz = collection;
            this.f21166VOXoBRSAa = ybLdHgwGPDjtfZsN;
            this.f21167RSAaY = ybLdHgwGPDjtfZsN == null ? null : ybLdHgwGPDjtfZsN.m23025jtfZsNJMlC();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            m23021DjtfZs();
            boolean zIsEmpty = this.f21168EcrQTnpuWeUz.isEmpty();
            boolean zAdd = this.f21168EcrQTnpuWeUz.add(obj);
            if (zAdd) {
                AbstractC1695EcrQTnpuWeU.m22997zyhKq(AbstractC1695EcrQTnpuWeU.this);
                if (zIsEmpty) {
                    m23024ixm();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f21168EcrQTnpuWeUz.addAll(collection);
            if (zAddAll) {
                AbstractC1695EcrQTnpuWeU.m22993EcrQTnpuWeU(AbstractC1695EcrQTnpuWeU.this, this.f21168EcrQTnpuWeUz.size() - size);
                if (size == 0) {
                    m23024ixm();
                }
            }
            return zAddAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f21168EcrQTnpuWeUz.clear();
            AbstractC1695EcrQTnpuWeU.m22999zyhKqkFVOX(AbstractC1695EcrQTnpuWeU.this, size);
            m23023qkFVOXoB();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m23021DjtfZs();
            return this.f21168EcrQTnpuWeUz.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            m23021DjtfZs();
            return this.f21168EcrQTnpuWeUz.containsAll(collection);
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m23021DjtfZs();
            return this.f21168EcrQTnpuWeUz.equals(obj);
        }

        @Override // java.util.Collection
        public int hashCode() {
            m23021DjtfZs();
            return this.f21168EcrQTnpuWeUz.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            m23021DjtfZs();
            return new zyhKqkFVOX();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m23021DjtfZs();
            boolean zRemove = this.f21168EcrQTnpuWeUz.remove(obj);
            if (zRemove) {
                AbstractC1695EcrQTnpuWeU.m22995RSAaYbLdHgwGP(AbstractC1695EcrQTnpuWeU.this);
                m23023qkFVOXoB();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f21168EcrQTnpuWeUz.removeAll(collection);
            if (zRemoveAll) {
                AbstractC1695EcrQTnpuWeU.m22993EcrQTnpuWeU(AbstractC1695EcrQTnpuWeU.this, this.f21168EcrQTnpuWeUz.size() - size);
                m23023qkFVOXoB();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            AbstractC0342Vc.m19211fZsNJMl(collection);
            int size = size();
            boolean zRetainAll = this.f21168EcrQTnpuWeUz.retainAll(collection);
            if (zRetainAll) {
                AbstractC1695EcrQTnpuWeU.m22993EcrQTnpuWeU(AbstractC1695EcrQTnpuWeU.this, this.f21168EcrQTnpuWeUz.size() - size);
                m23023qkFVOXoB();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m23021DjtfZs();
            return this.f21168EcrQTnpuWeUz.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m23021DjtfZs();
            return this.f21168EcrQTnpuWeUz.toString();
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m23021DjtfZs() {
            Collection collection;
            YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN = this.f21166VOXoBRSAa;
            if (ybLdHgwGPDjtfZsN != null) {
                ybLdHgwGPDjtfZsN.m23021DjtfZs();
                if (this.f21166VOXoBRSAa.m23025jtfZsNJMlC() != this.f21167RSAaY) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f21168EcrQTnpuWeUz.isEmpty() || (collection = (Collection) AbstractC1695EcrQTnpuWeU.this.f21148LdHgwGPDjtfZsNJM.get(this.f21170hKqkFVOX)) == null) {
                    return;
                }
                this.f21168EcrQTnpuWeUz = collection;
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public YbLdHgwGPDjtfZsN m23022RSAaYb() {
            return this.f21166VOXoBRSAa;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m23023qkFVOXoB() {
            YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN = this.f21166VOXoBRSAa;
            if (ybLdHgwGPDjtfZsN != null) {
                ybLdHgwGPDjtfZsN.m23023qkFVOXoB();
            } else if (this.f21168EcrQTnpuWeUz.isEmpty()) {
                AbstractC1695EcrQTnpuWeU.this.f21148LdHgwGPDjtfZsNJM.remove(this.f21170hKqkFVOX);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m23024ixm() {
            YbLdHgwGPDjtfZsN ybLdHgwGPDjtfZsN = this.f21166VOXoBRSAa;
            if (ybLdHgwGPDjtfZsN != null) {
                ybLdHgwGPDjtfZsN.m23024ixm();
            } else {
                AbstractC1695EcrQTnpuWeU.this.f21148LdHgwGPDjtfZsNJM.put(this.f21170hKqkFVOX, this.f21168EcrQTnpuWeUz);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Collection m23025jtfZsNJMlC() {
            return this.f21168EcrQTnpuWeUz;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Object m23026qkFVOXoBRSAaY() {
            return this.f21170hKqkFVOX;
        }

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Iterator {

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public final Collection f21172EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final Iterator f21173hKqkFVOX;

            public zyhKqkFVOX() {
                Collection collection = YbLdHgwGPDjtfZsN.this.f21168EcrQTnpuWeUz;
                this.f21172EcrQTnpuWeUz = collection;
                this.f21173hKqkFVOX = AbstractC1695EcrQTnpuWeU.m22994sNJMlCixm(collection);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m23028ixm();
                return this.f21173hKqkFVOX.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                m23028ixm();
                return this.f21173hKqkFVOX.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f21173hKqkFVOX.remove();
                AbstractC1695EcrQTnpuWeU.m22995RSAaYbLdHgwGP(AbstractC1695EcrQTnpuWeU.this);
                YbLdHgwGPDjtfZsN.this.m23023qkFVOXoB();
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public Iterator m23027EcrQTnpuWeUzy() {
                m23028ixm();
                return this.f21173hKqkFVOX;
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public void m23028ixm() {
                YbLdHgwGPDjtfZsN.this.m23021DjtfZs();
                if (YbLdHgwGPDjtfZsN.this.f21168EcrQTnpuWeUz != this.f21172EcrQTnpuWeUz) {
                    throw new ConcurrentModificationException();
                }
            }

            public zyhKqkFVOX(Iterator it) {
                this.f21172EcrQTnpuWeUz = YbLdHgwGPDjtfZsN.this.f21168EcrQTnpuWeUz;
                this.f21173hKqkFVOX = it;
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends RSAaYb {
        public zyhKqkFVOX(AbstractC1695EcrQTnpuWeU abstractC1695EcrQTnpuWeU) {
            super();
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1695EcrQTnpuWeU.RSAaYb
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public Object mo23009EcrQTnpuWeUzy(Object obj, Object obj2) {
            return obj2;
        }
    }
}
