package com.google.android.gms.internal.consent_sdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class zzpr extends zzpv {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f45765RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f45766jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f45767oBRSAaY;

    public zzpr(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.f45765RSAaYb = bArr;
        this.f45766jtfZsNJMlC = 0;
        this.f45767oBRSAaY = i2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final int mo41817DjtfZs() {
        return this.f45767oBRSAaY - this.f45766jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo41823fZsNJMl(int i, boolean z) throws zzps {
        mo41827RSAaY(i << 3);
        mo41825lCixm(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo41824EcrQTnpuWeU(int i) throws zzps {
        int i2 = this.f45766jtfZsNJMlC;
        try {
            byte[] bArr = this.f45765RSAaYb;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f45766jtfZsNJMlC = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(i2, this.f45767oBRSAaY, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo41825lCixm(byte b) throws zzps {
        int i = this.f45766jtfZsNJMlC;
        try {
            int i2 = i + 1;
            try {
                this.f45765RSAaYb[i] = b;
                this.f45766jtfZsNJMlC = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new zzps(i, this.f45767oBRSAaY, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void mo41826VOXoBRSAa(int i, int i2) throws zzps {
        mo41827RSAaY(i << 3);
        mo41827RSAaY(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void mo41827RSAaY(int i) throws zzps {
        int i2;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3 = this.f45766jtfZsNJMlC;
        while ((i & (-128)) != 0) {
            try {
                i2 = i3 + 1;
                try {
                    this.f45765RSAaYb[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i2;
                    throw new zzps(i3, this.f45767oBRSAaY, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                throw new zzps(i3, this.f45767oBRSAaY, 1, indexOutOfBoundsException);
            }
        }
        i2 = i3 + 1;
        this.f45765RSAaYb[i3] = (byte) i;
        this.f45766jtfZsNJMlC = i2;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m41828zyhKqkFVO(byte[] bArr, int i, int i2) throws zzps {
        try {
            System.arraycopy(bArr, 0, this.f45765RSAaYb, this.f45766jtfZsNJMlC, i2);
            this.f45766jtfZsNJMlC += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(this.f45766jtfZsNJMlC, this.f45767oBRSAaY, i2, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void mo41829lCixm(zzrq zzrqVar) throws zzps {
        mo41827RSAaY(zzrqVar.mo41949zyhKq());
        zzrqVar.mo41948zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void mo41830sNJMlCixm(int i, zzpm zzpmVar) throws zzps {
        mo41827RSAaY(11);
        mo41826VOXoBRSAa(2, i);
        mo41833qkFVOXoB(3, zzpmVar);
        mo41827RSAaY(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void mo41831DjtfZsNJMl(int i, int i2) throws zzps {
        mo41827RSAaY(i << 3);
        mo41834ixm(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo41832RSAaYbLdHgwGP(int i, int i2) throws zzps {
        mo41827RSAaY((i << 3) | 5);
        mo41824EcrQTnpuWeU(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo41833qkFVOXoB(int i, zzpm zzpmVar) throws zzps {
        mo41827RSAaY((i << 3) | 2);
        mo41839zyhKq(zzpmVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo41834ixm(int i) throws zzps {
        if (i >= 0) {
            mo41827RSAaY(i);
        } else {
            mo41844jtfZsNJMlC(i);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void mo41835EcrQTnpuWeUz(int i, int i2) throws zzps {
        mo41827RSAaY((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo41836puWeUzyhK() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv, com.google.android.gms.internal.consent_sdk.zzpe
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo41805zyhKqkFVOX(byte[] bArr, int i, int i2) throws zzps {
        m41828zyhKqkFVO(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo41837YbLdHgwGPDjtfZsN(byte[] bArr, int i, int i2) throws zzps {
        mo41827RSAaY(i2);
        m41828zyhKqkFVO(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void mo41838LdHgwGPDjtfZsNJM(int i, long j) throws zzps {
        mo41827RSAaY(i << 3);
        mo41844jtfZsNJMlC(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void mo41839zyhKq(zzpm zzpmVar) throws zzps {
        mo41827RSAaY(zzpmVar.mo41810jtfZsNJMlC());
        zzpmVar.mo41812qkFVOXoB(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void mo41840AaYbLdHgwGPDjtfZ(int i, String str) throws zzps {
        mo41827RSAaY((i << 3) | 2);
        mo41845hKqkFVOX(str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo41841xm(int i, zzrq zzrqVar) throws zzps {
        mo41827RSAaY(11);
        mo41826VOXoBRSAa(2, i);
        mo41827RSAaY(26);
        mo41829lCixm(zzrqVar);
        mo41827RSAaY(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo41842OXoBRSAaYbL(long j) throws zzps {
        int i = this.f45766jtfZsNJMlC;
        try {
            byte[] bArr = this.f45765RSAaYb;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.f45766jtfZsNJMlC = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(i, this.f45767oBRSAaY, 8, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo41843zyhKqkFVOX(int i, long j) throws zzps {
        mo41827RSAaY((i << 3) | 1);
        mo41842OXoBRSAaYbL(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void mo41844jtfZsNJMlC(long j) throws zzps {
        int i;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.f45766jtfZsNJMlC;
        if (!zzpv.f45770ixm || this.f45767oBRSAaY - i2 < 10) {
            int i3 = i2;
            while ((j & (-128)) != 0) {
                try {
                    int i4 = i3 + 1;
                    try {
                        this.f45765RSAaYb[i3] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i3 = i4;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i4;
                        throw new zzps(i3, this.f45767oBRSAaY, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                }
            }
            i = i3 + 1;
            try {
                this.f45765RSAaYb[i3] = (byte) j;
            } catch (IndexOutOfBoundsException e3) {
                indexOutOfBoundsException = e3;
                i3 = i;
                throw new zzps(i3, this.f45767oBRSAaY, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j & (-128)) != 0) {
                zzsw.m42111DjtfZsNJMl(this.f45765RSAaYb, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            zzsw.m42111DjtfZsNJMl(this.f45765RSAaYb, i2, (byte) j);
        }
        this.f45766jtfZsNJMlC = i;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void mo41845hKqkFVOX(String str) throws zzps {
        int i = this.f45766jtfZsNJMlC;
        try {
            int iM41850RSAaYb = zzpv.m41850RSAaYb(str.length() * 3);
            int iM41850RSAaYb2 = zzpv.m41850RSAaYb(str.length());
            if (iM41850RSAaYb2 != iM41850RSAaYb) {
                mo41827RSAaY(zzsy.m42131EcrQTnpuWeUzy(str));
                byte[] bArr = this.f45765RSAaYb;
                int i2 = this.f45766jtfZsNJMlC;
                this.f45766jtfZsNJMlC = zzsy.m42132zyhKqkFVOX(str, bArr, i2, this.f45767oBRSAaY - i2);
                return;
            }
            int i3 = i + iM41850RSAaYb2;
            this.f45766jtfZsNJMlC = i3;
            int iM42132zyhKqkFVOX = zzsy.m42132zyhKqkFVOX(str, this.f45765RSAaYb, i3, this.f45767oBRSAaY - i3);
            this.f45766jtfZsNJMlC = i;
            mo41827RSAaY((iM42132zyhKqkFVOX - i) - iM41850RSAaYb2);
            this.f45766jtfZsNJMlC = iM42132zyhKqkFVOX;
        } catch (zzsx e) {
            this.f45766jtfZsNJMlC = i;
            m41854jtfZsNJMlC(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzps(e2);
        }
    }
}
