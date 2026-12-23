package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzaqx implements zzafj {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f28185EcrQTnpuWeUzy = new zzet();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f28186ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfi f28187zyhKqkFVOX;

    public zzaqx(int i, zzfi zzfiVar, int i2) {
        this.f28186ixm = i;
        this.f28187zyhKqkFVOX = zzfiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo29344EcrQTnpuWeUzy() {
        byte[] bArr = zzfl.f39464EcrQTnpuWeUzy;
        int length = bArr.length;
        this.f28185EcrQTnpuWeUzy.m35149VOXoBRSAa(bArr, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzafi mo29345zyhKqkFVOX(zzafz zzafzVar, long j) {
        int iM30039zyhKqkFVOX;
        int iM30039zyhKqkFVOX2;
        long jMo29377zyhKq = zzafzVar.mo29377zyhKq();
        int iMin = (int) Math.min(112800L, zzafzVar.mo29365EcrQTnpuWeU() - jMo29377zyhKq);
        zzet zzetVar = this.f28185EcrQTnpuWeUzy;
        zzetVar.m35168EcrQTnpuWeUz(iMin);
        zzafzVar.mo29370YbLdHgwGPDjtfZsN(zzetVar.m35148EcrQTnpuWeU(), 0, iMin);
        int iM35183jtfZsNJMlC = zzetVar.m35183jtfZsNJMlC();
        long j2 = -1;
        long j3 = -9223372036854775807L;
        long j4 = -1;
        while (zzetVar.m35173LdHgwGPDjtfZsNJM() >= 188 && (iM30039zyhKqkFVOX2 = (iM30039zyhKqkFVOX = zzarj.m30039zyhKqkFVOX(zzetVar.m35148EcrQTnpuWeU(), zzetVar.m35140lCixm(), iM35183jtfZsNJMlC)) + 188) <= iM35183jtfZsNJMlC) {
            long jM30038EcrQTnpuWeUzy = zzarj.m30038EcrQTnpuWeUzy(zzetVar, iM30039zyhKqkFVOX, this.f28186ixm);
            if (jM30038EcrQTnpuWeUzy != -9223372036854775807L) {
                long jM35556oBRSAaY = this.f28187zyhKqkFVOX.m35556oBRSAaY(jM30038EcrQTnpuWeUzy);
                if (jM35556oBRSAaY > j) {
                    return j3 == -9223372036854775807L ? zzafi.m29340zyhKqkFVOX(jM35556oBRSAaY, jMo29377zyhKq) : zzafi.m29339ixm(jMo29377zyhKq + j4);
                }
                j4 = iM30039zyhKqkFVOX;
                if (100000 + jM35556oBRSAaY > j) {
                    return zzafi.m29339ixm(jMo29377zyhKq + j4);
                }
                j3 = jM35556oBRSAaY;
            }
            zzetVar.m35156ZsNJMlCixm(iM30039zyhKqkFVOX2);
            j2 = iM30039zyhKqkFVOX2;
        }
        return j3 != -9223372036854775807L ? zzafi.m29338EcrQTnpuWeUzy(j3, jMo29377zyhKq + j2) : zzafi.f26659RSAaYb;
    }
}
