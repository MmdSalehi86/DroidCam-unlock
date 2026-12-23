package com.google.android.gms.internal.ads;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class zzidg extends zzidj {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f43364RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] f43365ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f43366oBRSAaY;

    public zzidg(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.f43365ixm = bArr;
        this.f43366oBRSAaY = 0;
        this.f43364RSAaYb = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo39458DjtfZs(int i, long j) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ(i << 3);
        mo39471EcrQTnpuWeUz(j);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo39459fZsNJMl(int i, int i2) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ(i << 3);
        mo39476AaYbLdHgwGPDjtfZ(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo39460EcrQTnpuWeU(int i, zzida zzidaVar) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ((i << 3) | 2);
        mo39479zyhKqkFVOX(zzidaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo39461lCixm(int i, int i2) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ(i << 3);
        mo39466sNJMlCixm(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void mo39462VOXoBRSAa(long j) throws zzidh {
        int i = this.f43366oBRSAaY;
        try {
            byte[] bArr = this.f43365ixm;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.f43366oBRSAaY = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzidh(i, this.f43364RSAaYb, 8, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void mo39463RSAaY(String str) throws zzidh {
        int i = this.f43366oBRSAaY;
        try {
            int iM39492ixm = zzidj.m39492ixm(str.length() * 3);
            int iM39492ixm2 = zzidj.m39492ixm(str.length());
            if (iM39492ixm2 != iM39492ixm) {
                mo39476AaYbLdHgwGPDjtfZ(zzihf.m39891EcrQTnpuWeUzy(str));
                byte[] bArr = this.f43365ixm;
                int i2 = this.f43366oBRSAaY;
                this.f43366oBRSAaY = zzihf.m39893ixm(str, bArr, i2, bArr.length - i2);
                return;
            }
            int i3 = i + iM39492ixm2;
            this.f43366oBRSAaY = i3;
            byte[] bArr2 = this.f43365ixm;
            int iM39893ixm = zzihf.m39893ixm(str, bArr2, i3, bArr2.length - i3);
            this.f43366oBRSAaY = i;
            mo39476AaYbLdHgwGPDjtfZ((iM39893ixm - i) - iM39492ixm2);
            this.f43366oBRSAaY = iM39893ixm;
        } catch (IndexOutOfBoundsException e) {
            throw new zzidh(e);
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m39464zyhKqkFVO(byte[] bArr, int i, int i2) throws zzidh {
        try {
            System.arraycopy(bArr, i, this.f43365ixm, this.f43366oBRSAaY, i2);
            this.f43366oBRSAaY += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzidh(this.f43366oBRSAaY, this.f43364RSAaYb, i2, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void mo39465lCixm(zzifp zzifpVar) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ(zzifpVar.mo39617EcrQTnpuWeUzy());
        zzifpVar.mo39290jtfZsNJMlC(this);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void mo39466sNJMlCixm(int i) throws zzidh {
        if (i >= 0) {
            mo39476AaYbLdHgwGPDjtfZ(i);
        } else {
            mo39471EcrQTnpuWeUz(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void mo39467DjtfZsNJMl(int i, zzifp zzifpVar) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ(11);
        mo39459fZsNJMl(2, i);
        mo39476AaYbLdHgwGPDjtfZ(26);
        mo39465lCixm(zzifpVar);
        mo39476AaYbLdHgwGPDjtfZ(12);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo39468RSAaYbLdHgwGP(int i, String str) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ((i << 3) | 2);
        mo39463RSAaY(str);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo39469qkFVOXoB(int i, long j) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ((i << 3) | 1);
        mo39462VOXoBRSAa(j);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo39470ixm(int i, zzida zzidaVar) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ(11);
        mo39459fZsNJMl(2, i);
        mo39460EcrQTnpuWeU(3, zzidaVar);
        mo39476AaYbLdHgwGPDjtfZ(12);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void mo39471EcrQTnpuWeUz(long j) throws zzidh {
        int i;
        IndexOutOfBoundsException indexOutOfBoundsException;
        boolean z = zzidj.f43372EcrQTnpuWeUzy;
        int i2 = this.f43366oBRSAaY;
        if (!z || this.f43364RSAaYb - i2 < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i3 = i2 + 1;
                    try {
                        this.f43365ixm[i2] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i2 = i3;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i3;
                        throw new zzidh(i2, this.f43364RSAaYb, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                }
            }
            i = i2 + 1;
            try {
                this.f43365ixm[i2] = (byte) j;
            } catch (IndexOutOfBoundsException e3) {
                indexOutOfBoundsException = e3;
                i2 = i;
                throw new zzidh(i2, this.f43364RSAaYb, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j & (-128)) != 0) {
                zziha.m39862lCixm(this.f43365ixm, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            zziha.m39862lCixm(this.f43365ixm, i2, (byte) j);
        }
        this.f43366oBRSAaY = i;
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo39472puWeUzyhK(int i, int i2) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.ads.zzicr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo39319zyhKqkFVOX(byte[] bArr, int i, int i2) throws zzidh {
        m39464zyhKqkFVO(bArr, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo39473YbLdHgwGPDjtfZsN(int i, int i2) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ((i << 3) | 5);
        mo39481hKqkFVOX(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void mo39474LdHgwGPDjtfZsNJM() {
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void mo39475zyhKq(int i, boolean z) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ(i << 3);
        mo39477xm(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void mo39476AaYbLdHgwGPDjtfZ(int i) throws zzidh {
        int i2;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3 = this.f43366oBRSAaY;
        while ((i & (-128)) != 0) {
            try {
                i2 = i3 + 1;
                try {
                    this.f43365ixm[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i2;
                    throw new zzidh(i3, this.f43364RSAaYb, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                throw new zzidh(i3, this.f43364RSAaYb, 1, indexOutOfBoundsException);
            }
        }
        i2 = i3 + 1;
        this.f43365ixm[i3] = (byte) i;
        this.f43366oBRSAaY = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo39477xm(byte b) throws zzidh {
        int i = this.f43366oBRSAaY;
        try {
            int i2 = i + 1;
            try {
                this.f43365ixm[i] = b;
                this.f43366oBRSAaY = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new zzidh(i, this.f43364RSAaYb, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo39478OXoBRSAaYbL(byte[] bArr, int i, int i2) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ(i2);
        m39464zyhKqkFVO(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo39479zyhKqkFVOX(zzida zzidaVar) throws zzidh {
        mo39476AaYbLdHgwGPDjtfZ(zzidaVar.mo39329qkFVOXoB());
        zzidaVar.mo39332OXoBRSAaYbL(this);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int mo39480jtfZsNJMlC() {
        return this.f43364RSAaYb - this.f43366oBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void mo39481hKqkFVOX(int i) throws zzidh {
        int i2 = this.f43366oBRSAaY;
        try {
            byte[] bArr = this.f43365ixm;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f43366oBRSAaY = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzidh(i2, this.f43364RSAaYb, 4, e);
        }
    }
}
