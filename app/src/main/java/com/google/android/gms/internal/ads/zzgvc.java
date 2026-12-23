package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgvc extends zzgvf implements Serializable {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient Map f41813RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public transient int f41814LdHgwGPDjtfZsNJM;

    public zzgvc(Map map) {
        zzgtj.m37387zyhKqkFVOX(map.isEmpty());
        this.f41813RSAaY = map;
    }

    @Override // com.google.android.gms.internal.ads.zzgvf
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Set mo37448EcrQTnpuWeUzy() {
        throw null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public abstract Collection mo37422DjtfZs();

    @Override // com.google.android.gms.internal.ads.zzgxu
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo37449RSAaYb() {
        Map map = this.f41813RSAaY;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f41814LdHgwGPDjtfZsNJM = 0;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public Collection mo37423fZsNJMl(Collection collection) {
        throw null;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ void m37450EcrQTnpuWeU(Object obj) {
        Object objRemove;
        try {
            objRemove = this.f41813RSAaY.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f41814LdHgwGPDjtfZsNJM -= size;
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final /* synthetic */ void m37451lCixm(int i) {
        this.f41814LdHgwGPDjtfZsNJM = i;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Map m37452RSAaYbLdHgwGP() {
        Map map = this.f41813RSAaY;
        if (map instanceof NavigableMap) {
            return new zzgut(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new zzguw(this, (SortedMap) map) : new zzgup(this, map);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final List m37453qkFVOXoB(Object obj, List list, zzguz zzguzVar) {
        return list instanceof RandomAccess ? new zzguv(this, obj, list, zzguzVar) : new zzgvb(this, obj, list, zzguzVar);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final /* synthetic */ int m37454ixm() {
        return this.f41814LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.ads.zzgvf
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Collection mo37455ixm() {
        return new zzgve(this);
    }

    @Override // com.google.android.gms.internal.ads.zzgvf, com.google.android.gms.internal.ads.zzgxu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean mo37456zyhKqkFVOX(Object obj, Object obj2) {
        Map map = this.f41813RSAaY;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f41814LdHgwGPDjtfZsNJM++;
            return true;
        }
        Collection collectionMo37422DjtfZs = mo37422DjtfZs();
        if (!collectionMo37422DjtfZs.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f41814LdHgwGPDjtfZsNJM++;
        map.put(obj, collectionMo37422DjtfZs);
        return true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public Collection mo37424YbLdHgwGPDjtfZsN(Object obj, Collection collection) {
        throw null;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Set m37457zyhKq() {
        Map map = this.f41813RSAaY;
        if (map instanceof NavigableMap) {
            return new zzguu(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new zzgux(this, (SortedMap) map) : new zzgus(this, map);
    }

    @Override // com.google.android.gms.internal.ads.zzgvf
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Map mo37458jtfZsNJMlC() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgxu
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int mo37459qkFVOXoBRSAaY() {
        return this.f41814LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final /* synthetic */ Map m37460OXoBRSAaYbL() {
        return this.f41813RSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzgvf
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Iterator mo37461oBRSAaY() {
        return new zzgum(this);
    }
}
