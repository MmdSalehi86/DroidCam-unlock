package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzagv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f26767EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f26768RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f26769ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f26770zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f26771jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f26772qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f26773oBRSAaY;

    public zzagv() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m29442zyhKqkFVOX(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (!zzagw.m29444DjtfZs(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        int i6 = i4 - 1;
        this.f26770zyhKqkFVOX = i2;
        this.f26767EcrQTnpuWeUzy = zzagw.f26777zyhKqkFVOX[3 - i3];
        int i7 = zzagw.f26774EcrQTnpuWeUzy[i5];
        this.f26768RSAaYb = i7;
        if (i2 == 2) {
            i7 /= 2;
            this.f26768RSAaYb = i7;
        } else if (i2 == 0) {
            i7 /= 4;
            this.f26768RSAaYb = i7;
        }
        int i8 = (i >>> 9) & 1;
        this.f26772qkFVOXoBRSAaY = zzagw.m29448qkFVOXoB(i2, i3);
        if (i3 == 3) {
            int i9 = i2 == 3 ? zzagw.f26776ixm[i6] : zzagw.f26775RSAaYb[i6];
            this.f26771jtfZsNJMlC = i9;
            this.f26769ixm = (((i9 * 12) / i7) + i8) * 4;
        } else {
            if (i2 == 3) {
                int i10 = i3 == 2 ? zzagw.f26780oBRSAaY[i6] : zzagw.f26778jtfZsNJMlC[i6];
                this.f26771jtfZsNJMlC = i10;
                this.f26769ixm = ((i10 * 144) / i7) + i8;
            } else {
                int i11 = zzagw.f26779qkFVOXoBRSAaY[i6];
                this.f26771jtfZsNJMlC = i11;
                this.f26769ixm = (((i3 == 1 ? 72 : 144) * i11) / i7) + i8;
            }
        }
        this.f26773oBRSAaY = ((i >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }

    public zzagv(zzagv zzagvVar) {
        this.f26770zyhKqkFVOX = zzagvVar.f26770zyhKqkFVOX;
        this.f26767EcrQTnpuWeUzy = zzagvVar.f26767EcrQTnpuWeUzy;
        this.f26769ixm = zzagvVar.f26769ixm;
        this.f26768RSAaYb = zzagvVar.f26768RSAaYb;
        this.f26773oBRSAaY = zzagvVar.f26773oBRSAaY;
        this.f26771jtfZsNJMlC = zzagvVar.f26771jtfZsNJMlC;
        this.f26772qkFVOXoBRSAaY = zzagvVar.f26772qkFVOXoBRSAaY;
    }
}
