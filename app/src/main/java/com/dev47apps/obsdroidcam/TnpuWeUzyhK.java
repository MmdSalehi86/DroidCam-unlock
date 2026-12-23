package com.dev47apps.obsdroidcam;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᅜT㧡n㙁Ì㽹p㼇u㝏W㦗õ㬂eᜋU㯁È㪧ÉᎠÚ㰙zⱕûឧy㩖Å㝙Ã㥛Äᳪï㼿Ý㬌hሎôἔK㥱Ï, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TnpuWeUzyhK extends AbstractC1686sNJMlCixm implements RandomAccess, List {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final Qo f20537EcrQTnpuWeUz = new EcrQTnpuWeUzy(C0533df.f18830LdHgwGPDjtfZsNJM, 0);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᅜT㧡n㙁Ì㽹p㼇u㝏W㦗õ㬂eᜋU㯁È㪧ÉᎠÚ㰙zⱕûឧy㩖Å㝙Ã㥛Äᳪï㼿Ý㬌hሎôἔK㥱Ï$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy extends DjtfZsNJMl {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final TnpuWeUzyhK f20538VOXoBRSAa;

        public EcrQTnpuWeUzy(TnpuWeUzyhK tnpuWeUzyhK, int i) {
            super(tnpuWeUzyhK.size(), i);
            this.f20538VOXoBRSAa = tnpuWeUzyhK;
        }

        @Override // com.dev47apps.obsdroidcam.DjtfZsNJMl
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Object mo22178EcrQTnpuWeUzy(int i) {
            return this.f20538VOXoBRSAa.get(i);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᅜT㧡n㙁Ì㽹p㼇u㝏W㦗õ㬂eᜋU㯁È㪧ÉᎠÚ㰙zⱕûឧy㩖Å㝙Ã㥛Äᳪï㼿Ý㬌hሎôἔK㥱Ï$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm extends TnpuWeUzyhK {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final transient int f20539VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final transient int f20540RSAaY;

        public ixm(int i, int i2) {
            this.f20539VOXoBRSAa = i;
            this.f20540RSAaY = i2;
        }

        @Override // java.util.List
        public Object get(int i) {
            AbstractC0342Vc.m19217puWeUzyhK(i, this.f20540RSAaY);
            return TnpuWeUzyhK.this.get(i + this.f20539VOXoBRSAa);
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzyhK, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzyhK, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f20540RSAaY;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public int mo20009DjtfZs() {
            return TnpuWeUzyhK.this.mo20009DjtfZs() + this.f20539VOXoBRSAa;
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzyhK, java.util.List
        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: merged with bridge method [inline-methods] */
        public TnpuWeUzyhK subList(int i, int i2) {
            AbstractC0342Vc.m19220zyhKq(i, i2, this.f20540RSAaY);
            TnpuWeUzyhK tnpuWeUzyhK = TnpuWeUzyhK.this;
            int i3 = this.f20539VOXoBRSAa;
            return tnpuWeUzyhK.subList(i + i3, i2 + i3);
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public boolean mo20011qkFVOXoB() {
            return true;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public Object[] mo20012jtfZsNJMlC() {
            return TnpuWeUzyhK.this.mo20012jtfZsNJMlC();
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public int mo20013qkFVOXoBRSAaY() {
            return TnpuWeUzyhK.this.mo20009DjtfZs() + this.f20539VOXoBRSAa + this.f20540RSAaY;
        }

        @Override // com.dev47apps.obsdroidcam.TnpuWeUzyhK, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return super.listIterator(i);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᅜT㧡n㙁Ì㽹p㼇u㝏W㦗õ㬂eᜋU㯁È㪧ÉᎠÚ㰙zⱕûឧy㩖Å㝙Ã㥛Äᳪï㼿Ý㬌hሎôἔK㥱Ï$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX extends AbstractC1686sNJMlCixm.zyhKqkFVOX {
        public zyhKqkFVOX() {
            this(4);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public zyhKqkFVOX m22179fZsNJMl(Iterable iterable) {
            super.mo22911EcrQTnpuWeUzy(iterable);
            return this;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public zyhKqkFVOX m22180lCixm(Object... objArr) {
            super.m22915oBRSAaY(objArr);
            return this;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public zyhKqkFVOX mo22182zyhKqkFVOX(Object obj) {
            super.m22912RSAaYb(obj);
            return this;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public TnpuWeUzyhK m22183YbLdHgwGPDjtfZsN() {
            this.f21075ixm = true;
            return TnpuWeUzyhK.m22164RSAaYbLdHgwGP(this.f21076zyhKqkFVOX, this.f21074EcrQTnpuWeUzy);
        }

        public zyhKqkFVOX(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static TnpuWeUzyhK m22159lCixm(Comparator comparator, Iterable iterable) {
        AbstractC0342Vc.m19211fZsNJMl(comparator);
        Object[] objArrM19303YbLdHgwGPDjtfZsN = X.m19303YbLdHgwGPDjtfZsN(iterable);
        AbstractC0222Ga.m17563EcrQTnpuWeUzy(objArrM19303YbLdHgwGPDjtfZsN);
        Arrays.sort(objArrM19303YbLdHgwGPDjtfZsN, comparator);
        return m22167zyhKq(objArrM19303YbLdHgwGPDjtfZsN);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static zyhKqkFVOX m22160EcrQTnpuWeU() {
        return new zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static TnpuWeUzyhK m22161VOXoBRSAa(Object obj, Object obj2) {
        return m22169OXoBRSAaYbL(obj, obj2);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static TnpuWeUzyhK m22162zyhKqkFVO(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        AbstractC0342Vc.m19224oBRSAaY(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr2 = new Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return m22169OXoBRSAaYbL(objArr2);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static TnpuWeUzyhK m22163DjtfZsNJMl(Collection collection) {
        if (!(collection instanceof AbstractC1686sNJMlCixm)) {
            return m22169OXoBRSAaYbL(collection.toArray());
        }
        TnpuWeUzyhK tnpuWeUzyhKMo20167ixm = ((AbstractC1686sNJMlCixm) collection).mo20167ixm();
        return tnpuWeUzyhKMo20167ixm.mo20011qkFVOXoB() ? m22167zyhKq(tnpuWeUzyhKMo20167ixm.toArray()) : tnpuWeUzyhKMo20167ixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static TnpuWeUzyhK m22164RSAaYbLdHgwGP(Object[] objArr, int i) {
        return i == 0 ? m22168AaYbLdHgwGPDjtfZ() : new C0533df(objArr, i);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static TnpuWeUzyhK m22165ixm(Object[] objArr) {
        return objArr.length == 0 ? m22168AaYbLdHgwGPDjtfZ() : m22169OXoBRSAaYbL((Object[]) objArr.clone());
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static TnpuWeUzyhK m22166LdHgwGPDjtfZsNJM(Object obj, Object obj2, Object obj3) {
        return m22169OXoBRSAaYbL(obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static TnpuWeUzyhK m22167zyhKq(Object[] objArr) {
        return m22164RSAaYbLdHgwGP(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static TnpuWeUzyhK m22168AaYbLdHgwGPDjtfZ() {
        return C0533df.f18830LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static TnpuWeUzyhK m22169OXoBRSAaYbL(Object... objArr) {
        return m22167zyhKq(AbstractC0222Ga.m17563EcrQTnpuWeUzy(objArr));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static zyhKqkFVOX m22170zyhKqkFVOX(int i) {
        AbstractC2271ixm.m25425EcrQTnpuWeUzy(i, "expectedSize");
        return new zyhKqkFVOX(i);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static TnpuWeUzyhK m22171jtfZsNJMlC(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m22169OXoBRSAaYbL(obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static TnpuWeUzyhK m22172hKqkFVOX(Object obj) {
        return m22169OXoBRSAaYbL(obj);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return AbstractC0870l3.m20671EcrQTnpuWeUzy(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC0870l3.m20674ixm(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return AbstractC0870l3.m20679oBRSAaY(this, obj);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo20010RSAaYb(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public TnpuWeUzyhK m22173EcrQTnpuWeU(int i, int i2) {
        return new ixm(i, i2 - i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Oo iterator() {
        return listIterator();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public TnpuWeUzyhK subList(int i, int i2) {
        AbstractC0342Vc.m19220zyhKq(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? m22168AaYbLdHgwGPDjtfZ() : m22173EcrQTnpuWeU(i, i2);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Qo listIterator(int i) {
        AbstractC0342Vc.m19209DjtfZs(i, size());
        return isEmpty() ? f20537EcrQTnpuWeUz : new EcrQTnpuWeUzy(this, i);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final TnpuWeUzyhK mo20167ixm() {
        return this;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Qo listIterator() {
        return listIterator(0);
    }
}
