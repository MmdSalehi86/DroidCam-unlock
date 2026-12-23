package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class LinearSnapHelper extends SnapHelper {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public OrientationHelper f14185RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public OrientationHelper f14186oBRSAaY;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final View m14159EcrQTnpuWeU(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SnapHelper
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int mo14160lCixm(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int iM14468jtfZsNJMlC;
        View viewMo14164puWeUzyhK;
        int iM14484jtfZsNJMl;
        int i3;
        PointF pointFMo14095ixm;
        int iM14161RSAaYbLdHgwGP;
        int iM14161RSAaYbLdHgwGP2;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (iM14468jtfZsNJMlC = layoutManager.m14468jtfZsNJMlC()) == 0 || (viewMo14164puWeUzyhK = mo14164puWeUzyhK(layoutManager)) == null || (iM14484jtfZsNJMl = layoutManager.m14484jtfZsNJMl(viewMo14164puWeUzyhK)) == -1 || (pointFMo14095ixm = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).mo14095ixm((i3 = iM14468jtfZsNJMlC - 1))) == null) {
            return -1;
        }
        if (layoutManager.mo14118zyhKqkFVOX()) {
            iM14161RSAaYbLdHgwGP = m14161RSAaYbLdHgwGP(layoutManager, m14167zyhKqkFVOX(layoutManager), i, 0);
            if (pointFMo14095ixm.x < 0.0f) {
                iM14161RSAaYbLdHgwGP = -iM14161RSAaYbLdHgwGP;
            }
        } else {
            iM14161RSAaYbLdHgwGP = 0;
        }
        if (layoutManager.mo14115OXoBRSAaYbL()) {
            iM14161RSAaYbLdHgwGP2 = m14161RSAaYbLdHgwGP(layoutManager, m14166OXoBRSAaYbL(layoutManager), 0, i2);
            if (pointFMo14095ixm.y < 0.0f) {
                iM14161RSAaYbLdHgwGP2 = -iM14161RSAaYbLdHgwGP2;
            }
        } else {
            iM14161RSAaYbLdHgwGP2 = 0;
        }
        if (layoutManager.mo14115OXoBRSAaYbL()) {
            iM14161RSAaYbLdHgwGP = iM14161RSAaYbLdHgwGP2;
        }
        if (iM14161RSAaYbLdHgwGP == 0) {
            return -1;
        }
        int i4 = iM14484jtfZsNJMl + iM14161RSAaYbLdHgwGP;
        int i5 = i4 >= 0 ? i4 : 0;
        return i5 >= iM14468jtfZsNJMlC ? i3 : i5;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final int m14161RSAaYbLdHgwGP(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i, int i2) {
        int[] iArrM14615RSAaYb = m14615RSAaYb(i, i2);
        float fM14162qkFVOXoB = m14162qkFVOXoB(layoutManager, orientationHelper);
        if (fM14162qkFVOXoB <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrM14615RSAaYb[0]) > Math.abs(iArrM14615RSAaYb[1]) ? iArrM14615RSAaYb[0] : iArrM14615RSAaYb[1]) / fM14162qkFVOXoB);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final float m14162qkFVOXoB(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int iM14473VOXoBRSAaYb = layoutManager.m14473VOXoBRSAaYb();
        if (iM14473VOXoBRSAaYb == 0) {
            return 1.0f;
        }
        View view = null;
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        View view2 = null;
        for (int i3 = 0; i3 < iM14473VOXoBRSAaYb; i3++) {
            View viewM14405xb13f1487 = layoutManager.m14405xb13f1487(i3);
            int iM14484jtfZsNJMl = layoutManager.m14484jtfZsNJMl(viewM14405xb13f1487);
            if (iM14484jtfZsNJMl != -1) {
                if (iM14484jtfZsNJMl < i2) {
                    view = viewM14405xb13f1487;
                    i2 = iM14484jtfZsNJMl;
                }
                if (iM14484jtfZsNJMl > i) {
                    view2 = viewM14405xb13f1487;
                    i = iM14484jtfZsNJMl;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int iMax = Math.max(orientationHelper.mo14196RSAaYb(view), orientationHelper.mo14196RSAaYb(view2)) - Math.min(orientationHelper.mo14207qkFVOXoBRSAaY(view), orientationHelper.mo14207qkFVOXoBRSAaY(view2));
        if (iMax == 0) {
            return 1.0f;
        }
        return (iMax * 1.0f) / ((i - i2) + 1);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int[] mo14163ixm(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.mo14118zyhKqkFVOX()) {
            iArr[0] = m14165zyhKq(view, m14167zyhKqkFVOX(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.mo14115OXoBRSAaYbL()) {
            iArr[1] = m14165zyhKq(view, m14166OXoBRSAaYbL(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public View mo14164puWeUzyhK(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.mo14115OXoBRSAaYbL()) {
            return m14159EcrQTnpuWeU(layoutManager, m14166OXoBRSAaYbL(layoutManager));
        }
        if (layoutManager.mo14118zyhKqkFVOX()) {
            return m14159EcrQTnpuWeU(layoutManager, m14167zyhKqkFVOX(layoutManager));
        }
        return null;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m14165zyhKq(View view, OrientationHelper orientationHelper) {
        return (orientationHelper.mo14207qkFVOXoBRSAaY(view) + (orientationHelper.mo14210oBRSAaY(view) / 2)) - (orientationHelper.mo14202qkFVOXoB() + (orientationHelper.mo14205zyhKq() / 2));
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final OrientationHelper m14166OXoBRSAaYbL(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f14185RSAaYb;
        if (orientationHelper == null || orientationHelper.f14220zyhKqkFVOX != layoutManager) {
            this.f14185RSAaYb = OrientationHelper.m14193ixm(layoutManager);
        }
        return this.f14185RSAaYb;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final OrientationHelper m14167zyhKqkFVOX(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.f14186oBRSAaY;
        if (orientationHelper == null || orientationHelper.f14220zyhKqkFVOX != layoutManager) {
            this.f14186oBRSAaY = OrientationHelper.m14194zyhKqkFVOX(layoutManager);
        }
        return this.f14186oBRSAaY;
    }
}
