package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Helper;

/* JADX INFO: loaded from: classes.dex */
public class HorizontalWidgetRun extends WidgetRun {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int[] f3415YbLdHgwGPDjtfZsN = new int[2];

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3416zyhKqkFVOX;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f3416zyhKqkFVOX = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3416zyhKqkFVOX[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3416zyhKqkFVOX[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public HorizontalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f3448puWeUzyhK.f3401oBRSAaY = DependencyNode.Type.LEFT;
        this.f3446lCixm.f3401oBRSAaY = DependencyNode.Type.RIGHT;
        this.f3450jtfZsNJMlC = 0;
    }

    public String toString() {
        return "HorizontalRun " + this.f3443EcrQTnpuWeUzy.m2594lCixm();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo2801RSAaYb() {
        ConstraintWidget constraintWidgetM2608OXoBRSAa;
        ConstraintWidget constraintWidgetM2608OXoBRSAa2;
        ConstraintWidget constraintWidget = this.f3443EcrQTnpuWeUzy;
        if (constraintWidget.f3223zyhKqkFVOX) {
            this.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
        }
        if (this.f3452oBRSAaY.f3393fZsNJMl) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f3444RSAaYb;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (constraintWidgetM2608OXoBRSAa = this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa()) != null && (constraintWidgetM2608OXoBRSAa.m2587RSAaY() == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetM2608OXoBRSAa.m2587RSAaY() == dimensionBehaviour2)) {
                m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, constraintWidgetM2608OXoBRSAa.f3245oBRSAaY.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.f3246VOXoBRSAaYb.m2550jtfZsNJMlC());
                m2859EcrQTnpuWeUzy(this.f3446lCixm, constraintWidgetM2608OXoBRSAa.f3245oBRSAaY.f3446lCixm, -this.f3443EcrQTnpuWeUzy.f3184zyhKq.m2550jtfZsNJMlC());
                return;
            }
        } else {
            ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY = this.f3443EcrQTnpuWeUzy.m2587RSAaY();
            this.f3444RSAaYb = dimensionBehaviourM2587RSAaY;
            if (dimensionBehaviourM2587RSAaY != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviourM2587RSAaY == dimensionBehaviour3 && (constraintWidgetM2608OXoBRSAa2 = this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa()) != null && (constraintWidgetM2608OXoBRSAa2.m2587RSAaY() == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetM2608OXoBRSAa2.m2587RSAaY() == dimensionBehaviour3)) {
                    int iM2606x6428a58a = (constraintWidgetM2608OXoBRSAa2.m2606x6428a58a() - this.f3443EcrQTnpuWeUzy.f3246VOXoBRSAaYb.m2550jtfZsNJMlC()) - this.f3443EcrQTnpuWeUzy.f3184zyhKq.m2550jtfZsNJMlC();
                    m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, constraintWidgetM2608OXoBRSAa2.f3245oBRSAaY.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.f3246VOXoBRSAaYb.m2550jtfZsNJMlC());
                    m2859EcrQTnpuWeUzy(this.f3446lCixm, constraintWidgetM2608OXoBRSAa2.f3245oBRSAaY.f3446lCixm, -this.f3443EcrQTnpuWeUzy.f3184zyhKq.m2550jtfZsNJMlC());
                    this.f3452oBRSAaY.mo2825RSAaYb(iM2606x6428a58a);
                    return;
                }
                if (this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.FIXED) {
                    this.f3452oBRSAaY.mo2825RSAaYb(this.f3443EcrQTnpuWeUzy.m2606x6428a58a());
                }
            }
        }
        DimensionDependency dimensionDependency = this.f3452oBRSAaY;
        if (dimensionDependency.f3393fZsNJMl) {
            ConstraintWidget constraintWidget2 = this.f3443EcrQTnpuWeUzy;
            if (constraintWidget2.f3223zyhKqkFVOX) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.f3189LdHgwGPDjtfZ;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f3146jtfZsNJMlC;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f3146jtfZsNJMlC != null) {
                    if (constraintWidget2.m2574Cixm()) {
                        this.f3448puWeUzyhK.f3399jtfZsNJMlC = this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[0].m2550jtfZsNJMlC();
                        this.f3446lCixm.f3399jtfZsNJMlC = -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[1].m2550jtfZsNJMlC();
                        return;
                    }
                    DependencyNode dependencyNodeM2865puWeUzyhK = m2865puWeUzyhK(this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[0]);
                    if (dependencyNodeM2865puWeUzyhK != null) {
                        m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, dependencyNodeM2865puWeUzyhK, this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[0].m2550jtfZsNJMlC());
                    }
                    DependencyNode dependencyNodeM2865puWeUzyhK2 = m2865puWeUzyhK(this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[1]);
                    if (dependencyNodeM2865puWeUzyhK2 != null) {
                        m2859EcrQTnpuWeUzy(this.f3446lCixm, dependencyNodeM2865puWeUzyhK2, -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[1].m2550jtfZsNJMlC());
                    }
                    this.f3448puWeUzyhK.f3390EcrQTnpuWeUzy = true;
                    this.f3446lCixm.f3390EcrQTnpuWeUzy = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeM2865puWeUzyhK3 = m2865puWeUzyhK(constraintAnchor);
                    if (dependencyNodeM2865puWeUzyhK3 != null) {
                        m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, dependencyNodeM2865puWeUzyhK3, this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[0].m2550jtfZsNJMlC());
                        m2859EcrQTnpuWeUzy(this.f3446lCixm, this.f3448puWeUzyhK, this.f3452oBRSAaY.f3400qkFVOXoBRSAaY);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.f3146jtfZsNJMlC != null) {
                    DependencyNode dependencyNodeM2865puWeUzyhK4 = m2865puWeUzyhK(constraintAnchor3);
                    if (dependencyNodeM2865puWeUzyhK4 != null) {
                        m2859EcrQTnpuWeUzy(this.f3446lCixm, dependencyNodeM2865puWeUzyhK4, -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[1].m2550jtfZsNJMlC());
                        m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, this.f3446lCixm, -this.f3452oBRSAaY.f3400qkFVOXoBRSAaY);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof Helper) || constraintWidget2.m2608OXoBRSAa() == null || this.f3443EcrQTnpuWeUzy.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.CENTER).f3146jtfZsNJMlC != null) {
                    return;
                }
                m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa().f3245oBRSAaY.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2634ixm());
                m2859EcrQTnpuWeUzy(this.f3446lCixm, this.f3448puWeUzyhK, this.f3452oBRSAaY.f3400qkFVOXoBRSAaY);
                return;
            }
        }
        if (this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget3 = this.f3443EcrQTnpuWeUzy;
            int i = constraintWidget3.f3238xm;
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
            } else if (i == 3) {
                if (constraintWidget3.f3202sNJMlCixm == 3) {
                    this.f3448puWeUzyhK.f3397zyhKqkFVOX = this;
                    this.f3446lCixm.f3397zyhKqkFVOX = this;
                    VerticalWidgetRun verticalWidgetRun = constraintWidget3.f3237jtfZsNJMlC;
                    verticalWidgetRun.f3448puWeUzyhK.f3397zyhKqkFVOX = this;
                    verticalWidgetRun.f3446lCixm.f3397zyhKqkFVOX = this;
                    dimensionDependency.f3397zyhKqkFVOX = this;
                    if (constraintWidget3.m2592kFVOXoBRSAaY()) {
                        this.f3452oBRSAaY.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY);
                        this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                        VerticalWidgetRun verticalWidgetRun2 = this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC;
                        verticalWidgetRun2.f3452oBRSAaY.f3397zyhKqkFVOX = this;
                        this.f3452oBRSAaY.f3391DjtfZs.add(verticalWidgetRun2.f3448puWeUzyhK);
                        this.f3452oBRSAaY.f3391DjtfZs.add(this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3446lCixm);
                        this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3448puWeUzyhK.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                        this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3446lCixm.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                    } else if (this.f3443EcrQTnpuWeUzy.m2574Cixm()) {
                        this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.f3391DjtfZs.add(this.f3452oBRSAaY);
                        this.f3452oBRSAaY.f3398YbLdHgwGPDjtfZsN.add(this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY);
                    } else {
                        this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.f3391DjtfZs.add(this.f3452oBRSAaY);
                    }
                } else {
                    DimensionDependency dimensionDependency4 = constraintWidget3.f3237jtfZsNJMlC.f3452oBRSAaY;
                    dimensionDependency.f3391DjtfZs.add(dimensionDependency4);
                    dimensionDependency4.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                    this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3448puWeUzyhK.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                    this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3446lCixm.f3398YbLdHgwGPDjtfZsN.add(this.f3452oBRSAaY);
                    DimensionDependency dimensionDependency5 = this.f3452oBRSAaY;
                    dimensionDependency5.f3390EcrQTnpuWeUzy = true;
                    dimensionDependency5.f3398YbLdHgwGPDjtfZsN.add(this.f3448puWeUzyhK);
                    this.f3452oBRSAaY.f3398YbLdHgwGPDjtfZsN.add(this.f3446lCixm);
                    this.f3448puWeUzyhK.f3391DjtfZs.add(this.f3452oBRSAaY);
                    this.f3446lCixm.f3391DjtfZs.add(this.f3452oBRSAaY);
                }
            }
        }
        ConstraintWidget constraintWidget4 = this.f3443EcrQTnpuWeUzy;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget4.f3189LdHgwGPDjtfZ;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f3146jtfZsNJMlC;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f3146jtfZsNJMlC != null) {
            if (constraintWidget4.m2574Cixm()) {
                this.f3448puWeUzyhK.f3399jtfZsNJMlC = this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[0].m2550jtfZsNJMlC();
                this.f3446lCixm.f3399jtfZsNJMlC = -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[1].m2550jtfZsNJMlC();
                return;
            }
            DependencyNode dependencyNodeM2865puWeUzyhK5 = m2865puWeUzyhK(this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[0]);
            DependencyNode dependencyNodeM2865puWeUzyhK6 = m2865puWeUzyhK(this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[1]);
            if (dependencyNodeM2865puWeUzyhK5 != null) {
                dependencyNodeM2865puWeUzyhK5.m2824EcrQTnpuWeUzy(this);
            }
            if (dependencyNodeM2865puWeUzyhK6 != null) {
                dependencyNodeM2865puWeUzyhK6.m2824EcrQTnpuWeUzy(this);
            }
            this.f3445fZsNJMl = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode dependencyNodeM2865puWeUzyhK7 = m2865puWeUzyhK(constraintAnchor4);
            if (dependencyNodeM2865puWeUzyhK7 != null) {
                m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, dependencyNodeM2865puWeUzyhK7, this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[0].m2550jtfZsNJMlC());
                m2864ixm(this.f3446lCixm, this.f3448puWeUzyhK, 1, this.f3452oBRSAaY);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.f3146jtfZsNJMlC != null) {
            DependencyNode dependencyNodeM2865puWeUzyhK8 = m2865puWeUzyhK(constraintAnchor6);
            if (dependencyNodeM2865puWeUzyhK8 != null) {
                m2859EcrQTnpuWeUzy(this.f3446lCixm, dependencyNodeM2865puWeUzyhK8, -this.f3443EcrQTnpuWeUzy.f3189LdHgwGPDjtfZ[1].m2550jtfZsNJMlC());
                m2864ixm(this.f3448puWeUzyhK, this.f3446lCixm, -1, this.f3452oBRSAaY);
                return;
            }
            return;
        }
        if ((constraintWidget4 instanceof Helper) || constraintWidget4.m2608OXoBRSAa() == null) {
            return;
        }
        m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa().f3245oBRSAaY.f3448puWeUzyhK, this.f3443EcrQTnpuWeUzy.m2634ixm());
        m2864ixm(this.f3446lCixm, this.f3448puWeUzyhK, 1, this.f3452oBRSAaY);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo2804qkFVOXoB() {
        return this.f3444RSAaYb != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f3443EcrQTnpuWeUzy.f3238xm == 0;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d9  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2805zyhKqkFVOX(Dependency dependency) {
        int iM2868qkFVOXoBRSAaY;
        int i;
        int iM2868qkFVOXoBRSAaY2;
        float f;
        float fM2603sNJMlCixm;
        float fM2603sNJMlCixm2;
        int i2;
        int i3 = AnonymousClass1.f3416zyhKqkFVOX[this.f3445fZsNJMl.ordinal()];
        if (i3 == 1) {
            m2861EcrQTnpuWeU(dependency);
        } else if (i3 == 2) {
            m2863RSAaYbLdHgwGP(dependency);
        } else if (i3 == 3) {
            ConstraintWidget constraintWidget = this.f3443EcrQTnpuWeUzy;
            m2867zyhKq(dependency, constraintWidget.f3246VOXoBRSAaYb, constraintWidget.f3184zyhKq, 0);
            return;
        }
        if (!this.f3452oBRSAaY.f3393fZsNJMl && this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f3443EcrQTnpuWeUzy;
            int i4 = constraintWidget2.f3238xm;
            if (i4 == 2) {
                ConstraintWidget constraintWidgetM2608OXoBRSAa = constraintWidget2.m2608OXoBRSAa();
                if (constraintWidgetM2608OXoBRSAa != null) {
                    DimensionDependency dimensionDependency = constraintWidgetM2608OXoBRSAa.f3245oBRSAaY.f3452oBRSAaY;
                    if (dimensionDependency.f3393fZsNJMl) {
                        this.f3452oBRSAaY.mo2825RSAaYb((int) ((dimensionDependency.f3400qkFVOXoBRSAaY * this.f3443EcrQTnpuWeUzy.f3186VOXoBRSAa) + 0.5f));
                    }
                }
            } else if (i4 == 3) {
                int i5 = constraintWidget2.f3202sNJMlCixm;
                if (i5 == 0 || i5 == 3) {
                    VerticalWidgetRun verticalWidgetRun = constraintWidget2.f3237jtfZsNJMlC;
                    DependencyNode dependencyNode = verticalWidgetRun.f3448puWeUzyhK;
                    DependencyNode dependencyNode2 = verticalWidgetRun.f3446lCixm;
                    boolean z = constraintWidget2.f3246VOXoBRSAaYb.f3146jtfZsNJMlC != null;
                    boolean z2 = constraintWidget2.f3212sNJMlCixm.f3146jtfZsNJMlC != null;
                    boolean z3 = constraintWidget2.f3184zyhKq.f3146jtfZsNJMlC != null;
                    boolean z4 = constraintWidget2.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC != null;
                    int iM2638AaYbLdHgwGPDjtfZ = constraintWidget2.m2638AaYbLdHgwGPDjtfZ();
                    if (z && z2 && z3 && z4) {
                        float fM2603sNJMlCixm3 = this.f3443EcrQTnpuWeUzy.m2603sNJMlCixm();
                        if (dependencyNode.f3393fZsNJMl && dependencyNode2.f3393fZsNJMl) {
                            DependencyNode dependencyNode3 = this.f3448puWeUzyhK;
                            if (dependencyNode3.f3395ixm && this.f3446lCixm.f3395ixm) {
                                m2843zyhKqkFVOX(f3415YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK.f3399jtfZsNJMlC + ((DependencyNode) dependencyNode3.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY, ((DependencyNode) this.f3446lCixm.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY - this.f3446lCixm.f3399jtfZsNJMlC, dependencyNode.f3399jtfZsNJMlC + dependencyNode.f3400qkFVOXoBRSAaY, dependencyNode2.f3400qkFVOXoBRSAaY - dependencyNode2.f3399jtfZsNJMlC, fM2603sNJMlCixm3, iM2638AaYbLdHgwGPDjtfZ);
                                this.f3452oBRSAaY.mo2825RSAaYb(f3415YbLdHgwGPDjtfZsN[0]);
                                this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(f3415YbLdHgwGPDjtfZsN[1]);
                                return;
                            }
                            return;
                        }
                        DependencyNode dependencyNode4 = this.f3448puWeUzyhK;
                        if (dependencyNode4.f3393fZsNJMl) {
                            DependencyNode dependencyNode5 = this.f3446lCixm;
                            if (dependencyNode5.f3393fZsNJMl) {
                                if (!dependencyNode.f3395ixm || !dependencyNode2.f3395ixm) {
                                    return;
                                }
                                m2843zyhKqkFVOX(f3415YbLdHgwGPDjtfZsN, dependencyNode4.f3400qkFVOXoBRSAaY + dependencyNode4.f3399jtfZsNJMlC, dependencyNode5.f3400qkFVOXoBRSAaY - dependencyNode5.f3399jtfZsNJMlC, dependencyNode.f3399jtfZsNJMlC + ((DependencyNode) dependencyNode.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY, ((DependencyNode) dependencyNode2.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY - dependencyNode2.f3399jtfZsNJMlC, fM2603sNJMlCixm3, iM2638AaYbLdHgwGPDjtfZ);
                                this.f3452oBRSAaY.mo2825RSAaYb(f3415YbLdHgwGPDjtfZsN[0]);
                                this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(f3415YbLdHgwGPDjtfZsN[1]);
                            }
                        }
                        DependencyNode dependencyNode6 = this.f3448puWeUzyhK;
                        if (!dependencyNode6.f3395ixm || !this.f3446lCixm.f3395ixm || !dependencyNode.f3395ixm || !dependencyNode2.f3395ixm) {
                            return;
                        }
                        m2843zyhKqkFVOX(f3415YbLdHgwGPDjtfZsN, this.f3448puWeUzyhK.f3399jtfZsNJMlC + ((DependencyNode) dependencyNode6.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY, ((DependencyNode) this.f3446lCixm.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY - this.f3446lCixm.f3399jtfZsNJMlC, dependencyNode.f3399jtfZsNJMlC + ((DependencyNode) dependencyNode.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY, ((DependencyNode) dependencyNode2.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY - dependencyNode2.f3399jtfZsNJMlC, fM2603sNJMlCixm3, iM2638AaYbLdHgwGPDjtfZ);
                        this.f3452oBRSAaY.mo2825RSAaYb(f3415YbLdHgwGPDjtfZsN[0]);
                        this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(f3415YbLdHgwGPDjtfZsN[1]);
                    } else if (z && z3) {
                        if (!this.f3448puWeUzyhK.f3395ixm || !this.f3446lCixm.f3395ixm) {
                            return;
                        }
                        float fM2603sNJMlCixm4 = this.f3443EcrQTnpuWeUzy.m2603sNJMlCixm();
                        int i6 = ((DependencyNode) this.f3448puWeUzyhK.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY + this.f3448puWeUzyhK.f3399jtfZsNJMlC;
                        int i7 = ((DependencyNode) this.f3446lCixm.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY - this.f3446lCixm.f3399jtfZsNJMlC;
                        if (iM2638AaYbLdHgwGPDjtfZ == -1 || iM2638AaYbLdHgwGPDjtfZ == 0) {
                            int iM2868qkFVOXoBRSAaY3 = m2868qkFVOXoBRSAaY(i7 - i6, 0);
                            int i8 = (int) ((iM2868qkFVOXoBRSAaY3 * fM2603sNJMlCixm4) + 0.5f);
                            int iM2868qkFVOXoBRSAaY4 = m2868qkFVOXoBRSAaY(i8, 1);
                            if (i8 != iM2868qkFVOXoBRSAaY4) {
                                iM2868qkFVOXoBRSAaY3 = (int) ((iM2868qkFVOXoBRSAaY4 / fM2603sNJMlCixm4) + 0.5f);
                            }
                            this.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY3);
                            this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY4);
                        } else if (iM2638AaYbLdHgwGPDjtfZ == 1) {
                            int iM2868qkFVOXoBRSAaY5 = m2868qkFVOXoBRSAaY(i7 - i6, 0);
                            int i9 = (int) ((iM2868qkFVOXoBRSAaY5 / fM2603sNJMlCixm4) + 0.5f);
                            int iM2868qkFVOXoBRSAaY6 = m2868qkFVOXoBRSAaY(i9, 1);
                            if (i9 != iM2868qkFVOXoBRSAaY6) {
                                iM2868qkFVOXoBRSAaY5 = (int) ((iM2868qkFVOXoBRSAaY6 * fM2603sNJMlCixm4) + 0.5f);
                            }
                            this.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY5);
                            this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY6);
                        }
                    } else if (z2 && z4) {
                        if (!dependencyNode.f3395ixm || !dependencyNode2.f3395ixm) {
                            return;
                        }
                        float fM2603sNJMlCixm5 = this.f3443EcrQTnpuWeUzy.m2603sNJMlCixm();
                        int i10 = ((DependencyNode) dependencyNode.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY + dependencyNode.f3399jtfZsNJMlC;
                        int i11 = ((DependencyNode) dependencyNode2.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY - dependencyNode2.f3399jtfZsNJMlC;
                        if (iM2638AaYbLdHgwGPDjtfZ == -1) {
                            iM2868qkFVOXoBRSAaY = m2868qkFVOXoBRSAaY(i11 - i10, 1);
                            i = (int) ((iM2868qkFVOXoBRSAaY / fM2603sNJMlCixm5) + 0.5f);
                            iM2868qkFVOXoBRSAaY2 = m2868qkFVOXoBRSAaY(i, 0);
                            if (i != iM2868qkFVOXoBRSAaY2) {
                                iM2868qkFVOXoBRSAaY = (int) ((iM2868qkFVOXoBRSAaY2 * fM2603sNJMlCixm5) + 0.5f);
                            }
                            this.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY2);
                            this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY);
                        } else if (iM2638AaYbLdHgwGPDjtfZ == 0) {
                            int iM2868qkFVOXoBRSAaY7 = m2868qkFVOXoBRSAaY(i11 - i10, 1);
                            int i12 = (int) ((iM2868qkFVOXoBRSAaY7 * fM2603sNJMlCixm5) + 0.5f);
                            int iM2868qkFVOXoBRSAaY8 = m2868qkFVOXoBRSAaY(i12, 0);
                            if (i12 != iM2868qkFVOXoBRSAaY8) {
                                iM2868qkFVOXoBRSAaY7 = (int) ((iM2868qkFVOXoBRSAaY8 / fM2603sNJMlCixm5) + 0.5f);
                            }
                            this.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY8);
                            this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY7);
                        } else if (iM2638AaYbLdHgwGPDjtfZ == 1) {
                            iM2868qkFVOXoBRSAaY = m2868qkFVOXoBRSAaY(i11 - i10, 1);
                            i = (int) ((iM2868qkFVOXoBRSAaY / fM2603sNJMlCixm5) + 0.5f);
                            iM2868qkFVOXoBRSAaY2 = m2868qkFVOXoBRSAaY(i, 0);
                            if (i != iM2868qkFVOXoBRSAaY2) {
                                iM2868qkFVOXoBRSAaY = (int) ((iM2868qkFVOXoBRSAaY2 * fM2603sNJMlCixm5) + 0.5f);
                            }
                            this.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY2);
                            this.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(iM2868qkFVOXoBRSAaY);
                        }
                    }
                } else {
                    int iM2638AaYbLdHgwGPDjtfZ2 = constraintWidget2.m2638AaYbLdHgwGPDjtfZ();
                    if (iM2638AaYbLdHgwGPDjtfZ2 != -1) {
                        if (iM2638AaYbLdHgwGPDjtfZ2 == 0) {
                            ConstraintWidget constraintWidget3 = this.f3443EcrQTnpuWeUzy;
                            fM2603sNJMlCixm2 = constraintWidget3.f3237jtfZsNJMlC.f3452oBRSAaY.f3400qkFVOXoBRSAaY / constraintWidget3.m2603sNJMlCixm();
                            i2 = (int) (fM2603sNJMlCixm2 + 0.5f);
                        } else if (iM2638AaYbLdHgwGPDjtfZ2 != 1) {
                            i2 = 0;
                        } else {
                            ConstraintWidget constraintWidget4 = this.f3443EcrQTnpuWeUzy;
                            f = constraintWidget4.f3237jtfZsNJMlC.f3452oBRSAaY.f3400qkFVOXoBRSAaY;
                            fM2603sNJMlCixm = constraintWidget4.m2603sNJMlCixm();
                        }
                        this.f3452oBRSAaY.mo2825RSAaYb(i2);
                    } else {
                        ConstraintWidget constraintWidget5 = this.f3443EcrQTnpuWeUzy;
                        f = constraintWidget5.f3237jtfZsNJMlC.f3452oBRSAaY.f3400qkFVOXoBRSAaY;
                        fM2603sNJMlCixm = constraintWidget5.m2603sNJMlCixm();
                    }
                    fM2603sNJMlCixm2 = f * fM2603sNJMlCixm;
                    i2 = (int) (fM2603sNJMlCixm2 + 0.5f);
                    this.f3452oBRSAaY.mo2825RSAaYb(i2);
                }
            }
        }
        DependencyNode dependencyNode7 = this.f3448puWeUzyhK;
        if (dependencyNode7.f3395ixm) {
            DependencyNode dependencyNode8 = this.f3446lCixm;
            if (dependencyNode8.f3395ixm) {
                if (dependencyNode7.f3393fZsNJMl && dependencyNode8.f3393fZsNJMl && this.f3452oBRSAaY.f3393fZsNJMl) {
                    return;
                }
                if (!this.f3452oBRSAaY.f3393fZsNJMl && this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget6 = this.f3443EcrQTnpuWeUzy;
                    if (constraintWidget6.f3238xm == 0 && !constraintWidget6.m2574Cixm()) {
                        DependencyNode dependencyNode9 = (DependencyNode) this.f3448puWeUzyhK.f3391DjtfZs.get(0);
                        DependencyNode dependencyNode10 = (DependencyNode) this.f3446lCixm.f3391DjtfZs.get(0);
                        int i13 = dependencyNode9.f3400qkFVOXoBRSAaY;
                        DependencyNode dependencyNode11 = this.f3448puWeUzyhK;
                        int i14 = i13 + dependencyNode11.f3399jtfZsNJMlC;
                        int i15 = dependencyNode10.f3400qkFVOXoBRSAaY + this.f3446lCixm.f3399jtfZsNJMlC;
                        dependencyNode11.mo2825RSAaYb(i14);
                        this.f3446lCixm.mo2825RSAaYb(i15);
                        this.f3452oBRSAaY.mo2825RSAaYb(i15 - i14);
                        return;
                    }
                }
                if (!this.f3452oBRSAaY.f3393fZsNJMl && this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f3449zyhKqkFVOX == 1 && this.f3448puWeUzyhK.f3391DjtfZs.size() > 0 && this.f3446lCixm.f3391DjtfZs.size() > 0) {
                    int iMin = Math.min((((DependencyNode) this.f3446lCixm.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY + this.f3446lCixm.f3399jtfZsNJMlC) - (((DependencyNode) this.f3448puWeUzyhK.f3391DjtfZs.get(0)).f3400qkFVOXoBRSAaY + this.f3448puWeUzyhK.f3399jtfZsNJMlC), this.f3452oBRSAaY.f3411qkFVOXoB);
                    ConstraintWidget constraintWidget7 = this.f3443EcrQTnpuWeUzy;
                    int i16 = constraintWidget7.f3217EcrQTnpuWeUz;
                    int iMax = Math.max(constraintWidget7.f3256hKqkFVOX, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    this.f3452oBRSAaY.mo2825RSAaYb(iMax);
                }
                if (this.f3452oBRSAaY.f3393fZsNJMl) {
                    DependencyNode dependencyNode12 = (DependencyNode) this.f3448puWeUzyhK.f3391DjtfZs.get(0);
                    DependencyNode dependencyNode13 = (DependencyNode) this.f3446lCixm.f3391DjtfZs.get(0);
                    int i17 = dependencyNode12.f3400qkFVOXoBRSAaY + this.f3448puWeUzyhK.f3399jtfZsNJMlC;
                    int i18 = dependencyNode13.f3400qkFVOXoBRSAaY + this.f3446lCixm.f3399jtfZsNJMlC;
                    float fM2619EcrQTnpuWeUz = this.f3443EcrQTnpuWeUzy.m2619EcrQTnpuWeUz();
                    if (dependencyNode12 == dependencyNode13) {
                        i17 = dependencyNode12.f3400qkFVOXoBRSAaY;
                        i18 = dependencyNode13.f3400qkFVOXoBRSAaY;
                        fM2619EcrQTnpuWeUz = 0.5f;
                    }
                    this.f3448puWeUzyhK.mo2825RSAaYb((int) (i17 + 0.5f + (((i18 - i17) - this.f3452oBRSAaY.f3400qkFVOXoBRSAaY) * fM2619EcrQTnpuWeUz)));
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
        this.f3452oBRSAaY.m2826ixm();
        this.f3451qkFVOXoBRSAaY = false;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m2842OXoBRSAaYbL() {
        this.f3451qkFVOXoBRSAaY = false;
        this.f3448puWeUzyhK.m2826ixm();
        this.f3448puWeUzyhK.f3393fZsNJMl = false;
        this.f3446lCixm.m2826ixm();
        this.f3446lCixm.f3393fZsNJMl = false;
        this.f3452oBRSAaY.f3393fZsNJMl = false;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m2843zyhKqkFVOX(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo2809oBRSAaY() {
        DependencyNode dependencyNode = this.f3448puWeUzyhK;
        if (dependencyNode.f3393fZsNJMl) {
            this.f3443EcrQTnpuWeUzy.m2620hKqkFVOXoB(dependencyNode.f3400qkFVOXoBRSAaY);
        }
    }
}
