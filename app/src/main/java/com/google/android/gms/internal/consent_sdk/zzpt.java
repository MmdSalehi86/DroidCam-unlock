package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class zzpt extends zzpq {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final OutputStream f45768puWeUzyhK;

    public zzpt(OutputStream outputStream, int i) {
        super(i);
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f45768puWeUzyhK = outputStream;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo41823fZsNJMl(int i, boolean z) throws IOException {
        m41847eUzyhK(11);
        m41819EcrQTnpuWeU(i << 3);
        m41820zyhKqkFVO(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo41824EcrQTnpuWeU(int i) throws IOException {
        m41847eUzyhK(4);
        m41818lCixm(i);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo41825lCixm(byte b) throws IOException {
        if (this.f45762jtfZsNJMlC == this.f45764oBRSAaY) {
            m41846XoBRSAaYbLdHgw();
        }
        m41820zyhKqkFVO(b);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final void mo41826VOXoBRSAa(int i, int i2) throws IOException {
        m41847eUzyhK(20);
        m41819EcrQTnpuWeU(i << 3);
        m41819EcrQTnpuWeU(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public final void mo41827RSAaY(int i) throws IOException {
        m41847eUzyhK(5);
        m41819EcrQTnpuWeU(i);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m41846XoBRSAaYbLdHgw() throws IOException {
        this.f45768puWeUzyhK.write(this.f45761RSAaYb, 0, this.f45762jtfZsNJMlC);
        this.f45762jtfZsNJMlC = 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final void mo41829lCixm(zzrq zzrqVar) throws IOException {
        mo41827RSAaY(zzrqVar.mo41949zyhKq());
        zzrqVar.mo41948zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m41847eUzyhK(int i) throws IOException {
        if (this.f45764oBRSAaY - this.f45762jtfZsNJMlC < i) {
            m41846XoBRSAaYbLdHgw();
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final void mo41830sNJMlCixm(int i, zzpm zzpmVar) throws IOException {
        mo41827RSAaY(11);
        mo41826VOXoBRSAa(2, i);
        mo41833qkFVOXoB(3, zzpmVar);
        mo41827RSAaY(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final void mo41831DjtfZsNJMl(int i, int i2) throws IOException {
        m41847eUzyhK(20);
        m41819EcrQTnpuWeU(i << 3);
        if (i2 >= 0) {
            m41819EcrQTnpuWeU(i2);
        } else {
            m41822Cixm(i2);
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m41848OXoBRSAa(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f45764oBRSAaY;
        int i4 = this.f45762jtfZsNJMlC;
        int i5 = i3 - i4;
        if (i5 >= i2) {
            System.arraycopy(bArr, 0, this.f45761RSAaYb, i4, i2);
            this.f45762jtfZsNJMlC += i2;
            this.f45763qkFVOXoBRSAaY += i2;
            return;
        }
        byte[] bArr2 = this.f45761RSAaYb;
        System.arraycopy(bArr, 0, bArr2, i4, i5);
        this.f45762jtfZsNJMlC = i3;
        this.f45763qkFVOXoBRSAaY += i5;
        m41846XoBRSAaYbLdHgw();
        int i6 = i2 - i5;
        if (i6 <= i3) {
            System.arraycopy(bArr, i5, bArr2, 0, i6);
            this.f45762jtfZsNJMlC = i6;
        } else {
            this.f45768puWeUzyhK.write(bArr, i5, i6);
        }
        this.f45763qkFVOXoBRSAaY += i6;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo41832RSAaYbLdHgwGP(int i, int i2) throws IOException {
        m41847eUzyhK(14);
        m41819EcrQTnpuWeU((i << 3) | 5);
        m41818lCixm(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo41833qkFVOXoB(int i, zzpm zzpmVar) throws IOException {
        mo41827RSAaY((i << 3) | 2);
        mo41839zyhKq(zzpmVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo41834ixm(int i) throws IOException {
        if (i >= 0) {
            mo41827RSAaY(i);
        } else {
            mo41844jtfZsNJMlC(i);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final void mo41835EcrQTnpuWeUz(int i, int i2) throws IOException {
        mo41827RSAaY((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo41836puWeUzyhK() throws IOException {
        if (this.f45762jtfZsNJMlC > 0) {
            m41846XoBRSAaYbLdHgw();
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv, com.google.android.gms.internal.consent_sdk.zzpe
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo41805zyhKqkFVOX(byte[] bArr, int i, int i2) throws IOException {
        m41848OXoBRSAa(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo41837YbLdHgwGPDjtfZsN(byte[] bArr, int i, int i2) throws IOException {
        mo41827RSAaY(i2);
        m41848OXoBRSAa(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final void mo41838LdHgwGPDjtfZsNJM(int i, long j) throws IOException {
        m41847eUzyhK(20);
        m41819EcrQTnpuWeU(i << 3);
        m41822Cixm(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo41839zyhKq(zzpm zzpmVar) throws IOException {
        mo41827RSAaY(zzpmVar.mo41810jtfZsNJMlC());
        zzpmVar.mo41812qkFVOXoB(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final void mo41840AaYbLdHgwGPDjtfZ(int i, String str) throws IOException {
        mo41827RSAaY((i << 3) | 2);
        mo41845hKqkFVOX(str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final void mo41841xm(int i, zzrq zzrqVar) throws IOException {
        mo41827RSAaY(11);
        mo41826VOXoBRSAa(2, i);
        mo41827RSAaY(26);
        mo41829lCixm(zzrqVar);
        mo41827RSAaY(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo41842OXoBRSAaYbL(long j) throws IOException {
        m41847eUzyhK(8);
        m41821ZsNJMlCixm(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo41843zyhKqkFVOX(int i, long j) throws IOException {
        m41847eUzyhK(18);
        m41819EcrQTnpuWeU((i << 3) | 1);
        m41821ZsNJMlCixm(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public final void mo41844jtfZsNJMlC(long j) throws IOException {
        m41847eUzyhK(10);
        m41822Cixm(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final void mo41845hKqkFVOX(String str) throws IOException {
        int iM42131EcrQTnpuWeUzy;
        try {
            int length = str.length() * 3;
            int iM41850RSAaYb = zzpv.m41850RSAaYb(length);
            int i = iM41850RSAaYb + length;
            int i2 = this.f45764oBRSAaY;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iM42132zyhKqkFVOX = zzsy.m42132zyhKqkFVOX(str, bArr, 0, length);
                mo41827RSAaY(iM42132zyhKqkFVOX);
                m41848OXoBRSAa(bArr, 0, iM42132zyhKqkFVOX);
                return;
            }
            if (i > i2 - this.f45762jtfZsNJMlC) {
                m41846XoBRSAaYbLdHgw();
            }
            int iM41850RSAaYb2 = zzpv.m41850RSAaYb(str.length());
            int i3 = this.f45762jtfZsNJMlC;
            try {
                if (iM41850RSAaYb2 == iM41850RSAaYb) {
                    int i4 = i3 + iM41850RSAaYb2;
                    this.f45762jtfZsNJMlC = i4;
                    int iM42132zyhKqkFVOX2 = zzsy.m42132zyhKqkFVOX(str, this.f45761RSAaYb, i4, i2 - i4);
                    this.f45762jtfZsNJMlC = i3;
                    iM42131EcrQTnpuWeUzy = (iM42132zyhKqkFVOX2 - i3) - iM41850RSAaYb2;
                    m41819EcrQTnpuWeU(iM42131EcrQTnpuWeUzy);
                    this.f45762jtfZsNJMlC = iM42132zyhKqkFVOX2;
                } else {
                    iM42131EcrQTnpuWeUzy = zzsy.m42131EcrQTnpuWeUzy(str);
                    m41819EcrQTnpuWeU(iM42131EcrQTnpuWeUzy);
                    this.f45762jtfZsNJMlC = zzsy.m42132zyhKqkFVOX(str, this.f45761RSAaYb, this.f45762jtfZsNJMlC, iM42131EcrQTnpuWeUzy);
                }
                this.f45763qkFVOXoBRSAaY += iM42131EcrQTnpuWeUzy;
            } catch (zzsx e) {
                this.f45763qkFVOXoBRSAaY -= this.f45762jtfZsNJMlC - i3;
                this.f45762jtfZsNJMlC = i3;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new zzps(e2);
            }
        } catch (zzsx e3) {
            m41854jtfZsNJMlC(str, e3);
        }
    }
}
