package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes.dex */
public abstract class WidgetRun implements Dependency {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ConstraintWidget f3443EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ConstraintWidget.DimensionBehaviour f3444RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public RunGroup f3447ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f3449zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public DimensionDependency f3452oBRSAaY = new DimensionDependency(this);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f3450jtfZsNJMlC = 0;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f3451qkFVOXoBRSAaY = false;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public DependencyNode f3448puWeUzyhK = new DependencyNode(this);

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public DependencyNode f3446lCixm = new DependencyNode(this);

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public RunType f3445fZsNJMl = RunType.NONE;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.WidgetRun$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3453zyhKqkFVOX;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f3453zyhKqkFVOX = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3453zyhKqkFVOX[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3453zyhKqkFVOX[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3453zyhKqkFVOX[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3453zyhKqkFVOX[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f3443EcrQTnpuWeUzy = constraintWidget;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m2859EcrQTnpuWeUzy(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i) {
        dependencyNode.f3391DjtfZs.add(dependencyNode2);
        dependencyNode.f3399jtfZsNJMlC = i;
        dependencyNode2.f3398YbLdHgwGPDjtfZsN.add(dependencyNode);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m2860DjtfZs(int i, int i2) {
        int i3 = this.f3449zyhKqkFVOX;
        if (i3 == 0) {
            this.f3452oBRSAaY.mo2825RSAaYb(m2868qkFVOXoBRSAaY(i2, i));
            return;
        }
        if (i3 == 1) {
            this.f3452oBRSAaY.mo2825RSAaYb(Math.min(m2868qkFVOXoBRSAaY(this.f3452oBRSAaY.f3411qkFVOXoB, i), i2));
            return;
        }
        if (i3 == 2) {
            ConstraintWidget constraintWidgetM2608OXoBRSAa = this.f3443EcrQTnpuWeUzy.m2608OXoBRSAa();
            if (constraintWidgetM2608OXoBRSAa != null) {
                DimensionDependency dimensionDependency = (i == 0 ? constraintWidgetM2608OXoBRSAa.f3245oBRSAaY : constraintWidgetM2608OXoBRSAa.f3237jtfZsNJMlC).f3452oBRSAaY;
                if (dimensionDependency.f3393fZsNJMl) {
                    ConstraintWidget constraintWidget = this.f3443EcrQTnpuWeUzy;
                    this.f3452oBRSAaY.mo2825RSAaYb(m2868qkFVOXoBRSAaY((int) ((dimensionDependency.f3400qkFVOXoBRSAaY * (i == 0 ? constraintWidget.f3186VOXoBRSAa : constraintWidget.f3248jtfZsNJMlC)) + 0.5f), i));
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 3) {
            return;
        }
        ConstraintWidget constraintWidget2 = this.f3443EcrQTnpuWeUzy;
        WidgetRun widgetRun = constraintWidget2.f3245oBRSAaY;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = widgetRun.f3444RSAaYb;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.f3449zyhKqkFVOX == 3) {
            VerticalWidgetRun verticalWidgetRun = constraintWidget2.f3237jtfZsNJMlC;
            if (verticalWidgetRun.f3444RSAaYb == dimensionBehaviour2 && verticalWidgetRun.f3449zyhKqkFVOX == 3) {
                return;
            }
        }
        if (i == 0) {
            widgetRun = constraintWidget2.f3237jtfZsNJMlC;
        }
        if (widgetRun.f3452oBRSAaY.f3393fZsNJMl) {
            float fM2603sNJMlCixm = constraintWidget2.m2603sNJMlCixm();
            this.f3452oBRSAaY.mo2825RSAaYb(i == 1 ? (int) ((widgetRun.f3452oBRSAaY.f3400qkFVOXoBRSAaY / fM2603sNJMlCixm) + 0.5f) : (int) ((fM2603sNJMlCixm * widgetRun.f3452oBRSAaY.f3400qkFVOXoBRSAaY) + 0.5f));
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public abstract void mo2801RSAaYb();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public long mo2802fZsNJMl() {
        DimensionDependency dimensionDependency = this.f3452oBRSAaY;
        if (dimensionDependency.f3393fZsNJMl) {
            return dimensionDependency.f3400qkFVOXoBRSAaY;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m2861EcrQTnpuWeU(Dependency dependency) {
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final DependencyNode m2862lCixm(ConstraintAnchor constraintAnchor, int i) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3146jtfZsNJMlC;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f3141RSAaYb;
        WidgetRun widgetRun = i == 0 ? constraintWidget.f3245oBRSAaY : constraintWidget.f3237jtfZsNJMlC;
        int i2 = AnonymousClass1.f3453zyhKqkFVOX[constraintAnchor2.f3148oBRSAaY.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f3446lCixm;
        }
        return widgetRun.f3448puWeUzyhK;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m2863RSAaYbLdHgwGP(Dependency dependency) {
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public abstract boolean mo2804qkFVOXoB();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m2864ixm(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i, DimensionDependency dimensionDependency) {
        dependencyNode.f3391DjtfZs.add(dependencyNode2);
        dependencyNode.f3391DjtfZs.add(this.f3452oBRSAaY);
        dependencyNode.f3396puWeUzyhK = i;
        dependencyNode.f3394lCixm = dimensionDependency;
        dependencyNode2.f3398YbLdHgwGPDjtfZsN.add(dependencyNode);
        dimensionDependency.f3398YbLdHgwGPDjtfZsN.add(dependencyNode);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final DependencyNode m2865puWeUzyhK(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3146jtfZsNJMlC;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f3141RSAaYb;
        int i = AnonymousClass1.f3453zyhKqkFVOX[constraintAnchor2.f3148oBRSAaY.ordinal()];
        if (i == 1) {
            return constraintWidget.f3245oBRSAaY.f3448puWeUzyhK;
        }
        if (i == 2) {
            return constraintWidget.f3245oBRSAaY.f3446lCixm;
        }
        if (i == 3) {
            return constraintWidget.f3237jtfZsNJMlC.f3448puWeUzyhK;
        }
        if (i == 4) {
            return constraintWidget.f3237jtfZsNJMlC.f3426YbLdHgwGPDjtfZsN;
        }
        if (i != 5) {
            return null;
        }
        return constraintWidget.f3237jtfZsNJMlC.f3446lCixm;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2805zyhKqkFVOX(Dependency dependency) {
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m2866YbLdHgwGPDjtfZsN() {
        return this.f3451qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m2867zyhKq(Dependency dependency, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        DependencyNode dependencyNodeM2865puWeUzyhK = m2865puWeUzyhK(constraintAnchor);
        DependencyNode dependencyNodeM2865puWeUzyhK2 = m2865puWeUzyhK(constraintAnchor2);
        if (dependencyNodeM2865puWeUzyhK.f3393fZsNJMl && dependencyNodeM2865puWeUzyhK2.f3393fZsNJMl) {
            int iM2550jtfZsNJMlC = dependencyNodeM2865puWeUzyhK.f3400qkFVOXoBRSAaY + constraintAnchor.m2550jtfZsNJMlC();
            int iM2550jtfZsNJMlC2 = dependencyNodeM2865puWeUzyhK2.f3400qkFVOXoBRSAaY - constraintAnchor2.m2550jtfZsNJMlC();
            int i2 = iM2550jtfZsNJMlC2 - iM2550jtfZsNJMlC;
            if (!this.f3452oBRSAaY.f3393fZsNJMl && this.f3444RSAaYb == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                m2860DjtfZs(i, i2);
            }
            DimensionDependency dimensionDependency = this.f3452oBRSAaY;
            if (dimensionDependency.f3393fZsNJMl) {
                if (dimensionDependency.f3400qkFVOXoBRSAaY == i2) {
                    this.f3448puWeUzyhK.mo2825RSAaYb(iM2550jtfZsNJMlC);
                    this.f3446lCixm.mo2825RSAaYb(iM2550jtfZsNJMlC2);
                    return;
                }
                ConstraintWidget constraintWidget = this.f3443EcrQTnpuWeUzy;
                float fM2619EcrQTnpuWeUz = i == 0 ? constraintWidget.m2619EcrQTnpuWeUz() : constraintWidget.m2651VOXoBRSAaYb();
                if (dependencyNodeM2865puWeUzyhK == dependencyNodeM2865puWeUzyhK2) {
                    iM2550jtfZsNJMlC = dependencyNodeM2865puWeUzyhK.f3400qkFVOXoBRSAaY;
                    iM2550jtfZsNJMlC2 = dependencyNodeM2865puWeUzyhK2.f3400qkFVOXoBRSAaY;
                    fM2619EcrQTnpuWeUz = 0.5f;
                }
                this.f3448puWeUzyhK.mo2825RSAaYb((int) (iM2550jtfZsNJMlC + 0.5f + (((iM2550jtfZsNJMlC2 - iM2550jtfZsNJMlC) - this.f3452oBRSAaY.f3400qkFVOXoBRSAaY) * fM2619EcrQTnpuWeUz)));
                this.f3446lCixm.mo2825RSAaYb(this.f3448puWeUzyhK.f3400qkFVOXoBRSAaY + this.f3452oBRSAaY.f3400qkFVOXoBRSAaY);
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public abstract void mo2806jtfZsNJMlC();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m2868qkFVOXoBRSAaY(int i, int i2) {
        if (i2 == 0) {
            ConstraintWidget constraintWidget = this.f3443EcrQTnpuWeUzy;
            int i3 = constraintWidget.f3217EcrQTnpuWeUz;
            int iMax = Math.max(constraintWidget.f3256hKqkFVOX, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax != i) {
                return iMax;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f3443EcrQTnpuWeUzy;
            int i4 = constraintWidget2.f3230LdHgwGPDjtfZsNJM;
            int iMax2 = Math.max(constraintWidget2.f3191RSAaY, i);
            if (i4 > 0) {
                iMax2 = Math.min(i4, i);
            }
            if (iMax2 != i) {
                return iMax2;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public abstract void mo2809oBRSAaY();
}
