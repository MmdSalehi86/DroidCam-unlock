package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcq implements zzcr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float[] f34152EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float[] f34153RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public float[] f34154ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ zzct f34155puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float[] f34156zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public double f34157jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public double f34158qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public double f34159oBRSAaY;

    public zzcq(zzct zzctVar) {
        Objects.requireNonNull(zzctVar);
        this.f34155puWeUzyhK = zzctVar;
        this.f34156zyhKqkFVOX = new float[zzctVar.m33193puWeUzyhK()];
        this.f34152EcrQTnpuWeUzy = new float[zzctVar.m33193puWeUzyhK() * zzctVar.m33198qkFVOXoBRSAaY()];
        this.f34154ixm = new float[zzctVar.m33193puWeUzyhK() * zzctVar.m33198qkFVOXoBRSAaY()];
        this.f34153RSAaYb = new float[zzctVar.m33193puWeUzyhK() * zzctVar.m33198qkFVOXoBRSAaY()];
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    public final boolean zzc() {
        double d = this.f34159oBRSAaY;
        return d != 0.0d && this.f34155puWeUzyhK.m33196zyhKq() != 0 && this.f34157jtfZsNJMlC <= d * 3.0d && d + d > this.f34158qkFVOXoBRSAaY * 3.0d;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int mo33106EcrQTnpuWeUzy(int i, int i2, int i3) {
        return m33119zyhKq(this.f34152EcrQTnpuWeUzy, i, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ Object mo33107DjtfZs() {
        return this.f34154ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int mo33108RSAaYb(int i, int i2, int i3) {
        return m33119zyhKq(this.f34156zyhKqkFVOX, 0, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo33109fZsNJMl(int i, int i2) {
        int iM33198qkFVOXoBRSAaY;
        int i3 = 0;
        while (true) {
            zzct zzctVar = this.f34155puWeUzyhK;
            if (i3 >= zzctVar.m33193puWeUzyhK() / i2) {
                return;
            }
            double d = 0.0d;
            int i4 = 0;
            while (true) {
                iM33198qkFVOXoBRSAaY = zzctVar.m33198qkFVOXoBRSAaY() * i2;
                if (i4 < iM33198qkFVOXoBRSAaY) {
                    d += (double) this.f34152EcrQTnpuWeUzy[(zzctVar.m33198qkFVOXoBRSAaY() * i) + (iM33198qkFVOXoBRSAaY * i3) + i4];
                    i4++;
                }
            }
            this.f34156zyhKqkFVOX[i3] = (float) (d / ((double) iM33198qkFVOXoBRSAaY));
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void mo33110OXoBRS(int i) {
        this.f34154ixm = m33113RSAaYbLdHgwGP(this.f34154ixm, this.f34155puWeUzyhK.m33187fZsNJMl(), i);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo33111lCixm(int i, int i2, int i3, int i4, int i5) {
        float[] fArr = this.f34154ixm;
        float[] fArr2 = this.f34152EcrQTnpuWeUzy;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i4 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i3 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                fArr[i9] = ((fArr2[i7] * (i - i10)) + (fArr2[i8] * i10)) / i;
                i9 += i2;
                i7 += i2;
                i8 += i2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final /* synthetic */ Object mo33112lCixm() {
        return this.f34152EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final float[] m33113RSAaYbLdHgwGP(float[] fArr, int i, int i2) {
        zzct zzctVar = this.f34155puWeUzyhK;
        int length = fArr.length / zzctVar.m33198qkFVOXoBRSAaY();
        return i + i2 <= length ? fArr : Arrays.copyOf(fArr, (((length * 3) / 2) + i2) * zzctVar.m33198qkFVOXoBRSAaY());
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo33114qkFVOXoB(int i, int i2) {
        for (int i3 = 0; i3 < this.f34155puWeUzyhK.m33198qkFVOXoBRSAaY() * i2; i3++) {
            this.f34152EcrQTnpuWeUzy[i + i3] = 0.0f;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo33115ixm(int i, long j, long j2) {
        int i2 = 0;
        while (true) {
            zzct zzctVar = this.f34155puWeUzyhK;
            if (i2 >= zzctVar.m33198qkFVOXoBRSAaY()) {
                return;
            }
            float[] fArr = this.f34154ixm;
            int iM33198qkFVOXoBRSAaY = zzctVar.m33198qkFVOXoBRSAaY();
            int iM33187fZsNJMl = zzctVar.m33187fZsNJMl();
            float[] fArr2 = this.f34153RSAaYb;
            int iM33198qkFVOXoBRSAaY2 = (zzctVar.m33198qkFVOXoBRSAaY() * i) + i2;
            float f = fArr2[iM33198qkFVOXoBRSAaY2];
            float f2 = fArr2[iM33198qkFVOXoBRSAaY2 + zzctVar.m33198qkFVOXoBRSAaY()];
            long jM33191qkFVOXoB = ((long) zzctVar.m33191qkFVOXoB()) * j;
            long jM33185DjtfZs = ((long) zzctVar.m33185DjtfZs()) * j2;
            long jM33185DjtfZs2 = ((long) (zzctVar.m33185DjtfZs() + 1)) * j2;
            long j3 = jM33185DjtfZs2 - jM33191qkFVOXoB;
            long j4 = jM33185DjtfZs2 - jM33185DjtfZs;
            fArr[(iM33187fZsNJMl * iM33198qkFVOXoBRSAaY) + i2] = ((j3 * f) + ((j4 - j3) * f2)) / j4;
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo33116puWeUzyhK(ByteBuffer byteBuffer, int i) {
        zzct zzctVar = this.f34155puWeUzyhK;
        byteBuffer.asFloatBuffer().get(this.f34152EcrQTnpuWeUzy, zzctVar.m33189lCixm() * zzctVar.m33198qkFVOXoBRSAaY(), i / 4);
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int mo33117zyhKqkFVOX() {
        return 4;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo33118YbLdHgwGPDjtfZsN() {
        this.f34158qkFVOXoBRSAaY = this.f34159oBRSAaY;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m33119zyhKq(float[] fArr, int i, int i2, int i3) {
        int i4 = 255;
        int i5 = 0;
        double d = 0.0d;
        double d2 = 1.0d;
        int i6 = i2;
        while (true) {
            double d3 = i4;
            double d4 = i5;
            if (i6 > i3) {
                this.f34159oBRSAaY = d2 / d4;
                this.f34157jtfZsNJMlC = d / d3;
                return i5;
            }
            int i7 = 0;
            double dAbs = 0.0d;
            while (i7 < i6) {
                int iM33198qkFVOXoBRSAaY = this.f34155puWeUzyhK.m33198qkFVOXoBRSAaY() * i;
                dAbs += (double) Math.abs(fArr[iM33198qkFVOXoBRSAaY + i7] - fArr[(iM33198qkFVOXoBRSAaY + i6) + i7]);
                i7++;
                i4 = i4;
            }
            int i8 = i4;
            double d5 = d4 * dAbs;
            double d6 = i6;
            double d7 = d2 * d6;
            if (d5 < d7) {
                d2 = dAbs;
            }
            if (d5 < d7) {
                i5 = i6;
            }
            double d8 = d3 * dAbs;
            double d9 = d6 * d;
            if (d8 > d9) {
                d = dAbs;
            }
            i4 = d8 > d9 ? i6 : i8;
            i6++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo33120jtfZsNJMlC(int i) {
        this.f34153RSAaYb = m33113RSAaYbLdHgwGP(this.f34153RSAaYb, this.f34155puWeUzyhK.m33195YbLdHgwGPDjtfZsN(), i);
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo33121qkFVOXoBRSAaY(ByteBuffer byteBuffer, int i) {
        zzct zzctVar = this.f34155puWeUzyhK;
        byteBuffer.asFloatBuffer().put(this.f34154ixm, 0, zzctVar.m33198qkFVOXoBRSAaY() * i);
        byteBuffer.position(byteBuffer.position() + (i * 4 * zzctVar.m33198qkFVOXoBRSAaY()));
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final /* synthetic */ Object mo33122OXoBRSAaYbL() {
        return this.f34153RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo33123oBRSAaY() {
        this.f34158qkFVOXoBRSAaY = 0.0d;
        this.f34159oBRSAaY = 0.0d;
        this.f34157jtfZsNJMlC = 0.0d;
    }

    @Override // com.google.android.gms.internal.ads.zzcr
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final void mo33124jtfZsNJMl(int i) {
        this.f34152EcrQTnpuWeUzy = m33113RSAaYbLdHgwGP(this.f34152EcrQTnpuWeUzy, this.f34155puWeUzyhK.m33189lCixm(), i);
    }
}
