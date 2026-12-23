package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Direct {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static BasicMeasure.Measure f3414zyhKqkFVOX = new BasicMeasure.Measure();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int f3412EcrQTnpuWeUzy = 0;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int f3413ixm = 0;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m2827EcrQTnpuWeUzy(int i, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, boolean z) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        if (constraintWidget.m2596SAaYbLdH()) {
            return;
        }
        f3412EcrQTnpuWeUzy++;
        if (!(constraintWidget instanceof ConstraintWidgetContainer) && constraintWidget.m2565EcrQTnpuW()) {
            int i2 = i + 1;
            if (m2832zyhKqkFVOX(i2, constraintWidget)) {
                ConstraintWidgetContainer.m2663hKqkFVOX(i2, constraintWidget, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU = constraintWidget.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU2 = constraintWidget.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT);
        int iM2554oBRSAaY = constraintAnchorMo2572EcrQTnpuWeU.m2554oBRSAaY();
        int iM2554oBRSAaY2 = constraintAnchorMo2572EcrQTnpuWeU2.m2554oBRSAaY();
        if (constraintAnchorMo2572EcrQTnpuWeU.m2536RSAaYb() != null && constraintAnchorMo2572EcrQTnpuWeU.m2549zyhKq()) {
            for (ConstraintAnchor constraintAnchor6 : constraintAnchorMo2572EcrQTnpuWeU.m2536RSAaYb()) {
                ConstraintWidget constraintWidget2 = constraintAnchor6.f3141RSAaYb;
                int i3 = i + 1;
                boolean zM2832zyhKqkFVOX = m2832zyhKqkFVOX(i3, constraintWidget2);
                if (constraintWidget2.m2565EcrQTnpuW() && zM2832zyhKqkFVOX) {
                    ConstraintWidgetContainer.m2663hKqkFVOX(i3, constraintWidget2, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY = constraintWidget2.m2587RSAaY();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM2587RSAaY != dimensionBehaviour || zM2832zyhKqkFVOX) {
                    if (!constraintWidget2.m2565EcrQTnpuW()) {
                        ConstraintAnchor constraintAnchor7 = constraintWidget2.f3246VOXoBRSAaYb;
                        if (constraintAnchor6 == constraintAnchor7 && constraintWidget2.f3184zyhKq.f3146jtfZsNJMlC == null) {
                            int iM2550jtfZsNJMlC = constraintAnchor7.m2550jtfZsNJMlC() + iM2554oBRSAaY;
                            constraintWidget2.m2573LdHgwGPDj(iM2550jtfZsNJMlC, constraintWidget2.m2606x6428a58a() + iM2550jtfZsNJMlC);
                            m2827EcrQTnpuWeUzy(i3, constraintWidget2, measurer, z);
                        } else {
                            ConstraintAnchor constraintAnchor8 = constraintWidget2.f3184zyhKq;
                            if (constraintAnchor6 == constraintAnchor8 && constraintAnchor7.f3146jtfZsNJMlC == null) {
                                int iM2550jtfZsNJMlC2 = iM2554oBRSAaY - constraintAnchor8.m2550jtfZsNJMlC();
                                constraintWidget2.m2573LdHgwGPDj(iM2550jtfZsNJMlC2 - constraintWidget2.m2606x6428a58a(), iM2550jtfZsNJMlC2);
                                m2827EcrQTnpuWeUzy(i3, constraintWidget2, measurer, z);
                            } else if (constraintAnchor6 == constraintAnchor7 && (constraintAnchor3 = constraintAnchor8.f3146jtfZsNJMlC) != null && constraintAnchor3.m2549zyhKq() && !constraintWidget2.m2574Cixm()) {
                                m2828RSAaYb(i3, measurer, constraintWidget2, z);
                            }
                        }
                    }
                } else if (constraintWidget2.m2587RSAaY() == dimensionBehaviour && constraintWidget2.f3217EcrQTnpuWeUz >= 0 && constraintWidget2.f3256hKqkFVOX >= 0 && (constraintWidget2.m2653Cixm() == 8 || (constraintWidget2.f3238xm == 0 && constraintWidget2.m2603sNJMlCixm() == 0.0f))) {
                    if (!constraintWidget2.m2574Cixm() && !constraintWidget2.m2645JMlC() && ((constraintAnchor6 == constraintWidget2.f3246VOXoBRSAaYb && (constraintAnchor5 = constraintWidget2.f3184zyhKq.f3146jtfZsNJMlC) != null && constraintAnchor5.m2549zyhKq()) || (constraintAnchor6 == constraintWidget2.f3184zyhKq && (constraintAnchor4 = constraintWidget2.f3246VOXoBRSAaYb.f3146jtfZsNJMlC) != null && constraintAnchor4.m2549zyhKq()))) {
                        if (!constraintWidget2.m2574Cixm()) {
                            m2835oBRSAaY(i3, constraintWidget, measurer, constraintWidget2, z);
                        }
                    }
                }
            }
        }
        if (constraintWidget instanceof Guideline) {
            return;
        }
        if (constraintAnchorMo2572EcrQTnpuWeU2.m2536RSAaYb() != null && constraintAnchorMo2572EcrQTnpuWeU2.m2549zyhKq()) {
            for (ConstraintAnchor constraintAnchor9 : constraintAnchorMo2572EcrQTnpuWeU2.m2536RSAaYb()) {
                ConstraintWidget constraintWidget3 = constraintAnchor9.f3141RSAaYb;
                int i4 = i + 1;
                boolean zM2832zyhKqkFVOX2 = m2832zyhKqkFVOX(i4, constraintWidget3);
                if (constraintWidget3.m2565EcrQTnpuW() && zM2832zyhKqkFVOX2) {
                    ConstraintWidgetContainer.m2663hKqkFVOX(i4, constraintWidget3, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
                }
                boolean z2 = (constraintAnchor9 == constraintWidget3.f3246VOXoBRSAaYb && (constraintAnchor2 = constraintWidget3.f3184zyhKq.f3146jtfZsNJMlC) != null && constraintAnchor2.m2549zyhKq()) || (constraintAnchor9 == constraintWidget3.f3184zyhKq && (constraintAnchor = constraintWidget3.f3246VOXoBRSAaYb.f3146jtfZsNJMlC) != null && constraintAnchor.m2549zyhKq());
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY2 = constraintWidget3.m2587RSAaY();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM2587RSAaY2 != dimensionBehaviour2 || zM2832zyhKqkFVOX2) {
                    if (!constraintWidget3.m2565EcrQTnpuW()) {
                        ConstraintAnchor constraintAnchor10 = constraintWidget3.f3246VOXoBRSAaYb;
                        if (constraintAnchor9 == constraintAnchor10 && constraintWidget3.f3184zyhKq.f3146jtfZsNJMlC == null) {
                            int iM2550jtfZsNJMlC3 = constraintAnchor10.m2550jtfZsNJMlC() + iM2554oBRSAaY2;
                            constraintWidget3.m2573LdHgwGPDj(iM2550jtfZsNJMlC3, constraintWidget3.m2606x6428a58a() + iM2550jtfZsNJMlC3);
                            m2827EcrQTnpuWeUzy(i4, constraintWidget3, measurer, z);
                        } else {
                            ConstraintAnchor constraintAnchor11 = constraintWidget3.f3184zyhKq;
                            if (constraintAnchor9 == constraintAnchor11 && constraintAnchor10.f3146jtfZsNJMlC == null) {
                                int iM2550jtfZsNJMlC4 = iM2554oBRSAaY2 - constraintAnchor11.m2550jtfZsNJMlC();
                                constraintWidget3.m2573LdHgwGPDj(iM2550jtfZsNJMlC4 - constraintWidget3.m2606x6428a58a(), iM2550jtfZsNJMlC4);
                                m2827EcrQTnpuWeUzy(i4, constraintWidget3, measurer, z);
                            } else if (z2 && !constraintWidget3.m2574Cixm()) {
                                m2828RSAaYb(i4, measurer, constraintWidget3, z);
                            }
                        }
                    }
                } else if (constraintWidget3.m2587RSAaY() == dimensionBehaviour2 && constraintWidget3.f3217EcrQTnpuWeUz >= 0 && constraintWidget3.f3256hKqkFVOX >= 0 && (constraintWidget3.m2653Cixm() == 8 || (constraintWidget3.f3238xm == 0 && constraintWidget3.m2603sNJMlCixm() == 0.0f))) {
                    if (!constraintWidget3.m2574Cixm() && !constraintWidget3.m2645JMlC() && z2 && !constraintWidget3.m2574Cixm()) {
                        m2835oBRSAaY(i4, constraintWidget, measurer, constraintWidget3, z);
                    }
                }
            }
        }
        constraintWidget.m2579AaYbLdH();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m2828RSAaYb(int i, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget, boolean z) {
        float fM2619EcrQTnpuWeUz = constraintWidget.m2619EcrQTnpuWeUz();
        int iM2554oBRSAaY = constraintWidget.f3246VOXoBRSAaYb.f3146jtfZsNJMlC.m2554oBRSAaY();
        int iM2554oBRSAaY2 = constraintWidget.f3184zyhKq.f3146jtfZsNJMlC.m2554oBRSAaY();
        int iM2550jtfZsNJMlC = constraintWidget.f3246VOXoBRSAaYb.m2550jtfZsNJMlC() + iM2554oBRSAaY;
        int iM2550jtfZsNJMlC2 = iM2554oBRSAaY2 - constraintWidget.f3184zyhKq.m2550jtfZsNJMlC();
        if (iM2554oBRSAaY == iM2554oBRSAaY2) {
            fM2619EcrQTnpuWeUz = 0.5f;
        } else {
            iM2554oBRSAaY = iM2550jtfZsNJMlC;
            iM2554oBRSAaY2 = iM2550jtfZsNJMlC2;
        }
        int iM2606x6428a58a = constraintWidget.m2606x6428a58a();
        int i2 = (iM2554oBRSAaY2 - iM2554oBRSAaY) - iM2606x6428a58a;
        if (iM2554oBRSAaY > iM2554oBRSAaY2) {
            i2 = (iM2554oBRSAaY - iM2554oBRSAaY2) - iM2606x6428a58a;
        }
        int i3 = ((int) (i2 > 0 ? (fM2619EcrQTnpuWeUz * i2) + 0.5f : fM2619EcrQTnpuWeUz * i2)) + iM2554oBRSAaY;
        int i4 = i3 + iM2606x6428a58a;
        if (iM2554oBRSAaY > iM2554oBRSAaY2) {
            i4 = i3 - iM2606x6428a58a;
        }
        constraintWidget.m2573LdHgwGPDj(i3, i4);
        m2827EcrQTnpuWeUzy(i + 1, constraintWidget, measurer, z);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m2829lCixm(int i, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        ConstraintAnchor constraintAnchor3;
        ConstraintAnchor constraintAnchor4;
        ConstraintAnchor constraintAnchor5;
        if (constraintWidget.m2568x30d4d93a()) {
            return;
        }
        f3413ixm++;
        if (!(constraintWidget instanceof ConstraintWidgetContainer) && constraintWidget.m2565EcrQTnpuW()) {
            int i2 = i + 1;
            if (m2832zyhKqkFVOX(i2, constraintWidget)) {
                ConstraintWidgetContainer.m2663hKqkFVOX(i2, constraintWidget, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU = constraintWidget.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.TOP);
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU2 = constraintWidget.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM);
        int iM2554oBRSAaY = constraintAnchorMo2572EcrQTnpuWeU.m2554oBRSAaY();
        int iM2554oBRSAaY2 = constraintAnchorMo2572EcrQTnpuWeU2.m2554oBRSAaY();
        if (constraintAnchorMo2572EcrQTnpuWeU.m2536RSAaYb() != null && constraintAnchorMo2572EcrQTnpuWeU.m2549zyhKq()) {
            for (ConstraintAnchor constraintAnchor6 : constraintAnchorMo2572EcrQTnpuWeU.m2536RSAaYb()) {
                ConstraintWidget constraintWidget2 = constraintAnchor6.f3141RSAaYb;
                int i3 = i + 1;
                boolean zM2832zyhKqkFVOX = m2832zyhKqkFVOX(i3, constraintWidget2);
                if (constraintWidget2.m2565EcrQTnpuW() && zM2832zyhKqkFVOX) {
                    ConstraintWidgetContainer.m2663hKqkFVOX(i3, constraintWidget2, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM2580zyhKq = constraintWidget2.m2580zyhKq();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM2580zyhKq != dimensionBehaviour || zM2832zyhKqkFVOX) {
                    if (!constraintWidget2.m2565EcrQTnpuW()) {
                        ConstraintAnchor constraintAnchor7 = constraintWidget2.f3212sNJMlCixm;
                        if (constraintAnchor6 == constraintAnchor7 && constraintWidget2.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC == null) {
                            int iM2550jtfZsNJMlC = constraintAnchor7.m2550jtfZsNJMlC() + iM2554oBRSAaY;
                            constraintWidget2.m2586puWeUzyh(iM2550jtfZsNJMlC, constraintWidget2.m2662hKqkFVOX() + iM2550jtfZsNJMlC);
                            m2829lCixm(i3, constraintWidget2, measurer);
                        } else {
                            ConstraintAnchor constraintAnchor8 = constraintWidget2.f3207YbLdHgwGPDjtfZsN;
                            if (constraintAnchor6 == constraintAnchor8 && constraintAnchor8.f3146jtfZsNJMlC == null) {
                                int iM2550jtfZsNJMlC2 = iM2554oBRSAaY - constraintAnchor8.m2550jtfZsNJMlC();
                                constraintWidget2.m2586puWeUzyh(iM2550jtfZsNJMlC2 - constraintWidget2.m2662hKqkFVOX(), iM2550jtfZsNJMlC2);
                                m2829lCixm(i3, constraintWidget2, measurer);
                            } else if (constraintAnchor6 == constraintAnchor7 && (constraintAnchor3 = constraintAnchor8.f3146jtfZsNJMlC) != null && constraintAnchor3.m2549zyhKq()) {
                                m2833jtfZsNJMlC(i3, measurer, constraintWidget2);
                            }
                        }
                    }
                } else if (constraintWidget2.m2580zyhKq() == dimensionBehaviour && constraintWidget2.f3230LdHgwGPDjtfZsNJM >= 0 && constraintWidget2.f3191RSAaY >= 0 && (constraintWidget2.m2653Cixm() == 8 || (constraintWidget2.f3202sNJMlCixm == 0 && constraintWidget2.m2603sNJMlCixm() == 0.0f))) {
                    if (!constraintWidget2.m2592kFVOXoBRSAaY() && !constraintWidget2.m2645JMlC() && ((constraintAnchor6 == constraintWidget2.f3212sNJMlCixm && (constraintAnchor5 = constraintWidget2.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC) != null && constraintAnchor5.m2549zyhKq()) || (constraintAnchor6 == constraintWidget2.f3207YbLdHgwGPDjtfZsN && (constraintAnchor4 = constraintWidget2.f3212sNJMlCixm.f3146jtfZsNJMlC) != null && constraintAnchor4.m2549zyhKq()))) {
                        if (!constraintWidget2.m2592kFVOXoBRSAaY()) {
                            m2834qkFVOXoBRSAaY(i3, constraintWidget, measurer, constraintWidget2);
                        }
                    }
                }
            }
        }
        if (constraintWidget instanceof Guideline) {
            return;
        }
        if (constraintAnchorMo2572EcrQTnpuWeU2.m2536RSAaYb() != null && constraintAnchorMo2572EcrQTnpuWeU2.m2549zyhKq()) {
            for (ConstraintAnchor constraintAnchor9 : constraintAnchorMo2572EcrQTnpuWeU2.m2536RSAaYb()) {
                ConstraintWidget constraintWidget3 = constraintAnchor9.f3141RSAaYb;
                int i4 = i + 1;
                boolean zM2832zyhKqkFVOX2 = m2832zyhKqkFVOX(i4, constraintWidget3);
                if (constraintWidget3.m2565EcrQTnpuW() && zM2832zyhKqkFVOX2) {
                    ConstraintWidgetContainer.m2663hKqkFVOX(i4, constraintWidget3, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
                }
                boolean z = (constraintAnchor9 == constraintWidget3.f3212sNJMlCixm && (constraintAnchor2 = constraintWidget3.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC) != null && constraintAnchor2.m2549zyhKq()) || (constraintAnchor9 == constraintWidget3.f3207YbLdHgwGPDjtfZsN && (constraintAnchor = constraintWidget3.f3212sNJMlCixm.f3146jtfZsNJMlC) != null && constraintAnchor.m2549zyhKq());
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM2580zyhKq2 = constraintWidget3.m2580zyhKq();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviourM2580zyhKq2 != dimensionBehaviour2 || zM2832zyhKqkFVOX2) {
                    if (!constraintWidget3.m2565EcrQTnpuW()) {
                        ConstraintAnchor constraintAnchor10 = constraintWidget3.f3212sNJMlCixm;
                        if (constraintAnchor9 == constraintAnchor10 && constraintWidget3.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC == null) {
                            int iM2550jtfZsNJMlC3 = constraintAnchor10.m2550jtfZsNJMlC() + iM2554oBRSAaY2;
                            constraintWidget3.m2586puWeUzyh(iM2550jtfZsNJMlC3, constraintWidget3.m2662hKqkFVOX() + iM2550jtfZsNJMlC3);
                            m2829lCixm(i4, constraintWidget3, measurer);
                        } else {
                            ConstraintAnchor constraintAnchor11 = constraintWidget3.f3207YbLdHgwGPDjtfZsN;
                            if (constraintAnchor9 == constraintAnchor11 && constraintAnchor10.f3146jtfZsNJMlC == null) {
                                int iM2550jtfZsNJMlC4 = iM2554oBRSAaY2 - constraintAnchor11.m2550jtfZsNJMlC();
                                constraintWidget3.m2586puWeUzyh(iM2550jtfZsNJMlC4 - constraintWidget3.m2662hKqkFVOX(), iM2550jtfZsNJMlC4);
                                m2829lCixm(i4, constraintWidget3, measurer);
                            } else if (z && !constraintWidget3.m2592kFVOXoBRSAaY()) {
                                m2833jtfZsNJMlC(i4, measurer, constraintWidget3);
                            }
                        }
                    }
                } else if (constraintWidget3.m2580zyhKq() == dimensionBehaviour2 && constraintWidget3.f3230LdHgwGPDjtfZsNJM >= 0 && constraintWidget3.f3191RSAaY >= 0 && (constraintWidget3.m2653Cixm() == 8 || (constraintWidget3.f3202sNJMlCixm == 0 && constraintWidget3.m2603sNJMlCixm() == 0.0f))) {
                    if (!constraintWidget3.m2592kFVOXoBRSAaY() && !constraintWidget3.m2645JMlC() && z && !constraintWidget3.m2592kFVOXoBRSAaY()) {
                        m2834qkFVOXoBRSAaY(i4, constraintWidget, measurer, constraintWidget3);
                    }
                }
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU3 = constraintWidget.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BASELINE);
        if (constraintAnchorMo2572EcrQTnpuWeU3.m2536RSAaYb() != null && constraintAnchorMo2572EcrQTnpuWeU3.m2549zyhKq()) {
            int iM2554oBRSAaY3 = constraintAnchorMo2572EcrQTnpuWeU3.m2554oBRSAaY();
            for (ConstraintAnchor constraintAnchor12 : constraintAnchorMo2572EcrQTnpuWeU3.m2536RSAaYb()) {
                ConstraintWidget constraintWidget4 = constraintAnchor12.f3141RSAaYb;
                int i5 = i + 1;
                boolean zM2832zyhKqkFVOX3 = m2832zyhKqkFVOX(i5, constraintWidget4);
                if (constraintWidget4.m2565EcrQTnpuW() && zM2832zyhKqkFVOX3) {
                    ConstraintWidgetContainer.m2663hKqkFVOX(i5, constraintWidget4, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
                }
                if (constraintWidget4.m2580zyhKq() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || zM2832zyhKqkFVOX3) {
                    if (!constraintWidget4.m2565EcrQTnpuW() && constraintAnchor12 == constraintWidget4.f3247Cixm) {
                        constraintWidget4.m2648bLdHgwGPDjtfZs(constraintAnchor12.m2550jtfZsNJMlC() + iM2554oBRSAaY3);
                        m2829lCixm(i5, constraintWidget4, measurer);
                    }
                }
            }
        }
        constraintWidget.m2660oBRSAaYb();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m2830ixm(int i, Barrier barrier, BasicMeasure.Measurer measurer, int i2, boolean z) {
        if (barrier.m2526oBRSAaYbLdHgwGPDj()) {
            if (i2 == 0) {
                m2827EcrQTnpuWeUzy(i + 1, barrier, measurer, z);
            } else {
                m2829lCixm(i + 1, barrier, measurer);
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static void m2831puWeUzyhK(ConstraintWidgetContainer constraintWidgetContainer, BasicMeasure.Measurer measurer) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY = constraintWidgetContainer.m2587RSAaY();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2580zyhKq = constraintWidgetContainer.m2580zyhKq();
        f3412EcrQTnpuWeUzy = 0;
        f3413ixm = 0;
        constraintWidgetContainer.m2631sNJMlC();
        ArrayList arrayListM2793VOXoBRSAa = constraintWidgetContainer.m2793VOXoBRSAa();
        int size = arrayListM2793VOXoBRSAa.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintWidget) arrayListM2793VOXoBRSAa.get(i)).m2631sNJMlC();
        }
        boolean zM2689oBRSAaYbLdHgw = constraintWidgetContainer.m2689oBRSAaYbLdHgw();
        if (dimensionBehaviourM2587RSAaY == ConstraintWidget.DimensionBehaviour.FIXED) {
            constraintWidgetContainer.m2573LdHgwGPDj(0, constraintWidgetContainer.m2606x6428a58a());
        } else {
            constraintWidgetContainer.m2639HgwGPDjtfZsNJMl(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i2);
            if (constraintWidget instanceof Guideline) {
                Guideline guideline = (Guideline) constraintWidget;
                if (guideline.m2761ixm() == 1) {
                    if (guideline.m2758oBRSAaYbLdHgwGPDj() != -1) {
                        guideline.m2752GPDjtfZsNJ(guideline.m2758oBRSAaYbLdHgwGPDj());
                    } else if (guideline.m2753xa7fb02d5() != -1 && constraintWidgetContainer.mo2516hKqkFVOXoB()) {
                        guideline.m2752GPDjtfZsNJ(constraintWidgetContainer.m2606x6428a58a() - guideline.m2753xa7fb02d5());
                    } else if (constraintWidgetContainer.mo2516hKqkFVOXoB()) {
                        guideline.m2752GPDjtfZsNJ((int) ((guideline.m2754fZsNJMlCixm() * constraintWidgetContainer.m2606x6428a58a()) + 0.5f));
                    }
                    z = true;
                }
            } else if ((constraintWidget instanceof Barrier) && ((Barrier) constraintWidget).m2527hKqkFVOX() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i3);
                if (constraintWidget2 instanceof Guideline) {
                    Guideline guideline2 = (Guideline) constraintWidget2;
                    if (guideline2.m2761ixm() == 1) {
                        m2827EcrQTnpuWeUzy(0, guideline2, measurer, zM2689oBRSAaYbLdHgw);
                    }
                }
            }
        }
        m2827EcrQTnpuWeUzy(0, constraintWidgetContainer, measurer, zM2689oBRSAaYbLdHgw);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i4);
                if (constraintWidget3 instanceof Barrier) {
                    Barrier barrier = (Barrier) constraintWidget3;
                    if (barrier.m2527hKqkFVOX() == 0) {
                        m2830ixm(0, barrier, measurer, 0, zM2689oBRSAaYbLdHgw);
                    }
                }
            }
        }
        if (dimensionBehaviourM2580zyhKq == ConstraintWidget.DimensionBehaviour.FIXED) {
            constraintWidgetContainer.m2586puWeUzyh(0, constraintWidgetContainer.m2662hKqkFVOX());
        } else {
            constraintWidgetContainer.m2636Cixm(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget4 = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i5);
            if (constraintWidget4 instanceof Guideline) {
                Guideline guideline3 = (Guideline) constraintWidget4;
                if (guideline3.m2761ixm() == 0) {
                    if (guideline3.m2758oBRSAaYbLdHgwGPDj() != -1) {
                        guideline3.m2752GPDjtfZsNJ(guideline3.m2758oBRSAaYbLdHgwGPDj());
                    } else if (guideline3.m2753xa7fb02d5() != -1 && constraintWidgetContainer.mo2528jtfZsNJMl()) {
                        guideline3.m2752GPDjtfZsNJ(constraintWidgetContainer.m2662hKqkFVOX() - guideline3.m2753xa7fb02d5());
                    } else if (constraintWidgetContainer.mo2528jtfZsNJMl()) {
                        guideline3.m2752GPDjtfZsNJ((int) ((guideline3.m2754fZsNJMlCixm() * constraintWidgetContainer.m2662hKqkFVOX()) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((constraintWidget4 instanceof Barrier) && ((Barrier) constraintWidget4).m2527hKqkFVOX() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i6);
                if (constraintWidget5 instanceof Guideline) {
                    Guideline guideline4 = (Guideline) constraintWidget5;
                    if (guideline4.m2761ixm() == 0) {
                        m2829lCixm(1, guideline4, measurer);
                    }
                }
            }
        }
        m2829lCixm(0, constraintWidgetContainer, measurer);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i7);
                if (constraintWidget6 instanceof Barrier) {
                    Barrier barrier2 = (Barrier) constraintWidget6;
                    if (barrier2.m2527hKqkFVOX() == 1) {
                        m2830ixm(0, barrier2, measurer, 1, zM2689oBRSAaYbLdHgw);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            ConstraintWidget constraintWidget7 = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i8);
            if (constraintWidget7.m2565EcrQTnpuW() && m2832zyhKqkFVOX(0, constraintWidget7)) {
                ConstraintWidgetContainer.m2663hKqkFVOX(0, constraintWidget7, measurer, f3414zyhKqkFVOX, BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
                if (!(constraintWidget7 instanceof Guideline)) {
                    m2827EcrQTnpuWeUzy(0, constraintWidget7, measurer, zM2689oBRSAaYbLdHgw);
                    m2829lCixm(0, constraintWidget7, measurer);
                } else if (((Guideline) constraintWidget7).m2761ixm() == 0) {
                    m2829lCixm(0, constraintWidget7, measurer);
                } else {
                    m2827EcrQTnpuWeUzy(0, constraintWidget7, measurer, zM2689oBRSAaYbLdHgw);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m2832zyhKqkFVOX(int i, ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY = constraintWidget.m2587RSAaY();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2580zyhKq = constraintWidget.m2580zyhKq();
        ConstraintWidgetContainer constraintWidgetContainer = constraintWidget.m2608OXoBRSAa() != null ? (ConstraintWidgetContainer) constraintWidget.m2608OXoBRSAa() : null;
        if (constraintWidgetContainer != null) {
            constraintWidgetContainer.m2587RSAaY();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (constraintWidgetContainer != null) {
            constraintWidgetContainer.m2580zyhKq();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z = dimensionBehaviourM2587RSAaY == dimensionBehaviour5 || constraintWidget.mo2516hKqkFVOXoB() || dimensionBehaviourM2587RSAaY == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviourM2587RSAaY == (dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f3238xm == 0 && constraintWidget.f3198SAaYbLdH == 0.0f && constraintWidget.m2656tfZsNJMlCixm(0)) || (dimensionBehaviourM2587RSAaY == dimensionBehaviour2 && constraintWidget.f3238xm == 1 && constraintWidget.m2567(0, constraintWidget.m2606x6428a58a()));
        boolean z2 = dimensionBehaviourM2580zyhKq == dimensionBehaviour5 || constraintWidget.mo2528jtfZsNJMl() || dimensionBehaviourM2580zyhKq == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviourM2580zyhKq == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) && constraintWidget.f3202sNJMlCixm == 0 && constraintWidget.f3198SAaYbLdH == 0.0f && constraintWidget.m2656tfZsNJMlCixm(1)) || (dimensionBehaviourM2587RSAaY == dimensionBehaviour && constraintWidget.f3202sNJMlCixm == 1 && constraintWidget.m2567(1, constraintWidget.m2662hKqkFVOX()));
        if (constraintWidget.f3198SAaYbLdH <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m2833jtfZsNJMlC(int i, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget) {
        float fM2651VOXoBRSAaYb = constraintWidget.m2651VOXoBRSAaYb();
        int iM2554oBRSAaY = constraintWidget.f3212sNJMlCixm.f3146jtfZsNJMlC.m2554oBRSAaY();
        int iM2554oBRSAaY2 = constraintWidget.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC.m2554oBRSAaY();
        int iM2550jtfZsNJMlC = constraintWidget.f3212sNJMlCixm.m2550jtfZsNJMlC() + iM2554oBRSAaY;
        int iM2550jtfZsNJMlC2 = iM2554oBRSAaY2 - constraintWidget.f3207YbLdHgwGPDjtfZsN.m2550jtfZsNJMlC();
        if (iM2554oBRSAaY == iM2554oBRSAaY2) {
            fM2651VOXoBRSAaYb = 0.5f;
        } else {
            iM2554oBRSAaY = iM2550jtfZsNJMlC;
            iM2554oBRSAaY2 = iM2550jtfZsNJMlC2;
        }
        int iM2662hKqkFVOX = constraintWidget.m2662hKqkFVOX();
        int i2 = (iM2554oBRSAaY2 - iM2554oBRSAaY) - iM2662hKqkFVOX;
        if (iM2554oBRSAaY > iM2554oBRSAaY2) {
            i2 = (iM2554oBRSAaY - iM2554oBRSAaY2) - iM2662hKqkFVOX;
        }
        int i3 = (int) (i2 > 0 ? (fM2651VOXoBRSAaYb * i2) + 0.5f : fM2651VOXoBRSAaYb * i2);
        int i4 = iM2554oBRSAaY + i3;
        int i5 = i4 + iM2662hKqkFVOX;
        if (iM2554oBRSAaY > iM2554oBRSAaY2) {
            i4 = iM2554oBRSAaY - i3;
            i5 = i4 - iM2662hKqkFVOX;
        }
        constraintWidget.m2586puWeUzyh(i4, i5);
        m2829lCixm(i + 1, constraintWidget, measurer);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m2834qkFVOXoBRSAaY(int i, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget2) {
        float fM2651VOXoBRSAaYb = constraintWidget2.m2651VOXoBRSAaYb();
        int iM2554oBRSAaY = constraintWidget2.f3212sNJMlCixm.f3146jtfZsNJMlC.m2554oBRSAaY() + constraintWidget2.f3212sNJMlCixm.m2550jtfZsNJMlC();
        int iM2554oBRSAaY2 = constraintWidget2.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC.m2554oBRSAaY() - constraintWidget2.f3207YbLdHgwGPDjtfZsN.m2550jtfZsNJMlC();
        if (iM2554oBRSAaY2 >= iM2554oBRSAaY) {
            int iM2662hKqkFVOX = constraintWidget2.m2662hKqkFVOX();
            if (constraintWidget2.m2653Cixm() != 8) {
                int i2 = constraintWidget2.f3202sNJMlCixm;
                if (i2 == 2) {
                    iM2662hKqkFVOX = (int) (fM2651VOXoBRSAaYb * 0.5f * (constraintWidget instanceof ConstraintWidgetContainer ? constraintWidget.m2662hKqkFVOX() : constraintWidget.m2608OXoBRSAa().m2662hKqkFVOX()));
                } else if (i2 == 0) {
                    iM2662hKqkFVOX = iM2554oBRSAaY2 - iM2554oBRSAaY;
                }
                iM2662hKqkFVOX = Math.max(constraintWidget2.f3191RSAaY, iM2662hKqkFVOX);
                int i3 = constraintWidget2.f3230LdHgwGPDjtfZsNJM;
                if (i3 > 0) {
                    iM2662hKqkFVOX = Math.min(i3, iM2662hKqkFVOX);
                }
            }
            int i4 = iM2554oBRSAaY + ((int) ((fM2651VOXoBRSAaYb * ((iM2554oBRSAaY2 - iM2554oBRSAaY) - iM2662hKqkFVOX)) + 0.5f));
            constraintWidget2.m2586puWeUzyh(i4, iM2662hKqkFVOX + i4);
            m2829lCixm(i + 1, constraintWidget2, measurer);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m2835oBRSAaY(int i, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget2, boolean z) {
        float fM2619EcrQTnpuWeUz = constraintWidget2.m2619EcrQTnpuWeUz();
        int iM2554oBRSAaY = constraintWidget2.f3246VOXoBRSAaYb.f3146jtfZsNJMlC.m2554oBRSAaY() + constraintWidget2.f3246VOXoBRSAaYb.m2550jtfZsNJMlC();
        int iM2554oBRSAaY2 = constraintWidget2.f3184zyhKq.f3146jtfZsNJMlC.m2554oBRSAaY() - constraintWidget2.f3184zyhKq.m2550jtfZsNJMlC();
        if (iM2554oBRSAaY2 >= iM2554oBRSAaY) {
            int iM2606x6428a58a = constraintWidget2.m2606x6428a58a();
            if (constraintWidget2.m2653Cixm() != 8) {
                int i2 = constraintWidget2.f3238xm;
                if (i2 == 2) {
                    iM2606x6428a58a = (int) (constraintWidget2.m2619EcrQTnpuWeUz() * 0.5f * (constraintWidget instanceof ConstraintWidgetContainer ? constraintWidget.m2606x6428a58a() : constraintWidget.m2608OXoBRSAa().m2606x6428a58a()));
                } else if (i2 == 0) {
                    iM2606x6428a58a = iM2554oBRSAaY2 - iM2554oBRSAaY;
                }
                iM2606x6428a58a = Math.max(constraintWidget2.f3256hKqkFVOX, iM2606x6428a58a);
                int i3 = constraintWidget2.f3217EcrQTnpuWeUz;
                if (i3 > 0) {
                    iM2606x6428a58a = Math.min(i3, iM2606x6428a58a);
                }
            }
            int i4 = iM2554oBRSAaY + ((int) ((fM2619EcrQTnpuWeUz * ((iM2554oBRSAaY2 - iM2554oBRSAaY) - iM2606x6428a58a)) + 0.5f));
            constraintWidget2.m2573LdHgwGPDj(i4, iM2606x6428a58a + i4);
            m2827EcrQTnpuWeUzy(i + 1, constraintWidget2, measurer, z);
        }
    }
}
