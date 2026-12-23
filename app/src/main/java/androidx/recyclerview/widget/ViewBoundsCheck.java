package androidx.recyclerview.widget;

import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
class ViewBoundsCheck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public BoundFlags f14498EcrQTnpuWeUzy = new BoundFlags();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Callback f14499zyhKqkFVOX;

    public static class BoundFlags {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f14500EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f14501RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f14502ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f14503zyhKqkFVOX = 0;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f14504oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m14737EcrQTnpuWeUzy() {
            int i = this.f14503zyhKqkFVOX;
            if ((i & 7) != 0 && (i & m14739ixm(this.f14501RSAaYb, this.f14500EcrQTnpuWeUzy)) == 0) {
                return false;
            }
            int i2 = this.f14503zyhKqkFVOX;
            if ((i2 & 112) != 0 && (i2 & (m14739ixm(this.f14501RSAaYb, this.f14502ixm) << 4)) == 0) {
                return false;
            }
            int i3 = this.f14503zyhKqkFVOX;
            if ((i3 & 1792) != 0 && (i3 & (m14739ixm(this.f14504oBRSAaY, this.f14500EcrQTnpuWeUzy) << 8)) == 0) {
                return false;
            }
            int i4 = this.f14503zyhKqkFVOX;
            return (i4 & 28672) == 0 || (i4 & (m14739ixm(this.f14504oBRSAaY, this.f14502ixm) << 12)) != 0;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14738RSAaYb() {
            this.f14503zyhKqkFVOX = 0;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m14739ixm(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14740zyhKqkFVOX(int i) {
            this.f14503zyhKqkFVOX = i | this.f14503zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m14741oBRSAaY(int i, int i2, int i3, int i4) {
            this.f14500EcrQTnpuWeUzy = i;
            this.f14502ixm = i2;
            this.f14501RSAaYb = i3;
            this.f14504oBRSAaY = i4;
        }
    }

    public interface Callback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        int mo14488EcrQTnpuWeUzy(View view);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        int mo14489RSAaYb();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        int mo14490ixm();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        View mo14491zyhKqkFVOX(int i);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        int mo14492oBRSAaY(View view);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ViewBounds {
    }

    public ViewBoundsCheck(Callback callback) {
        this.f14499zyhKqkFVOX = callback;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m14735EcrQTnpuWeUzy(View view, int i) {
        this.f14498EcrQTnpuWeUzy.m14741oBRSAaY(this.f14499zyhKqkFVOX.mo14490ixm(), this.f14499zyhKqkFVOX.mo14489RSAaYb(), this.f14499zyhKqkFVOX.mo14488EcrQTnpuWeUzy(view), this.f14499zyhKqkFVOX.mo14492oBRSAaY(view));
        if (i == 0) {
            return false;
        }
        this.f14498EcrQTnpuWeUzy.m14738RSAaYb();
        this.f14498EcrQTnpuWeUzy.m14740zyhKqkFVOX(i);
        return this.f14498EcrQTnpuWeUzy.m14737EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public View m14736zyhKqkFVOX(int i, int i2, int i3, int i4) {
        int iMo14490ixm = this.f14499zyhKqkFVOX.mo14490ixm();
        int iMo14489RSAaYb = this.f14499zyhKqkFVOX.mo14489RSAaYb();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewMo14491zyhKqkFVOX = this.f14499zyhKqkFVOX.mo14491zyhKqkFVOX(i);
            this.f14498EcrQTnpuWeUzy.m14741oBRSAaY(iMo14490ixm, iMo14489RSAaYb, this.f14499zyhKqkFVOX.mo14488EcrQTnpuWeUzy(viewMo14491zyhKqkFVOX), this.f14499zyhKqkFVOX.mo14492oBRSAaY(viewMo14491zyhKqkFVOX));
            if (i3 != 0) {
                this.f14498EcrQTnpuWeUzy.m14738RSAaYb();
                this.f14498EcrQTnpuWeUzy.m14740zyhKqkFVOX(i3);
                if (this.f14498EcrQTnpuWeUzy.m14737EcrQTnpuWeUzy()) {
                    return viewMo14491zyhKqkFVOX;
                }
            }
            if (i4 != 0) {
                this.f14498EcrQTnpuWeUzy.m14738RSAaYb();
                this.f14498EcrQTnpuWeUzy.m14740zyhKqkFVOX(i4);
                if (this.f14498EcrQTnpuWeUzy.m14737EcrQTnpuWeUzy()) {
                    view = viewMo14491zyhKqkFVOX;
                }
            }
            i += i5;
        }
        return view;
    }
}
