package com.dev47apps.obsdroidcam;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᲃùᆔòⲌÿዅCᡬµ㴨ñ㘸åᯣi㵍xᕸmᖚË㚫ëᩄ㿺Ɀᥬⱚ㒅㢒ዎⰔ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1801Cixm extends AbstractC1686sNJMlCixm implements Set {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public transient TnpuWeUzyhK f21560EcrQTnpuWeUz;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᲃùᆔòⲌÿዅCᡬµ㴨ñ㘸åᯣi㵍xᕸmᖚË㚫ëᩄ㿺Ɀᥬⱚ㒅㢒ዎⰔ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX extends AbstractC1686sNJMlCixm.zyhKqkFVOX {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Object[] f21561RSAaYb;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f21562oBRSAaY;

        public zyhKqkFVOX() {
            super(4);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public AbstractC1801Cixm m23602DjtfZs() {
            AbstractC1801Cixm abstractC1801CixmM23599zyhKqkFVOX;
            int i = this.f21074EcrQTnpuWeUzy;
            if (i == 0) {
                return AbstractC1801Cixm.m23592sNJMlCixm();
            }
            if (i == 1) {
                Object obj = this.f21076zyhKqkFVOX[0];
                Objects.requireNonNull(obj);
                return AbstractC1801Cixm.m23597AaYbLdHgwGPDjtfZ(obj);
            }
            if (this.f21561RSAaYb == null || AbstractC1801Cixm.m23590EcrQTnpuWeU(i) != this.f21561RSAaYb.length) {
                abstractC1801CixmM23599zyhKqkFVOX = AbstractC1801Cixm.m23599zyhKqkFVOX(this.f21074EcrQTnpuWeUzy, this.f21076zyhKqkFVOX);
                this.f21074EcrQTnpuWeUzy = abstractC1801CixmM23599zyhKqkFVOX.size();
            } else {
                Object[] objArrCopyOf = AbstractC1801Cixm.m23600jtfZsNJMlC(this.f21074EcrQTnpuWeUzy, this.f21076zyhKqkFVOX.length) ? Arrays.copyOf(this.f21076zyhKqkFVOX, this.f21074EcrQTnpuWeUzy) : this.f21076zyhKqkFVOX;
                int i2 = this.f21562oBRSAaY;
                Object[] objArr = this.f21561RSAaYb;
                abstractC1801CixmM23599zyhKqkFVOX = new C0622ff(objArrCopyOf, i2, objArr, objArr.length - 1, this.f21074EcrQTnpuWeUzy);
            }
            this.f21075ixm = true;
            this.f21561RSAaYb = null;
            return abstractC1801CixmM23599zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public zyhKqkFVOX m23603fZsNJMl(Iterable iterable) {
            AbstractC0342Vc.m19211fZsNJMl(iterable);
            if (this.f21561RSAaYb == null) {
                super.mo22911EcrQTnpuWeUzy(iterable);
                return this;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo22182zyhKqkFVOX(it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public zyhKqkFVOX m23604lCixm(Object... objArr) {
            if (this.f21561RSAaYb == null) {
                super.m22915oBRSAaY(objArr);
                return this;
            }
            for (Object obj : objArr) {
                mo22182zyhKqkFVOX(obj);
            }
            return this;
        }

        @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public zyhKqkFVOX mo22182zyhKqkFVOX(Object obj) {
            AbstractC0342Vc.m19211fZsNJMl(obj);
            if (this.f21561RSAaYb != null && AbstractC1801Cixm.m23590EcrQTnpuWeU(this.f21074EcrQTnpuWeUzy) <= this.f21561RSAaYb.length) {
                m23606YbLdHgwGPDjtfZsN(obj);
                return this;
            }
            this.f21561RSAaYb = null;
            super.m22912RSAaYb(obj);
            return this;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final void m23606YbLdHgwGPDjtfZsN(Object obj) {
            Objects.requireNonNull(this.f21561RSAaYb);
            int length = this.f21561RSAaYb.length - 1;
            int iHashCode = obj.hashCode();
            int iM25246EcrQTnpuWeUzy = AbstractC2193LdHgwGPDjtfZsNJM.m25246EcrQTnpuWeUzy(iHashCode);
            while (true) {
                int i = iM25246EcrQTnpuWeUzy & length;
                Object[] objArr = this.f21561RSAaYb;
                Object obj2 = objArr[i];
                if (obj2 == null) {
                    objArr[i] = obj;
                    this.f21562oBRSAaY += iHashCode;
                    super.m22912RSAaYb(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iM25246EcrQTnpuWeUzy = i + 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m23590EcrQTnpuWeU(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            AbstractC0342Vc.m19224oBRSAaY(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static AbstractC1801Cixm m23591VOXoBRSAa(Object obj, Object obj2, Object obj3) {
        return m23599zyhKqkFVOX(3, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static AbstractC1801Cixm m23592sNJMlCixm() {
        return C0622ff.f19005ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static AbstractC1801Cixm m23593DjtfZsNJMl(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m23599zyhKqkFVOX(objArr.length, (Object[]) objArr.clone()) : m23597AaYbLdHgwGPDjtfZ(objArr[0]);
        }
        return m23592sNJMlCixm();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static AbstractC1801Cixm m23595LdHgwGPDjtfZsNJM(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m23599zyhKqkFVOX(5, obj, obj2, obj3, obj4, obj5);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static AbstractC1801Cixm m23597AaYbLdHgwGPDjtfZ(Object obj) {
        return new C1479yj(obj);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static AbstractC1801Cixm m23598OXoBRSAaYbL(Collection collection) {
        if ((collection instanceof AbstractC1801Cixm) && !(collection instanceof SortedSet)) {
            AbstractC1801Cixm abstractC1801Cixm = (AbstractC1801Cixm) collection;
            if (!abstractC1801Cixm.mo20011qkFVOXoB()) {
                return abstractC1801Cixm;
            }
        }
        Object[] array = collection.toArray();
        return m23599zyhKqkFVOX(array.length, array);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static AbstractC1801Cixm m23599zyhKqkFVOX(int i, Object... objArr) {
        if (i == 0) {
            return m23592sNJMlCixm();
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return m23597AaYbLdHgwGPDjtfZ(obj);
        }
        int iM23590EcrQTnpuWeU = m23590EcrQTnpuWeU(i);
        Object[] objArr2 = new Object[iM23590EcrQTnpuWeU];
        int i2 = iM23590EcrQTnpuWeU - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object objM17566zyhKqkFVOX = AbstractC0222Ga.m17566zyhKqkFVOX(objArr[i5], i5);
            int iHashCode = objM17566zyhKqkFVOX.hashCode();
            int iM25246EcrQTnpuWeUzy = AbstractC2193LdHgwGPDjtfZsNJM.m25246EcrQTnpuWeUzy(iHashCode);
            while (true) {
                int i6 = iM25246EcrQTnpuWeUzy & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = objM17566zyhKqkFVOX;
                    objArr2[i6] = objM17566zyhKqkFVOX;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(objM17566zyhKqkFVOX)) {
                    break;
                }
                iM25246EcrQTnpuWeUzy++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new C1479yj(obj3);
        }
        if (m23590EcrQTnpuWeU(i4) < iM23590EcrQTnpuWeU / 2) {
            return m23599zyhKqkFVOX(i4, objArr);
        }
        if (m23600jtfZsNJMlC(i4, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new C0622ff(objArr, i3, objArr2, i2, i4);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static boolean m23600jtfZsNJMlC(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static AbstractC1801Cixm m23601hKqkFVOX(Object obj, Object obj2) {
        return m23599zyhKqkFVOX(2, obj, obj2);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC1801Cixm) && mo20300lCixm() && ((AbstractC1801Cixm) obj).mo20300lCixm() && hashCode() != obj.hashCode()) {
            return false;
        }
        return AbstractC0580ei.m20236zyhKqkFVOX(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC0580ei.m20231RSAaYb(this);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public boolean mo20300lCixm() {
        return false;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public TnpuWeUzyhK mo20172ixm() {
        return TnpuWeUzyhK.m22167zyhKq(toArray());
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public TnpuWeUzyhK mo20167ixm() {
        TnpuWeUzyhK tnpuWeUzyhK = this.f21560EcrQTnpuWeUz;
        if (tnpuWeUzyhK != null) {
            return tnpuWeUzyhK;
        }
        TnpuWeUzyhK tnpuWeUzyhKMo20172ixm = mo20172ixm();
        this.f21560EcrQTnpuWeUz = tnpuWeUzyhKMo20172ixm;
        return tnpuWeUzyhKMo20172ixm;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public abstract Oo iterator();
}
