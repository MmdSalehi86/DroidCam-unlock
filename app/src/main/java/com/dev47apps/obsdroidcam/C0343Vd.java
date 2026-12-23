package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Vd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0343Vd implements Op {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final C0321Sd f18048RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public C2014qkFVOXoB f18049ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f18050zyhKqkFVOX = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f18047EcrQTnpuWeUzy = false;

    public C0343Vd(C0321Sd c0321Sd) {
        this.f18048RSAaYb = c0321Sd;
    }

    @Override // com.dev47apps.obsdroidcam.Op
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Op mo18386EcrQTnpuWeUzy(String str) {
        m19226zyhKqkFVOX();
        this.f18048RSAaYb.m18796jtfZsNJMlC(this.f18049ixm, str, this.f18047EcrQTnpuWeUzy);
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m19225RSAaYb(C2014qkFVOXoB c2014qkFVOXoB, boolean z) {
        this.f18050zyhKqkFVOX = false;
        this.f18049ixm = c2014qkFVOXoB;
        this.f18047EcrQTnpuWeUzy = z;
    }

    @Override // com.dev47apps.obsdroidcam.Op
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Op mo18387ixm(boolean z) {
        m19226zyhKqkFVOX();
        this.f18048RSAaYb.m18794YbLdHgwGPDjtfZsN(this.f18049ixm, z, this.f18047EcrQTnpuWeUzy);
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m19226zyhKqkFVOX() {
        if (this.f18050zyhKqkFVOX) {
            throw new tfZsNJ("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f18050zyhKqkFVOX = true;
    }
}
