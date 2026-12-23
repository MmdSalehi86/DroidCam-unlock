package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0663gb implements InterfaceC0364Yd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public volatile InterfaceC0364Yd f19053EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public InterfaceC1834Cixm f19054zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final InterfaceC1834Cixm f19052ixm = new InterfaceC1834Cixm() { // from class: com.dev47apps.obsdroidcam.eb
        @Override // com.dev47apps.obsdroidcam.InterfaceC1834Cixm
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void mo20129zyhKqkFVOX(InterfaceC0364Yd interfaceC0364Yd) {
            C0663gb.m20349EcrQTnpuWeUzy(interfaceC0364Yd);
        }
    };

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final InterfaceC0364Yd f19051RSAaYb = new InterfaceC0364Yd() { // from class: com.dev47apps.obsdroidcam.fb
        @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
        public final Object get() {
            return C0663gb.m20351zyhKqkFVOX();
        }
    };

    public C0663gb(InterfaceC1834Cixm interfaceC1834Cixm, InterfaceC0364Yd interfaceC0364Yd) {
        this.f19054zyhKqkFVOX = interfaceC1834Cixm;
        this.f19053EcrQTnpuWeUzy = interfaceC0364Yd;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ void m20349EcrQTnpuWeUzy(InterfaceC0364Yd interfaceC0364Yd) {
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static C0663gb m20350ixm() {
        return new C0663gb(f19052ixm, f19051RSAaYb);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ Object m20351zyhKqkFVOX() {
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
    public Object get() {
        return this.f19053EcrQTnpuWeUzy.get();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m20352RSAaYb(InterfaceC0364Yd interfaceC0364Yd) {
        InterfaceC1834Cixm interfaceC1834Cixm;
        if (this.f19053EcrQTnpuWeUzy != f19051RSAaYb) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC1834Cixm = this.f19054zyhKqkFVOX;
            this.f19054zyhKqkFVOX = null;
            this.f19053EcrQTnpuWeUzy = interfaceC0364Yd;
        }
        interfaceC1834Cixm.mo20129zyhKqkFVOX(interfaceC0364Yd);
    }
}
