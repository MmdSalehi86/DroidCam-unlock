package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.internal.Buffer;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzafp implements zzafz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzj f26681EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f26682RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f26683ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f26685jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f26686qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public byte[] f26687oBRSAaY = new byte[65536];

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f26684zyhKqkFVOX = new byte[Buffer.SEGMENTING_THRESHOLD];

    static {
        zzal.m29601EcrQTnpuWeUzy("media3.extractor");
    }

    public zzafp(zzj zzjVar, long j, long j2) {
        this.f26681EcrQTnpuWeUzy = zzjVar;
        this.f26682RSAaYb = j;
        this.f26683ixm = j2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m29361DjtfZs(int i) {
        if (i != -1) {
            this.f26682RSAaYb += (long) i;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m29362RSAaYb(int i) {
        int i2 = this.f26685jtfZsNJMlC + i;
        int length = this.f26687oBRSAaY.length;
        if (i2 > length) {
            String str = zzfl.f39469zyhKqkFVOX;
            this.f26687oBRSAaY = Arrays.copyOf(this.f26687oBRSAaY, Math.max(65536 + i2, Math.min(length + length, i2 + 524288)));
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m29363fZsNJMl(int i) {
        int i2 = this.f26686qkFVOXoBRSAaY - i;
        this.f26686qkFVOXoBRSAaY = i2;
        this.f26685jtfZsNJMlC = 0;
        byte[] bArr = this.f26687oBRSAaY;
        byte[] bArr2 = i2 < bArr.length + (-524288) ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f26687oBRSAaY = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final int mo29364xb13f1487(int i) throws EOFException, InterruptedIOException {
        int iM29379oBRSAaY = m29379oBRSAaY(1);
        if (iM29379oBRSAaY == 0) {
            iM29379oBRSAaY = m29375YbLdHgwGPDjtfZsN(this.f26684zyhKqkFVOX, 0, Math.min(1, Buffer.SEGMENTING_THRESHOLD), 0, true);
        }
        m29361DjtfZs(iM29379oBRSAaY);
        return iM29379oBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final long mo29365EcrQTnpuWeU() {
        return this.f26683ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void mo29366OXoBRS(int i) throws EOFException, InterruptedIOException {
        m29373ixm(i, false);
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo29367lCixm() {
        this.f26685jtfZsNJMlC = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean mo29368zyhKq(int i, boolean z) throws EOFException, InterruptedIOException {
        int iM29379oBRSAaY = m29379oBRSAaY(i);
        while (iM29379oBRSAaY < i && iM29379oBRSAaY != -1) {
            iM29379oBRSAaY = m29375YbLdHgwGPDjtfZsN(this.f26684zyhKqkFVOX, -iM29379oBRSAaY, Math.min(i, iM29379oBRSAaY + Buffer.SEGMENTING_THRESHOLD), iM29379oBRSAaY, z);
        }
        m29361DjtfZs(iM29379oBRSAaY);
        return iM29379oBRSAaY != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final int mo29369x6428a58a(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        zzafp zzafpVar;
        int iMin;
        m29362RSAaYb(i2);
        int i3 = this.f26686qkFVOXoBRSAaY;
        int i4 = this.f26685jtfZsNJMlC;
        int i5 = i3 - i4;
        if (i5 == 0) {
            zzafpVar = this;
            iMin = zzafpVar.m29375YbLdHgwGPDjtfZsN(this.f26687oBRSAaY, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            zzafpVar.f26686qkFVOXoBRSAaY += iMin;
        } else {
            zzafpVar = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(zzafpVar.f26687oBRSAaY, zzafpVar.f26685jtfZsNJMlC, bArr, i, iMin);
        zzafpVar.f26685jtfZsNJMlC += iMin;
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void mo29370YbLdHgwGPDjtfZsN(byte[] bArr, int i, int i2) {
        mo29376ixm(bArr, i, i2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final long mo29371qkFVOXoB() {
        return this.f26682RSAaYb + ((long) this.f26685jtfZsNJMlC);
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void mo29372sNJMlCixm(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        mo29381Cixm(bArr, i, i2, false);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m29373ixm(int i, boolean z) throws EOFException, InterruptedIOException {
        m29362RSAaYb(i);
        int iM29375YbLdHgwGPDjtfZsN = this.f26686qkFVOXoBRSAaY - this.f26685jtfZsNJMlC;
        while (iM29375YbLdHgwGPDjtfZsN < i) {
            int i2 = i;
            boolean z2 = z;
            iM29375YbLdHgwGPDjtfZsN = m29375YbLdHgwGPDjtfZsN(this.f26687oBRSAaY, this.f26685jtfZsNJMlC, i2, iM29375YbLdHgwGPDjtfZsN, z2);
            if (iM29375YbLdHgwGPDjtfZsN == -1) {
                return false;
            }
            this.f26686qkFVOXoBRSAaY = this.f26685jtfZsNJMlC + iM29375YbLdHgwGPDjtfZsN;
            i = i2;
            z = z2;
        }
        this.f26685jtfZsNJMlC += i;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void mo29374EcrQTnpuWeUz(int i) throws EOFException, InterruptedIOException {
        mo29368zyhKq(i, false);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int m29375YbLdHgwGPDjtfZsN(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iMo29380VOXoBRSAaYb = this.f26681EcrQTnpuWeUzy.mo29380VOXoBRSAaYb(bArr, i + i3, i2 - i3);
        if (iMo29380VOXoBRSAaYb != -1) {
            return i3 + iMo29380VOXoBRSAaYb;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final boolean mo29376ixm(byte[] bArr, int i, int i2, boolean z) {
        if (!m29373ixm(i2, z)) {
            return false;
        }
        System.arraycopy(this.f26687oBRSAaY, this.f26685jtfZsNJMlC - i2, bArr, i, i2);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final long mo29377zyhKq() {
        return this.f26682RSAaYb;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m29378jtfZsNJMlC(byte[] bArr, int i, int i2) {
        int i3 = this.f26686qkFVOXoBRSAaY;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.f26687oBRSAaY, 0, bArr, i, iMin);
        m29363fZsNJMl(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m29379oBRSAaY(int i) {
        int iMin = Math.min(this.f26686qkFVOXoBRSAaY, i);
        m29363fZsNJMl(iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzafz, com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        int iM29378jtfZsNJMlC = m29378jtfZsNJMlC(bArr, i, i2);
        if (iM29378jtfZsNJMlC == 0) {
            iM29378jtfZsNJMlC = m29375YbLdHgwGPDjtfZsN(bArr, i, i2, 0, true);
        }
        m29361DjtfZs(iM29378jtfZsNJMlC);
        return iM29378jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final boolean mo29381Cixm(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iM29378jtfZsNJMlC = m29378jtfZsNJMlC(bArr, i, i2);
        while (iM29378jtfZsNJMlC < i2 && iM29378jtfZsNJMlC != -1) {
            iM29378jtfZsNJMlC = m29375YbLdHgwGPDjtfZsN(bArr, i, i2, iM29378jtfZsNJMlC, z);
        }
        m29361DjtfZs(iM29378jtfZsNJMlC);
        return iM29378jtfZsNJMlC != -1;
    }
}
