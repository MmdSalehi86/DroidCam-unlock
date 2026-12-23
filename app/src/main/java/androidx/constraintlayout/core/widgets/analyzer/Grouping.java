package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class Grouping {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static WidgetGroup m2836EcrQTnpuWeUzy(ArrayList arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            WidgetGroup widgetGroup = (WidgetGroup) arrayList.get(i2);
            if (i == widgetGroup.f3429EcrQTnpuWeUzy) {
                return widgetGroup;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m2837RSAaYb(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        return (dimensionBehaviour3 == dimensionBehaviour7 || dimensionBehaviour3 == (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != dimensionBehaviour6)) || (dimensionBehaviour4 == dimensionBehaviour7 || dimensionBehaviour4 == (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != dimensionBehaviour5));
    }

    /* JADX WARN: Code duplicated, block: B:168:0x034c  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m2838ixm(ConstraintWidgetContainer constraintWidgetContainer, BasicMeasure.Measurer measurer) {
        WidgetGroup widgetGroup;
        boolean z;
        WidgetGroup widgetGroup2;
        ArrayList arrayListM2793VOXoBRSAa = constraintWidgetContainer.m2793VOXoBRSAa();
        int size = arrayListM2793VOXoBRSAa.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i2);
            if (!m2837RSAaYb(constraintWidgetContainer.m2587RSAaY(), constraintWidgetContainer.m2580zyhKq(), constraintWidget.m2587RSAaY(), constraintWidget.m2580zyhKq()) || (constraintWidget instanceof Flow)) {
                return false;
            }
        }
        Metrics metrics = constraintWidgetContainer.f3285sNJMlCixm;
        if (metrics != null) {
            metrics.f2493lCixm++;
        }
        int i3 = 0;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i3 < size) {
            ConstraintWidget constraintWidget2 = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i3);
            if (!m2837RSAaYb(constraintWidgetContainer.m2587RSAaY(), constraintWidgetContainer.m2580zyhKq(), constraintWidget2.m2587RSAaY(), constraintWidget2.m2580zyhKq())) {
                ConstraintWidgetContainer.m2663hKqkFVOX(i, constraintWidget2, measurer, constraintWidgetContainer.f3293ZsNJMlCi, BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
            }
            boolean z2 = constraintWidget2 instanceof Guideline;
            if (z2) {
                Guideline guideline = (Guideline) constraintWidget2;
                if (guideline.m2761ixm() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(guideline);
                }
                if (guideline.m2761ixm() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(guideline);
                }
            }
            if (constraintWidget2 instanceof HelperWidget) {
                if (constraintWidget2 instanceof Barrier) {
                    Barrier barrier = (Barrier) constraintWidget2;
                    if (barrier.m2527hKqkFVOX() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(barrier);
                    }
                    if (barrier.m2527hKqkFVOX() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(barrier);
                    }
                } else {
                    HelperWidget helperWidget = (HelperWidget) constraintWidget2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(helperWidget);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(helperWidget);
                }
            }
            if (constraintWidget2.f3246VOXoBRSAaYb.f3146jtfZsNJMlC == null && constraintWidget2.f3184zyhKq.f3146jtfZsNJMlC == null && !z2 && !(constraintWidget2 instanceof Barrier)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(constraintWidget2);
            }
            if (constraintWidget2.f3212sNJMlCixm.f3146jtfZsNJMlC == null && constraintWidget2.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC == null && constraintWidget2.f3247Cixm.f3146jtfZsNJMlC == null && !z2 && !(constraintWidget2 instanceof Barrier)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(constraintWidget2);
            }
            i3++;
            i = 0;
        }
        ArrayList arrayList7 = new ArrayList();
        if (arrayList != null) {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj = arrayList.get(i4);
                i4++;
                m2839zyhKqkFVOX((Guideline) obj, 0, arrayList7, null);
            }
        }
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                HelperWidget helperWidget2 = (HelperWidget) obj2;
                WidgetGroup widgetGroupM2839zyhKqkFVOX = m2839zyhKqkFVOX(helperWidget2, 0, arrayList7, null);
                helperWidget2.m2765VOXoBRSAa(arrayList7, 0, widgetGroupM2839zyhKqkFVOX);
                widgetGroupM2839zyhKqkFVOX.m2849EcrQTnpuWeUzy(arrayList7);
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.LEFT);
        if (constraintAnchorMo2572EcrQTnpuWeU.m2536RSAaYb() != null) {
            Iterator it = constraintAnchorMo2572EcrQTnpuWeU.m2536RSAaYb().iterator();
            while (it.hasNext()) {
                m2839zyhKqkFVOX(((ConstraintAnchor) it.next()).f3141RSAaYb, 0, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU2 = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT);
        if (constraintAnchorMo2572EcrQTnpuWeU2.m2536RSAaYb() != null) {
            Iterator it2 = constraintAnchorMo2572EcrQTnpuWeU2.m2536RSAaYb().iterator();
            while (it2.hasNext()) {
                m2839zyhKqkFVOX(((ConstraintAnchor) it2.next()).f3141RSAaYb, 0, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU3 = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.CENTER);
        if (constraintAnchorMo2572EcrQTnpuWeU3.m2536RSAaYb() != null) {
            Iterator it3 = constraintAnchorMo2572EcrQTnpuWeU3.m2536RSAaYb().iterator();
            while (it3.hasNext()) {
                m2839zyhKqkFVOX(((ConstraintAnchor) it3.next()).f3141RSAaYb, 0, arrayList7, null);
            }
        }
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj3 = arrayList5.get(i6);
                i6++;
                m2839zyhKqkFVOX((ConstraintWidget) obj3, 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj4 = arrayList3.get(i7);
                i7++;
                m2839zyhKqkFVOX((Guideline) obj4, 1, arrayList7, null);
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            int i8 = 0;
            while (i8 < size6) {
                Object obj5 = arrayList4.get(i8);
                i8++;
                HelperWidget helperWidget3 = (HelperWidget) obj5;
                WidgetGroup widgetGroupM2839zyhKqkFVOX2 = m2839zyhKqkFVOX(helperWidget3, 1, arrayList7, null);
                helperWidget3.m2765VOXoBRSAa(arrayList7, 1, widgetGroupM2839zyhKqkFVOX2);
                widgetGroupM2839zyhKqkFVOX2.m2849EcrQTnpuWeUzy(arrayList7);
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU4 = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.TOP);
        if (constraintAnchorMo2572EcrQTnpuWeU4.m2536RSAaYb() != null) {
            Iterator it4 = constraintAnchorMo2572EcrQTnpuWeU4.m2536RSAaYb().iterator();
            while (it4.hasNext()) {
                m2839zyhKqkFVOX(((ConstraintAnchor) it4.next()).f3141RSAaYb, 1, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU5 = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BASELINE);
        if (constraintAnchorMo2572EcrQTnpuWeU5.m2536RSAaYb() != null) {
            Iterator it5 = constraintAnchorMo2572EcrQTnpuWeU5.m2536RSAaYb().iterator();
            while (it5.hasNext()) {
                m2839zyhKqkFVOX(((ConstraintAnchor) it5.next()).f3141RSAaYb, 1, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU6 = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM);
        if (constraintAnchorMo2572EcrQTnpuWeU6.m2536RSAaYb() != null) {
            Iterator it6 = constraintAnchorMo2572EcrQTnpuWeU6.m2536RSAaYb().iterator();
            while (it6.hasNext()) {
                m2839zyhKqkFVOX(((ConstraintAnchor) it6.next()).f3141RSAaYb, 1, arrayList7, null);
            }
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU7 = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.CENTER);
        if (constraintAnchorMo2572EcrQTnpuWeU7.m2536RSAaYb() != null) {
            Iterator it7 = constraintAnchorMo2572EcrQTnpuWeU7.m2536RSAaYb().iterator();
            while (it7.hasNext()) {
                m2839zyhKqkFVOX(((ConstraintAnchor) it7.next()).f3141RSAaYb, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            int size7 = arrayList6.size();
            int i9 = 0;
            while (i9 < size7) {
                Object obj6 = arrayList6.get(i9);
                i9++;
                m2839zyhKqkFVOX((ConstraintWidget) obj6, 1, arrayList7, null);
            }
        }
        for (int i10 = 0; i10 < size; i10++) {
            ConstraintWidget constraintWidget3 = (ConstraintWidget) arrayListM2793VOXoBRSAa.get(i10);
            if (constraintWidget3.m2616xm()) {
                WidgetGroup widgetGroupM2836EcrQTnpuWeUzy = m2836EcrQTnpuWeUzy(arrayList7, constraintWidget3.f3199TnpuWeUzyhK);
                WidgetGroup widgetGroupM2836EcrQTnpuWeUzy2 = m2836EcrQTnpuWeUzy(arrayList7, constraintWidget3.f3226npuWeUzy);
                if (widgetGroupM2836EcrQTnpuWeUzy != null && widgetGroupM2836EcrQTnpuWeUzy2 != null) {
                    widgetGroupM2836EcrQTnpuWeUzy.m2857qkFVOXoBRSAaY(0, widgetGroupM2836EcrQTnpuWeUzy2);
                    widgetGroupM2836EcrQTnpuWeUzy2.m2852lCixm(2);
                    arrayList7.remove(widgetGroupM2836EcrQTnpuWeUzy);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (constraintWidgetContainer.m2587RSAaY() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            int size8 = arrayList7.size();
            widgetGroup = null;
            int i11 = 0;
            int i12 = 0;
            while (i12 < size8) {
                Object obj7 = arrayList7.get(i12);
                i12++;
                WidgetGroup widgetGroup3 = (WidgetGroup) obj7;
                if (widgetGroup3.m2850RSAaYb() != 1) {
                    widgetGroup3.m2854puWeUzyhK(false);
                    int iM2856jtfZsNJMlC = widgetGroup3.m2856jtfZsNJMlC(constraintWidgetContainer.m2675Cixm(), 0);
                    if (iM2856jtfZsNJMlC > i11) {
                        widgetGroup = widgetGroup3;
                        i11 = iM2856jtfZsNJMlC;
                    }
                }
            }
            if (widgetGroup != null) {
                constraintWidgetContainer.m2630qkFVOXoBRSAaY(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidgetContainer.m2607xb182ba07(i11);
                widgetGroup.m2854puWeUzyhK(true);
            } else {
                widgetGroup = null;
            }
        } else {
            widgetGroup = null;
        }
        if (constraintWidgetContainer.m2580zyhKq() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            int size9 = arrayList7.size();
            widgetGroup2 = null;
            int i13 = 0;
            int i14 = 0;
            while (i13 < size9) {
                Object obj8 = arrayList7.get(i13);
                i13++;
                WidgetGroup widgetGroup4 = (WidgetGroup) obj8;
                if (widgetGroup4.m2850RSAaYb() != 0) {
                    widgetGroup4.m2854puWeUzyhK(false);
                    int iM2856jtfZsNJMlC2 = widgetGroup4.m2856jtfZsNJMlC(constraintWidgetContainer.m2675Cixm(), 1);
                    if (iM2856jtfZsNJMlC2 > i14) {
                        widgetGroup2 = widgetGroup4;
                        i14 = iM2856jtfZsNJMlC2;
                    }
                }
            }
            z = true;
            if (widgetGroup2 != null) {
                constraintWidgetContainer.m2643sNJMlCi(ConstraintWidget.DimensionBehaviour.FIXED);
                constraintWidgetContainer.m2625EcrQTnpuWeUzyhK(i14);
                widgetGroup2.m2854puWeUzyhK(true);
            }
            if (widgetGroup == null || widgetGroup2 != null) {
                return z;
            }
            return false;
        }
        z = true;
        widgetGroup2 = null;
        if (widgetGroup == null) {
        }
        return z;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static WidgetGroup m2839zyhKqkFVOX(ConstraintWidget constraintWidget, int i, ArrayList arrayList, WidgetGroup widgetGroup) {
        int iM2766ixm;
        int i2 = i == 0 ? constraintWidget.f3199TnpuWeUzyhK : constraintWidget.f3226npuWeUzy;
        if (i2 != -1 && (widgetGroup == null || i2 != widgetGroup.f3429EcrQTnpuWeUzy)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                WidgetGroup widgetGroup2 = (WidgetGroup) arrayList.get(i3);
                if (widgetGroup2.m2853ixm() == i2) {
                    if (widgetGroup != null) {
                        widgetGroup.m2857qkFVOXoBRSAaY(i, widgetGroup2);
                        arrayList.remove(widgetGroup);
                    }
                    widgetGroup = widgetGroup2;
                    break;
                }
            }
        } else if (i2 != -1) {
            return widgetGroup;
        }
        if (widgetGroup == null) {
            if ((constraintWidget instanceof HelperWidget) && (iM2766ixm = ((HelperWidget) constraintWidget).m2766ixm(i)) != -1) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    WidgetGroup widgetGroup3 = (WidgetGroup) arrayList.get(i4);
                    if (widgetGroup3.m2853ixm() == iM2766ixm) {
                        widgetGroup = widgetGroup3;
                        break;
                    }
                }
            }
            if (widgetGroup == null) {
                widgetGroup = new WidgetGroup(i);
            }
            arrayList.add(widgetGroup);
        }
        if (widgetGroup.m2855zyhKqkFVOX(constraintWidget)) {
            if (constraintWidget instanceof Guideline) {
                Guideline guideline = (Guideline) constraintWidget;
                guideline.m2760VOXoBRSAa().m2545ixm(guideline.m2761ixm() == 0 ? 1 : 0, arrayList, widgetGroup);
            }
            if (i == 0) {
                constraintWidget.f3199TnpuWeUzyhK = widgetGroup.m2853ixm();
                constraintWidget.f3246VOXoBRSAaYb.m2545ixm(i, arrayList, widgetGroup);
                constraintWidget.f3184zyhKq.m2545ixm(i, arrayList, widgetGroup);
            } else {
                constraintWidget.f3226npuWeUzy = widgetGroup.m2853ixm();
                constraintWidget.f3212sNJMlCixm.m2545ixm(i, arrayList, widgetGroup);
                constraintWidget.f3247Cixm.m2545ixm(i, arrayList, widgetGroup);
                constraintWidget.f3207YbLdHgwGPDjtfZsN.m2545ixm(i, arrayList, widgetGroup);
            }
            constraintWidget.f3249Cixm.m2545ixm(i, arrayList, widgetGroup);
        }
        return widgetGroup;
    }
}
