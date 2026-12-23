package com.google.android.gms.internal.play_billing;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class zzek extends zzen {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f47065RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f47066jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f47067oBRSAaY;

    public zzek(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.f47065RSAaYb = bArr;
        this.f47066jtfZsNJMlC = 0;
        this.f47067oBRSAaY = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo44111DjtfZs(long j) throws zzel {
        int i = this.f47066jtfZsNJMlC;
        try {
            byte[] bArr = this.f47065RSAaYb;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.f47066jtfZsNJMlC = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzel(i, this.f47067oBRSAaY, 8, e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo44112fZsNJMl(int i) throws zzel {
        int i2 = this.f47066jtfZsNJMlC;
        try {
            byte[] bArr = this.f47065RSAaYb;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f47066jtfZsNJMlC = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzel(i2, this.f47067oBRSAaY, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo44113EcrQTnpuWeU(int i, zzgj zzgjVar) throws zzel {
        mo44117lCixm(11);
        mo44122ixm(2, i);
        mo44117lCixm(26);
        m44125LdHgwGPDjtfZsNJM(zzgjVar);
        mo44117lCixm(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo44114lCixm(int i, int i2) throws zzel {
        mo44117lCixm((i << 3) | 5);
        mo44112fZsNJMl(i2);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m44115VOXoBRSAa(byte[] bArr, int i, int i2) throws zzel {
        try {
            System.arraycopy(bArr, i, this.f47065RSAaYb, this.f47066jtfZsNJMlC, i2);
            this.f47066jtfZsNJMlC += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzel(this.f47066jtfZsNJMlC, this.f47067oBRSAaY, i2, e);
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m44116RSAaY(zzeg zzegVar) throws zzel {
        mo44117lCixm(zzegVar.mo44102qkFVOXoBRSAaY());
        zzegVar.mo44098qkFVOXoB(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void mo44117lCixm(int i) throws zzel {
        int i2;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3 = this.f47066jtfZsNJMlC;
        while ((i & (-128)) != 0) {
            try {
                i2 = i3 + 1;
                try {
                    this.f47065RSAaYb[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i2;
                    throw new zzel(i3, this.f47067oBRSAaY, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                throw new zzel(i3, this.f47067oBRSAaY, 1, indexOutOfBoundsException);
            }
        }
        i2 = i3 + 1;
        this.f47065RSAaYb[i3] = (byte) i;
        this.f47066jtfZsNJMlC = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void mo44118sNJMlCixm(long j) throws zzel {
        int i;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.f47066jtfZsNJMlC;
        if (!zzen.f47069ixm || this.f47067oBRSAaY - i2 < 10) {
            int i3 = i2;
            while ((j & (-128)) != 0) {
                try {
                    int i4 = i3 + 1;
                    try {
                        this.f47065RSAaYb[i3] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i3 = i4;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i4;
                        throw new zzel(i3, this.f47067oBRSAaY, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                }
            }
            i = i3 + 1;
            try {
                this.f47065RSAaYb[i3] = (byte) j;
            } catch (IndexOutOfBoundsException e3) {
                indexOutOfBoundsException = e3;
                i3 = i;
                throw new zzel(i3, this.f47067oBRSAaY, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j & (-128)) != 0) {
                zzhm.m44427DjtfZsNJMl(this.f47065RSAaYb, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            zzhm.m44427DjtfZsNJMl(this.f47065RSAaYb, i2, (byte) j);
        }
        this.f47066jtfZsNJMlC = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void mo44119DjtfZsNJMl(int i, int i2) throws zzel {
        mo44117lCixm((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo44120RSAaYbLdHgwGP(byte[] bArr, int i, int i2) throws zzel {
        m44115VOXoBRSAa(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo44121qkFVOXoB(int i, int i2) throws zzel {
        mo44117lCixm(i << 3);
        mo44126zyhKq(i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo44122ixm(int i, int i2) throws zzel {
        mo44117lCixm(i << 3);
        mo44117lCixm(i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo44123puWeUzyhK(int i, zzeg zzegVar) throws zzel {
        mo44117lCixm((i << 3) | 2);
        m44116RSAaY(zzegVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo44124YbLdHgwGPDjtfZsN(int i, long j) throws zzel {
        mo44117lCixm((i << 3) | 1);
        mo44111DjtfZs(j);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m44125LdHgwGPDjtfZsNJM(zzgj zzgjVar) throws zzel {
        mo44117lCixm(zzgjVar.mo44239lCixm());
        zzgjVar.mo44244zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void mo44126zyhKq(int i) throws zzel {
        if (i >= 0) {
            mo44117lCixm(i);
        } else {
            mo44118sNJMlCixm(i);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo44127jtfZsNJMlC(byte b) throws zzel {
        int i = this.f47066jtfZsNJMlC;
        try {
            int i2 = i + 1;
            try {
                this.f47065RSAaYb[i] = b;
                this.f47066jtfZsNJMlC = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new zzel(i, this.f47067oBRSAaY, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo44128xm(int i, long j) throws zzel {
        mo44117lCixm(i << 3);
        mo44118sNJMlCixm(j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo44129qkFVOXoBRSAaY(int i, boolean z) throws zzel {
        mo44117lCixm(i << 3);
        mo44127jtfZsNJMlC(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo44130OXoBRSAaYbL(int i, String str) throws zzel {
        mo44117lCixm((i << 3) | 2);
        m44133jtfZsNJMlC(str);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo44131zyhKqkFVOX(int i, zzeg zzegVar) throws zzel {
        mo44117lCixm(11);
        mo44122ixm(2, i);
        mo44123puWeUzyhK(3, zzegVar);
        mo44117lCixm(12);
    }

    @Override // com.google.android.gms.internal.play_billing.zzen
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int mo44132oBRSAaY() {
        return this.f47067oBRSAaY - this.f47066jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m44133jtfZsNJMlC(String str) throws zzel {
        int i = this.f47066jtfZsNJMlC;
        try {
            int iM44135EcrQTnpuWeUz = zzen.m44135EcrQTnpuWeUz(str.length() * 3);
            int iM44135EcrQTnpuWeUz2 = zzen.m44135EcrQTnpuWeUz(str.length());
            if (iM44135EcrQTnpuWeUz2 != iM44135EcrQTnpuWeUz) {
                mo44117lCixm(zzhp.m44454ixm(str));
                byte[] bArr = this.f47065RSAaYb;
                int i2 = this.f47066jtfZsNJMlC;
                this.f47066jtfZsNJMlC = zzhp.m44452EcrQTnpuWeUzy(str, bArr, i2, this.f47067oBRSAaY - i2);
                return;
            }
            int i3 = i + iM44135EcrQTnpuWeUz2;
            this.f47066jtfZsNJMlC = i3;
            int iM44452EcrQTnpuWeUzy = zzhp.m44452EcrQTnpuWeUzy(str, this.f47065RSAaYb, i3, this.f47067oBRSAaY - i3);
            this.f47066jtfZsNJMlC = i;
            mo44117lCixm((iM44452EcrQTnpuWeUzy - i) - iM44135EcrQTnpuWeUz2);
            this.f47066jtfZsNJMlC = iM44452EcrQTnpuWeUzy;
        } catch (zzho e) {
            this.f47066jtfZsNJMlC = i;
            m44140ixm(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzel(e2);
        }
    }
}
