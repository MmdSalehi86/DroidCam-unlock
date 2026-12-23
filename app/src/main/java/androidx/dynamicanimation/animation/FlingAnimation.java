package androidx.dynamicanimation.animation;

/* JADX INFO: loaded from: classes.dex */
public final class FlingAnimation extends DynamicAnimation<FlingAnimation> {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final DragForce f5999RSAaY;

    public static final class DragForce implements Force {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f6000EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public float f6002zyhKqkFVOX = -4.2f;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final DynamicAnimation.MassState f6001ixm = new DynamicAnimation.MassState();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public DynamicAnimation.MassState m6027EcrQTnpuWeUzy(float f, float f2, long j) {
            this.f6001ixm.f5997EcrQTnpuWeUzy = (float) (((double) f2) * Math.exp((j / 1000.0f) * this.f6002zyhKqkFVOX));
            DynamicAnimation.MassState massState = this.f6001ixm;
            float f3 = massState.f5997EcrQTnpuWeUzy;
            float f4 = f + ((f3 - f2) / this.f6002zyhKqkFVOX);
            massState.f5998zyhKqkFVOX = f4;
            if (m6028zyhKqkFVOX(f4, f3)) {
                this.f6001ixm.f5997EcrQTnpuWeUzy = 0.0f;
            }
            return this.f6001ixm;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m6028zyhKqkFVOX(float f, float f2) {
            return Math.abs(f2) < this.f6000EcrQTnpuWeUzy;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m6026DjtfZs(float f, float f2) {
        return f >= this.f5994qkFVOXoBRSAaY || f <= this.f5990puWeUzyhK || this.f5999RSAaY.m6028zyhKqkFVOX(f, f2);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo5991YbLdHgwGPDjtfZsN(long j) {
        DynamicAnimation.MassState massStateM6027EcrQTnpuWeUzy = this.f5999RSAaY.m6027EcrQTnpuWeUzy(this.f5983EcrQTnpuWeUzy, this.f5991zyhKqkFVOX, j);
        float f = massStateM6027EcrQTnpuWeUzy.f5998zyhKqkFVOX;
        this.f5983EcrQTnpuWeUzy = f;
        float f2 = massStateM6027EcrQTnpuWeUzy.f5997EcrQTnpuWeUzy;
        this.f5991zyhKqkFVOX = f2;
        float f3 = this.f5990puWeUzyhK;
        if (f < f3) {
            this.f5983EcrQTnpuWeUzy = f3;
            return true;
        }
        float f4 = this.f5994qkFVOXoBRSAaY;
        if (f <= f4) {
            return m6026DjtfZs(f, f2);
        }
        this.f5983EcrQTnpuWeUzy = f4;
        return true;
    }
}
