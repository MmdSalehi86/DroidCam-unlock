package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class zzud extends zzcp {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f44771DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f44772fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f44773lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f44774RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public byte[] f44775qkFVOXoB = zzfl.f39464EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f44776YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f44777zyhKq;

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo33001DjtfZs() {
        if (this.f44776YbLdHgwGPDjtfZsN) {
            int i = this.f44777zyhKq;
            if (i > 0) {
                this.f44774RSAaYbLdHgwGP += (long) (i / this.f32797EcrQTnpuWeUzy.f31998RSAaYb);
            }
            this.f44777zyhKq = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcp, com.google.android.gms.internal.ads.zzco
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final ByteBuffer mo32941RSAaYb() {
        int i;
        if (super.mo32947oBRSAaY() && (i = this.f44777zyhKq) > 0) {
            m33003lCixm(i).put(this.f44775qkFVOXoB, 0, this.f44777zyhKq).flip();
            this.f44777zyhKq = 0;
        }
        return super.mo32941RSAaYb();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m41014EcrQTnpuWeU() {
        this.f44774RSAaYbLdHgwGP = 0L;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m41015RSAaYbLdHgwGP(int i, int i2) {
        this.f44773lCixm = i;
        this.f44772fZsNJMl = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo33004qkFVOXoB(zzcm zzcmVar) {
        if (this.f44776YbLdHgwGPDjtfZsN) {
            this.f44776YbLdHgwGPDjtfZsN = false;
            int i = this.f44772fZsNJMl;
            int i2 = this.f32797EcrQTnpuWeUzy.f31998RSAaYb;
            this.f44775qkFVOXoB = new byte[i * i2];
            this.f44771DjtfZs = this.f44773lCixm * i2;
        }
        this.f44777zyhKq = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcp, com.google.android.gms.internal.ads.zzco
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32944zyhKqkFVOX(long j) {
        return Math.max(0L, j - zzfl.m35693YbLdHgwGPDjtfZsN(this.f44772fZsNJMl + this.f44773lCixm, this.f32797EcrQTnpuWeUzy.f32000zyhKqkFVOX));
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final zzcl mo33005YbLdHgwGPDjtfZsN(zzcl zzclVar) throws zzcn {
        if (!zzfl.m35673RSAaYb(zzclVar.f31999ixm)) {
            throw new zzcn("Unhandled input format:", zzclVar);
        }
        this.f44776YbLdHgwGPDjtfZsN = true;
        return (this.f44773lCixm == 0 && this.f44772fZsNJMl == 0) ? zzcl.f31996oBRSAaY : zzclVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcp
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo33006zyhKq() {
        this.f44775qkFVOXoB = zzfl.f39464EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzco
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32945jtfZsNJMlC(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.f44771DjtfZs);
        this.f44774RSAaYbLdHgwGP += (long) (iMin / this.f32797EcrQTnpuWeUzy.f31998RSAaYb);
        this.f44771DjtfZs -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f44771DjtfZs <= 0) {
            int i2 = i - iMin;
            int length = (this.f44777zyhKq + i2) - this.f44775qkFVOXoB.length;
            ByteBuffer byteBufferM33003lCixm = m33003lCixm(length);
            int i3 = this.f44777zyhKq;
            String str = zzfl.f39469zyhKqkFVOX;
            int iMax = Math.max(0, Math.min(length, i3));
            byteBufferM33003lCixm.put(this.f44775qkFVOXoB, 0, iMax);
            int iMax2 = Math.max(0, Math.min(length - iMax, i2));
            byteBuffer.limit(byteBuffer.position() + iMax2);
            byteBufferM33003lCixm.put(byteBuffer);
            byteBuffer.limit(iLimit);
            int i4 = i2 - iMax2;
            int i5 = this.f44777zyhKq - iMax;
            this.f44777zyhKq = i5;
            byte[] bArr = this.f44775qkFVOXoB;
            System.arraycopy(bArr, iMax, bArr, 0, i5);
            byteBuffer.get(this.f44775qkFVOXoB, this.f44777zyhKq, i4);
            this.f44777zyhKq += i4;
            byteBufferM33003lCixm.flip();
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final long m41016zyhKqkFVOX() {
        return this.f44774RSAaYbLdHgwGP;
    }

    @Override // com.google.android.gms.internal.ads.zzcp, com.google.android.gms.internal.ads.zzco
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final boolean mo32947oBRSAaY() {
        return super.mo32947oBRSAaY() && this.f44777zyhKq == 0;
    }
}
