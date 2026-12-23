package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class PagerSnapHelper extends SnapHelper {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public OrientationHelper f14221RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public OrientationHelper f14222oBRSAaY;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    private OrientationHelper m14211RSAaYbLdHgwGP(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f14222oBRSAaY;
        if (orientationHelper == null || orientationHelper.f14220zyhKqkFVOX != layoutManager) {
            this.f14222oBRSAaY = OrientationHelper.m14194zyhKqkFVOX(layoutManager);
        }
        return this.f14222oBRSAaY;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    private int m14212qkFVOXoB(View view, OrientationHelper orientationHelper) {
        return (orientationHelper.mo14207qkFVOXoBRSAaY(view) + (orientationHelper.mo14210oBRSAaY(view) / 2)) - (orientationHelper.mo14202qkFVOXoB() + (orientationHelper.mo14205zyhKq() / 2));
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private View m14213zyhKq(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int iM14473VOXoBRSAaYb = layoutManager.m14473VOXoBRSAaYb();
        View view = null;
        if (iM14473VOXoBRSAaYb == 0) {
            return null;
        }
        int iMo14202qkFVOXoB = orientationHelper.mo14202qkFVOXoB() + (orientationHelper.mo14205zyhKq() / 2);
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iM14473VOXoBRSAaYb; i2++) {
            View viewM14405xb13f1487 = layoutManager.m14405xb13f1487(i2);
            int iAbs = Math.abs((orientationHelper.mo14207qkFVOXoBRSAaY(viewM14405xb13f1487) + (orientationHelper.mo14210oBRSAaY(viewM14405xb13f1487) / 2)) - iMo14202qkFVOXoB);
            if (iAbs < i) {
                view = viewM14405xb13f1487;
                i = iAbs;
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private OrientationHelper m14214zyhKqkFVOX(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f14221RSAaYb;
        if (orientationHelper == null || orientationHelper.f14220zyhKqkFVOX != layoutManager) {
            this.f14221RSAaYb = OrientationHelper.m14193ixm(layoutManager);
        }
        return this.f14221RSAaYb;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final OrientationHelper m14215EcrQTnpuWeU(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.mo14115OXoBRSAaYbL()) {
            return m14214zyhKqkFVOX(layoutManager);
        }
        if (layoutManager.mo14118zyhKqkFVOX()) {
            return m14211RSAaYbLdHgwGP(layoutManager);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public int mo14160lCixm(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        OrientationHelper orientationHelperM14215EcrQTnpuWeU;
        int iM14468jtfZsNJMlC = layoutManager.m14468jtfZsNJMlC();
        if (iM14468jtfZsNJMlC == 0 || (orientationHelperM14215EcrQTnpuWeU = m14215EcrQTnpuWeU(layoutManager)) == null) {
            return -1;
        }
        int iM14473VOXoBRSAaYb = layoutManager.m14473VOXoBRSAaYb();
        View view = null;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i5 = 0; i5 < iM14473VOXoBRSAaYb; i5++) {
            View viewM14405xb13f1487 = layoutManager.m14405xb13f1487(i5);
            if (viewM14405xb13f1487 != null) {
                int iM14212qkFVOXoB = m14212qkFVOXoB(viewM14405xb13f1487, orientationHelperM14215EcrQTnpuWeU);
                if (iM14212qkFVOXoB <= 0 && iM14212qkFVOXoB > i4) {
                    view2 = viewM14405xb13f1487;
                    i4 = iM14212qkFVOXoB;
                }
                if (iM14212qkFVOXoB >= 0 && iM14212qkFVOXoB < i3) {
                    view = viewM14405xb13f1487;
                    i3 = iM14212qkFVOXoB;
                }
            }
        }
        boolean zM14217OXoBRSAaYbL = m14217OXoBRSAaYbL(layoutManager, i, i2);
        if (zM14217OXoBRSAaYbL && view != null) {
            return layoutManager.m14484jtfZsNJMl(view);
        }
        if (!zM14217OXoBRSAaYbL && view2 != null) {
            return layoutManager.m14484jtfZsNJMl(view2);
        }
        if (zM14217OXoBRSAaYbL) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iM14484jtfZsNJMl = layoutManager.m14484jtfZsNJMl(view) + (m14216DjtfZsNJMl(layoutManager) == zM14217OXoBRSAaYbL ? -1 : 1);
        if (iM14484jtfZsNJMl < 0 || iM14484jtfZsNJMl >= iM14468jtfZsNJMlC) {
            return -1;
        }
        return iM14484jtfZsNJMl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m14216DjtfZsNJMl(RecyclerView.LayoutManager layoutManager) {
        PointF pointFMo14095ixm;
        int iM14468jtfZsNJMlC = layoutManager.m14468jtfZsNJMlC();
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (pointFMo14095ixm = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).mo14095ixm(iM14468jtfZsNJMlC - 1)) == null) {
            return false;
        }
        return pointFMo14095ixm.x < 0.0f || pointFMo14095ixm.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int[] mo14163ixm(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.mo14118zyhKqkFVOX()) {
            iArr[0] = m14212qkFVOXoB(view, m14211RSAaYbLdHgwGP(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.mo14115OXoBRSAaYbL()) {
            iArr[1] = m14212qkFVOXoB(view, m14214zyhKqkFVOX(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public View mo14164puWeUzyhK(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.mo14115OXoBRSAaYbL()) {
            return m14213zyhKq(layoutManager, m14214zyhKqkFVOX(layoutManager));
        }
        if (layoutManager.mo14118zyhKqkFVOX()) {
            return m14213zyhKq(layoutManager, m14211RSAaYbLdHgwGP(layoutManager));
        }
        return null;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m14217OXoBRSAaYbL(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        if (layoutManager.mo14118zyhKqkFVOX()) {
            return i > 0;
        }
        return i2 > 0;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public RecyclerView.SmoothScroller mo14218oBRSAaY(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new LinearSmoothScroller(this.f14422zyhKqkFVOX.getContext()) { // from class: androidx.recyclerview.widget.PagerSnapHelper.1
                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
                public void mo14150RSAaYbLdHgwGP(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    PagerSnapHelper pagerSnapHelper = PagerSnapHelper.this;
                    int[] iArrMo14163ixm = pagerSnapHelper.mo14163ixm(pagerSnapHelper.f14422zyhKqkFVOX.getLayoutManager(), view);
                    int i = iArrMo14163ixm[0];
                    int i2 = iArrMo14163ixm[1];
                    int iM14148sNJMlCixm = m14148sNJMlCixm(Math.max(Math.abs(i), Math.abs(i2)));
                    if (iM14148sNJMlCixm > 0) {
                        action.m14571RSAaYb(i, i2, iM14148sNJMlCixm, this.f14178fZsNJMl);
                    }
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
                public int mo14156AaYbLdHgwGPDjtfZ(int i) {
                    return Math.min(100, super.mo14156AaYbLdHgwGPDjtfZ(i));
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
                public float mo14157xm(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }
            };
        }
        return null;
    }
}
