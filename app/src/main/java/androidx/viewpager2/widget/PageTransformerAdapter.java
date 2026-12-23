package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class PageTransformerAdapter extends ViewPager2.OnPageChangeCallback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ViewPager2.PageTransformer f15362EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final LinearLayoutManager f15363zyhKqkFVOX;

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo15449EcrQTnpuWeUzy(int i, float f, int i2) {
        if (this.f15362EcrQTnpuWeUzy == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.f15363zyhKqkFVOX.m14473VOXoBRSAaYb(); i3++) {
            View viewM14405xb13f1487 = this.f15363zyhKqkFVOX.m14405xb13f1487(i3);
            if (viewM14405xb13f1487 == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.f15363zyhKqkFVOX.m14473VOXoBRSAaYb())));
            }
            this.f15362EcrQTnpuWeUzy.mo15453zyhKqkFVOX(viewM14405xb13f1487, (this.f15363zyhKqkFVOX.m14484jtfZsNJMl(viewM14405xb13f1487) - i) + f2);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ViewPager2.PageTransformer m15456RSAaYb() {
        return this.f15362EcrQTnpuWeUzy;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo15440ixm(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo15441zyhKqkFVOX(int i) {
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m15457oBRSAaY(ViewPager2.PageTransformer pageTransformer) {
        this.f15362EcrQTnpuWeUzy = pageTransformer;
    }
}
