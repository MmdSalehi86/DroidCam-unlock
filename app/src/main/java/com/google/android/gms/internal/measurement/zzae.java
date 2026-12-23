package com.google.android.gms.internal.measurement;

import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzae implements Iterable, zzao, zzak {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Map f46116EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final SortedMap f46117hKqkFVOX;

    public zzae() {
        this.f46117hKqkFVOX = new TreeMap();
        this.f46116EcrQTnpuWeUz = new TreeMap();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzae)) {
            return false;
        }
        zzae zzaeVar = (zzae) obj;
        if (m42274RSAaYbLdHgwGP() != zzaeVar.m42274RSAaYbLdHgwGP()) {
            return false;
        }
        SortedMap sortedMap = this.f46117hKqkFVOX;
        if (sortedMap.isEmpty()) {
            return zzaeVar.f46117hKqkFVOX.isEmpty();
        }
        for (int iIntValue = ((Integer) sortedMap.firstKey()).intValue(); iIntValue <= ((Integer) sortedMap.lastKey()).intValue(); iIntValue++) {
            if (!m42285OXoBRSAaYbL(iIntValue).equals(zzaeVar.m42285OXoBRSAaYbL(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f46117hKqkFVOX.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzad(this);
    }

    public final String toString() {
        return m42281AaYbLdHgwGPDjtfZ(",");
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return m42281AaYbLdHgwGPDjtfZ(",");
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Iterator mo42269RSAaYb() {
        return new zzac(this, this.f46117hKqkFVOX.keySet().iterator(), this.f46116EcrQTnpuWeUz.keySet().iterator());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int m42270EcrQTnpuWeU() {
        return this.f46117hKqkFVOX.size();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m42271lCixm() {
        this.f46117hKqkFVOX.clear();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m42272sNJMlCixm(int i) {
        SortedMap sortedMap = this.f46117hKqkFVOX;
        int iIntValue = ((Integer) sortedMap.lastKey()).intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        sortedMap.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            int i2 = i - 1;
            Integer numValueOf = Integer.valueOf(i2);
            if (sortedMap.containsKey(numValueOf) || i2 < 0) {
                return;
            }
            sortedMap.put(numValueOf, zzao.f46136zyhKqkFVOX);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) sortedMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i);
            zzao zzaoVar = (zzao) sortedMap.get(numValueOf2);
            if (zzaoVar != null) {
                sortedMap.put(Integer.valueOf(i - 1), zzaoVar);
                sortedMap.remove(numValueOf2);
            }
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m42273DjtfZsNJMl(int i, zzao zzaoVar) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Out of bounds index: ");
            sb.append(i);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (zzaoVar == null) {
            this.f46117hKqkFVOX.remove(Integer.valueOf(i));
        } else {
            this.f46117hKqkFVOX.put(Integer.valueOf(i), zzaoVar);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final int m42274RSAaYbLdHgwGP() {
        SortedMap sortedMap = this.f46117hKqkFVOX;
        if (sortedMap.isEmpty()) {
            return 0;
        }
        return ((Integer) sortedMap.lastKey()).intValue() + 1;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final List m42275qkFVOXoB() {
        ArrayList arrayList = new ArrayList(m42274RSAaYbLdHgwGP());
        for (int i = 0; i < m42274RSAaYbLdHgwGP(); i++) {
            arrayList.add(m42285OXoBRSAaYbL(i));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m42276ixm(int i) {
        if (i >= 0) {
            SortedMap sortedMap = this.f46117hKqkFVOX;
            if (i <= ((Integer) sortedMap.lastKey()).intValue()) {
                return sortedMap.containsKey(Integer.valueOf(i));
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final boolean mo42277qkFVOXoBRSAaY(String str) {
        return "length".equals(str) || this.f46116EcrQTnpuWeUz.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Boolean mo42278ixm() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final zzao mo42279MlCixm(String str) {
        zzao zzaoVar;
        if ("length".equals(str)) {
            return new zzah(Double.valueOf(m42274RSAaYbLdHgwGP()));
        }
        return (!mo42277qkFVOXoBRSAaY(str) || (zzaoVar = (zzao) this.f46116EcrQTnpuWeUz.get(str)) == null) ? zzao.f46136zyhKqkFVOX : zzaoVar;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Iterator m42280zyhKq() {
        return this.f46117hKqkFVOX.keySet().iterator();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final String m42281AaYbLdHgwGPDjtfZ(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.f46117hKqkFVOX.isEmpty()) {
            int i = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i >= m42274RSAaYbLdHgwGP()) {
                    break;
                }
                zzao zzaoVarM42285OXoBRSAaYbL = m42285OXoBRSAaYbL(i);
                sb.append(str2);
                if (!(zzaoVarM42285OXoBRSAaYbL instanceof zzat) && !(zzaoVarM42285OXoBRSAaYbL instanceof zzam)) {
                    sb.append(zzaoVarM42285OXoBRSAaYbL.zzc());
                }
                i++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo42282jtfZsNJMlC(String str, zzao zzaoVar) {
        if (zzaoVar == null) {
            this.f46116EcrQTnpuWeUz.remove(str);
        } else {
            this.f46116EcrQTnpuWeUz.put(str, zzaoVar);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m42283xm(int i, zzao zzaoVar) {
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Invalid value index: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i >= m42274RSAaYbLdHgwGP()) {
            m42273DjtfZsNJMl(i, zzaoVar);
            return;
        }
        SortedMap sortedMap = this.f46117hKqkFVOX;
        for (int iIntValue = ((Integer) sortedMap.lastKey()).intValue(); iIntValue >= i; iIntValue--) {
            Integer numValueOf = Integer.valueOf(iIntValue);
            zzao zzaoVar2 = (zzao) sortedMap.get(numValueOf);
            if (zzaoVar2 != null) {
                m42273DjtfZsNJMl(iIntValue + 1, zzaoVar2);
                sortedMap.remove(numValueOf);
            }
        }
        m42273DjtfZsNJMl(i, zzaoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Double mo42284qkFVOXoBRSAaY() {
        SortedMap sortedMap = this.f46117hKqkFVOX;
        if (sortedMap.size() == 1) {
            return m42285OXoBRSAaYbL(0).mo42284qkFVOXoBRSAaY();
        }
        return sortedMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final zzao m42285OXoBRSAaYbL(int i) {
        zzao zzaoVar;
        if (i < m42274RSAaYbLdHgwGP()) {
            return (!m42276ixm(i) || (zzaoVar = (zzao) this.f46117hKqkFVOX.get(Integer.valueOf(i))) == null) ? zzao.f46136zyhKqkFVOX : zzaoVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzao mo42286zyhKqkFVOX() {
        zzae zzaeVar = new zzae();
        for (Map.Entry entry : this.f46117hKqkFVOX.entrySet()) {
            if (entry.getValue() instanceof zzak) {
                zzaeVar.f46117hKqkFVOX.put((Integer) entry.getKey(), (zzao) entry.getValue());
            } else {
                zzaeVar.f46117hKqkFVOX.put((Integer) entry.getKey(), ((zzao) entry.getValue()).mo42286zyhKqkFVOX());
            }
        }
        return zzaeVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzao mo42268DjtfZs(String str, zzg zzgVar, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || Rmgpdv.vaOChWewpNmnxtw.equals(str) || "toString".equals(str) || "unshift".equals(str)) ? zzba.m42305zyhKqkFVOX(str, this, zzgVar, list) : zyhKqkFVOX.m43905zyhKqkFVOX(this, new zzas(str), zzgVar, list);
    }

    public zzae(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                m42273DjtfZsNJMl(i, (zzao) list.get(i));
            }
        }
    }
}
