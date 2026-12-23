package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f26805EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f26806RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f26807ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f26808zyhKqkFVOX = new byte[10];

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f26809jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f26810qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f26811oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m29457EcrQTnpuWeUzy(zzafz zzafzVar) {
        if (this.f26805EcrQTnpuWeUzy) {
            return;
        }
        byte[] bArr = this.f26808zyhKqkFVOX;
        zzafzVar.mo29370YbLdHgwGPDjtfZsN(bArr, 0, 10);
        zzafzVar.mo29367lCixm();
        int[] iArr = zzaey.f26609zyhKqkFVOX;
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            this.f26805EcrQTnpuWeUzy = true;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m29458RSAaYb(zzahk zzahkVar, zzahj zzahjVar) {
        if (this.f26807ixm > 0) {
            zzahkVar.mo29393oBRSAaY(this.f26806RSAaYb, this.f26811oBRSAaY, this.f26809jtfZsNJMlC, this.f26810qkFVOXoBRSAaY, zzahjVar);
            this.f26807ixm = 0;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m29459ixm(zzahk zzahkVar, long j, int i, int i2, int i3, zzahj zzahjVar) {
        zzgtj.m37380fZsNJMl(this.f26810qkFVOXoBRSAaY <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f26805EcrQTnpuWeUzy) {
            int i4 = this.f26807ixm;
            int i5 = i4 + 1;
            this.f26807ixm = i5;
            if (i4 == 0) {
                this.f26806RSAaYb = j;
                this.f26811oBRSAaY = i;
                this.f26809jtfZsNJMlC = 0;
            }
            this.f26809jtfZsNJMlC += i2;
            this.f26810qkFVOXoBRSAaY = i3;
            if (i5 >= 16) {
                m29458RSAaYb(zzahkVar, zzahjVar);
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29460zyhKqkFVOX() {
        this.f26805EcrQTnpuWeUzy = false;
        this.f26807ixm = 0;
    }
}
