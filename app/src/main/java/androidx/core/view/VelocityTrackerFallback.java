package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
class VelocityTrackerFallback {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float[] f5389zyhKqkFVOX = new float[20];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long[] f5386EcrQTnpuWeUzy = new long[20];

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public float f5388ixm = 0.0f;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f5387RSAaYb = 0;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f5390oBRSAaY = 0;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static float m4921jtfZsNJMlC(float f) {
        return (f < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f) * 2.0f));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m4922EcrQTnpuWeUzy() {
        this.f5387RSAaYb = 0;
        this.f5388ixm = 0.0f;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float m4923RSAaYb(int i) {
        if (i != 26) {
            return 0.0f;
        }
        return this.f5388ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m4924ixm(int i, float f) {
        float fM4926oBRSAaY = m4926oBRSAaY() * i;
        this.f5388ixm = fM4926oBRSAaY;
        if (fM4926oBRSAaY < (-Math.abs(f))) {
            this.f5388ixm = -Math.abs(f);
        } else if (this.f5388ixm > Math.abs(f)) {
            this.f5388ixm = Math.abs(f);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m4925zyhKqkFVOX(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f5387RSAaYb != 0 && eventTime - this.f5386EcrQTnpuWeUzy[this.f5390oBRSAaY] > 40) {
            m4922EcrQTnpuWeUzy();
        }
        int i = (this.f5390oBRSAaY + 1) % 20;
        this.f5390oBRSAaY = i;
        int i2 = this.f5387RSAaYb;
        if (i2 != 20) {
            this.f5387RSAaYb = i2 + 1;
        }
        this.f5389zyhKqkFVOX[i] = motionEvent.getAxisValue(26);
        this.f5386EcrQTnpuWeUzy[this.f5390oBRSAaY] = eventTime;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final float m4926oBRSAaY() {
        long[] jArr;
        long j;
        int i = this.f5387RSAaYb;
        if (i < 2) {
            return 0.0f;
        }
        int i2 = this.f5390oBRSAaY;
        int i3 = ((i2 + 20) - (i - 1)) % 20;
        long j2 = this.f5386EcrQTnpuWeUzy[i2];
        while (true) {
            jArr = this.f5386EcrQTnpuWeUzy;
            j = jArr[i3];
            if (j2 - j <= 100) {
                break;
            }
            this.f5387RSAaYb--;
            i3 = (i3 + 1) % 20;
        }
        int i4 = this.f5387RSAaYb;
        if (i4 < 2) {
            return 0.0f;
        }
        if (i4 == 2) {
            int i5 = (i3 + 1) % 20;
            long j3 = jArr[i5];
            if (j == j3) {
                return 0.0f;
            }
            return this.f5389zyhKqkFVOX[i5] / (j3 - j);
        }
        float fAbs = 0.0f;
        int i6 = 0;
        for (int i7 = 0; i7 < this.f5387RSAaYb - 1; i7++) {
            int i8 = i7 + i3;
            long[] jArr2 = this.f5386EcrQTnpuWeUzy;
            long j4 = jArr2[i8 % 20];
            int i9 = (i8 + 1) % 20;
            if (jArr2[i9] != j4) {
                i6++;
                float fM4921jtfZsNJMlC = m4921jtfZsNJMlC(fAbs);
                float f = this.f5389zyhKqkFVOX[i9] / (this.f5386EcrQTnpuWeUzy[i9] - j4);
                fAbs += (f - fM4921jtfZsNJMlC) * Math.abs(f);
                if (i6 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return m4921jtfZsNJMlC(fAbs);
    }
}
