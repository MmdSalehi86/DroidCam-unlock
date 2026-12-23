package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class ChangeScroll extends Transition {

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static final String[] f14829AaYbLdH = {"android:changeScroll:x", "android:changeScroll:y"};

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    private void m15008xm(TransitionValues transitionValues) {
        transitionValues.f15025zyhKqkFVOX.put("android:changeScroll:x", Integer.valueOf(transitionValues.f15023EcrQTnpuWeUzy.getScrollX()));
        transitionValues.f15025zyhKqkFVOX.put("android:changeScroll:y", Integer.valueOf(transitionValues.f15023EcrQTnpuWeUzy.getScrollY()));
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo14971DjtfZs(TransitionValues transitionValues) {
        m15008xm(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public Animator mo14972EcrQTnpuWeU(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2 = null;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        View view = transitionValues2.f15023EcrQTnpuWeUzy;
        int iIntValue = ((Integer) transitionValues.f15025zyhKqkFVOX.get("android:changeScroll:x")).intValue();
        int iIntValue2 = ((Integer) transitionValues2.f15025zyhKqkFVOX.get("android:changeScroll:x")).intValue();
        int iIntValue3 = ((Integer) transitionValues.f15025zyhKqkFVOX.get("android:changeScroll:y")).intValue();
        int iIntValue4 = ((Integer) transitionValues2.f15025zyhKqkFVOX.get("android:changeScroll:y")).intValue();
        if (iIntValue != iIntValue2) {
            view.setScrollX(iIntValue);
            objectAnimatorOfInt = ObjectAnimator.ofInt(view, "scrollX", iIntValue, iIntValue2);
        } else {
            objectAnimatorOfInt = null;
        }
        if (iIntValue3 != iIntValue4) {
            view.setScrollY(iIntValue3);
            objectAnimatorOfInt2 = ObjectAnimator.ofInt(view, "scrollY", iIntValue3, iIntValue4);
        }
        return TransitionUtils.m15173ixm(objectAnimatorOfInt, objectAnimatorOfInt2);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public String[] mo14974YbLdHgw() {
        return f14829AaYbLdH;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo14975qkFVOXoBRSAaY(TransitionValues transitionValues) {
        m15008xm(transitionValues);
    }
}
