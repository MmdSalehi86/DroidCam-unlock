package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcs implements zzcr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public short[] f34701EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public short[] f34702RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public short[] f34703ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ zzct f34704puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final short[] f34705zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f34706jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f34707qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f34708oBRSAaY;

    public zzcs(zzct zzctVar) {
        Objects.requireNonNull(zzctVar);
        this.f34704puWeUzyhK = zzctVar;
        this.f34705zyhKqkFVOX = new short[zzctVar.m33193puWeUzyhK()];
        this.f34701EcrQTnpuWeUzy = new short[zzctVar.m33193puWeUzyhK() * zzctVar.m33198qkFVOXoBRSAaY()];
        this.f34703ixm = new short[zzctVar.m33193puWeUzyhK() * zzctVar.m33198qkFVOXoBRSAaY()];
        this.f34702RSAaYb = new short[zzctVar.m33193puWeUzyhK() * zzctVar.m33198qkFVOXoBRSAaY()];
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final boolean zzc() {
        int i = this.f34708oBRSAaY;
        return i != 0 && this.f34704puWeUzyhK.m33196zyhKq() != 0 && this.f34706jtfZsNJMlC <= i * 3 && i + i > this.f34707qkFVOXoBRSAaY * 3;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo33106EcrQTnpuWeUzy(int i, int i2, int i3) {
        return m33168zyhKq(this.f34701EcrQTnpuWeUzy, i, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final /* synthetic */ Object mo33107DjtfZs() {
        return this.f34703ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final int mo33108RSAaYb(int i, int i2, int i3) {
        return m33168zyhKq(this.f34705zyhKqkFVOX, 0, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo33109fZsNJMl(int i, int i2) {
        int iM33198qkFVOXoBRSAaY;
        short[] sArr = this.f34701EcrQTnpuWeUzy;
        int i3 = 0;
        while (true) {
            zzct zzctVar = this.f34704puWeUzyhK;
            if (i3 >= zzctVar.m33193puWeUzyhK() / i2) {
                return;
            }
            int i4 = 0;
            int i5 = 0;
            while (true) {
                iM33198qkFVOXoBRSAaY = zzctVar.m33198qkFVOXoBRSAaY() * i2;
                if (i4 < iM33198qkFVOXoBRSAaY) {
                    i5 += sArr[(zzctVar.m33198qkFVOXoBRSAaY() * i) + (iM33198qkFVOXoBRSAaY * i3) + i4];
                    i4++;
                }
            }
            this.f34705zyhKqkFVOX[i3] = (short) (i5 / iM33198qkFVOXoBRSAaY);
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public final void mo33110OXoBRS(int i) {
        this.f34703ixm = m33167RSAaYbLdHgwGP(this.f34703ixm, this.f34704puWeUzyhK.m33187fZsNJMl(), i);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo33111lCixm(int i, int i2, int i3, int i4, int i5) {
        short[] sArr = this.f34703ixm;
        short[] sArr2 = this.f34701EcrQTnpuWeUzy;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i4 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i3 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i9] = (short) (((sArr2[i7] * (i - i10)) + (sArr2[i8] * i10)) / i);
                i9 += i2;
                i7 += i2;
                i8 += i2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final /* synthetic */ Object mo33112lCixm() {
        return this.f34701EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final short[] m33167RSAaYbLdHgwGP(short[] sArr, int i, int i2) {
        zzct zzctVar = this.f34704puWeUzyhK;
        int length = sArr.length / zzctVar.m33198qkFVOXoBRSAaY();
        return i + i2 <= length ? sArr : Arrays.copyOf(sArr, (((length * 3) / 2) + i2) * zzctVar.m33198qkFVOXoBRSAaY());
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo33114qkFVOXoB(int i, int i2) {
        for (int i3 = 0; i3 < this.f34704puWeUzyhK.m33198qkFVOXoBRSAaY() * i2; i3++) {
            this.f34701EcrQTnpuWeUzy[i + i3] = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo33115ixm(int i, long j, long j2) {
        int i2 = 0;
        while (true) {
            zzct zzctVar = this.f34704puWeUzyhK;
            if (i2 >= zzctVar.m33198qkFVOXoBRSAaY()) {
                return;
            }
            short[] sArr = this.f34703ixm;
            int iM33198qkFVOXoBRSAaY = zzctVar.m33198qkFVOXoBRSAaY();
            int iM33187fZsNJMl = zzctVar.m33187fZsNJMl();
            short[] sArr2 = this.f34702RSAaYb;
            int iM33198qkFVOXoBRSAaY2 = (zzctVar.m33198qkFVOXoBRSAaY() * i) + i2;
            short s = sArr2[iM33198qkFVOXoBRSAaY2];
            short s2 = sArr2[iM33198qkFVOXoBRSAaY2 + zzctVar.m33198qkFVOXoBRSAaY()];
            long jM33191qkFVOXoB = ((long) zzctVar.m33191qkFVOXoB()) * j;
            long jM33185DjtfZs = ((long) zzctVar.m33185DjtfZs()) * j2;
            long jM33185DjtfZs2 = ((long) (zzctVar.m33185DjtfZs() + 1)) * j2;
            int i3 = i2;
            long j3 = jM33185DjtfZs2 - jM33185DjtfZs;
            long j4 = jM33185DjtfZs2 - jM33191qkFVOXoB;
            sArr[(iM33187fZsNJMl * iM33198qkFVOXoBRSAaY) + i3] = (short) (((j4 * ((long) s)) + ((j3 - j4) * ((long) s2))) / j3);
            i2 = i3 + 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo33116puWeUzyhK(ByteBuffer byteBuffer, int i) {
        zzct zzctVar = this.f34704puWeUzyhK;
        byteBuffer.asShortBuffer().get(this.f34701EcrQTnpuWeUzy, zzctVar.m33189lCixm() * zzctVar.m33198qkFVOXoBRSAaY(), i / 2);
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final int mo33117zyhKqkFVOX() {
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo33118YbLdHgwGPDjtfZsN() {
        this.f34707qkFVOXoBRSAaY = this.f34708oBRSAaY;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m33168zyhKq(short[] sArr, int i, int i2, int i3) {
        int i4 = 1;
        int i5 = 255;
        int i6 = 0;
        int i7 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                int iM33198qkFVOXoBRSAaY = this.f34704puWeUzyhK.m33198qkFVOXoBRSAaY() * i;
                iAbs += Math.abs(sArr[iM33198qkFVOXoBRSAaY + i8] - sArr[(iM33198qkFVOXoBRSAaY + i2) + i8]);
            }
            int i9 = iAbs * i6;
            int i10 = i4 * i2;
            if (i9 < i10) {
                i4 = iAbs;
            }
            if (i9 < i10) {
                i6 = i2;
            }
            int i11 = iAbs * i5;
            int i12 = i7 * i2;
            if (i11 > i12) {
                i7 = iAbs;
            }
            if (i11 > i12) {
                i5 = i2;
            }
            i2++;
        }
        this.f34708oBRSAaY = i4 / i6;
        this.f34706jtfZsNJMlC = i7 / i5;
        return i6;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo33120jtfZsNJMlC(int i) {
        this.f34702RSAaYb = m33167RSAaYbLdHgwGP(this.f34702RSAaYb, this.f34704puWeUzyhK.m33195YbLdHgwGPDjtfZsN(), i);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo33121qkFVOXoBRSAaY(ByteBuffer byteBuffer, int i) {
        zzct zzctVar = this.f34704puWeUzyhK;
        byteBuffer.asShortBuffer().put(this.f34703ixm, 0, zzctVar.m33198qkFVOXoBRSAaY() * i);
        byteBuffer.position(byteBuffer.position() + ((i + i) * zzctVar.m33198qkFVOXoBRSAaY()));
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final /* synthetic */ Object mo33122OXoBRSAaYbL() {
        return this.f34702RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo33123oBRSAaY() {
        this.f34707qkFVOXoBRSAaY = 0;
        this.f34708oBRSAaY = 0;
        this.f34706jtfZsNJMlC = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public final void mo33124jtfZsNJMl(int i) {
        this.f34701EcrQTnpuWeUzy = m33167RSAaYbLdHgwGP(this.f34701EcrQTnpuWeUzy, this.f34704puWeUzyhK.m33189lCixm(), i);
    }
}
