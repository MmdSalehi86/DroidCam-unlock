package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᇙXᮌÞἁöⰅÒ㫯ä㘳oⴕBᚘíᓘü㙆Î㨪Ô㖫ý㳳RᣚSᓧA㖥Ñ㸕aᐺê㶜ã㒂æᔢY㱝Ð㯟bᚋÓㆆL㩙dᑃH㞴ì㐂gⳋwᲑá, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class XoBRSAaYbLdHgw extends AbstractC0485cc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AbstractC0585en f20607EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final AbstractC2131XoBRSA f20608ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f20609zyhKqkFVOX;

    public XoBRSAaYbLdHgw(long j, AbstractC0585en abstractC0585en, AbstractC2131XoBRSA abstractC2131XoBRSA) {
        this.f20609zyhKqkFVOX = j;
        if (abstractC0585en == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f20607EcrQTnpuWeUzy = abstractC0585en;
        if (abstractC2131XoBRSA == null) {
            throw new NullPointerException("Null event");
        }
        this.f20608ixm = abstractC2131XoBRSA;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0485cc) {
            AbstractC0485cc abstractC0485cc = (AbstractC0485cc) obj;
            if (this.f20609zyhKqkFVOX == abstractC0485cc.mo19752ixm() && this.f20607EcrQTnpuWeUzy.equals(abstractC0485cc.mo19751RSAaYb()) && this.f20608ixm.equals(abstractC0485cc.mo19750EcrQTnpuWeUzy())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f20609zyhKqkFVOX;
        return ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f20607EcrQTnpuWeUzy.hashCode()) * 1000003) ^ this.f20608ixm.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f20609zyhKqkFVOX + ", transportContext=" + this.f20607EcrQTnpuWeUzy + ", event=" + this.f20608ixm + "}";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0485cc
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public AbstractC2131XoBRSA mo19750EcrQTnpuWeUzy() {
        return this.f20608ixm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0485cc
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public AbstractC0585en mo19751RSAaYb() {
        return this.f20607EcrQTnpuWeUzy;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0485cc
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public long mo19752ixm() {
        return this.f20609zyhKqkFVOX;
    }
}
