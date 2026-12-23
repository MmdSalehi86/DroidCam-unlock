package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㑨s㼘N㕥JᨂÀ㚾ð㞌M㽖é㚬ú㻭l㾤þነùᬫòᓄÿᨊC㔲µᡕñ㠱å㐆iᮎxᄹmᵛË㺓ëኛᢈᡨᧀ㹅㱲㨵Ἑ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2078sNJMlCixm extends AbstractC2489Cixm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object f22467EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final EnumC0888ld f22468ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Integer f22469zyhKqkFVOX;

    public C2078sNJMlCixm(Integer num, Object obj, EnumC0888ld enumC0888ld) {
        this.f22469zyhKqkFVOX = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f22467EcrQTnpuWeUzy = obj;
        if (enumC0888ld == null) {
            throw new NullPointerException("Null priority");
        }
        this.f22468ixm = enumC0888ld;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2489Cixm) {
            AbstractC2489Cixm abstractC2489Cixm = (AbstractC2489Cixm) obj;
            Integer num = this.f22469zyhKqkFVOX;
            if (num != null ? num.equals(abstractC2489Cixm.mo24700zyhKqkFVOX()) : abstractC2489Cixm.mo24700zyhKqkFVOX() == null) {
                if (this.f22467EcrQTnpuWeUzy.equals(abstractC2489Cixm.mo24698EcrQTnpuWeUzy()) && this.f22468ixm.equals(abstractC2489Cixm.mo24699ixm())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f22469zyhKqkFVOX;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f22467EcrQTnpuWeUzy.hashCode()) * 1000003) ^ this.f22468ixm.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f22469zyhKqkFVOX + ", payload=" + this.f22467EcrQTnpuWeUzy + ", priority=" + this.f22468ixm + "}";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2489Cixm
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Object mo24698EcrQTnpuWeUzy() {
        return this.f22467EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2489Cixm
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public EnumC0888ld mo24699ixm() {
        return this.f22468ixm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2489Cixm
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Integer mo24700zyhKqkFVOX() {
        return this.f22469zyhKqkFVOX;
    }
}
