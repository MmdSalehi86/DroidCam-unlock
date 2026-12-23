package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.Optimizer;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BasicMeasure {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ConstraintWidgetContainer f3364ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayList f3365zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Measure f3363EcrQTnpuWeUzy = new Measure();

    public static class Measure {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static int f3366DjtfZs = 1;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static int f3367qkFVOXoB = 2;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static int f3368YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ConstraintWidget.DimensionBehaviour f3369EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f3370RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f3371fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f3372lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f3373ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f3374puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ConstraintWidget.DimensionBehaviour f3375zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f3376jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f3377qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f3378oBRSAaY;
    }

    public interface Measurer {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo2799EcrQTnpuWeUzy(ConstraintWidget constraintWidget, Measure measure);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo2800zyhKqkFVOX();
    }

    public BasicMeasure(ConstraintWidgetContainer constraintWidgetContainer) {
        this.f3364ixm = constraintWidgetContainer;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0098 A[PHI: r10
  0x0098: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0062, B:34:0x0068, B:36:0x006c, B:54:0x0095, B:52:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m2794EcrQTnpuWeUzy(ConstraintWidgetContainer constraintWidgetContainer) {
        boolean z;
        HorizontalWidgetRun horizontalWidgetRun;
        VerticalWidgetRun verticalWidgetRun;
        int size = constraintWidgetContainer.f3362qkFVOXoBRSAaY.size();
        boolean zM2688ZsNJMlCi = constraintWidgetContainer.m2688ZsNJMlCi(64);
        Measurer measurerM2693gwGPDjtfZ = constraintWidgetContainer.m2693gwGPDjtfZ();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.f3362qkFVOXoBRSAaY.get(i);
            if (!(constraintWidget instanceof Guideline) && !(constraintWidget instanceof Barrier) && !constraintWidget.m2645JMlC() && (!zM2688ZsNJMlCi || (horizontalWidgetRun = constraintWidget.f3245oBRSAaY) == null || (verticalWidgetRun = constraintWidget.f3237jtfZsNJMlC) == null || !horizontalWidgetRun.f3452oBRSAaY.f3393fZsNJMl || !verticalWidgetRun.f3452oBRSAaY.f3393fZsNJMl)) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM2642xm = constraintWidget.m2642xm(0);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM2642xm2 = constraintWidget.m2642xm(1);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z2 = dimensionBehaviourM2642xm == dimensionBehaviour && constraintWidget.f3238xm != 1 && dimensionBehaviourM2642xm2 == dimensionBehaviour && constraintWidget.f3202sNJMlCixm != 1;
                if (!z2 && constraintWidgetContainer.m2688ZsNJMlCi(1) && !(constraintWidget instanceof VirtualLayout)) {
                    if (dimensionBehaviourM2642xm == dimensionBehaviour && constraintWidget.f3238xm == 0 && dimensionBehaviourM2642xm2 != dimensionBehaviour && !constraintWidget.m2574Cixm()) {
                        z2 = true;
                    }
                    if (dimensionBehaviourM2642xm2 == dimensionBehaviour && constraintWidget.f3202sNJMlCixm == 0 && dimensionBehaviourM2642xm != dimensionBehaviour && !constraintWidget.m2574Cixm()) {
                        z2 = true;
                    }
                    z = (!(dimensionBehaviourM2642xm == dimensionBehaviour || dimensionBehaviourM2642xm2 == dimensionBehaviour) || constraintWidget.f3198SAaYbLdH <= 0.0f) ? z2 : true;
                }
                if (!z) {
                    m2797zyhKqkFVOX(measurerM2693gwGPDjtfZ, constraintWidget, Measure.f3368YbLdHgwGPDjtfZsN);
                    Metrics metrics = constraintWidgetContainer.f3285sNJMlCixm;
                    if (metrics != null) {
                        metrics.f2510zyhKqkFVOX++;
                    }
                }
            }
        }
        measurerM2693gwGPDjtfZ.mo2800zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long m2795RSAaYb(ConstraintWidgetContainer constraintWidgetContainer, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        long j;
        boolean zM2692qkFVOXoBRS;
        int i10;
        int i11;
        int i12;
        long j2;
        int i13;
        Metrics metrics;
        BasicMeasure basicMeasure = this;
        ConstraintWidgetContainer constraintWidgetContainer2 = constraintWidgetContainer;
        Measurer measurerM2693gwGPDjtfZ = constraintWidgetContainer2.m2693gwGPDjtfZ();
        int size = constraintWidgetContainer2.f3362qkFVOXoBRSAaY.size();
        int iM2606x6428a58a = constraintWidgetContainer2.m2606x6428a58a();
        int iM2662hKqkFVOX = constraintWidgetContainer2.m2662hKqkFVOX();
        boolean zM2767EcrQTnpuWeUzy = Optimizer.m2767EcrQTnpuWeUzy(i, 128);
        boolean z = zM2767EcrQTnpuWeUzy || Optimizer.m2767EcrQTnpuWeUzy(i, 64);
        if (z) {
            for (int i14 = 0; i14 < size; i14++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer2.f3362qkFVOXoBRSAaY.get(i14);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY = constraintWidget.m2587RSAaY();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z2 = (dimensionBehaviourM2587RSAaY == dimensionBehaviour) && (constraintWidget.m2580zyhKq() == dimensionBehaviour) && constraintWidget.m2603sNJMlCixm() > 0.0f;
                if ((constraintWidget.m2574Cixm() && z2) || ((constraintWidget.m2592kFVOXoBRSAaY() && z2) || (constraintWidget instanceof VirtualLayout) || constraintWidget.m2574Cixm() || constraintWidget.m2592kFVOXoBRSAaY())) {
                    z = false;
                    break;
                }
            }
        }
        if (z && (metrics = LinearSystem.f2469AaYbLdHgwGPDjtfZ) != null) {
            metrics.f2507ixm++;
        }
        boolean z3 = z & ((i4 == 1073741824 && i6 == 1073741824) || zM2767EcrQTnpuWeUzy);
        int i15 = 2;
        if (z3) {
            j = 1;
            int iMin = Math.min(constraintWidgetContainer2.m2581EcrQTnpuWeU(), i5);
            int iMin2 = Math.min(constraintWidgetContainer2.m2599ZsNJMlCixm(), i7);
            if (i4 == 1073741824 && constraintWidgetContainer2.m2606x6428a58a() != iMin) {
                constraintWidgetContainer2.m2607xb182ba07(iMin);
                constraintWidgetContainer2.m2686bLdHgwGPDj();
            }
            if (i6 == 1073741824 && constraintWidgetContainer2.m2662hKqkFVOX() != iMin2) {
                constraintWidgetContainer2.m2625EcrQTnpuWeUzyhK(iMin2);
                constraintWidgetContainer2.m2686bLdHgwGPDj();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                zM2692qkFVOXoBRS = constraintWidgetContainer2.m2670gwGPDjtfZsNJ(zM2767EcrQTnpuWeUzy);
                i10 = 2;
            } else {
                boolean zM2685Cixm = constraintWidgetContainer2.m2685Cixm(zM2767EcrQTnpuWeUzy);
                if (i4 == 1073741824) {
                    zM2685Cixm &= constraintWidgetContainer2.m2692qkFVOXoBRS(zM2767EcrQTnpuWeUzy, 0);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if (i6 == 1073741824) {
                    zM2692qkFVOXoBRS = constraintWidgetContainer2.m2692qkFVOXoBRS(zM2767EcrQTnpuWeUzy, 1) & zM2685Cixm;
                    i10++;
                } else {
                    zM2692qkFVOXoBRS = zM2685Cixm;
                }
            }
            if (zM2692qkFVOXoBRS) {
                constraintWidgetContainer2.mo2597npuWeUzy(i4 == 1073741824, i6 == 1073741824);
            }
        } else {
            j = 1;
            zM2692qkFVOXoBRS = false;
            i10 = 0;
        }
        if (zM2692qkFVOXoBRS && i10 == 2) {
            return 0L;
        }
        int iM2669EcrQTnpuWeUzy = constraintWidgetContainer2.m2669EcrQTnpuWeUzy();
        if (size > 0) {
            m2794EcrQTnpuWeUzy(constraintWidgetContainer);
        }
        m2798oBRSAaY(constraintWidgetContainer);
        int size2 = basicMeasure.f3365zyhKqkFVOX.size();
        if (size > 0) {
            basicMeasure.m2796ixm(constraintWidgetContainer2, "First pass", 0, iM2606x6428a58a, iM2662hKqkFVOX);
            i11 = iM2606x6428a58a;
            i12 = iM2662hKqkFVOX;
        } else {
            i11 = iM2606x6428a58a;
            i12 = iM2662hKqkFVOX;
        }
        if (size2 > 0) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY2 = constraintWidgetContainer2.m2587RSAaY();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z4 = dimensionBehaviourM2587RSAaY2 == dimensionBehaviour2;
            boolean z5 = constraintWidgetContainer2.m2580zyhKq() == dimensionBehaviour2;
            int iMax = Math.max(constraintWidgetContainer2.m2606x6428a58a(), basicMeasure.f3364ixm.m2588XoBRSAaYbLdHgw());
            j2 = 0;
            int iMax2 = Math.max(constraintWidgetContainer2.m2662hKqkFVOX(), basicMeasure.f3364ixm.m2615Cixm());
            int i16 = 0;
            boolean zM2773gwGPDjtfZsNJ = false;
            while (i16 < size2) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) basicMeasure.f3365zyhKqkFVOX.get(i16);
                if (constraintWidget2 instanceof VirtualLayout) {
                    int iM2606x6428a58a2 = constraintWidget2.m2606x6428a58a();
                    int iM2662hKqkFVOX2 = constraintWidget2.m2662hKqkFVOX();
                    boolean zM2797zyhKqkFVOX = basicMeasure.m2797zyhKqkFVOX(measurerM2693gwGPDjtfZ, constraintWidget2, Measure.f3366DjtfZs) | zM2773gwGPDjtfZsNJ;
                    Metrics metrics2 = constraintWidgetContainer2.f3285sNJMlCixm;
                    if (metrics2 != null) {
                        metrics2.f2491EcrQTnpuWeUzy += j;
                    }
                    int iM2606x6428a58a3 = constraintWidget2.m2606x6428a58a();
                    int iM2662hKqkFVOX3 = constraintWidget2.m2662hKqkFVOX();
                    if (iM2606x6428a58a3 != iM2606x6428a58a2) {
                        constraintWidget2.m2607xb182ba07(iM2606x6428a58a3);
                        if (z4 && constraintWidget2.m2576OXoBRS() > iMax) {
                            iMax = Math.max(iMax, constraintWidget2.m2576OXoBRS() + constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT).m2550jtfZsNJMlC());
                        }
                        zM2797zyhKqkFVOX = true;
                    }
                    if (iM2662hKqkFVOX3 != iM2662hKqkFVOX2) {
                        constraintWidget2.m2625EcrQTnpuWeUzyhK(iM2662hKqkFVOX3);
                        if (z5 && constraintWidget2.m2605DjtfZsNJMl() > iMax2) {
                            iMax2 = Math.max(iMax2, constraintWidget2.m2605DjtfZsNJMl() + constraintWidget2.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM).m2550jtfZsNJMlC());
                        }
                        zM2797zyhKqkFVOX = true;
                    }
                    zM2773gwGPDjtfZsNJ = zM2797zyhKqkFVOX | ((VirtualLayout) constraintWidget2).m2773gwGPDjtfZsNJ();
                }
                i16++;
                i11 = i11;
                i12 = i12;
                z3 = z3;
                i15 = 2;
            }
            boolean z6 = z3;
            int i17 = i11;
            int i18 = i12;
            int i19 = i15;
            int i20 = 0;
            while (i20 < i19) {
                int i21 = 0;
                while (i21 < size2) {
                    ConstraintWidget constraintWidget3 = (ConstraintWidget) basicMeasure.f3365zyhKqkFVOX.get(i21);
                    if (((constraintWidget3 instanceof Helper) && !(constraintWidget3 instanceof VirtualLayout)) || (constraintWidget3 instanceof Guideline) || constraintWidget3.m2653Cixm() == 8 || ((z6 && constraintWidget3.f3245oBRSAaY.f3452oBRSAaY.f3393fZsNJMl && constraintWidget3.f3237jtfZsNJMlC.f3452oBRSAaY.f3393fZsNJMl) || (constraintWidget3 instanceof VirtualLayout))) {
                        i13 = i21;
                    } else {
                        int iM2606x6428a58a4 = constraintWidget3.m2606x6428a58a();
                        int iM2662hKqkFVOX4 = constraintWidget3.m2662hKqkFVOX();
                        int iM2649zyhKqkFVOX = constraintWidget3.m2649zyhKqkFVOX();
                        int i22 = Measure.f3366DjtfZs;
                        i13 = i21;
                        if (i20 == 1) {
                            i22 = Measure.f3367qkFVOXoB;
                        }
                        boolean zM2797zyhKqkFVOX2 = basicMeasure.m2797zyhKqkFVOX(measurerM2693gwGPDjtfZ, constraintWidget3, i22) | zM2773gwGPDjtfZsNJ;
                        Metrics metrics3 = constraintWidgetContainer2.f3285sNJMlCixm;
                        if (metrics3 != null) {
                            metrics3.f2491EcrQTnpuWeUzy += j;
                        }
                        int iM2606x6428a58a5 = constraintWidget3.m2606x6428a58a();
                        int iM2662hKqkFVOX5 = constraintWidget3.m2662hKqkFVOX();
                        if (iM2606x6428a58a5 != iM2606x6428a58a4) {
                            constraintWidget3.m2607xb182ba07(iM2606x6428a58a5);
                            if (z4 && constraintWidget3.m2576OXoBRS() > iMax) {
                                iMax = Math.max(iMax, constraintWidget3.m2576OXoBRS() + constraintWidget3.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT).m2550jtfZsNJMlC());
                            }
                            zM2797zyhKqkFVOX2 = true;
                        }
                        if (iM2662hKqkFVOX5 != iM2662hKqkFVOX4) {
                            constraintWidget3.m2625EcrQTnpuWeUzyhK(iM2662hKqkFVOX5);
                            if (z5 && constraintWidget3.m2605DjtfZsNJMl() > iMax2) {
                                iMax2 = Math.max(iMax2, constraintWidget3.m2605DjtfZsNJMl() + constraintWidget3.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM).m2550jtfZsNJMlC());
                            }
                            zM2797zyhKqkFVOX2 = true;
                        }
                        zM2773gwGPDjtfZsNJ = (!constraintWidget3.m2585LdHgwGPDjtfZ() || iM2649zyhKqkFVOX == constraintWidget3.m2649zyhKqkFVOX()) ? zM2797zyhKqkFVOX2 : true;
                    }
                    i21 = i13 + 1;
                    basicMeasure = this;
                    constraintWidgetContainer2 = constraintWidgetContainer;
                }
                if (!zM2773gwGPDjtfZsNJ) {
                    constraintWidgetContainer2 = constraintWidgetContainer;
                    break;
                }
                i20++;
                m2796ixm(constraintWidgetContainer, "intermediate pass", i20, i17, i18);
                basicMeasure = this;
                constraintWidgetContainer2 = constraintWidgetContainer;
                i19 = 2;
                zM2773gwGPDjtfZsNJ = false;
            }
        } else {
            j2 = 0;
        }
        constraintWidgetContainer2.m2687xm(iM2669EcrQTnpuWeUzy);
        return j2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m2796ixm(ConstraintWidgetContainer constraintWidgetContainer, String str, int i, int i2, int i3) {
        int iM2588XoBRSAaYbLdHgw = constraintWidgetContainer.m2588XoBRSAaYbLdHgw();
        int iM2615Cixm = constraintWidgetContainer.m2615Cixm();
        constraintWidgetContainer.m2637(0);
        constraintWidgetContainer.m2610RSAaYbLdHgwGPDjt(0);
        constraintWidgetContainer.m2607xb182ba07(i2);
        constraintWidgetContainer.m2625EcrQTnpuWeUzyhK(i3);
        constraintWidgetContainer.m2637(iM2588XoBRSAaYbLdHgw);
        constraintWidgetContainer.m2610RSAaYbLdHgwGPDjt(iM2615Cixm);
        this.f3364ixm.m2673zyhKqkFVO(i);
        this.f3364ixm.mo2695ixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m2797zyhKqkFVOX(Measurer measurer, ConstraintWidget constraintWidget, int i) {
        this.f3363EcrQTnpuWeUzy.f3375zyhKqkFVOX = constraintWidget.m2587RSAaY();
        this.f3363EcrQTnpuWeUzy.f3369EcrQTnpuWeUzy = constraintWidget.m2580zyhKq();
        this.f3363EcrQTnpuWeUzy.f3373ixm = constraintWidget.m2606x6428a58a();
        this.f3363EcrQTnpuWeUzy.f3370RSAaYb = constraintWidget.m2662hKqkFVOX();
        Measure measure = this.f3363EcrQTnpuWeUzy;
        measure.f3372lCixm = false;
        measure.f3371fZsNJMl = i;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = measure.f3375zyhKqkFVOX;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z = dimensionBehaviour == dimensionBehaviour2;
        boolean z2 = measure.f3369EcrQTnpuWeUzy == dimensionBehaviour2;
        boolean z3 = z && constraintWidget.f3198SAaYbLdH > 0.0f;
        boolean z4 = z2 && constraintWidget.f3198SAaYbLdH > 0.0f;
        if (z3 && constraintWidget.f3235AaYbLdHgwGPDjtfZ[0] == 4) {
            measure.f3375zyhKqkFVOX = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z4 && constraintWidget.f3235AaYbLdHgwGPDjtfZ[1] == 4) {
            measure.f3369EcrQTnpuWeUzy = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        measurer.mo2799EcrQTnpuWeUzy(constraintWidget, measure);
        constraintWidget.m2607xb182ba07(this.f3363EcrQTnpuWeUzy.f3378oBRSAaY);
        constraintWidget.m2625EcrQTnpuWeUzyhK(this.f3363EcrQTnpuWeUzy.f3376jtfZsNJMlC);
        constraintWidget.m2600hKqkFVO(this.f3363EcrQTnpuWeUzy.f3374puWeUzyhK);
        constraintWidget.m2659oBRSAaYbLdHgwGPD(this.f3363EcrQTnpuWeUzy.f3377qkFVOXoBRSAaY);
        Measure measure2 = this.f3363EcrQTnpuWeUzy;
        measure2.f3371fZsNJMl = Measure.f3368YbLdHgwGPDjtfZsN;
        return measure2.f3372lCixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m2798oBRSAaY(ConstraintWidgetContainer constraintWidgetContainer) {
        this.f3365zyhKqkFVOX.clear();
        int size = constraintWidgetContainer.f3362qkFVOXoBRSAaY.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) constraintWidgetContainer.f3362qkFVOXoBRSAaY.get(i);
            ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY = constraintWidget.m2587RSAaY();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviourM2587RSAaY == dimensionBehaviour || constraintWidget.m2580zyhKq() == dimensionBehaviour) {
                this.f3365zyhKqkFVOX.add(constraintWidget);
            }
        }
        constraintWidgetContainer.m2686bLdHgwGPDj();
    }
}
