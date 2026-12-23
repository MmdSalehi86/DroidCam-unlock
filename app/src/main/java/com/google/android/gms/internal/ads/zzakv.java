package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzakv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f27243EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzakr f27244RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f27245ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzagv f27246zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f27247jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long[] f27248qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f27249oBRSAaY;

    public zzakv(zzagv zzagvVar, long j, long j2, long[] jArr, zzakr zzakrVar, int i, int i2) {
        this.f27246zyhKqkFVOX = new zzagv(zzagvVar);
        this.f27243EcrQTnpuWeUzy = j;
        this.f27245ixm = j2;
        this.f27248qkFVOXoBRSAaY = jArr;
        this.f27244RSAaYb = zzakrVar;
        this.f27249oBRSAaY = i;
        this.f27247jtfZsNJMlC = i2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzakv m29594zyhKqkFVOX(zzagv zzagvVar, zzet zzetVar) {
        long[] jArr;
        int i;
        int i2;
        int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
        int iM35170puWeUzyhK = (iM35138EcrQTnpuWeUzy & 1) != 0 ? zzetVar.m35170puWeUzyhK() : -1;
        long jM35185tfZsNJMlCixm = (iM35138EcrQTnpuWeUzy & 2) != 0 ? zzetVar.m35185tfZsNJMlCixm() : -1L;
        zzakr zzakrVarM29592EcrQTnpuWeUzy = null;
        if ((iM35138EcrQTnpuWeUzy & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i3 = 0; i3 < 100; i3++) {
                jArr2[i3] = zzetVar.m35147zyhKq();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iM35138EcrQTnpuWeUzy & 8) != 0) {
            zzetVar.m35152XoBRSAaYbLdHgw(4);
        }
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() >= 24) {
            zzetVar.m35152XoBRSAaYbLdHgw(11);
            zzakrVarM29592EcrQTnpuWeUzy = zzakr.m29592EcrQTnpuWeUzy(Float.intBitsToFloat(zzetVar.m35138EcrQTnpuWeUzy()), zzetVar.m35161YbLdHgwGPDjtfZsN(), zzetVar.m35161YbLdHgwGPDjtfZsN());
            zzetVar.m35152XoBRSAaYbLdHgw(2);
            int iM35184Cixm = zzetVar.m35184Cixm();
            i2 = iM35184Cixm & 4095;
            i = iM35184Cixm >> 12;
        } else {
            i = -1;
            i2 = -1;
        }
        return new zzakv(zzagvVar, iM35170puWeUzyhK, jM35185tfZsNJMlCixm, jArr, zzakrVarM29592EcrQTnpuWeUzy, i, i2);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long m29595EcrQTnpuWeUzy() {
        long j = this.f27243EcrQTnpuWeUzy;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        zzagv zzagvVar = this.f27246zyhKqkFVOX;
        return zzfl.m35693YbLdHgwGPDjtfZsN((j * ((long) zzagvVar.f26772qkFVOXoBRSAaY)) - 1, zzagvVar.f26768RSAaYb);
    }
}
