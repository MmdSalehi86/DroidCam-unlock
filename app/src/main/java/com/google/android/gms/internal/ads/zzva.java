package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class zzva extends zziv {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f44874fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f44875lCixm;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f44876YbLdHgwGPDjtfZsN;

    public zzva() {
        super(2, 0);
        this.f44876YbLdHgwGPDjtfZsN = 32;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int m41079EcrQTnpuWeU() {
        return this.f44874fZsNJMl;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final long m41080RSAaYbLdHgwGP() {
        return this.f44875lCixm;
    }

    @Override // com.google.android.gms.internal.ads.zziv, com.google.android.gms.internal.ads.zziq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo40078zyhKqkFVOX() {
        super.mo40078zyhKqkFVOX();
        this.f44874fZsNJMl = 0;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m41081zyhKq(int i) {
        this.f44876YbLdHgwGPDjtfZsN = i;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m41082OXoBRSAaYbL(zziv zzivVar) {
        ByteBuffer byteBuffer;
        zzgtj.m37387zyhKqkFVOX(!zzivVar.m40075lCixm(1073741824));
        zzgtj.m37387zyhKqkFVOX(!zzivVar.m40075lCixm(268435456));
        zzgtj.m37387zyhKqkFVOX(!zzivVar.m40075lCixm(4));
        if (m41083zyhKqkFVOX()) {
            if (this.f44874fZsNJMl >= this.f44876YbLdHgwGPDjtfZsN) {
                return false;
            }
            ByteBuffer byteBuffer2 = zzivVar.f43743RSAaYb;
            if (byteBuffer2 != null && (byteBuffer = this.f43743RSAaYb) != null && byteBuffer.position() + byteBuffer2.remaining() > 3072000) {
                return false;
            }
        }
        int i = this.f44874fZsNJMl;
        this.f44874fZsNJMl = i + 1;
        if (i == 0) {
            this.f43746jtfZsNJMlC = zzivVar.f43746jtfZsNJMlC;
            if (zzivVar.m40075lCixm(1)) {
                m40080qkFVOXoBRSAaY(1);
            }
        }
        ByteBuffer byteBuffer3 = zzivVar.f43743RSAaYb;
        if (byteBuffer3 != null) {
            m40087fZsNJMl(byteBuffer3.remaining());
            this.f43743RSAaYb.put(byteBuffer3);
        }
        this.f44875lCixm = zzivVar.f43746jtfZsNJMlC;
        return true;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m41083zyhKqkFVOX() {
        return this.f44874fZsNJMl > 0;
    }
}
