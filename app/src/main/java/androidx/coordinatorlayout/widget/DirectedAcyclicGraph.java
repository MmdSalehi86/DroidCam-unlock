package androidx.coordinatorlayout.widget;

import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DirectedAcyclicGraph<T> {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Pools.Pool f4497zyhKqkFVOX = new Pools.SimplePool(10);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SimpleArrayMap f4494EcrQTnpuWeUzy = new SimpleArrayMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ArrayList f4496ixm = new ArrayList();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final HashSet f4495RSAaYb = new HashSet();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m3501EcrQTnpuWeUzy(Object obj) {
        if (this.f4494EcrQTnpuWeUzy.containsKey(obj)) {
            return;
        }
        this.f4494EcrQTnpuWeUzy.put(obj, null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m3502RSAaYb(Object obj) {
        return this.f4494EcrQTnpuWeUzy.containsKey(obj);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m3503fZsNJMl(ArrayList arrayList) {
        arrayList.clear();
        this.f4497zyhKqkFVOX.mo4739EcrQTnpuWeUzy(arrayList);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m3504lCixm(Object obj) {
        int size = this.f4494EcrQTnpuWeUzy.getSize();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList = (ArrayList) this.f4494EcrQTnpuWeUzy.m2204fZsNJMl(i);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m3505ixm() {
        int size = this.f4494EcrQTnpuWeUzy.getSize();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList = (ArrayList) this.f4494EcrQTnpuWeUzy.m2204fZsNJMl(i);
            if (arrayList != null) {
                m3503fZsNJMl(arrayList);
            }
        }
        this.f4494EcrQTnpuWeUzy.clear();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ArrayList m3506puWeUzyhK() {
        this.f4496ixm.clear();
        this.f4495RSAaYb.clear();
        int size = this.f4494EcrQTnpuWeUzy.getSize();
        for (int i = 0; i < size; i++) {
            m3510oBRSAaY(this.f4494EcrQTnpuWeUzy.m2209jtfZsNJMlC(i), this.f4496ixm, this.f4495RSAaYb);
        }
        return this.f4496ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m3507zyhKqkFVOX(Object obj, Object obj2) {
        if (!this.f4494EcrQTnpuWeUzy.containsKey(obj) || !this.f4494EcrQTnpuWeUzy.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListM3508jtfZsNJMlC = (ArrayList) this.f4494EcrQTnpuWeUzy.get(obj);
        if (arrayListM3508jtfZsNJMlC == null) {
            arrayListM3508jtfZsNJMlC = m3508jtfZsNJMlC();
            this.f4494EcrQTnpuWeUzy.put(obj, arrayListM3508jtfZsNJMlC);
        }
        arrayListM3508jtfZsNJMlC.add(obj2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ArrayList m3508jtfZsNJMlC() {
        ArrayList arrayList = (ArrayList) this.f4497zyhKqkFVOX.mo4740zyhKqkFVOX();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public List m3509qkFVOXoBRSAaY(Object obj) {
        int size = this.f4494EcrQTnpuWeUzy.getSize();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) this.f4494EcrQTnpuWeUzy.m2204fZsNJMl(i);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f4494EcrQTnpuWeUzy.m2209jtfZsNJMlC(i));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m3510oBRSAaY(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f4494EcrQTnpuWeUzy.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                m3510oBRSAaY(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }
}
