package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzamp implements zzamv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzagk f27503EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzagl f27506zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f27505ixm = -1;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f27504RSAaYb = -1;

    public zzamp(zzagl zzaglVar, zzagk zzagkVar) {
        this.f27506zyhKqkFVOX = zzaglVar;
        this.f27503EcrQTnpuWeUzy = zzagkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzamv
    public final zzahb zzc() {
        zzgtj.m37382lCixm(this.f27505ixm != -1);
        return new zzagj(this.f27506zyhKqkFVOX, this.f27505ixm);
    }

    @Override // com.google.android.gms.internal.ads.zzamv
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo29734EcrQTnpuWeUzy(long j) {
        long[] jArr = this.f27503EcrQTnpuWeUzy.f26727zyhKqkFVOX;
        this.f27504RSAaYb = jArr[zzfl.m35677OXoBRS(jArr, j, true, true)];
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29740zyhKqkFVOX(long j) {
        this.f27505ixm = j;
    }

    @Override // com.google.android.gms.internal.ads.zzamv
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final long mo29738qkFVOXoBRSAaY(zzafz zzafzVar) {
        long j = this.f27504RSAaYb;
        if (j < 0) {
            return -1L;
        }
        this.f27504RSAaYb = -1L;
        return -(j + 2);
    }
}
