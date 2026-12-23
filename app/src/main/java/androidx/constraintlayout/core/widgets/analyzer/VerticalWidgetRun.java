package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Helper;

/* JADX INFO: loaded from: classes.dex */
public class VerticalWidgetRun extends WidgetRun {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public DimensionDependency f3425DjtfZs;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public DependencyNode f3426YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3427zyhKqkFVOX;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f3427zyhKqkFVOX = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3427zyhKqkFVOX[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3427zyhKqkFVOX[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public VerticalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f3426YbLdHgwGPDjtfZsN = dependencyNode;
        this.f3425DjtfZs = null;
        this.f3448puWeUzyhK.f3401oBRSAaY = DependencyNode.Type.TOP;
        this.f3446lCixm.f3401oBRSAaY = DependencyNode.Type.BOTTOM;
        dependencyNode.f3401oBRSAaY = DependencyNode.Type.BASELINE;
        this.f3450jtfZsNJMlC = 1;
    }

    public String toString() {
        return "VerticalRun " + this.f3443EcrQTnpuWeUzy.m2594lCixm();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo2801RSAaYb() {
        ConstraintWidget constraintWidgetM2608OXoBRSAa;
        ConstraintWidget constraintWidgetM2608OXoBRSAa2;
        ConstraintWidget constraintWidget = this.f3443EcrQTnpuWeUzy;
        if (constraintWidget.f3223zyhKqkFVOX) {
            this.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
        }
        if (!this.f3452oBRSAaY.f3393fZsNJMl) {
            this.f3444RSAaYb = this.f3443EcrQTnpuWeUzy.m2580zyhKq();
            if (this.f3443EcrQTnpuWeUzy.m2585LdHgwGPDjtfZ()) {
                this.f3425DjtfZs = new BaselineDimensionDependency(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f3444RSAaYb;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM2608OXoBRSAa2 = this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa()) != null && constraintWidgetM2608OXoBRSAa2.m2580zyhKq() == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int iM2662hKqkFVOX = (constraintWidgetM2608OXoBRSAa2.m2662hKqkFVOX() - this.f3443EcrQTnpuWeUzy.f3212sNJMlCixm.m2550jtfZsNJMlC()) - this.f3443EcrQTnpuWeUzy.f3207YbLdHgwGPDjtfZsN.m2550jtfZsNJMlC();
                    m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, constraintWidgetM2608OXoBRSAa2.f3237jtfZsNJMlC.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.f3212sNJMlCixm.m2550jtfZsNJMlC());
                    m2859EcrQTnpuWeUzy(this.f3446lCixm, constraintWidgetM2608OXoBRSAa2.f3237jtfZsNJMlC.f3446lCixm, -this.f3443EcrQTnpuWeUzy.f3207YbLdHgwGPDjtfZsN.m2550jtfZsNJMlC());
                    this.f3452oBRSAaY.mo2825RSAaYb(iM2662hKqkFVOX);
                    return;
                }
                if (this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f3452oBRSAaY.mo2825RSAaYb(this.f3443EcrQTnpuWeUzy.m2662hKqkFVOX());
                }
            }
        } else if (this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidgetM2608OXoBRSAa = this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa()) != null && constraintWidgetM2608OXoBRSAa.m2580zyhKq() == ConstraintWidget.DimensionBehaviour.FIXED) {
            m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, constraintWidgetM2608OXoBRSAa.f3237jtfZsNJMlC.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.f3212sNJMlCixm.m2550jtfZsNJMlC());
            m2859EcrQTnpuWeUzy(this.f3446lCixm, constraintWidgetM2608OXoBRSAa.f3237jtfZsNJMlC.f3446lCixm, -this.f3443EcrQTnpuWeUzy.f3207YbLdHgwGPDjtfZsN.m2550jtfZsNJMlC());
            return;
        }
        DimensionDependency dimensionDependency = this.f3452oBRSAaY;
        boolean z = dimensionDependency.f3393fZsNJMl;
        if (z) {
            ConstraintWidget constraintWidget2 = this.f3443EcrQTnpuWeUzy;
            if (constraintWidget2.f3223zyhKqkFVOX) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f3189LdHgwGPDjtfZ;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f3146jtfZsNJMlC;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f3146jtfZsNJMlC != null) {
                    if (constraintWidget2.m2592kFVOXoBRSAaY()) {
                        this.f3448puWeUzyhK.f3399jtfZsNJMlC = this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[2].m2550jtfZsNJMlC();
                        this.f3446lCixm.f3399jtfZsNJMlC = -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[3].m2550jtfZsNJMlC();
                    } else {
                        DependencyNode dependencyNodeM2865puWeUzyhK = m2865puWeUzyhK(this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[2]);
                        if (dependencyNodeM2865puWeUzyhK != null) {
                            m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, dependencyNodeM2865puWeUzyhK, this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[2].m2550jtfZsNJMlC());
                        }
                        DependencyNode dependencyNodeM2865puWeUzyhK2 = m2865puWeUzyhK(this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[3]);
                        if (dependencyNodeM2865puWeUzyhK2 != null) {
                            m2859EcrQTnpuWeUzy(this.f3446lCixm, dependencyNodeM2865puWeUzyhK2, -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[3].m2550jtfZsNJMlC());
                        }
                        this.f3448puWeUzyhK.f3390EcrQTnpuWeUzy = true;
                        this.f3446lCixm.f3390EcrQTnpuWeUzy = true;
                    }
                    if (this.f3443EcrQTnpuWeUzy.m2585LdHgwGPDjtfZ()) {
                        m2859EcrQTnpuWeUzy(this.f3426YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2649zyhKqkFVOX());
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeM2865puWeUzyhK3 = m2865puWeUzyhK(constraintAnchor);
                    if (dependencyNodeM2865puWeUzyhK3 != null) {
                        m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, dependencyNodeM2865puWeUzyhK3, this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[2].m2550jtfZsNJMlC());
                        m2859EcrQTnpuWeUzy(this.f3446lCixm, this.f3448puWeUzyhK, this.f3452oBRSAaY.f3400qkFVOXoBRSAaY);
                        if (this.f3443EcrQTnpuWeUzy.m2585LdHgwGPDjtfZ()) {
                            m2859EcrQTnpuWeUzy(this.f3426YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2649zyhKqkFVOX());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.f3146jtfZsNJMlC != null) {
                    DependencyNode dependencyNodeM2865puWeUzyhK4 = m2865puWeUzyhK(constraintAnchor3);
                    if (dependencyNodeM2865puWeUzyhK4 != null) {
                        m2859EcrQTnpuWeUzy(this.f3446lCixm, dependencyNodeM2865puWeUzyhK4, -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[3].m2550jtfZsNJMlC());
                        m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, this.f3446lCixm, -this.f3452oBRSAaY.f3400qkFVOXoBRSAaY);
                    }
                    if (this.f3443EcrQTnpuWeUzy.m2585LdHgwGPDjtfZ()) {
                        m2859EcrQTnpuWeUzy(this.f3426YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2649zyhKqkFVOX());
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.f3146jtfZsNJMlC != null) {
                    DependencyNode dependencyNodeM2865puWeUzyhK5 = m2865puWeUzyhK(constraintAnchor4);
                    if (dependencyNodeM2865puWeUzyhK5 != null) {
                        m2859EcrQTnpuWeUzy(this.f3426YbLdHgwGPDjtfZsN, dependencyNodeM2865puWeUzyhK5, 0);
                        m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, this.f3426YbLdHgwGPDjtfZsN, -this.f3443EcrQTnpuWeUzy.m2649zyhKqkFVOX());
                        m2859EcrQTnpuWeUzy(this.f3446lCixm, this.f3448puWeUzyhK, this.f3452oBRSAaY.f3400qkFVOXoBRSAaY);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof Helper) || constraintWidget2.m2608OXoBRSAa() == null || this.f3443EcrQTnpuWeUzy.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.CENTER).f3146jtfZsNJMlC != null) {
                    return;
                }
                m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa().f3237jtfZsNJMlC.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2655Cixm());
                m2859EcrQTnpuWeUzy(this.f3446lCixm, this.f3448puWeUzyhK, this.f3452oBRSAaY.f3400qkFVOXoBRSAaY);
                if (this.f3443EcrQTnpuWeUzy.m2585LdHgwGPDjtfZ()) {
                    m2859EcrQTnpuWeUzy(this.f3426YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2649zyhKqkFVOX());
                    return;
                }
                return;
            }
        }
        if (z || this.f3444RSAaYb != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            dimensionDependency.m2824EcrQTnpuWeUzy(this);
        } else {
            ConstraintWidget constraintWidget3 = this.f3443EcrQTnpuWeUzy;
            int i = constraintWidget3.f3202sNJMlCixm;
            if (i == 2) {
                ConstraintWidget constraintWidgetM2608OXoBRSAa3 = constraintWidget3.m2608OXoBRSAa();
                if (constraintWidgetM2608OXoBRSAa3 != null) {
                    DimensionDependency dimensionDependency2 = constraintWidgetM2608OXoBRSAa3.f3237jtfZsNJMlC.f3452oBRSAaY;
                    this.f3452oBRSAaY.f3391DjtfZs.add(dimensionDependency2);
                    dimensionDependency2.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                    DimensionDependency dimensionDependency3 = this.f3452oBRSAaY;
                    dimensionDependency3.f3390EcrQTnpuWeUzy = true;
                    dimensionDependency3.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
                    this.f3452oBRSAaY.f3398YbLdHgwGPDjtfZsN.add(this.f3446lCixm);
                }
            } else if (i == 3 && !constraintWidget3.m2592kFVOXoBRSAaY()) {
                ConstraintWidget constraintWidget4 = this.f3443EcrQTnpuWeUzy;
                if (constraintWidget4.f3238xm != 3) {
                    DimensionDependency dimensionDependency4 = constraintWidget4.f3245oBRSAaY.f3452oBRSAaY;
                    this.f3452oBRSAaY.f3391DjtfZs.add(dimensionDependency4);
                    dimensionDependency4.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                    DimensionDependency dimensionDependency5 = this.f3452oBRSAaY;
                    dimensionDependency5.f3390EcrQTnpuWeUzy = true;
                    dimensionDependency5.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
                    this.f3452oBRSAaY.f3398YbLdHgwGPDjtfZsN.add(this.f3446lCixm);
                }
            }
        }
        ConstraintWidget constraintWidget5 = this.f3443EcrQTnpuWeUzy;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget5.f3189LdHgwGPDjtfZ;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f3146jtfZsNJMlC;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f3146jtfZsNJMlC != null) {
            if (constraintWidget5.m2592kFVOXoBRSAaY()) {
                this.f3448puWeUzyhK.f3399jtfZsNJMlC = this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[2].m2550jtfZsNJMlC();
                this.f3446lCixm.f3399jtfZsNJMlC = -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[3].m2550jtfZsNJMlC();
            } else {
                DependencyNode dependencyNodeM2865puWeUzyhK6 = m2865puWeUzyhK(this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[2]);
                DependencyNode dependencyNodeM2865puWeUzyhK7 = m2865puWeUzyhK(this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[3]);
                if (dependencyNodeM2865puWeUzyhK6 != null) {
                    dependencyNodeM2865puWeUzyhK6.m2824EcrQTnpuWeUzy(this);
                }
                if (dependencyNodeM2865puWeUzyhK7 != null) {
                    dependencyNodeM2865puWeUzyhK7.m2824EcrQTnpuWeUzy(this);
                }
                this.f3445fZsNJMl = WidgetRun.RunType.CENTER;
            }
            if (this.f3443EcrQTnpuWeUzy.m2585LdHgwGPDjtfZ()) {
                m2864ixm(this.f3426YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK, 1, this.f3425DjtfZs);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode dependencyNodeM2865puWeUzyhK8 = m2865puWeUzyhK(constraintAnchor5);
            if (dependencyNodeM2865puWeUzyhK8 != null) {
                m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, dependencyNodeM2865puWeUzyhK8, this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[2].m2550jtfZsNJMlC());
                m2864ixm(this.f3446lCixm, this.f3448puWeUzyhK, 1, this.f3452oBRSAaY);
                if (this.f3443EcrQTnpuWeUzy.m2585LdHgwGPDjtfZ()) {
                    m2864ixm(this.f3426YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK, 1, this.f3425DjtfZs);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f3444RSAaYb;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3 && this.f3443EcrQTnpuWeUzy.m2603sNJMlCixm() > 0.0f) {
                    HorizontalWidgetRun horizontalWidgetRun = this.f3443EcrQTnpuWeUzy.f3245oBRSAaY;
                    if (horizontalWidgetRun.f3444RSAaYb == dimensionBehaviour3) {
                        horizontalWidgetRun.f3452oBRSAaY.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                        this.f3452oBRSAaY.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3245oBRSAaY.f3452oBRSAaY);
                        this.f3452oBRSAaY.f3397zyhKqkFVOX = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f3146jtfZsNJMlC != null) {
                DependencyNode dependencyNodeM2865puWeUzyhK9 = m2865puWeUzyhK(constraintAnchor7);
                if (dependencyNodeM2865puWeUzyhK9 != null) {
                    m2859EcrQTnpuWeUzy(this.f3446lCixm, dependencyNodeM2865puWeUzyhK9, -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[3].m2550jtfZsNJMlC());
                    m2864ixm(this.f3448puWeUzyhK, this.f3446lCixm, -1, this.f3452oBRSAaY);
                    if (this.f3443EcrQTnpuWeUzy.m2585LdHgwGPDjtfZ()) {
                        m2864ixm(this.f3426YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK, 1, this.f3425DjtfZs);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f3146jtfZsNJMlC != null) {
                    DependencyNode dependencyNodeM2865puWeUzyhK10 = m2865puWeUzyhK(constraintAnchor8);
                    if (dependencyNodeM2865puWeUzyhK10 != null) {
                        m2859EcrQTnpuWeUzy(this.f3426YbLdHgwGPDjtfZsN, dependencyNodeM2865puWeUzyhK10, 0);
                        m2864ixm(this.f3448puWeUzyhK, this.f3426YbLdHgwGPDjtfZsN, -1, this.f3425DjtfZs);
                        m2864ixm(this.f3446lCixm, this.f3448puWeUzyhK, 1, this.f3452oBRSAaY);
                    }
                } else if (!(constraintWidget5 instanceof Helper) && constraintWidget5.m2608OXoBRSAa() != null) {
                    m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa().f3237jtfZsNJMlC.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2655Cixm());
                    m2864ixm(this.f3446lCixm, this.f3448puWeUzyhK, 1, this.f3452oBRSAaY);
                    if (this.f3443EcrQTnpuWeUzy.m2585LdHgwGPDjtfZ()) {
                        m2864ixm(this.f3426YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK, 1, this.f3425DjtfZs);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.f3444RSAaYb;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5 && this.f3443EcrQTnpuWeUzy.m2603sNJMlCixm() > 0.0f) {
                        HorizontalWidgetRun horizontalWidgetRun2 = this.f3443EcrQTnpuWeUzy.f3245oBRSAaY;
                        if (horizontalWidgetRun2.f3444RSAaYb == dimensionBehaviour5) {
                            horizontalWidgetRun2.f3452oBRSAaY.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                            this.f3452oBRSAaY.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3245oBRSAaY.f3452oBRSAaY);
                            this.f3452oBRSAaY.f3397zyhKqkFVOX = this;
                        }
                    }
                }
            }
        }
        if (this.f3452oBRSAaY.f3391DjtfZs.size() == 0) {
            this.f3452oBRSAaY.f3395ixm = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo2804qkFVOXoB() {
        return this.f3444RSAaYb != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3443EcrQTnpuWeUzy.f3202sNJMlCixm == 0;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2805zyhKqkFVOX(Dependency dependency) {
        float f;
        float fM2603sNJMlCixm;
        float fM2603sNJMlCixm2;
        int i;
        int i2 = AnonymousClass1.f3427zyhKqkFVOX[this.f3445fZsNJMl.ordinal()];
        if (i2 == 1) {
            m2861EcrQTnpuWeU(dependency);
        } else if (i2 == 2) {
            m2863RSAaYbLdHgwGP(dependency);
        } else if (i2 == 3) {
            ConstraintWidget constraintWidget = this.f3443EcrQTnpuWeUzy;
            m2867zyhKq(dependency, constraintWidget.f3212sNJMlCixm, constraintWidget.f3207YbLdHgwGPDjtfZsN, 1);
            return;
        }
        DimensionDependency dimensionDependency = this.f3452oBRSAaY;
        if (dimensionDependency.f3395ixm && !dimensionDependency.f3393fZsNJMl && this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f3443EcrQTnpuWeUzy;
            int i3 = constraintWidget2.f3202sNJMlCixm;
            if (i3 == 2) {
                ConstraintWidget constraintWidgetM2608OXoBRSAa = constraintWidget2.m2608OXoBRSAa();
                if (constraintWidgetM2608OXoBRSAa != null) {
                    DimensionDependency dimensionDependency2 = constraintWidgetM2608OXoBRSAa.f3237jtfZsNJMlC.f3452oBRSAaY;
                    if (dimensionDependency2.f3393fZsNJMl) {
                        this.f3452oBRSAaY.mo2825RSAaYb((int) ((dimensionDependency2.f3400qkFVOXoBRSAaY * this.f3443EcrQTnpuWeUzy.f3248jtfZsNJMlC) + 0.5f));
                    }
                }
            } else if (i3 == 3 && constraintWidget2.f3245oBRSAaY.f3452oBRSAaY.f3393fZsNJMl) {
                int iM2638AaYbLdHgwGPDjtfZ = constraintWidget2.m2638AaYbLdHgwGPDjtfZ();
                if (iM2638AaYbLdHgwGPDjtfZ != -1) {
                    if (iM2638AaYbLdHgwGPDjtfZ == 0) {
                        ConstraintWidget constraintWidget3 = this.f3443EcrQTnpuWeUzy;
                        fM2603sNJMlCixm2 = constraintWidget3.f3245oBRSAaY.f3452oBRSAaY.f3400qkFVOXoBRSAaY * constraintWidget3.m2603sNJMlCixm();
                        i = (int) (fM2603sNJMlCixm2 + 0.5f);
                    } else if (iM2638AaYbLdHgwGPDjtfZ != 1) {
                        i = 0;
                    } else {
                        ConstraintWidget constraintWidget4 = this.f3443EcrQTnpuWeUzy;
                        f = constraintWidget4.f3245oBRSAaY.f3452oBRSAaY.f3400qkFVOXoBRSAaY;
                        fM2603sNJMlCixm = constraintWidget4.m2603sNJMlCixm();
                    }
                    this.f3452oBRSAaY.mo2825RSAaYb(i);
                } else {
                    ConstraintWidget constraintWidget5 = this.f3443EcrQTnpuWeUzy;
                    f = constraintWidget5.f3245oBRSAaY.f3452oBRSAaY.f3400qkFVOXoBRSAaY;
                    fM2603sNJMlCixm = constraintWidget5.m2603sNJMlCixm();
                }
                fM2603sNJMlCixm2 = f / fM2603sNJMlCixm;
                i = (int) (fM2603sNJMlCixm2 + 0.5f);
                this.f3452oBRSAaY.mo2825RSAaYb(i);
            }
        }
        DependencyNode dependencyNode = this.f3448puWeUzyhK;
        if (dependencyNode.f3395ixm) {
            DependencyNode dependencyNode2 = this.f3446lCixm;
            if (dependencyNode2.f3395ixm) {
                if (dependencyNode.f3393fZsNJMl && dependencyNode2.f3393fZsNJMl && this.f3452oBRSAaY.f3393fZsNJMl) {
                    return;
                }
                if (!this.f3452oBRSAaY.f3393fZsNJMl && this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.f3443EcrQTnpuWeUzy;
                    if (constraintWidget6.f3238xm == 0 && !constraintWidget6.m2592kFVOXoBRSAaY()) {
                        DependencyNode dependencyNode3 = (DependencyNode) this.f3448puWeUzyhK.f3391DjtfZs.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) this.f3446lCixm.f3391DjtfZs.get(0);
                        int i4 = dependencyNode3.f3400qkFVOXoBRSAaY;
                        DependencyNode dependencyNode5 = this.f3448puWeUzyhK;
                        int i5 = i4 + dependencyNode5.f3399jtfZsNJMlC;
                        int i6 = dependencyNode4.f3400qkFVOXoBRSAaY + this.f3446lCixm.f3399jtfZsNJMlC;
                        dependencyNode5.mo2825RSAaYb(i5);
                        this.f3446lCixm.mo2825RSAaYb(i6);
                        this.f3452oBRSAaY.mo2825RSAaYb(i6 - i5);
                        return;
                    }
                }
                if (!this.f3452oBRSAaY.f3393fZsNJMl && this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f3449zyhKqkFVOX == 1 && this.f3448puWeUzyhK.f3391DjtfZs.size() > 0 && this.f3446lCixm.f3391DjtfZs.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) this.f3448puWeUzyhK.f3391DjtfZs.get(0);
                    int i7 = (((DependencyNode) this.f3446lCixm.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY + this.f3446lCixm.f3399jtfZsNJMlC) - (dependencyNode6.f3400qkFVOXoBRSAaY + this.f3448puWeUzyhK.f3399jtfZsNJMlC);
                    DimensionDependency dimensionDependency3 = this.f3452oBRSAaY;
                    int i8 = dimensionDependency3.f3411qkFVOXoB;
                    if (i7 < i8) {
                        dimensionDependency3.mo2825RSAaYb(i7);
                    } else {
                        dimensionDependency3.mo2825RSAaYb(i8);
                    }
                }
                if (this.f3452oBRSAaY.f3393fZsNJMl && this.f3448puWeUzyhK.f3391DjtfZs.size() > 0 && this.f3446lCixm.f3391DjtfZs.size() > 0) {
                    DependencyNode dependencyNode7 = (DependencyNode) this.f3448puWeUzyhK.f3391DjtfZs.get(0);
                    DependencyNode dependencyNode8 = (DependencyNode) this.f3446lCixm.f3391DjtfZs.get(0);
                    int i9 = dependencyNode7.f3400qkFVOXoBRSAaY + this.f3448puWeUzyhK.f3399jtfZsNJMlC;
                    int i10 = dependencyNode8.f3400qkFVOXoBRSAaY + this.f3446lCixm.f3399jtfZsNJMlC;
                    float fM2651VOXoBRSAaYb = this.f3443EcrQTnpuWeUzy.m2651VOXoBRSAaYb();
                    if (dependencyNode7 == dependencyNode8) {
                        i9 = dependencyNode7.f3400qkFVOXoBRSAaY;
                        i10 = dependencyNode8.f3400qkFVOXoBRSAaY;
                        fM2651VOXoBRSAaYb = 0.5f;
                    }
                    this.f3448puWeUzyhK.mo2825RSAaYb((int) (i9 + 0.5f + (((i10 - i9) - this.f3452oBRSAaY.f3400qkFVOXoBRSAaY) * fM2651VOXoBRSAaYb)));
                    this.f3446lCixm.mo2825RSAaYb(this.f3448puWeUzyhK.f3400qkFVOXoBRSAaY + this.f3452oBRSAaY.f3400qkFVOXoBRSAaY);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo2806jtfZsNJMlC() {
        this.f3447ixm = null;
        this.f3448puWeUzyhK.m2826ixm();
        this.f3446lCixm.m2826ixm();
        this.f3426YbLdHgwGPDjtfZsN.m2826ixm();
        this.f3452oBRSAaY.m2826ixm();
        this.f3451qkFVOXoBRSAaY = false;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m2848zyhKqkFVOX() {
        this.f3451qkFVOXoBRSAaY = false;
        this.f3448puWeUzyhK.m2826ixm();
        this.f3448puWeUzyhK.f3393fZsNJMl = false;
        this.f3446lCixm.m2826ixm();
        this.f3446lCixm.f3393fZsNJMl = false;
        this.f3426YbLdHgwGPDjtfZsN.m2826ixm();
        this.f3426YbLdHgwGPDjtfZsN.f3393fZsNJMl = false;
        this.f3452oBRSAaY.f3393fZsNJMl = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo2809oBRSAaY() {
        DependencyNode dependencyNode = this.f3448puWeUzyhK;
        if (dependencyNode.f3393fZsNJMl) {
            this.f3443EcrQTnpuWeUzy.m2575xb6ca75cb(dependencyNode.f3400qkFVOXoBRSAaY);
        }
    }
}
