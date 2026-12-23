package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ChainRun extends WidgetRun {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f3379DjtfZs;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ArrayList f3380YbLdHgwGPDjtfZsN;

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        super(constraintWidget);
        this.f3380YbLdHgwGPDjtfZsN = new ArrayList();
        this.f3450jtfZsNJMlC = i;
        m2808zyhKqkFVOX();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f3450jtfZsNJMlC == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.f3380YbLdHgwGPDjtfZsN;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((WidgetRun) obj);
            sb.append("> ");
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo2801RSAaYb() {
        ArrayList arrayList = this.f3380YbLdHgwGPDjtfZsN;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((WidgetRun) obj).mo2801RSAaYb();
        }
        int size2 = this.f3380YbLdHgwGPDjtfZsN.size();
        if (size2 < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(0)).f3443EcrQTnpuWeUzy;
        ConstraintWidget constraintWidget2 = ((WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(size2 - 1)).f3443EcrQTnpuWeUzy;
        if (this.f3450jtfZsNJMlC == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.f3246VOXoBRSAaYb;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.f3184zyhKq;
            DependencyNode dependencyNodeM2862lCixm = m2862lCixm(constraintAnchor, 0);
            int iM2550jtfZsNJMlC = constraintAnchor.m2550jtfZsNJMlC();
            ConstraintWidget constraintWidgetM2807OXoBRSAaYbL = m2807OXoBRSAaYbL();
            if (constraintWidgetM2807OXoBRSAaYbL != null) {
                iM2550jtfZsNJMlC = constraintWidgetM2807OXoBRSAaYbL.f3246VOXoBRSAaYb.m2550jtfZsNJMlC();
            }
            if (dependencyNodeM2862lCixm != null) {
                m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, dependencyNodeM2862lCixm, iM2550jtfZsNJMlC);
            }
            DependencyNode dependencyNodeM2862lCixm2 = m2862lCixm(constraintAnchor2, 0);
            int iM2550jtfZsNJMlC2 = constraintAnchor2.m2550jtfZsNJMlC();
            ConstraintWidget constraintWidgetM2803DjtfZsNJMl = m2803DjtfZsNJMl();
            if (constraintWidgetM2803DjtfZsNJMl != null) {
                iM2550jtfZsNJMlC2 = constraintWidgetM2803DjtfZsNJMl.f3184zyhKq.m2550jtfZsNJMlC();
            }
            if (dependencyNodeM2862lCixm2 != null) {
                m2859EcrQTnpuWeUzy(this.f3446lCixm, dependencyNodeM2862lCixm2, -iM2550jtfZsNJMlC2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.f3212sNJMlCixm;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.f3207YbLdHgwGPDjtfZsN;
            DependencyNode dependencyNodeM2862lCixm3 = m2862lCixm(constraintAnchor3, 1);
            int iM2550jtfZsNJMlC3 = constraintAnchor3.m2550jtfZsNJMlC();
            ConstraintWidget constraintWidgetM2807OXoBRSAaYbL2 = m2807OXoBRSAaYbL();
            if (constraintWidgetM2807OXoBRSAaYbL2 != null) {
                iM2550jtfZsNJMlC3 = constraintWidgetM2807OXoBRSAaYbL2.f3212sNJMlCixm.m2550jtfZsNJMlC();
            }
            if (dependencyNodeM2862lCixm3 != null) {
                m2859EcrQTnpuWeUzy(this.f3448puWeUzyhK, dependencyNodeM2862lCixm3, iM2550jtfZsNJMlC3);
            }
            DependencyNode dependencyNodeM2862lCixm4 = m2862lCixm(constraintAnchor4, 1);
            int iM2550jtfZsNJMlC4 = constraintAnchor4.m2550jtfZsNJMlC();
            ConstraintWidget constraintWidgetM2803DjtfZsNJMl2 = m2803DjtfZsNJMl();
            if (constraintWidgetM2803DjtfZsNJMl2 != null) {
                iM2550jtfZsNJMlC4 = constraintWidgetM2803DjtfZsNJMl2.f3207YbLdHgwGPDjtfZsN.m2550jtfZsNJMlC();
            }
            if (dependencyNodeM2862lCixm4 != null) {
                m2859EcrQTnpuWeUzy(this.f3446lCixm, dependencyNodeM2862lCixm4, -iM2550jtfZsNJMlC4);
            }
        }
        this.f3448puWeUzyhK.f3397zyhKqkFVOX = this;
        this.f3446lCixm.f3397zyhKqkFVOX = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long mo2802fZsNJMl() {
        int size = this.f3380YbLdHgwGPDjtfZsN.size();
        long jMo2802fZsNJMl = 0;
        for (int i = 0; i < size; i++) {
            WidgetRun widgetRun = (WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(i);
            jMo2802fZsNJMl = jMo2802fZsNJMl + ((long) widgetRun.f3448puWeUzyhK.f3399jtfZsNJMlC) + widgetRun.mo2802fZsNJMl() + ((long) widgetRun.f3446lCixm.f3399jtfZsNJMlC);
        }
        return jMo2802fZsNJMl;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final ConstraintWidget m2803DjtfZsNJMl() {
        for (int size = this.f3380YbLdHgwGPDjtfZsN.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = (WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(size);
            if (widgetRun.f3443EcrQTnpuWeUzy.m2653Cixm() != 8) {
                return widgetRun.f3443EcrQTnpuWeUzy;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean mo2804qkFVOXoB() {
        int size = this.f3380YbLdHgwGPDjtfZsN.size();
        for (int i = 0; i < size; i++) {
            if (!((WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(i)).mo2804qkFVOXoB()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo2805zyhKqkFVOX(Dependency dependency) {
        int i;
        int i2;
        boolean z;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f3;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        if (this.f3448puWeUzyhK.f3393fZsNJMl && this.f3446lCixm.f3393fZsNJMl) {
            ConstraintWidget constraintWidgetM2608OXoBRSAa = this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa();
            boolean zM2689oBRSAaYbLdHgw = constraintWidgetM2608OXoBRSAa instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer) constraintWidgetM2608OXoBRSAa).m2689oBRSAaYbLdHgw() : false;
            int i11 = this.f3446lCixm.f3400qkFVOXoBRSAaY - this.f3448puWeUzyhK.f3400qkFVOXoBRSAaY;
            int size = this.f3380YbLdHgwGPDjtfZsN.size();
            int i12 = 0;
            while (true) {
                i = -1;
                i2 = 8;
                if (i12 >= size) {
                    i12 = -1;
                    break;
                } else if (((WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(i12)).f3443EcrQTnpuWeUzy.m2653Cixm() != 8) {
                    break;
                } else {
                    i12++;
                }
            }
            int i13 = size - 1;
            for (int i14 = i13; i14 >= 0; i14--) {
                if (((WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(i14)).f3443EcrQTnpuWeUzy.m2653Cixm() != 8) {
                    i = i14;
                    break;
                }
            }
            int i15 = 0;
            while (true) {
                if (i15 >= 2) {
                    z = zM2689oBRSAaYbLdHgw;
                    f = 0.0f;
                    f2 = 0.0f;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    break;
                }
                int i16 = 0;
                i4 = 0;
                i5 = 0;
                int i17 = 0;
                f2 = 0.0f;
                while (i16 < size) {
                    WidgetRun widgetRun = (WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(i16);
                    if (widgetRun.f3443EcrQTnpuWeUzy.m2653Cixm() == i2) {
                        z2 = zM2689oBRSAaYbLdHgw;
                    } else {
                        i17++;
                        if (i16 > 0 && i16 >= i12) {
                            i4 += widgetRun.f3448puWeUzyhK.f3399jtfZsNJMlC;
                        }
                        DimensionDependency dimensionDependency = widgetRun.f3452oBRSAaY;
                        int i18 = dimensionDependency.f3400qkFVOXoBRSAaY;
                        boolean z3 = widgetRun.f3444RSAaYb != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (z3) {
                            int i19 = this.f3450jtfZsNJMlC;
                            if (i19 == 0 && !widgetRun.f3443EcrQTnpuWeUzy.f3245oBRSAaY.f3452oBRSAaY.f3393fZsNJMl) {
                                return;
                            }
                            if (i19 == 1 && !widgetRun.f3443EcrQTnpuWeUzy.f3237jtfZsNJMlC.f3452oBRSAaY.f3393fZsNJMl) {
                                return;
                            } else {
                                z2 = zM2689oBRSAaYbLdHgw;
                            }
                        } else {
                            z2 = zM2689oBRSAaYbLdHgw;
                            if (widgetRun.f3449zyhKqkFVOX == 1 && i15 == 0) {
                                i18 = dimensionDependency.f3411qkFVOXoB;
                                i5++;
                            } else if (dimensionDependency.f3393fZsNJMl) {
                            }
                            z3 = true;
                        }
                        if (z3) {
                            i4 += i18;
                        } else {
                            i5++;
                            float f4 = widgetRun.f3443EcrQTnpuWeUzy.f3194tfZsNJ[this.f3450jtfZsNJMlC];
                            if (f4 >= 0.0f) {
                                f2 += f4;
                            }
                        }
                        if (i16 < i13 && i16 < i) {
                            i4 += -widgetRun.f3446lCixm.f3399jtfZsNJMlC;
                        }
                    }
                    i16++;
                    zM2689oBRSAaYbLdHgw = z2;
                    i2 = 8;
                }
                z = zM2689oBRSAaYbLdHgw;
                f = 0.0f;
                if (i4 < i11 || i5 == 0) {
                    i3 = i17;
                    break;
                } else {
                    i15++;
                    zM2689oBRSAaYbLdHgw = z;
                    i2 = 8;
                }
            }
            int i20 = this.f3448puWeUzyhK.f3400qkFVOXoBRSAaY;
            if (z) {
                i20 = this.f3446lCixm.f3400qkFVOXoBRSAaY;
            }
            float f5 = 0.5f;
            if (i4 > i11) {
                i20 = z ? i20 + ((int) (((i4 - i11) / 2.0f) + 0.5f)) : i20 - ((int) (((i4 - i11) / 2.0f) + 0.5f));
            }
            if (i5 > 0) {
                float f6 = i11 - i4;
                int i21 = (int) ((f6 / i5) + 0.5f);
                int i22 = 0;
                int i23 = 0;
                while (i22 < size) {
                    WidgetRun widgetRun2 = (WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(i22);
                    float f7 = f5;
                    int i24 = i20;
                    if (widgetRun2.f3443EcrQTnpuWeUzy.m2653Cixm() != 8 && widgetRun2.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        DimensionDependency dimensionDependency2 = widgetRun2.f3452oBRSAaY;
                        if (dimensionDependency2.f3393fZsNJMl) {
                            i21 = i21;
                            i23 = i23;
                        } else {
                            int i25 = f2 > f ? (int) (((widgetRun2.f3443EcrQTnpuWeUzy.f3194tfZsNJ[this.f3450jtfZsNJMlC] * f6) / f2) + f7) : i21;
                            if (this.f3450jtfZsNJMlC == 0) {
                                ConstraintWidget constraintWidget = widgetRun2.f3443EcrQTnpuWeUzy;
                                i9 = constraintWidget.f3217EcrQTnpuWeUz;
                                i10 = constraintWidget.f3256hKqkFVOX;
                            } else {
                                ConstraintWidget constraintWidget2 = widgetRun2.f3443EcrQTnpuWeUzy;
                                i9 = constraintWidget2.f3230LdHgwGPDjtfZsNJM;
                                i10 = constraintWidget2.f3191RSAaY;
                            }
                            int i26 = i23;
                            int iMax = Math.max(i10, widgetRun2.f3449zyhKqkFVOX == 1 ? Math.min(i25, dimensionDependency2.f3411qkFVOXoB) : i25);
                            if (i9 > 0) {
                                iMax = Math.min(i9, iMax);
                            }
                            if (iMax != i25) {
                                i23 = i26 + 1;
                                i25 = iMax;
                            } else {
                                i23 = i26;
                            }
                            widgetRun2.f3452oBRSAaY.mo2825RSAaYb(i25);
                        }
                    } else {
                        i21 = i21;
                        i23 = i23;
                    }
                    i22++;
                    f5 = f7;
                    i20 = i24;
                    f6 = f6;
                    i21 = i21;
                }
                i6 = i20;
                f3 = f5;
                int i27 = i23;
                if (i27 > 0) {
                    i5 -= i27;
                    i4 = 0;
                    for (int i28 = 0; i28 < size; i28++) {
                        WidgetRun widgetRun3 = (WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(i28);
                        if (widgetRun3.f3443EcrQTnpuWeUzy.m2653Cixm() != 8) {
                            if (i28 > 0 && i28 >= i12) {
                                i4 += widgetRun3.f3448puWeUzyhK.f3399jtfZsNJMlC;
                            }
                            i4 += widgetRun3.f3452oBRSAaY.f3400qkFVOXoBRSAaY;
                            if (i28 < i13 && i28 < i) {
                                i4 += -widgetRun3.f3446lCixm.f3399jtfZsNJMlC;
                            }
                        }
                    }
                }
                i8 = 2;
                if (this.f3379DjtfZs == 2 && i27 == 0) {
                    i7 = 0;
                    this.f3379DjtfZs = 0;
                } else {
                    i7 = 0;
                }
            } else {
                i6 = i20;
                f3 = 0.5f;
                i7 = 0;
                i8 = 2;
            }
            if (i4 > i11) {
                this.f3379DjtfZs = i8;
            }
            if (i3 > 0 && i5 == 0 && i12 == i) {
                this.f3379DjtfZs = i8;
            }
            int i29 = this.f3379DjtfZs;
            if (i29 == 1) {
                int i30 = i3 > 1 ? (i11 - i4) / (i3 - 1) : i3 == 1 ? (i11 - i4) / 2 : i7;
                if (i5 > 0) {
                    i30 = i7;
                }
                int i31 = i6;
                while (i7 < size) {
                    WidgetRun widgetRun4 = (WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(z ? size - (i7 + 1) : i7);
                    if (widgetRun4.f3443EcrQTnpuWeUzy.m2653Cixm() == 8) {
                        widgetRun4.f3448puWeUzyhK.mo2825RSAaYb(i31);
                        widgetRun4.f3446lCixm.mo2825RSAaYb(i31);
                    } else {
                        if (i7 > 0) {
                            i31 = z ? i31 - i30 : i31 + i30;
                        }
                        if (i7 > 0 && i7 >= i12) {
                            i31 = z ? i31 - widgetRun4.f3448puWeUzyhK.f3399jtfZsNJMlC : i31 + widgetRun4.f3448puWeUzyhK.f3399jtfZsNJMlC;
                        }
                        if (z) {
                            widgetRun4.f3446lCixm.mo2825RSAaYb(i31);
                        } else {
                            widgetRun4.f3448puWeUzyhK.mo2825RSAaYb(i31);
                        }
                        DimensionDependency dimensionDependency3 = widgetRun4.f3452oBRSAaY;
                        int i32 = dimensionDependency3.f3400qkFVOXoBRSAaY;
                        if (widgetRun4.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.f3449zyhKqkFVOX == 1) {
                            i32 = dimensionDependency3.f3411qkFVOXoB;
                        }
                        i31 = z ? i31 - i32 : i31 + i32;
                        if (z) {
                            widgetRun4.f3448puWeUzyhK.mo2825RSAaYb(i31);
                        } else {
                            widgetRun4.f3446lCixm.mo2825RSAaYb(i31);
                        }
                        widgetRun4.f3451qkFVOXoBRSAaY = true;
                        if (i7 < i13 && i7 < i) {
                            i31 = z ? i31 - (-widgetRun4.f3446lCixm.f3399jtfZsNJMlC) : i31 + (-widgetRun4.f3446lCixm.f3399jtfZsNJMlC);
                        }
                    }
                    i7++;
                }
                return;
            }
            if (i29 == 0) {
                int i33 = (i11 - i4) / (i3 + 1);
                if (i5 > 0) {
                    i33 = i7;
                }
                int i34 = i6;
                while (i7 < size) {
                    WidgetRun widgetRun5 = (WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(z ? size - (i7 + 1) : i7);
                    if (widgetRun5.f3443EcrQTnpuWeUzy.m2653Cixm() == 8) {
                        widgetRun5.f3448puWeUzyhK.mo2825RSAaYb(i34);
                        widgetRun5.f3446lCixm.mo2825RSAaYb(i34);
                    } else {
                        int i35 = z ? i34 - i33 : i34 + i33;
                        if (i7 > 0 && i7 >= i12) {
                            i35 = z ? i35 - widgetRun5.f3448puWeUzyhK.f3399jtfZsNJMlC : i35 + widgetRun5.f3448puWeUzyhK.f3399jtfZsNJMlC;
                        }
                        if (z) {
                            widgetRun5.f3446lCixm.mo2825RSAaYb(i35);
                        } else {
                            widgetRun5.f3448puWeUzyhK.mo2825RSAaYb(i35);
                        }
                        DimensionDependency dimensionDependency4 = widgetRun5.f3452oBRSAaY;
                        int iMin = dimensionDependency4.f3400qkFVOXoBRSAaY;
                        if (widgetRun5.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.f3449zyhKqkFVOX == 1) {
                            iMin = Math.min(iMin, dimensionDependency4.f3411qkFVOXoB);
                        }
                        i34 = z ? i35 - iMin : i35 + iMin;
                        if (z) {
                            widgetRun5.f3448puWeUzyhK.mo2825RSAaYb(i34);
                        } else {
                            widgetRun5.f3446lCixm.mo2825RSAaYb(i34);
                        }
                        if (i7 < i13 && i7 < i) {
                            i34 = z ? i34 - (-widgetRun5.f3446lCixm.f3399jtfZsNJMlC) : i34 + (-widgetRun5.f3446lCixm.f3399jtfZsNJMlC);
                        }
                    }
                    i7++;
                }
                return;
            }
            if (i29 == 2) {
                float fM2619EcrQTnpuWeUz = this.f3450jtfZsNJMlC == 0 ? this.f3443EcrQTnpuWeUzy.m2619EcrQTnpuWeUz() : this.f3443EcrQTnpuWeUzy.m2651VOXoBRSAaYb();
                if (z) {
                    fM2619EcrQTnpuWeUz = 1.0f - fM2619EcrQTnpuWeUz;
                }
                int i36 = (int) (((i11 - i4) * fM2619EcrQTnpuWeUz) + f3);
                if (i36 < 0 || i5 > 0) {
                    i36 = i7;
                }
                int i37 = z ? i6 - i36 : i6 + i36;
                while (i7 < size) {
                    WidgetRun widgetRun6 = (WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(z ? size - (i7 + 1) : i7);
                    if (widgetRun6.f3443EcrQTnpuWeUzy.m2653Cixm() == 8) {
                        widgetRun6.f3448puWeUzyhK.mo2825RSAaYb(i37);
                        widgetRun6.f3446lCixm.mo2825RSAaYb(i37);
                    } else {
                        if (i7 > 0 && i7 >= i12) {
                            i37 = z ? i37 - widgetRun6.f3448puWeUzyhK.f3399jtfZsNJMlC : i37 + widgetRun6.f3448puWeUzyhK.f3399jtfZsNJMlC;
                        }
                        if (z) {
                            widgetRun6.f3446lCixm.mo2825RSAaYb(i37);
                        } else {
                            widgetRun6.f3448puWeUzyhK.mo2825RSAaYb(i37);
                        }
                        DimensionDependency dimensionDependency5 = widgetRun6.f3452oBRSAaY;
                        int i38 = dimensionDependency5.f3400qkFVOXoBRSAaY;
                        if (widgetRun6.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.f3449zyhKqkFVOX == 1) {
                            i38 = dimensionDependency5.f3411qkFVOXoB;
                        }
                        i37 = z ? i37 - i38 : i37 + i38;
                        if (z) {
                            widgetRun6.f3448puWeUzyhK.mo2825RSAaYb(i37);
                        } else {
                            widgetRun6.f3446lCixm.mo2825RSAaYb(i37);
                        }
                        if (i7 < i13 && i7 < i) {
                            i37 = z ? i37 - (-widgetRun6.f3446lCixm.f3399jtfZsNJMlC) : i37 + (-widgetRun6.f3446lCixm.f3399jtfZsNJMlC);
                        }
                    }
                    i7++;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo2806jtfZsNJMlC() {
        this.f3447ixm = null;
        ArrayList arrayList = this.f3380YbLdHgwGPDjtfZsN;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((WidgetRun) obj).mo2806jtfZsNJMlC();
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final ConstraintWidget m2807OXoBRSAaYbL() {
        for (int i = 0; i < this.f3380YbLdHgwGPDjtfZsN.size(); i++) {
            WidgetRun widgetRun = (WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(i);
            if (widgetRun.f3443EcrQTnpuWeUzy.m2653Cixm() != 8) {
                return widgetRun.f3443EcrQTnpuWeUzy;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m2808zyhKqkFVOX() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.f3443EcrQTnpuWeUzy;
        ConstraintWidget constraintWidgetM2624YbLdHgw = constraintWidget2.m2624YbLdHgw(this.f3450jtfZsNJMlC);
        while (true) {
            ConstraintWidget constraintWidget3 = constraintWidgetM2624YbLdHgw;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            } else {
                constraintWidgetM2624YbLdHgw = constraintWidget2.m2624YbLdHgw(this.f3450jtfZsNJMlC);
            }
        }
        this.f3443EcrQTnpuWeUzy = constraintWidget;
        this.f3380YbLdHgwGPDjtfZsN.add(constraintWidget.m2571xb13f1487(this.f3450jtfZsNJMlC));
        ConstraintWidget constraintWidgetM2595eUzyhK = constraintWidget.m2595eUzyhK(this.f3450jtfZsNJMlC);
        while (constraintWidgetM2595eUzyhK != null) {
            this.f3380YbLdHgwGPDjtfZsN.add(constraintWidgetM2595eUzyhK.m2571xb13f1487(this.f3450jtfZsNJMlC));
            constraintWidgetM2595eUzyhK = constraintWidgetM2595eUzyhK.m2595eUzyhK(this.f3450jtfZsNJMlC);
        }
        ArrayList arrayList = this.f3380YbLdHgwGPDjtfZsN;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            WidgetRun widgetRun = (WidgetRun) obj;
            int i2 = this.f3450jtfZsNJMlC;
            if (i2 == 0) {
                widgetRun.f3443EcrQTnpuWeUzy.f3216ixm = this;
            } else if (i2 == 1) {
                widgetRun.f3443EcrQTnpuWeUzy.f3171RSAaYb = this;
            }
        }
        if (this.f3450jtfZsNJMlC == 0 && ((ConstraintWidgetContainer) this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa()).m2689oBRSAaYbLdHgw() && this.f3380YbLdHgwGPDjtfZsN.size() > 1) {
            ArrayList arrayList2 = this.f3380YbLdHgwGPDjtfZsN;
            this.f3443EcrQTnpuWeUzy = ((WidgetRun) arrayList2.get(arrayList2.size() - 1)).f3443EcrQTnpuWeUzy;
        }
        this.f3379DjtfZs = this.f3450jtfZsNJMlC == 0 ? this.f3443EcrQTnpuWeUzy.m2582VOXoBRSAa() : this.f3443EcrQTnpuWeUzy.m2614sNJMlCixm();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo2809oBRSAaY() {
        for (int i = 0; i < this.f3380YbLdHgwGPDjtfZsN.size(); i++) {
            ((WidgetRun) this.f3380YbLdHgwGPDjtfZsN.get(i)).mo2809oBRSAaY();
        }
    }
}
