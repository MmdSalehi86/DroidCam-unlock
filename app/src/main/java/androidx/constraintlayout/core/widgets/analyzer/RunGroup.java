package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class RunGroup {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int f3417puWeUzyhK;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public WidgetRun f3419RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public WidgetRun f3420ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f3422jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f3423qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f3421zyhKqkFVOX = 0;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f3418EcrQTnpuWeUzy = false;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ArrayList f3424oBRSAaY = new ArrayList();

    public RunGroup(WidgetRun widgetRun, int i) {
        this.f3420ixm = null;
        this.f3419RSAaYb = null;
        int i2 = f3417puWeUzyhK;
        this.f3422jtfZsNJMlC = i2;
        f3417puWeUzyhK = i2 + 1;
        this.f3420ixm = widgetRun;
        this.f3419RSAaYb = widgetRun;
        this.f3423qkFVOXoBRSAaY = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m2844EcrQTnpuWeUzy(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        long jMo2802fZsNJMl;
        int i2;
        WidgetRun widgetRun = this.f3420ixm;
        if (widgetRun instanceof ChainRun) {
            if (((ChainRun) widgetRun).f3450jtfZsNJMlC != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(widgetRun instanceof HorizontalWidgetRun)) {
                return 0L;
            }
        } else if (!(widgetRun instanceof VerticalWidgetRun)) {
            return 0L;
        }
        DependencyNode dependencyNode = (i == 0 ? constraintWidgetContainer.f3245oBRSAaY : constraintWidgetContainer.f3237jtfZsNJMlC).f3448puWeUzyhK;
        DependencyNode dependencyNode2 = (i == 0 ? constraintWidgetContainer.f3245oBRSAaY : constraintWidgetContainer.f3237jtfZsNJMlC).f3446lCixm;
        boolean zContains = widgetRun.f3448puWeUzyhK.f3391DjtfZs.contains(dependencyNode);
        boolean zContains2 = this.f3420ixm.f3446lCixm.f3391DjtfZs.contains(dependencyNode2);
        long jMo2802fZsNJMl2 = this.f3420ixm.mo2802fZsNJMl();
        if (zContains && zContains2) {
            long jM2845RSAaYb = m2845RSAaYb(this.f3420ixm.f3448puWeUzyhK, 0L);
            long jM2846ixm = m2846ixm(this.f3420ixm.f3446lCixm, 0L);
            long j = jM2845RSAaYb - jMo2802fZsNJMl2;
            WidgetRun widgetRun2 = this.f3420ixm;
            int i3 = widgetRun2.f3446lCixm.f3399jtfZsNJMlC;
            if (j >= (-i3)) {
                j += (long) i3;
            }
            int i4 = widgetRun2.f3448puWeUzyhK.f3399jtfZsNJMlC;
            long j2 = ((-jM2846ixm) - jMo2802fZsNJMl2) - ((long) i4);
            if (j2 >= i4) {
                j2 -= (long) i4;
            }
            float fM2644OXoBRSAaYbL = widgetRun2.f3443EcrQTnpuWeUzy.m2644OXoBRSAaYbL(i);
            float f = fM2644OXoBRSAaYbL > 0.0f ? (long) ((j2 / fM2644OXoBRSAaYbL) + (j / (1.0f - fM2644OXoBRSAaYbL))) : 0L;
            long j3 = ((long) ((f * fM2644OXoBRSAaYbL) + 0.5f)) + jMo2802fZsNJMl2 + ((long) ((f * (1.0f - fM2644OXoBRSAaYbL)) + 0.5f));
            WidgetRun widgetRun3 = this.f3420ixm;
            jMo2802fZsNJMl = ((long) widgetRun3.f3448puWeUzyhK.f3399jtfZsNJMlC) + j3;
            i2 = widgetRun3.f3446lCixm.f3399jtfZsNJMlC;
        } else {
            if (zContains) {
                DependencyNode dependencyNode3 = this.f3420ixm.f3448puWeUzyhK;
                return Math.max(m2845RSAaYb(dependencyNode3, dependencyNode3.f3399jtfZsNJMlC), ((long) this.f3420ixm.f3448puWeUzyhK.f3399jtfZsNJMlC) + jMo2802fZsNJMl2);
            }
            if (zContains2) {
                DependencyNode dependencyNode4 = this.f3420ixm.f3446lCixm;
                return Math.max(-m2846ixm(dependencyNode4, dependencyNode4.f3399jtfZsNJMlC), ((long) (-this.f3420ixm.f3446lCixm.f3399jtfZsNJMlC)) + jMo2802fZsNJMl2);
            }
            WidgetRun widgetRun4 = this.f3420ixm;
            jMo2802fZsNJMl = ((long) widgetRun4.f3448puWeUzyhK.f3399jtfZsNJMlC) + widgetRun4.mo2802fZsNJMl();
            i2 = this.f3420ixm.f3446lCixm.f3399jtfZsNJMlC;
        }
        return jMo2802fZsNJMl - ((long) i2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m2845RSAaYb(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.f3392RSAaYb;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.f3398YbLdHgwGPDjtfZsN.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) dependencyNode.f3398YbLdHgwGPDjtfZsN.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.f3392RSAaYb != widgetRun) {
                    jMax = Math.max(jMax, m2845RSAaYb(dependencyNode2, ((long) dependencyNode2.f3399jtfZsNJMlC) + j));
                }
            }
        }
        if (dependencyNode != widgetRun.f3448puWeUzyhK) {
            return jMax;
        }
        long jMo2802fZsNJMl = j + widgetRun.mo2802fZsNJMl();
        return Math.max(Math.max(jMax, m2845RSAaYb(widgetRun.f3446lCixm, jMo2802fZsNJMl)), jMo2802fZsNJMl - ((long) widgetRun.f3446lCixm.f3399jtfZsNJMlC));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m2846ixm(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.f3392RSAaYb;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.f3398YbLdHgwGPDjtfZsN.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) dependencyNode.f3398YbLdHgwGPDjtfZsN.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.f3392RSAaYb != widgetRun) {
                    jMin = Math.min(jMin, m2846ixm(dependencyNode2, ((long) dependencyNode2.f3399jtfZsNJMlC) + j));
                }
            }
        }
        if (dependencyNode != widgetRun.f3446lCixm) {
            return jMin;
        }
        long jMo2802fZsNJMl = j - widgetRun.mo2802fZsNJMl();
        return Math.min(Math.min(jMin, m2846ixm(widgetRun.f3448puWeUzyhK, jMo2802fZsNJMl)), jMo2802fZsNJMl - ((long) widgetRun.f3448puWeUzyhK.f3399jtfZsNJMlC));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m2847zyhKqkFVOX(WidgetRun widgetRun) {
        this.f3424oBRSAaY.add(widgetRun);
        this.f3419RSAaYb = widgetRun;
    }
}
