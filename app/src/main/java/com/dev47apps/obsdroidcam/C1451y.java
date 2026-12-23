package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1451y extends C1361w {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final zyhKqkFVOX f20321LdHgwGPDjtfZsNJM = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final C1451y f20322jtfZsNJMlC = new C1451y(1, 0);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.y$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C1451y m21921zyhKqkFVOX() {
            return C1451y.f20322jtfZsNJMlC;
        }

        public zyhKqkFVOX() {
        }
    }

    public C1451y(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // com.dev47apps.obsdroidcam.C1361w
    public boolean equals(Object obj) {
        if (!(obj instanceof C1451y)) {
            return false;
        }
        if (isEmpty() && ((C1451y) obj).isEmpty()) {
            return true;
        }
        C1451y c1451y = (C1451y) obj;
        return m21695ixm() == c1451y.m21695ixm() && m21694RSAaYb() == c1451y.m21694RSAaYb();
    }

    @Override // com.dev47apps.obsdroidcam.C1361w
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m21695ixm() * 31) + m21694RSAaYb();
    }

    @Override // com.dev47apps.obsdroidcam.C1361w
    public boolean isEmpty() {
        return m21695ixm() > m21694RSAaYb();
    }

    @Override // com.dev47apps.obsdroidcam.C1361w
    public String toString() {
        return m21695ixm() + ".." + m21694RSAaYb();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public Integer m21918EcrQTnpuWeU() {
        return Integer.valueOf(m21695ixm());
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public Integer m21919RSAaYbLdHgwGP() {
        return Integer.valueOf(m21694RSAaYb());
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m21920zyhKq(int i) {
        return m21695ixm() <= i && i <= m21694RSAaYb();
    }
}
