package com.google.android.gms.internal.measurement;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class zzlj extends zzll {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f46540RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f46541jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f46542oBRSAaY;

    public zzlj(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.f46540RSAaYb = bArr;
        this.f46541jtfZsNJMlC = 0;
        this.f46542oBRSAaY = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo43274DjtfZs(int i, int i2) throws zzlk {
        mo43289EcrQTnpuWeUz((i << 3) | 5);
        mo43280VOXoBRSAa(i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int mo43275lCixm() {
        return this.f46542oBRSAaY - this.f46541jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo43276fZsNJMl(int i, int i2) throws zzlk {
        mo43289EcrQTnpuWeUz(i << 3);
        mo43298hKqkFVOX(i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo43277EcrQTnpuWeU(int i, String str) throws zzlk {
        mo43289EcrQTnpuWeUz((i << 3) | 2);
        mo43282zyhKqkFVO(str);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo43278lCixm(int i, int i2) throws zzlk {
        mo43289EcrQTnpuWeUz((i << 3) | i2);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m43279EcrQTnpuWeU(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, 0, this.f46540RSAaYb, this.f46541jtfZsNJMlC, i2);
            this.f46541jtfZsNJMlC += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzlk(this.f46541jtfZsNJMlC, this.f46542oBRSAaY, i2, e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void mo43280VOXoBRSAa(int i) throws zzlk {
        int i2 = this.f46541jtfZsNJMlC;
        try {
            byte[] bArr = this.f46540RSAaYb;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f46541jtfZsNJMlC = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzlk(i2, this.f46542oBRSAaY, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void mo43281RSAaY(long j) throws zzlk {
        int i;
        IndexOutOfBoundsException indexOutOfBoundsException;
        boolean z = zzll.f46544ixm;
        int i2 = this.f46541jtfZsNJMlC;
        if (!z || this.f46542oBRSAaY - i2 < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i3 = i2 + 1;
                    try {
                        this.f46540RSAaYb[i2] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i2 = i3;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i3;
                        throw new zzlk(i2, this.f46542oBRSAaY, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                }
            }
            i = i2 + 1;
            try {
                this.f46540RSAaYb[i2] = (byte) j;
            } catch (IndexOutOfBoundsException e3) {
                indexOutOfBoundsException = e3;
                i2 = i;
                throw new zzlk(i2, this.f46542oBRSAaY, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j & (-128)) != 0) {
                zzoo.m43606lCixm(this.f46540RSAaYb, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            zzoo.m43606lCixm(this.f46540RSAaYb, i2, (byte) j);
        }
        this.f46541jtfZsNJMlC = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void mo43282zyhKqkFVO(String str) throws zzlk {
        int i = this.f46541jtfZsNJMlC;
        try {
            int iM43301ZsNJMlCixm = zzll.m43301ZsNJMlCixm(str.length() * 3);
            int iM43301ZsNJMlCixm2 = zzll.m43301ZsNJMlCixm(str.length());
            if (iM43301ZsNJMlCixm2 != iM43301ZsNJMlCixm) {
                mo43289EcrQTnpuWeUz(zzor.m43633EcrQTnpuWeUzy(str));
                byte[] bArr = this.f46540RSAaYb;
                int i2 = this.f46541jtfZsNJMlC;
                this.f46541jtfZsNJMlC = zzor.m43635ixm(str, bArr, i2, this.f46542oBRSAaY - i2);
                return;
            }
            int i3 = i + iM43301ZsNJMlCixm2;
            this.f46541jtfZsNJMlC = i3;
            int iM43635ixm = zzor.m43635ixm(str, this.f46540RSAaYb, i3, this.f46542oBRSAaY - i3);
            this.f46541jtfZsNJMlC = i;
            mo43289EcrQTnpuWeUz((iM43635ixm - i) - iM43301ZsNJMlCixm2);
            this.f46541jtfZsNJMlC = iM43635ixm;
        } catch (zzoq e) {
            this.f46541jtfZsNJMlC = i;
            m43306jtfZsNJMlC(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzlk(e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void mo43283lCixm(int i, zznl zznlVar) throws zzlk {
        mo43289EcrQTnpuWeUz(11);
        mo43290YbLdHgwGPDjtfZsN(2, i);
        mo43289EcrQTnpuWeUz(26);
        mo43284sNJMlCixm(zznlVar);
        mo43289EcrQTnpuWeUz(12);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void mo43284sNJMlCixm(zznl zznlVar) throws zzlk {
        mo43289EcrQTnpuWeUz(zznlVar.mo43415zyhKqkFVOX());
        zznlVar.mo43230ixm(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void mo43285DjtfZsNJMl(byte[] bArr, int i, int i2) throws zzlk {
        mo43289EcrQTnpuWeUz(i2);
        m43279EcrQTnpuWeU(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo43286RSAaYbLdHgwGP(int i, boolean z) throws zzlk {
        mo43289EcrQTnpuWeUz(i << 3);
        mo43293AaYbLdHgwGPDjtfZ(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo43287qkFVOXoB(int i, long j) throws zzlk {
        mo43289EcrQTnpuWeUz(i << 3);
        mo43281RSAaY(j);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo43288ixm(int i, zznl zznlVar, zznw zznwVar) throws zzlk {
        mo43289EcrQTnpuWeUz((i << 3) | 2);
        mo43289EcrQTnpuWeUz(((zzkr) zznlVar).mo43226puWeUzyhK(zznwVar));
        zznwVar.mo43504ixm(zznlVar, this.f46545zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void mo43289EcrQTnpuWeUz(int i) throws zzlk {
        int i2;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3 = this.f46541jtfZsNJMlC;
        while ((i & (-128)) != 0) {
            try {
                i2 = i3 + 1;
                try {
                    this.f46540RSAaYb[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i2;
                    throw new zzlk(i3, this.f46542oBRSAaY, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                throw new zzlk(i3, this.f46542oBRSAaY, 1, indexOutOfBoundsException);
            }
        }
        i2 = i3 + 1;
        this.f46540RSAaYb[i3] = (byte) i;
        this.f46541jtfZsNJMlC = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo43290YbLdHgwGPDjtfZsN(int i, int i2) throws zzlk {
        mo43289EcrQTnpuWeUz(i << 3);
        mo43289EcrQTnpuWeUz(i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void mo43291LdHgwGPDjtfZsNJM(long j) throws zzlk {
        int i = this.f46541jtfZsNJMlC;
        try {
            byte[] bArr = this.f46540RSAaYb;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.f46541jtfZsNJMlC = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzlk(i, this.f46542oBRSAaY, 8, e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void mo43292zyhKq(int i, long j) throws zzlk {
        mo43289EcrQTnpuWeUz((i << 3) | 1);
        mo43291LdHgwGPDjtfZsNJM(j);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void mo43293AaYbLdHgwGPDjtfZ(byte b) throws zzlk {
        int i = this.f46541jtfZsNJMlC;
        try {
            int i2 = i + 1;
            try {
                this.f46540RSAaYb[i] = b;
                this.f46541jtfZsNJMlC = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new zzlk(i, this.f46542oBRSAaY, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo43294xm(int i, zzlg zzlgVar) throws zzlk {
        mo43289EcrQTnpuWeUz(11);
        mo43290YbLdHgwGPDjtfZsN(2, i);
        mo43296zyhKqkFVOX(3, zzlgVar);
        mo43289EcrQTnpuWeUz(12);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo43295OXoBRSAaYbL(zzlg zzlgVar) throws zzlk {
        mo43289EcrQTnpuWeUz(zzlgVar.mo43262jtfZsNJMlC());
        zzlgVar.mo43265DjtfZs(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo43296zyhKqkFVOX(int i, zzlg zzlgVar) throws zzlk {
        mo43289EcrQTnpuWeUz((i << 3) | 2);
        mo43295OXoBRSAaYbL(zzlgVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void mo43297jtfZsNJMlC(byte[] bArr, int i, int i2) {
        m43279EcrQTnpuWeU(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzll
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void mo43298hKqkFVOX(int i) throws zzlk {
        if (i >= 0) {
            mo43289EcrQTnpuWeUz(i);
        } else {
            mo43281RSAaY(i);
        }
    }
}
