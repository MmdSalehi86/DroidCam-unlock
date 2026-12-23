package androidx.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class CircularPropagation extends VisibilityPropagation {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float f14860EcrQTnpuWeUzy = 3.0f;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static float m15026puWeUzyhK(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    @Override // androidx.transition.TransitionPropagation
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long mo15027ixm(ViewGroup viewGroup, Transition transition, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int i;
        int iRound;
        int iCenterX;
        if (transitionValues == null && transitionValues2 == null) {
            return 0L;
        }
        if (transitionValues2 == null || m15225oBRSAaY(transitionValues) == 0) {
            i = -1;
        } else {
            transitionValues = transitionValues2;
            i = 1;
        }
        int iM15223jtfZsNJMlC = m15223jtfZsNJMlC(transitionValues);
        int iM15224qkFVOXoBRSAaY = m15224qkFVOXoBRSAaY(transitionValues);
        Rect rectM15121ixm = transition.m15121ixm();
        if (rectM15121ixm != null) {
            iCenterX = rectM15121ixm.centerX();
            iRound = rectM15121ixm.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int iRound2 = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            iRound = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            iCenterX = iRound2;
        }
        float fM15026puWeUzyhK = m15026puWeUzyhK(iM15223jtfZsNJMlC, iM15224qkFVOXoBRSAaY, iCenterX, iRound) / m15026puWeUzyhK(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long jM15113DjtfZsNJMl = transition.m15113DjtfZsNJMl();
        if (jM15113DjtfZsNJMl < 0) {
            jM15113DjtfZsNJMl = 300;
        }
        return Math.round(((jM15113DjtfZsNJMl * ((long) i)) / this.f14860EcrQTnpuWeUzy) * fM15026puWeUzyhK);
    }
}
