package com.dev47apps.obsdroidcam;

import android.view.View;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0956n extends WindowInsetsAnimationCompat.Callback {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f19576RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final View f19577ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int[] f19578jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f19579oBRSAaY;

    public C0956n(View view) {
        super(0);
        this.f19578jtfZsNJMlC = new int[2];
        this.f19577ixm = view;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo5194EcrQTnpuWeUzy(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f19577ixm.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public WindowInsetsCompat mo5195RSAaYb(WindowInsetsCompat windowInsetsCompat, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) it.next();
            if ((windowInsetsAnimationCompat.m5187ixm() & WindowInsetsCompat.Type.m5284EcrQTnpuWeUzy()) != 0) {
                this.f19577ixm.setTranslationY(AbstractC2237xd714511d.m25378ixm(this.f19579oBRSAaY, 0, windowInsetsAnimationCompat.m5186EcrQTnpuWeUzy()));
                break;
            }
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo5196ixm(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f19577ixm.getLocationOnScreen(this.f19578jtfZsNJMlC);
        this.f19576RSAaYb = this.f19578jtfZsNJMlC[1];
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public WindowInsetsAnimationCompat.BoundsCompat mo5198oBRSAaY(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
        this.f19577ixm.getLocationOnScreen(this.f19578jtfZsNJMlC);
        int i = this.f19576RSAaYb - this.f19578jtfZsNJMlC[1];
        this.f19579oBRSAaY = i;
        this.f19577ixm.setTranslationY(i);
        return boundsCompat;
    }
}
