package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;

/* JADX INFO: loaded from: classes.dex */
public class Optimizer {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean[] f3348zyhKqkFVOX = new boolean[3];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final boolean m2767EcrQTnpuWeUzy(int i, int i2) {
        return (i & i2) == i2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m2768zyhKqkFVOX(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ConstraintWidget constraintWidget) {
        constraintWidget.f3204DjtfZsNJMl = -1;
        constraintWidget.f3215ixm = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidgetContainer.f3162vIEcrQTnpuWeU[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.f3162vIEcrQTnpuWeU[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i = constraintWidget.f3246VOXoBRSAaYb.f3147qkFVOXoBRSAaY;
            int iM2606x6428a58a = constraintWidgetContainer.m2606x6428a58a() - constraintWidget.f3184zyhKq.f3147qkFVOXoBRSAaY;
            ConstraintAnchor constraintAnchor = constraintWidget.f3246VOXoBRSAaYb;
            constraintAnchor.f3142lCixm = linearSystem.m2343zyhKqkFVOX(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.f3184zyhKq;
            constraintAnchor2.f3142lCixm = linearSystem.m2343zyhKqkFVOX(constraintAnchor2);
            linearSystem.m2339jtfZsNJMlC(constraintWidget.f3246VOXoBRSAaYb.f3142lCixm, i);
            linearSystem.m2339jtfZsNJMlC(constraintWidget.f3184zyhKq.f3142lCixm, iM2606x6428a58a);
            constraintWidget.f3204DjtfZsNJMl = 2;
            constraintWidget.m2584JMlC(i, iM2606x6428a58a);
        }
        if (constraintWidgetContainer.f3162vIEcrQTnpuWeU[1] == dimensionBehaviour2 || constraintWidget.f3162vIEcrQTnpuWeU[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i2 = constraintWidget.f3212sNJMlCixm.f3147qkFVOXoBRSAaY;
        int iM2662hKqkFVOX = constraintWidgetContainer.m2662hKqkFVOX() - constraintWidget.f3207YbLdHgwGPDjtfZsN.f3147qkFVOXoBRSAaY;
        ConstraintAnchor constraintAnchor3 = constraintWidget.f3212sNJMlCixm;
        constraintAnchor3.f3142lCixm = linearSystem.m2343zyhKqkFVOX(constraintAnchor3);
        ConstraintAnchor constraintAnchor4 = constraintWidget.f3207YbLdHgwGPDjtfZsN;
        constraintAnchor4.f3142lCixm = linearSystem.m2343zyhKqkFVOX(constraintAnchor4);
        linearSystem.m2339jtfZsNJMlC(constraintWidget.f3212sNJMlCixm.f3142lCixm, i2);
        linearSystem.m2339jtfZsNJMlC(constraintWidget.f3207YbLdHgwGPDjtfZsN.f3142lCixm, iM2662hKqkFVOX);
        if (constraintWidget.f3254jtfZsNJMl > 0 || constraintWidget.m2653Cixm() == 8) {
            ConstraintAnchor constraintAnchor5 = constraintWidget.f3247Cixm;
            constraintAnchor5.f3142lCixm = linearSystem.m2343zyhKqkFVOX(constraintAnchor5);
            linearSystem.m2339jtfZsNJMlC(constraintWidget.f3247Cixm.f3142lCixm, constraintWidget.f3254jtfZsNJMl + i2);
        }
        constraintWidget.f3215ixm = 2;
        constraintWidget.m2647DjtfZsNJ(i2, iM2662hKqkFVOX);
    }
}
