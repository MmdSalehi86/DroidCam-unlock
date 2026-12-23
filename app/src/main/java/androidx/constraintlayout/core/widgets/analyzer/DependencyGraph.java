package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class DependencyGraph {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ConstraintWidgetContainer f3382RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ConstraintWidgetContainer f3386zyhKqkFVOX;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f3381EcrQTnpuWeUzy = true;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f3384ixm = true;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ArrayList f3389oBRSAaY = new ArrayList();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ArrayList f3387jtfZsNJMlC = new ArrayList();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public BasicMeasure.Measurer f3388qkFVOXoBRSAaY = null;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public BasicMeasure.Measure f3385puWeUzyhK = new BasicMeasure.Measure();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ArrayList f3383lCixm = new ArrayList();

    public DependencyGraph(ConstraintWidgetContainer constraintWidgetContainer) {
        this.f3386zyhKqkFVOX = constraintWidgetContainer;
        this.f3382RSAaYb = constraintWidgetContainer;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0224 A[PHI: r9
  0x0224: PHI (r9v10 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) = 
  (r9v8 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
  (r9v11 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
 binds: [B:122:0x0263, B:115:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m2810EcrQTnpuWeUzy(ConstraintWidgetContainer constraintWidgetContainer) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int i;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        float f;
        float f2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ArrayList arrayList = constraintWidgetContainer.f3362qkFVOXoBRSAaY;
        int size = arrayList.size();
        char c = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f3162vIEcrQTnpuWeU;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr[c];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr[1];
            if (constraintWidget.m2653Cixm() == 8) {
                constraintWidget.f3223zyhKqkFVOX = true;
            } else {
                if (constraintWidget.f3186VOXoBRSAa < 1.0f && dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f3238xm = 2;
                }
                if (constraintWidget.f3248jtfZsNJMlC < 1.0f && dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    constraintWidget.f3202sNJMlCixm = 2;
                }
                if (constraintWidget.m2603sNJMlCixm() > 0.0f) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour6 == dimensionBehaviour8 && (dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f3238xm = 3;
                    } else if (dimensionBehaviour7 == dimensionBehaviour8 && (dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        constraintWidget.f3202sNJMlCixm = 3;
                    } else if (dimensionBehaviour6 == dimensionBehaviour8 && dimensionBehaviour7 == dimensionBehaviour8) {
                        if (constraintWidget.f3238xm == 0) {
                            constraintWidget.f3238xm = 3;
                        }
                        if (constraintWidget.f3202sNJMlCixm == 0) {
                            constraintWidget.f3202sNJMlCixm = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour6 == dimensionBehaviour9 && constraintWidget.f3238xm == 1 && (constraintWidget.f3246VOXoBRSAaYb.f3146jtfZsNJMlC == null || constraintWidget.f3184zyhKq.f3146jtfZsNJMlC == null)) {
                    dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                if (dimensionBehaviour7 == dimensionBehaviour9 && constraintWidget.f3202sNJMlCixm == 1 && (constraintWidget.f3212sNJMlCixm.f3146jtfZsNJMlC == null || constraintWidget.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC == null)) {
                    dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                HorizontalWidgetRun horizontalWidgetRun = constraintWidget.f3245oBRSAaY;
                horizontalWidgetRun.f3444RSAaYb = dimensionBehaviour6;
                int i3 = constraintWidget.f3238xm;
                horizontalWidgetRun.f3449zyhKqkFVOX = i3;
                VerticalWidgetRun verticalWidgetRun = constraintWidget.f3237jtfZsNJMlC;
                verticalWidgetRun.f3444RSAaYb = dimensionBehaviour7;
                int i4 = constraintWidget.f3202sNJMlCixm;
                verticalWidgetRun.f3449zyhKqkFVOX = i4;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                char c2 = c;
                if ((dimensionBehaviour6 == dimensionBehaviour10 || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour6 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour7 == dimensionBehaviour10 || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour7 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = dimensionBehaviour7;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = dimensionBehaviour6;
                    int iM2606x6428a58a = constraintWidget.m2606x6428a58a();
                    if (dimensionBehaviour12 == dimensionBehaviour10) {
                        iM2606x6428a58a = (constraintWidgetContainer.m2606x6428a58a() - constraintWidget.f3246VOXoBRSAaYb.f3147qkFVOXoBRSAaY) - constraintWidget.f3184zyhKq.f3147qkFVOXoBRSAaY;
                        dimensionBehaviour12 = ConstraintWidget.DimensionBehaviour.FIXED;
                    }
                    int i5 = iM2606x6428a58a;
                    int iM2662hKqkFVOX = constraintWidget.m2662hKqkFVOX();
                    if (dimensionBehaviour11 == dimensionBehaviour10) {
                        iM2662hKqkFVOX = (constraintWidgetContainer.m2662hKqkFVOX() - constraintWidget.f3212sNJMlCixm.f3147qkFVOXoBRSAaY) - constraintWidget.f3207YbLdHgwGPDjtfZsN.f3147qkFVOXoBRSAaY;
                        dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.FIXED;
                    }
                    m2811DjtfZs(constraintWidget, dimensionBehaviour12, i5, dimensionBehaviour11, iM2662hKqkFVOX);
                    constraintWidget.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
                    constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
                    constraintWidget.f3223zyhKqkFVOX = true;
                } else {
                    if (dimensionBehaviour6 == dimensionBehaviour9) {
                        dimensionBehaviour2 = dimensionBehaviour9;
                        f2 = 0.5f;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        f = 1.0f;
                        if (dimensionBehaviour7 != dimensionBehaviour13 && dimensionBehaviour7 != ConstraintWidget.DimensionBehaviour.FIXED) {
                            dimensionBehaviour = dimensionBehaviour7;
                            i = 3;
                        } else if (i3 == 3) {
                            if (dimensionBehaviour7 == dimensionBehaviour13) {
                                m2811DjtfZs(constraintWidget, dimensionBehaviour13, 0, dimensionBehaviour13, 0);
                            }
                            int iM2662hKqkFVOX2 = constraintWidget.m2662hKqkFVOX();
                            int i6 = (int) ((iM2662hKqkFVOX2 * constraintWidget.f3198SAaYbLdH) + 0.5f);
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.FIXED;
                            m2811DjtfZs(constraintWidget, dimensionBehaviour14, i6, dimensionBehaviour14, iM2662hKqkFVOX2);
                            constraintWidget.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
                            constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
                            constraintWidget.f3223zyhKqkFVOX = true;
                        } else if (i3 == 1) {
                            m2811DjtfZs(constraintWidget, dimensionBehaviour13, 0, dimensionBehaviour7, 0);
                            constraintWidget.f3245oBRSAaY.f3452oBRSAaY.f3411qkFVOXoB = constraintWidget.m2606x6428a58a();
                        } else {
                            dimensionBehaviour = dimensionBehaviour7;
                            i = 3;
                            if (i3 == 2) {
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = constraintWidgetContainer.f3162vIEcrQTnpuWeU[c2];
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = ConstraintWidget.DimensionBehaviour.FIXED;
                                if (dimensionBehaviour15 == dimensionBehaviour16 || dimensionBehaviour15 == dimensionBehaviour10) {
                                    m2811DjtfZs(constraintWidget, dimensionBehaviour16, (int) ((constraintWidget.f3186VOXoBRSAa * constraintWidgetContainer.m2606x6428a58a()) + 0.5f), dimensionBehaviour, constraintWidget.m2662hKqkFVOX());
                                    constraintWidget.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
                                    constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
                                    constraintWidget.f3223zyhKqkFVOX = true;
                                }
                            } else {
                                ConstraintAnchor[] constraintAnchorArr = constraintWidget.f3189LdHgwGPDjtfZ;
                                if (constraintAnchorArr[c2].f3146jtfZsNJMlC == null || constraintAnchorArr[1].f3146jtfZsNJMlC == null) {
                                    m2811DjtfZs(constraintWidget, dimensionBehaviour13, 0, dimensionBehaviour, 0);
                                    constraintWidget.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
                                    constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
                                    constraintWidget.f3223zyhKqkFVOX = true;
                                }
                            }
                        }
                    } else {
                        dimensionBehaviour = dimensionBehaviour7;
                        i = 3;
                        dimensionBehaviour2 = dimensionBehaviour9;
                        f = 1.0f;
                        f2 = 0.5f;
                    }
                    if (dimensionBehaviour != dimensionBehaviour2 || (dimensionBehaviour6 != (dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && dimensionBehaviour6 != ConstraintWidget.DimensionBehaviour.FIXED)) {
                        dimensionBehaviour3 = dimensionBehaviour6;
                    } else if (i4 == i) {
                        if (dimensionBehaviour6 == dimensionBehaviour4) {
                            m2811DjtfZs(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour4, 0);
                        }
                        int iM2606x6428a58a2 = constraintWidget.m2606x6428a58a();
                        float f3 = constraintWidget.f3198SAaYbLdH;
                        if (constraintWidget.m2638AaYbLdHgwGPDjtfZ() == -1) {
                            f3 = f / f3;
                        }
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = ConstraintWidget.DimensionBehaviour.FIXED;
                        m2811DjtfZs(constraintWidget, dimensionBehaviour17, iM2606x6428a58a2, dimensionBehaviour17, (int) ((iM2606x6428a58a2 * f3) + f2));
                        constraintWidget.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
                        constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
                        constraintWidget.f3223zyhKqkFVOX = true;
                    } else if (i4 == 1) {
                        m2811DjtfZs(constraintWidget, dimensionBehaviour6, 0, dimensionBehaviour4, 0);
                        constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.f3411qkFVOXoB = constraintWidget.m2662hKqkFVOX();
                    } else {
                        dimensionBehaviour3 = dimensionBehaviour6;
                        if (i4 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = constraintWidgetContainer.f3162vIEcrQTnpuWeU[1];
                            dimensionBehaviour5 = dimensionBehaviour;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour19 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour18 == dimensionBehaviour19 || dimensionBehaviour18 == dimensionBehaviour10) {
                                m2811DjtfZs(constraintWidget, dimensionBehaviour3, constraintWidget.m2606x6428a58a(), dimensionBehaviour19, (int) ((constraintWidget.f3248jtfZsNJMlC * constraintWidgetContainer.m2662hKqkFVOX()) + f2));
                                constraintWidget.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
                                constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
                                constraintWidget.f3223zyhKqkFVOX = true;
                            } else {
                                dimensionBehaviour = dimensionBehaviour5;
                            }
                        } else {
                            dimensionBehaviour5 = dimensionBehaviour;
                            ConstraintAnchor[] constraintAnchorArr2 = constraintWidget.f3189LdHgwGPDjtfZ;
                            if (constraintAnchorArr2[2].f3146jtfZsNJMlC == null || constraintAnchorArr2[i].f3146jtfZsNJMlC == null) {
                                m2811DjtfZs(constraintWidget, dimensionBehaviour4, 0, dimensionBehaviour5, 0);
                                constraintWidget.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
                                constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
                                constraintWidget.f3223zyhKqkFVOX = true;
                            } else {
                                dimensionBehaviour = dimensionBehaviour5;
                            }
                        }
                    }
                    if (dimensionBehaviour3 == dimensionBehaviour2 && dimensionBehaviour == dimensionBehaviour2) {
                        if (i3 == 1 || i4 == 1) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour20 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            m2811DjtfZs(constraintWidget, dimensionBehaviour20, 0, dimensionBehaviour20, 0);
                            constraintWidget.f3245oBRSAaY.f3452oBRSAaY.f3411qkFVOXoB = constraintWidget.m2606x6428a58a();
                            constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.f3411qkFVOXoB = constraintWidget.m2662hKqkFVOX();
                        } else if (i4 == 2 && i3 == 2) {
                            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidgetContainer.f3162vIEcrQTnpuWeU;
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour21 = dimensionBehaviourArr2[c2];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour22 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour21 == dimensionBehaviour22 && dimensionBehaviourArr2[1] == dimensionBehaviour22) {
                                m2811DjtfZs(constraintWidget, dimensionBehaviour22, (int) ((constraintWidget.f3186VOXoBRSAa * constraintWidgetContainer.m2606x6428a58a()) + f2), dimensionBehaviour22, (int) ((constraintWidget.f3248jtfZsNJMlC * constraintWidgetContainer.m2662hKqkFVOX()) + f2));
                                constraintWidget.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
                                constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
                                constraintWidget.f3223zyhKqkFVOX = true;
                            }
                        }
                    }
                }
                c = c2;
            }
        }
        return c;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m2811DjtfZs(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        BasicMeasure.Measure measure = this.f3385puWeUzyhK;
        measure.f3375zyhKqkFVOX = dimensionBehaviour;
        measure.f3369EcrQTnpuWeUzy = dimensionBehaviour2;
        measure.f3373ixm = i;
        measure.f3370RSAaYb = i2;
        this.f3388qkFVOXoBRSAaY.mo2799EcrQTnpuWeUzy(constraintWidget, measure);
        constraintWidget.m2607xb182ba07(this.f3385puWeUzyhK.f3378oBRSAaY);
        constraintWidget.m2625EcrQTnpuWeUzyhK(this.f3385puWeUzyhK.f3376jtfZsNJMlC);
        constraintWidget.m2600hKqkFVO(this.f3385puWeUzyhK.f3374puWeUzyhK);
        constraintWidget.m2659oBRSAaYbLdHgwGPD(this.f3385puWeUzyhK.f3377qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m2812RSAaYb(ArrayList arrayList) {
        arrayList.clear();
        this.f3382RSAaYb.f3245oBRSAaY.mo2806jtfZsNJMlC();
        this.f3382RSAaYb.f3237jtfZsNJMlC.mo2806jtfZsNJMlC();
        arrayList.add(this.f3382RSAaYb.f3245oBRSAaY);
        arrayList.add(this.f3382RSAaYb.f3237jtfZsNJMlC);
        ArrayList arrayList2 = this.f3382RSAaYb.f3362qkFVOXoBRSAaY;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            if (constraintWidget instanceof Guideline) {
                arrayList.add(new GuidelineReference(constraintWidget));
            } else {
                if (constraintWidget.m2574Cixm()) {
                    if (constraintWidget.f3216ixm == null) {
                        constraintWidget.f3216ixm = new ChainRun(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f3216ixm);
                } else {
                    arrayList.add(constraintWidget.f3245oBRSAaY);
                }
                if (constraintWidget.m2592kFVOXoBRSAaY()) {
                    if (constraintWidget.f3171RSAaYb == null) {
                        constraintWidget.f3171RSAaYb = new ChainRun(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f3171RSAaYb);
                } else {
                    arrayList.add(constraintWidget.f3237jtfZsNJMlC);
                }
                if (constraintWidget instanceof HelperWidget) {
                    arrayList.add(new HelperReferences(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            ((WidgetRun) obj2).mo2806jtfZsNJMlC();
        }
        int size3 = arrayList.size();
        while (i < size3) {
            Object obj3 = arrayList.get(i);
            i++;
            WidgetRun widgetRun = (WidgetRun) obj3;
            if (widgetRun.f3443EcrQTnpuWeUzy != this.f3382RSAaYb) {
                widgetRun.mo2801RSAaYb();
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m2813fZsNJMl() {
        this.f3381EcrQTnpuWeUzy = true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m2814lCixm(WidgetRun widgetRun, int i, ArrayList arrayList) {
        for (Dependency dependency : widgetRun.f3448puWeUzyhK.f3398YbLdHgwGPDjtfZsN) {
            if (dependency instanceof DependencyNode) {
                m2818zyhKqkFVOX((DependencyNode) dependency, i, 0, widgetRun.f3446lCixm, arrayList, null);
            } else if (dependency instanceof WidgetRun) {
                m2818zyhKqkFVOX(((WidgetRun) dependency).f3448puWeUzyhK, i, 0, widgetRun.f3446lCixm, arrayList, null);
            }
        }
        for (Dependency dependency2 : widgetRun.f3446lCixm.f3398YbLdHgwGPDjtfZsN) {
            if (dependency2 instanceof DependencyNode) {
                m2818zyhKqkFVOX((DependencyNode) dependency2, i, 1, widgetRun.f3448puWeUzyhK, arrayList, null);
            } else if (dependency2 instanceof WidgetRun) {
                m2818zyhKqkFVOX(((WidgetRun) dependency2).f3446lCixm, i, 1, widgetRun.f3448puWeUzyhK, arrayList, null);
            }
        }
        int i2 = i;
        if (i2 == 1) {
            for (Dependency dependency3 : ((VerticalWidgetRun) widgetRun).f3426YbLdHgwGPDjtfZsN.f3398YbLdHgwGPDjtfZsN) {
                if (dependency3 instanceof DependencyNode) {
                    m2818zyhKqkFVOX((DependencyNode) dependency3, i2, 2, null, arrayList, null);
                }
                i2 = i;
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m2815qkFVOXoB() {
        DimensionDependency dimensionDependency;
        ArrayList arrayList = this.f3386zyhKqkFVOX.f3362qkFVOXoBRSAaY;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ConstraintWidget constraintWidget = (ConstraintWidget) obj;
            if (!constraintWidget.f3223zyhKqkFVOX) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f3162vIEcrQTnpuWeU;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i2 = constraintWidget.f3238xm;
                int i3 = constraintWidget.f3202sNJMlCixm;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z = dimensionBehaviour == dimensionBehaviour3 || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i2 == 1);
                boolean z2 = dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i3 == 1);
                DimensionDependency dimensionDependency2 = constraintWidget.f3245oBRSAaY.f3452oBRSAaY;
                boolean z3 = dimensionDependency2.f3393fZsNJMl;
                DimensionDependency dimensionDependency3 = constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY;
                boolean z4 = dimensionDependency3.f3393fZsNJMl;
                if (z3 && z4) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    m2811DjtfZs(constraintWidget, dimensionBehaviour4, dimensionDependency2.f3400qkFVOXoBRSAaY, dimensionBehaviour4, dimensionDependency3.f3400qkFVOXoBRSAaY);
                    constraintWidget.f3223zyhKqkFVOX = true;
                } else if (z3 && z2) {
                    m2811DjtfZs(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, dimensionDependency2.f3400qkFVOXoBRSAaY, dimensionBehaviour3, dimensionDependency3.f3400qkFVOXoBRSAaY);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.f3411qkFVOXoB = constraintWidget.m2662hKqkFVOX();
                    } else {
                        constraintWidget.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2662hKqkFVOX());
                        constraintWidget.f3223zyhKqkFVOX = true;
                    }
                } else if (z4 && z) {
                    m2811DjtfZs(constraintWidget, dimensionBehaviour3, dimensionDependency2.f3400qkFVOXoBRSAaY, ConstraintWidget.DimensionBehaviour.FIXED, dimensionDependency3.f3400qkFVOXoBRSAaY);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.f3245oBRSAaY.f3452oBRSAaY.f3411qkFVOXoB = constraintWidget.m2606x6428a58a();
                    } else {
                        constraintWidget.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidget.m2606x6428a58a());
                        constraintWidget.f3223zyhKqkFVOX = true;
                    }
                }
                if (constraintWidget.f3223zyhKqkFVOX && (dimensionDependency = constraintWidget.f3237jtfZsNJMlC.f3425DjtfZs) != null) {
                    dimensionDependency.mo2825RSAaYb(constraintWidget.m2649zyhKqkFVOX());
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m2816ixm() {
        m2812RSAaYb(this.f3389oBRSAaY);
        this.f3383lCixm.clear();
        RunGroup.f3417puWeUzyhK = 0;
        m2814lCixm(this.f3386zyhKqkFVOX.f3245oBRSAaY, 0, this.f3383lCixm);
        m2814lCixm(this.f3386zyhKqkFVOX.f3237jtfZsNJMlC, 1, this.f3383lCixm);
        this.f3381EcrQTnpuWeUzy = false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c0  */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m2817puWeUzyhK(boolean z, int i) {
        boolean z2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z3 = false;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2642xm = this.f3386zyhKqkFVOX.m2642xm(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2642xm2 = this.f3386zyhKqkFVOX.m2642xm(1);
        int iM2634ixm = this.f3386zyhKqkFVOX.m2634ixm();
        int iM2655Cixm = this.f3386zyhKqkFVOX.m2655Cixm();
        if (z && (dimensionBehaviourM2642xm == (dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviourM2642xm2 == dimensionBehaviour)) {
            ArrayList arrayList = this.f3389oBRSAaY;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                WidgetRun widgetRun = (WidgetRun) obj;
                if (widgetRun.f3450jtfZsNJMlC == i && !widgetRun.mo2804qkFVOXoB()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && dimensionBehaviourM2642xm == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                    this.f3386zyhKqkFVOX.m2630qkFVOXoBRSAaY(ConstraintWidget.DimensionBehaviour.FIXED);
                    ConstraintWidgetContainer constraintWidgetContainer = this.f3386zyhKqkFVOX;
                    constraintWidgetContainer.m2607xb182ba07(m2823oBRSAaY(constraintWidgetContainer, 0));
                    ConstraintWidgetContainer constraintWidgetContainer2 = this.f3386zyhKqkFVOX;
                    constraintWidgetContainer2.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidgetContainer2.m2606x6428a58a());
                }
            } else if (z && dimensionBehaviourM2642xm2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f3386zyhKqkFVOX.m2643sNJMlCi(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer constraintWidgetContainer3 = this.f3386zyhKqkFVOX;
                constraintWidgetContainer3.m2625EcrQTnpuWeUzyhK(m2823oBRSAaY(constraintWidgetContainer3, 1));
                ConstraintWidgetContainer constraintWidgetContainer4 = this.f3386zyhKqkFVOX;
                constraintWidgetContainer4.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidgetContainer4.m2662hKqkFVOX());
            }
        }
        if (i == 0) {
            ConstraintWidgetContainer constraintWidgetContainer5 = this.f3386zyhKqkFVOX;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidgetContainer5.f3162vIEcrQTnpuWeU[0];
            if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM2606x6428a58a = constraintWidgetContainer5.m2606x6428a58a() + iM2634ixm;
                this.f3386zyhKqkFVOX.f3245oBRSAaY.f3446lCixm.mo2825RSAaYb(iM2606x6428a58a);
                this.f3386zyhKqkFVOX.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(iM2606x6428a58a - iM2634ixm);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            ConstraintWidgetContainer constraintWidgetContainer6 = this.f3386zyhKqkFVOX;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidgetContainer6.f3162vIEcrQTnpuWeU[1];
            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM2662hKqkFVOX = constraintWidgetContainer6.m2662hKqkFVOX() + iM2655Cixm;
                this.f3386zyhKqkFVOX.f3237jtfZsNJMlC.f3446lCixm.mo2825RSAaYb(iM2662hKqkFVOX);
                this.f3386zyhKqkFVOX.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(iM2662hKqkFVOX - iM2655Cixm);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        m2815qkFVOXoB();
        ArrayList arrayList2 = this.f3389oBRSAaY;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            WidgetRun widgetRun2 = (WidgetRun) obj2;
            if (widgetRun2.f3450jtfZsNJMlC == i && (widgetRun2.f3443EcrQTnpuWeUzy != this.f3386zyhKqkFVOX || widgetRun2.f3451qkFVOXoBRSAaY)) {
                widgetRun2.mo2809oBRSAaY();
            }
        }
        ArrayList arrayList3 = this.f3389oBRSAaY;
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            WidgetRun widgetRun3 = (WidgetRun) obj3;
            if (widgetRun3.f3450jtfZsNJMlC == i && (z2 || widgetRun3.f3443EcrQTnpuWeUzy != this.f3386zyhKqkFVOX)) {
                if (!widgetRun3.f3448puWeUzyhK.f3393fZsNJMl || !widgetRun3.f3446lCixm.f3393fZsNJMl || (!(widgetRun3 instanceof ChainRun) && !widgetRun3.f3452oBRSAaY.f3393fZsNJMl)) {
                    this.f3386zyhKqkFVOX.m2630qkFVOXoBRSAaY(dimensionBehaviourM2642xm);
                    this.f3386zyhKqkFVOX.m2643sNJMlCi(dimensionBehaviourM2642xm2);
                    return z3;
                }
            }
        }
        z3 = true;
        this.f3386zyhKqkFVOX.m2630qkFVOXoBRSAaY(dimensionBehaviourM2642xm);
        this.f3386zyhKqkFVOX.m2643sNJMlCi(dimensionBehaviourM2642xm2);
        return z3;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m2818zyhKqkFVOX(DependencyNode dependencyNode, int i, int i2, DependencyNode dependencyNode2, ArrayList arrayList, RunGroup runGroup) {
        int i3;
        DependencyNode dependencyNode3;
        ArrayList arrayList2;
        WidgetRun widgetRun = dependencyNode.f3392RSAaYb;
        if (widgetRun.f3447ixm == null) {
            ConstraintWidgetContainer constraintWidgetContainer = this.f3386zyhKqkFVOX;
            if (widgetRun == constraintWidgetContainer.f3245oBRSAaY || widgetRun == constraintWidgetContainer.f3237jtfZsNJMlC) {
                return;
            }
            if (runGroup == null) {
                runGroup = new RunGroup(widgetRun, i2);
                arrayList.add(runGroup);
            }
            RunGroup runGroup2 = runGroup;
            widgetRun.f3447ixm = runGroup2;
            runGroup2.m2847zyhKqkFVOX(widgetRun);
            for (Dependency dependency : widgetRun.f3448puWeUzyhK.f3398YbLdHgwGPDjtfZsN) {
                if (dependency instanceof DependencyNode) {
                    i3 = i;
                    dependencyNode3 = dependencyNode2;
                    arrayList2 = arrayList;
                    m2818zyhKqkFVOX((DependencyNode) dependency, i3, 0, dependencyNode3, arrayList2, runGroup2);
                } else {
                    i3 = i;
                    dependencyNode3 = dependencyNode2;
                    arrayList2 = arrayList;
                }
                i = i3;
                dependencyNode2 = dependencyNode3;
                arrayList = arrayList2;
            }
            int i4 = i;
            DependencyNode dependencyNode4 = dependencyNode2;
            ArrayList arrayList3 = arrayList;
            for (Dependency dependency2 : widgetRun.f3446lCixm.f3398YbLdHgwGPDjtfZsN) {
                if (dependency2 instanceof DependencyNode) {
                    m2818zyhKqkFVOX((DependencyNode) dependency2, i4, 1, dependencyNode4, arrayList3, runGroup2);
                }
            }
            if (i4 == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                for (Dependency dependency3 : ((VerticalWidgetRun) widgetRun).f3426YbLdHgwGPDjtfZsN.f3398YbLdHgwGPDjtfZsN) {
                    if (dependency3 instanceof DependencyNode) {
                        m2818zyhKqkFVOX((DependencyNode) dependency3, i4, 2, dependencyNode4, arrayList3, runGroup2);
                    }
                }
            }
            for (DependencyNode dependencyNode5 : widgetRun.f3448puWeUzyhK.f3391DjtfZs) {
                if (dependencyNode5 == dependencyNode4) {
                    runGroup2.f3418EcrQTnpuWeUzy = true;
                }
                m2818zyhKqkFVOX(dependencyNode5, i4, 0, dependencyNode4, arrayList3, runGroup2);
            }
            for (DependencyNode dependencyNode6 : widgetRun.f3446lCixm.f3391DjtfZs) {
                if (dependencyNode6 == dependencyNode4) {
                    runGroup2.f3418EcrQTnpuWeUzy = true;
                }
                m2818zyhKqkFVOX(dependencyNode6, i4, 1, dependencyNode4, arrayList3, runGroup2);
            }
            if (i4 == 1 && (widgetRun instanceof VerticalWidgetRun)) {
                Iterator it = ((VerticalWidgetRun) widgetRun).f3426YbLdHgwGPDjtfZsN.f3391DjtfZs.iterator();
                while (it.hasNext()) {
                    m2818zyhKqkFVOX((DependencyNode) it.next(), i4, 2, dependencyNode4, arrayList3, runGroup2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m2819YbLdHgwGPDjtfZsN() {
        this.f3384ixm = true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m2820zyhKq(BasicMeasure.Measurer measurer) {
        this.f3388qkFVOXoBRSAaY = measurer;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m2821jtfZsNJMlC(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.f3381EcrQTnpuWeUzy || this.f3384ixm) {
            ArrayList arrayList = this.f3386zyhKqkFVOX.f3362qkFVOXoBRSAaY;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                constraintWidget.m2611RSAaYbLdHgwGP();
                constraintWidget.f3223zyhKqkFVOX = false;
                constraintWidget.f3245oBRSAaY.m2842OXoBRSAaYbL();
                constraintWidget.f3237jtfZsNJMlC.m2848zyhKqkFVOX();
            }
            this.f3386zyhKqkFVOX.m2611RSAaYbLdHgwGP();
            ConstraintWidgetContainer constraintWidgetContainer = this.f3386zyhKqkFVOX;
            constraintWidgetContainer.f3223zyhKqkFVOX = false;
            constraintWidgetContainer.f3245oBRSAaY.m2842OXoBRSAaYbL();
            this.f3386zyhKqkFVOX.f3237jtfZsNJMlC.m2848zyhKqkFVOX();
            this.f3384ixm = false;
        }
        if (m2810EcrQTnpuWeUzy(this.f3382RSAaYb)) {
            return false;
        }
        this.f3386zyhKqkFVOX.m2620hKqkFVOXoB(0);
        this.f3386zyhKqkFVOX.m2575xb6ca75cb(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2642xm = this.f3386zyhKqkFVOX.m2642xm(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2642xm2 = this.f3386zyhKqkFVOX.m2642xm(1);
        if (this.f3381EcrQTnpuWeUzy) {
            m2816ixm();
        }
        int iM2634ixm = this.f3386zyhKqkFVOX.m2634ixm();
        int iM2655Cixm = this.f3386zyhKqkFVOX.m2655Cixm();
        this.f3386zyhKqkFVOX.f3245oBRSAaY.f3448puWeUzyhK.mo2825RSAaYb(iM2634ixm);
        this.f3386zyhKqkFVOX.f3237jtfZsNJMlC.f3448puWeUzyhK.mo2825RSAaYb(iM2655Cixm);
        m2815qkFVOXoB();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviourM2642xm == dimensionBehaviour || dimensionBehaviourM2642xm2 == dimensionBehaviour) {
            if (z) {
                ArrayList arrayList2 = this.f3389oBRSAaY;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    if (!((WidgetRun) obj2).mo2804qkFVOXoB()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z && dimensionBehaviourM2642xm == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f3386zyhKqkFVOX.m2630qkFVOXoBRSAaY(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer constraintWidgetContainer2 = this.f3386zyhKqkFVOX;
                constraintWidgetContainer2.m2607xb182ba07(m2823oBRSAaY(constraintWidgetContainer2, 0));
                ConstraintWidgetContainer constraintWidgetContainer3 = this.f3386zyhKqkFVOX;
                constraintWidgetContainer3.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(constraintWidgetContainer3.m2606x6428a58a());
            }
            if (z && dimensionBehaviourM2642xm2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                this.f3386zyhKqkFVOX.m2643sNJMlCi(ConstraintWidget.DimensionBehaviour.FIXED);
                ConstraintWidgetContainer constraintWidgetContainer4 = this.f3386zyhKqkFVOX;
                constraintWidgetContainer4.m2625EcrQTnpuWeUzyhK(m2823oBRSAaY(constraintWidgetContainer4, 1));
                ConstraintWidgetContainer constraintWidgetContainer5 = this.f3386zyhKqkFVOX;
                constraintWidgetContainer5.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(constraintWidgetContainer5.m2662hKqkFVOX());
            }
        }
        ConstraintWidgetContainer constraintWidgetContainer6 = this.f3386zyhKqkFVOX;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidgetContainer6.f3162vIEcrQTnpuWeU[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int iM2606x6428a58a = constraintWidgetContainer6.m2606x6428a58a() + iM2634ixm;
            this.f3386zyhKqkFVOX.f3245oBRSAaY.f3446lCixm.mo2825RSAaYb(iM2606x6428a58a);
            this.f3386zyhKqkFVOX.f3245oBRSAaY.f3452oBRSAaY.mo2825RSAaYb(iM2606x6428a58a - iM2634ixm);
            m2815qkFVOXoB();
            ConstraintWidgetContainer constraintWidgetContainer7 = this.f3386zyhKqkFVOX;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = constraintWidgetContainer7.f3162vIEcrQTnpuWeU[1];
            if (dimensionBehaviour4 == dimensionBehaviour3 || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                int iM2662hKqkFVOX = constraintWidgetContainer7.m2662hKqkFVOX() + iM2655Cixm;
                this.f3386zyhKqkFVOX.f3237jtfZsNJMlC.f3446lCixm.mo2825RSAaYb(iM2662hKqkFVOX);
                this.f3386zyhKqkFVOX.f3237jtfZsNJMlC.f3452oBRSAaY.mo2825RSAaYb(iM2662hKqkFVOX - iM2655Cixm);
            }
            m2815qkFVOXoB();
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList3 = this.f3389oBRSAaY;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            WidgetRun widgetRun = (WidgetRun) obj3;
            if (widgetRun.f3443EcrQTnpuWeUzy != this.f3386zyhKqkFVOX || widgetRun.f3451qkFVOXoBRSAaY) {
                widgetRun.mo2809oBRSAaY();
            }
        }
        ArrayList arrayList4 = this.f3389oBRSAaY;
        int size4 = arrayList4.size();
        int i4 = 0;
        while (i4 < size4) {
            Object obj4 = arrayList4.get(i4);
            i4++;
            WidgetRun widgetRun2 = (WidgetRun) obj4;
            if (z2 || widgetRun2.f3443EcrQTnpuWeUzy != this.f3386zyhKqkFVOX) {
                if (!widgetRun2.f3448puWeUzyhK.f3393fZsNJMl || ((!widgetRun2.f3446lCixm.f3393fZsNJMl && !(widgetRun2 instanceof GuidelineReference)) || (!widgetRun2.f3452oBRSAaY.f3393fZsNJMl && !(widgetRun2 instanceof ChainRun) && !(widgetRun2 instanceof GuidelineReference)))) {
                    this.f3386zyhKqkFVOX.m2630qkFVOXoBRSAaY(dimensionBehaviourM2642xm);
                    this.f3386zyhKqkFVOX.m2643sNJMlCi(dimensionBehaviourM2642xm2);
                    return z3;
                }
            }
        }
        z3 = true;
        this.f3386zyhKqkFVOX.m2630qkFVOXoBRSAaY(dimensionBehaviourM2642xm);
        this.f3386zyhKqkFVOX.m2643sNJMlCi(dimensionBehaviourM2642xm2);
        return z3;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m2822qkFVOXoBRSAaY(boolean z) {
        if (this.f3381EcrQTnpuWeUzy) {
            ArrayList arrayList = this.f3386zyhKqkFVOX.f3362qkFVOXoBRSAaY;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ConstraintWidget constraintWidget = (ConstraintWidget) obj;
                constraintWidget.m2611RSAaYbLdHgwGP();
                constraintWidget.f3223zyhKqkFVOX = false;
                HorizontalWidgetRun horizontalWidgetRun = constraintWidget.f3245oBRSAaY;
                horizontalWidgetRun.f3452oBRSAaY.f3393fZsNJMl = false;
                horizontalWidgetRun.f3451qkFVOXoBRSAaY = false;
                horizontalWidgetRun.m2842OXoBRSAaYbL();
                VerticalWidgetRun verticalWidgetRun = constraintWidget.f3237jtfZsNJMlC;
                verticalWidgetRun.f3452oBRSAaY.f3393fZsNJMl = false;
                verticalWidgetRun.f3451qkFVOXoBRSAaY = false;
                verticalWidgetRun.m2848zyhKqkFVOX();
            }
            this.f3386zyhKqkFVOX.m2611RSAaYbLdHgwGP();
            ConstraintWidgetContainer constraintWidgetContainer = this.f3386zyhKqkFVOX;
            constraintWidgetContainer.f3223zyhKqkFVOX = false;
            HorizontalWidgetRun horizontalWidgetRun2 = constraintWidgetContainer.f3245oBRSAaY;
            horizontalWidgetRun2.f3452oBRSAaY.f3393fZsNJMl = false;
            horizontalWidgetRun2.f3451qkFVOXoBRSAaY = false;
            horizontalWidgetRun2.m2842OXoBRSAaYbL();
            VerticalWidgetRun verticalWidgetRun2 = this.f3386zyhKqkFVOX.f3237jtfZsNJMlC;
            verticalWidgetRun2.f3452oBRSAaY.f3393fZsNJMl = false;
            verticalWidgetRun2.f3451qkFVOXoBRSAaY = false;
            verticalWidgetRun2.m2848zyhKqkFVOX();
            m2816ixm();
        }
        if (m2810EcrQTnpuWeUzy(this.f3382RSAaYb)) {
            return false;
        }
        this.f3386zyhKqkFVOX.m2620hKqkFVOXoB(0);
        this.f3386zyhKqkFVOX.m2575xb6ca75cb(0);
        this.f3386zyhKqkFVOX.f3245oBRSAaY.f3448puWeUzyhK.mo2825RSAaYb(0);
        this.f3386zyhKqkFVOX.f3237jtfZsNJMlC.f3448puWeUzyhK.mo2825RSAaYb(0);
        return true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m2823oBRSAaY(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        int size = this.f3383lCixm.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jMax = Math.max(jMax, ((RunGroup) this.f3383lCixm.get(i2)).m2844EcrQTnpuWeUzy(constraintWidgetContainer, i));
        }
        return (int) jMax;
    }
}
