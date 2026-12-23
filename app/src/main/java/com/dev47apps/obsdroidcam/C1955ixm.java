package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⱆñ㽙å㣻i㵑xᗺm㖔Ëⴎëᒙ㾽㦟ᮄსὭቆ㼫㚻㷢ᒡᨵ㰚ᅁ㭍㝸ⳣẳ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1955ixm implements CharSequence {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f22039EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final char[] f22040hKqkFVOX;

    public C1955ixm(char[] cArr) {
        N.m18278jtfZsNJMlC(cArr, "buffer");
        this.f22040hKqkFVOX = cArr;
        this.f22039EcrQTnpuWeUz = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return m24225zyhKqkFVOX(i);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return m24224ixm();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return Mk.m18208xm(this.f22040hKqkFVOX, i, Math.min(i2, length()));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final char[] m24222EcrQTnpuWeUzy() {
        return this.f22040hKqkFVOX;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m24223RSAaYb(int i) {
        this.f22039EcrQTnpuWeUz = i;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m24224ixm() {
        return this.f22039EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public char m24225zyhKqkFVOX(int i) {
        return this.f22040hKqkFVOX[i];
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m24226jtfZsNJMlC(int i) {
        m24223RSAaYb(Math.min(this.f22040hKqkFVOX.length, i));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String m24227oBRSAaY(int i, int i2) {
        return Mk.m18208xm(this.f22040hKqkFVOX, i, Math.min(i2, length()));
    }
}
