package com.dev47apps.obsdroidcam;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1790eUzyhK implements L8 {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public transient Collection f21529VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public transient Map f21530RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public transient Set f21531EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public transient Collection f21532hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends AbstractCollection {
        public EcrQTnpuWeUzy() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC1790eUzyhK.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC1790eUzyhK.this.m23470RSAaYb(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1790eUzyhK.this.mo23005YbLdHgwGPDjtfZsN();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC1790eUzyhK.this.size();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends N8.EcrQTnpuWeUzy {
        public zyhKqkFVOX() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1790eUzyhK.this.mo23000lCixm();
        }

        @Override // com.dev47apps.obsdroidcam.N8.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public L8 mo18296ixm() {
            return AbstractC1790eUzyhK.this;
        }
    }

    public boolean equals(Object obj) {
        return N8.m18295zyhKqkFVOX(this, obj);
    }

    public int hashCode() {
        return mo18009EcrQTnpuWeUzy().hashCode();
    }

    @Override // com.dev47apps.obsdroidcam.L8
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.dev47apps.obsdroidcam.L8
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) mo18009EcrQTnpuWeUzy().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return mo18009EcrQTnpuWeUzy().toString();
    }

    @Override // com.dev47apps.obsdroidcam.L8
    public Collection values() {
        Collection collection = this.f21529VOXoBRSAa;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo23004puWeUzyhK = mo23004puWeUzyhK();
        this.f21529VOXoBRSAa = collectionMo23004puWeUzyhK;
        return collectionMo23004puWeUzyhK;
    }

    @Override // com.dev47apps.obsdroidcam.L8
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Map mo18009EcrQTnpuWeUzy() {
        Map map = this.f21530RSAaY;
        if (map != null) {
            return map;
        }
        Map mapMo18300oBRSAaY = mo18300oBRSAaY();
        this.f21530RSAaY = mapMo18300oBRSAaY;
        return mapMo18300oBRSAaY;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m23470RSAaYb(Object obj) {
        Iterator it = mo18009EcrQTnpuWeUzy().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Set m23471fZsNJMl() {
        Set set = this.f21531EcrQTnpuWeUz;
        if (set != null) {
            return set;
        }
        Set setMo18299qkFVOXoBRSAaY = mo18299qkFVOXoBRSAaY();
        this.f21531EcrQTnpuWeUz = setMo18299qkFVOXoBRSAaY;
        return setMo18299qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public abstract Iterator mo23000lCixm();

    @Override // com.dev47apps.obsdroidcam.L8
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public boolean mo18010ixm(Object obj, Object obj2) {
        Collection collection = (Collection) mo18009EcrQTnpuWeUzy().get(obj);
        return collection != null && collection.contains(obj2);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public abstract Collection mo23004puWeUzyhK();

    @Override // com.dev47apps.obsdroidcam.L8
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Collection mo18011zyhKqkFVOX() {
        Collection collection = this.f21532hKqkFVOX;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo23007jtfZsNJMlC = mo23007jtfZsNJMlC();
        this.f21532hKqkFVOX = collectionMo23007jtfZsNJMlC;
        return collectionMo23007jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public abstract Iterator mo23005YbLdHgwGPDjtfZsN();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract Collection mo23007jtfZsNJMlC();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public abstract Set mo18299qkFVOXoBRSAaY();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public abstract Map mo18300oBRSAaY();
}
