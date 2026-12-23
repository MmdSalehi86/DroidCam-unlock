package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class zzidi extends zzidj {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f43367RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] f43368ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f43369jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final OutputStream f43370qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f43371oBRSAaY;

    public zzidi(OutputStream outputStream, int i) {
        super(null);
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f43370qkFVOXoBRSAaY = outputStream;
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.f43368ixm = bArr;
        this.f43367RSAaYb = bArr.length;
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo39458DjtfZs(int i, long j) throws IOException {
        m39489Cixm(20);
        m39488OXoBRSAa(i << 3);
        m39485zyhKqkFVO(j);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m39482lCixm(int i) {
        int i2 = this.f43371oBRSAaY;
        byte[] bArr = this.f43368ixm;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.f43371oBRSAaY = i2 + 4;
        this.f43369jtfZsNJMlC += 4;
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo39459fZsNJMl(int i, int i2) throws IOException {
        m39489Cixm(20);
        m39488OXoBRSAa(i << 3);
        m39488OXoBRSAa(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo39460EcrQTnpuWeU(int i, zzida zzidaVar) throws IOException {
        mo39476AaYbLdHgwGPDjtfZ((i << 3) | 2);
        mo39479zyhKqkFVOX(zzidaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo39461lCixm(int i, int i2) throws IOException {
        m39489Cixm(20);
        m39488OXoBRSAa(i << 3);
        if (i2 >= 0) {
            m39488OXoBRSAa(i2);
        } else {
            m39485zyhKqkFVO(i2);
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m39483EcrQTnpuWeU(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f43367RSAaYb;
        int i4 = this.f43371oBRSAaY;
        int i5 = i3 - i4;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, this.f43368ixm, i4, i2);
            this.f43371oBRSAaY += i2;
            this.f43369jtfZsNJMlC += i2;
            return;
        }
        byte[] bArr2 = this.f43368ixm;
        System.arraycopy(bArr, i, bArr2, i4, i5);
        int i6 = i + i5;
        this.f43371oBRSAaY = i3;
        this.f43369jtfZsNJMlC += i5;
        m39484XoBRSAaYbLdHgw();
        int i7 = i2 - i5;
        if (i7 <= i3) {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f43371oBRSAaY = i7;
        } else {
            this.f43370qkFVOXoBRSAaY.write(bArr, i6, i7);
        }
        this.f43369jtfZsNJMlC += i7;
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final void mo39462VOXoBRSAa(long j) throws IOException {
        m39489Cixm(8);
        m39487ZsNJMlCixm(j);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public final void mo39463RSAaY(String str) throws IOException {
        int iM39891EcrQTnpuWeUzy;
        int length = str.length() * 3;
        int iM39492ixm = zzidj.m39492ixm(length);
        int i = iM39492ixm + length;
        int i2 = this.f43367RSAaYb;
        if (i > i2) {
            byte[] bArr = new byte[length];
            int iM39893ixm = zzihf.m39893ixm(str, bArr, 0, length);
            mo39476AaYbLdHgwGPDjtfZ(iM39893ixm);
            m39483EcrQTnpuWeU(bArr, 0, iM39893ixm);
            return;
        }
        if (i > i2 - this.f43371oBRSAaY) {
            m39484XoBRSAaYbLdHgw();
        }
        int iM39492ixm2 = zzidj.m39492ixm(str.length());
        int i3 = this.f43371oBRSAaY;
        try {
            if (iM39492ixm2 == iM39492ixm) {
                int i4 = i3 + iM39492ixm2;
                this.f43371oBRSAaY = i4;
                int iM39893ixm2 = zzihf.m39893ixm(str, this.f43368ixm, i4, i2 - i4);
                this.f43371oBRSAaY = i3;
                iM39891EcrQTnpuWeUzy = (iM39893ixm2 - i3) - iM39492ixm2;
                m39488OXoBRSAa(iM39891EcrQTnpuWeUzy);
                this.f43371oBRSAaY = iM39893ixm2;
            } else {
                iM39891EcrQTnpuWeUzy = zzihf.m39891EcrQTnpuWeUzy(str);
                m39488OXoBRSAa(iM39891EcrQTnpuWeUzy);
                this.f43371oBRSAaY = zzihf.m39893ixm(str, this.f43368ixm, this.f43371oBRSAaY, iM39891EcrQTnpuWeUzy);
            }
            this.f43369jtfZsNJMlC += iM39891EcrQTnpuWeUzy;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new zzidh(e);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m39484XoBRSAaYbLdHgw() throws IOException {
        this.f43370qkFVOXoBRSAaY.write(this.f43368ixm, 0, this.f43371oBRSAaY);
        this.f43371oBRSAaY = 0;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m39485zyhKqkFVO(long j) {
        if (zzidj.f43372EcrQTnpuWeUzy) {
            long j2 = this.f43371oBRSAaY;
            while (true) {
                int i = (int) j;
                if ((j & (-128)) == 0) {
                    byte[] bArr = this.f43368ixm;
                    int i2 = this.f43371oBRSAaY;
                    this.f43371oBRSAaY = i2 + 1;
                    zziha.m39862lCixm(bArr, i2, (byte) i);
                    this.f43369jtfZsNJMlC += (int) (((long) this.f43371oBRSAaY) - j2);
                    return;
                }
                byte[] bArr2 = this.f43368ixm;
                int i3 = this.f43371oBRSAaY;
                this.f43371oBRSAaY = i3 + 1;
                zziha.m39862lCixm(bArr2, i3, (byte) (i | 128));
                j >>>= 7;
            }
        } else {
            while (true) {
                int i4 = (int) j;
                if ((j & (-128)) == 0) {
                    byte[] bArr3 = this.f43368ixm;
                    int i5 = this.f43371oBRSAaY;
                    this.f43371oBRSAaY = i5 + 1;
                    bArr3[i5] = (byte) i4;
                    this.f43369jtfZsNJMlC++;
                    return;
                }
                byte[] bArr4 = this.f43368ixm;
                int i6 = this.f43371oBRSAaY;
                this.f43371oBRSAaY = i6 + 1;
                bArr4[i6] = (byte) (i4 | 128);
                this.f43369jtfZsNJMlC++;
                j >>>= 7;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final void mo39465lCixm(zzifp zzifpVar) throws IOException {
        mo39476AaYbLdHgwGPDjtfZ(zzifpVar.mo39617EcrQTnpuWeUzy());
        zzifpVar.mo39290jtfZsNJMlC(this);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m39486eUzyhK(byte b) {
        byte[] bArr = this.f43368ixm;
        int i = this.f43371oBRSAaY;
        bArr[i] = b;
        this.f43371oBRSAaY = i + 1;
        this.f43369jtfZsNJMlC++;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m39487ZsNJMlCixm(long j) {
        int i = this.f43371oBRSAaY;
        byte[] bArr = this.f43368ixm;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.f43371oBRSAaY = i + 8;
        this.f43369jtfZsNJMlC += 8;
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final void mo39466sNJMlCixm(int i) throws IOException {
        if (i >= 0) {
            mo39476AaYbLdHgwGPDjtfZ(i);
        } else {
            mo39471EcrQTnpuWeUz(i);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final void mo39467DjtfZsNJMl(int i, zzifp zzifpVar) throws IOException {
        mo39476AaYbLdHgwGPDjtfZ(11);
        mo39459fZsNJMl(2, i);
        mo39476AaYbLdHgwGPDjtfZ(26);
        mo39465lCixm(zzifpVar);
        mo39476AaYbLdHgwGPDjtfZ(12);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m39488OXoBRSAa(int i) {
        if (!zzidj.f43372EcrQTnpuWeUzy) {
            while ((i & (-128)) != 0) {
                byte[] bArr = this.f43368ixm;
                int i2 = this.f43371oBRSAaY;
                this.f43371oBRSAaY = i2 + 1;
                bArr[i2] = (byte) (i | 128);
                this.f43369jtfZsNJMlC++;
                i >>>= 7;
            }
            byte[] bArr2 = this.f43368ixm;
            int i3 = this.f43371oBRSAaY;
            this.f43371oBRSAaY = i3 + 1;
            bArr2[i3] = (byte) i;
            this.f43369jtfZsNJMlC++;
            return;
        }
        long j = this.f43371oBRSAaY;
        while ((i & (-128)) != 0) {
            byte[] bArr3 = this.f43368ixm;
            int i4 = this.f43371oBRSAaY;
            this.f43371oBRSAaY = i4 + 1;
            zziha.m39862lCixm(bArr3, i4, (byte) (i | 128));
            i >>>= 7;
        }
        byte[] bArr4 = this.f43368ixm;
        int i5 = this.f43371oBRSAaY;
        this.f43371oBRSAaY = i5 + 1;
        zziha.m39862lCixm(bArr4, i5, (byte) i);
        this.f43369jtfZsNJMlC += (int) (((long) this.f43371oBRSAaY) - j);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo39468RSAaYbLdHgwGP(int i, String str) throws IOException {
        mo39476AaYbLdHgwGPDjtfZ((i << 3) | 2);
        mo39463RSAaY(str);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo39469qkFVOXoB(int i, long j) throws IOException {
        m39489Cixm(18);
        m39488OXoBRSAa((i << 3) | 1);
        m39487ZsNJMlCixm(j);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m39489Cixm(int i) throws IOException {
        if (this.f43367RSAaYb - this.f43371oBRSAaY < i) {
            m39484XoBRSAaYbLdHgw();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo39470ixm(int i, zzida zzidaVar) throws IOException {
        mo39476AaYbLdHgwGPDjtfZ(11);
        mo39459fZsNJMl(2, i);
        mo39460EcrQTnpuWeU(3, zzidaVar);
        mo39476AaYbLdHgwGPDjtfZ(12);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
    public final void mo39471EcrQTnpuWeUz(long j) throws IOException {
        m39489Cixm(10);
        m39485zyhKqkFVO(j);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo39472puWeUzyhK(int i, int i2) throws IOException {
        mo39476AaYbLdHgwGPDjtfZ((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.ads.zzicr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo39319zyhKqkFVOX(byte[] bArr, int i, int i2) throws IOException {
        m39483EcrQTnpuWeU(bArr, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo39473YbLdHgwGPDjtfZsN(int i, int i2) throws IOException {
        m39489Cixm(14);
        m39488OXoBRSAa((i << 3) | 5);
        m39482lCixm(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final void mo39474LdHgwGPDjtfZsNJM() throws IOException {
        if (this.f43371oBRSAaY > 0) {
            m39484XoBRSAaYbLdHgw();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo39475zyhKq(int i, boolean z) throws IOException {
        m39489Cixm(11);
        m39488OXoBRSAa(i << 3);
        m39486eUzyhK(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final void mo39476AaYbLdHgwGPDjtfZ(int i) throws IOException {
        m39489Cixm(5);
        m39488OXoBRSAa(i);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final void mo39477xm(byte b) throws IOException {
        if (this.f43371oBRSAaY == this.f43367RSAaYb) {
            m39484XoBRSAaYbLdHgw();
        }
        m39486eUzyhK(b);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo39478OXoBRSAaYbL(byte[] bArr, int i, int i2) throws IOException {
        mo39476AaYbLdHgwGPDjtfZ(i2);
        m39483EcrQTnpuWeU(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo39479zyhKqkFVOX(zzida zzidaVar) throws IOException {
        mo39476AaYbLdHgwGPDjtfZ(zzidaVar.mo39329qkFVOXoB());
        zzidaVar.mo39332OXoBRSAaYbL(this);
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public final int mo39480jtfZsNJMlC() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    @Override // com.google.android.gms.internal.ads.zzidj
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final void mo39481hKqkFVOX(int i) throws IOException {
        m39489Cixm(4);
        m39482lCixm(i);
    }
}
