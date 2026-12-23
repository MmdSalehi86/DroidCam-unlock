package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgvf<K, V> implements zzgxu<K, V> {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public transient Map f41816VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public transient Collection f41817EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public transient Set f41818hKqkFVOX;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgxu) {
            return mo37463DjtfZsNJMl().equals(((zzgxu) obj).mo37463DjtfZsNJMl());
        }
        return false;
    }

    public final int hashCode() {
        return mo37463DjtfZsNJMl().hashCode();
    }

    public final String toString() {
        return mo37463DjtfZsNJMl().toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Set mo37448EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Set m37462lCixm() {
        Set set = this.f41818hKqkFVOX;
        if (set != null) {
            return set;
        }
        Set setMo37448EcrQTnpuWeUzy = mo37448EcrQTnpuWeUzy();
        this.f41818hKqkFVOX = setMo37448EcrQTnpuWeUzy;
        return setMo37448EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public Map mo37463DjtfZsNJMl() {
        Map map = this.f41816VOXoBRSAa;
        if (map != null) {
            return map;
        }
        Map mapMo37458jtfZsNJMlC = mo37458jtfZsNJMlC();
        this.f41816VOXoBRSAa = mapMo37458jtfZsNJMlC;
        return mapMo37458jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public abstract Collection mo37455ixm();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean mo37464puWeUzyhK(Object obj) {
        Iterator<V> it = mo37463DjtfZsNJMl().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo37456zyhKqkFVOX(Object obj, Object obj2) {
        throw null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract Map mo37458jtfZsNJMlC();

    @Override // com.google.android.gms.internal.ads.zzgxu
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public Collection mo37465zyhKqkFVOX() {
        Collection collection = this.f41817EcrQTnpuWeUz;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo37455ixm = mo37455ixm();
        this.f41817EcrQTnpuWeUz = collectionMo37455ixm;
        return collectionMo37455ixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public Iterator mo37461oBRSAaY() {
        throw null;
    }
}
