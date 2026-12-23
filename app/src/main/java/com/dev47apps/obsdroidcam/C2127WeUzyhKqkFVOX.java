package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㖫W㳳õᣚeᓧU㖥È㸕ÉᐺÚ㶜z㒂ûᔢy㱝Å㯟ÃᚋÄㆆï㩙Ýᑃh㞴ô㐂KⳋÏᲑÂ㴤q㐻Í㪂kㅠFᄮVぼçⱅOᛏÕጷØảXႎÞ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2127WeUzyhKqkFVOX extends AbstractC0493ck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f22605EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f22606ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f22607zyhKqkFVOX;

    public C2127WeUzyhKqkFVOX(long j, long j2, long j3) {
        this.f22607zyhKqkFVOX = j;
        this.f22605EcrQTnpuWeUzy = j2;
        this.f22606ixm = j3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0493ck) {
            AbstractC0493ck abstractC0493ck = (AbstractC0493ck) obj;
            if (this.f22607zyhKqkFVOX == abstractC0493ck.mo19770ixm() && this.f22605EcrQTnpuWeUzy == abstractC0493ck.mo19768EcrQTnpuWeUzy() && this.f22606ixm == abstractC0493ck.mo19769RSAaYb()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f22607zyhKqkFVOX;
        long j2 = this.f22605EcrQTnpuWeUzy;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f22606ixm;
        return i ^ ((int) ((j3 >>> 32) ^ j3));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f22607zyhKqkFVOX + ", elapsedRealtime=" + this.f22605EcrQTnpuWeUzy + ", uptimeMillis=" + this.f22606ixm + "}";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0493ck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo19768EcrQTnpuWeUzy() {
        return this.f22605EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0493ck
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public long mo19769RSAaYb() {
        return this.f22606ixm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0493ck
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public long mo19770ixm() {
        return this.f22607zyhKqkFVOX;
    }
}
