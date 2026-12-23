package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import com.dev47apps.obsdroidcam.AbstractC0452bn;

/* JADX INFO: loaded from: classes.dex */
class TranslationAnimationCreator {
    private TranslationAnimationCreator() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Animator m15177zyhKqkFVOX(View view, TransitionValues transitionValues, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, Transition transition) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.f15023EcrQTnpuWeUzy.getTag(R.id.transition_position);
        if (iArr != null) {
            f = (iArr[0] - i) + translationX;
            f2 = (iArr[1] - i2) + translationY;
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
        if (f == f3 && f2 == f4) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f2, f4));
        TransitionPositionListener transitionPositionListener = new TransitionPositionListener(view, transitionValues.f15023EcrQTnpuWeUzy, translationX, translationY);
        transition.mo15125zyhKqkFVOX(transitionPositionListener);
        objectAnimatorOfPropertyValuesHolder.addListener(transitionPositionListener);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static class TransitionPositionListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final View f15030EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f15031RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int[] f15032ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f15033puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final View f15034zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final float f15035jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final float f15036qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f15037oBRSAaY;

        public TransitionPositionListener(View view, View view2, float f, float f2) {
            this.f15030EcrQTnpuWeUzy = view;
            this.f15034zyhKqkFVOX = view2;
            this.f15035jtfZsNJMlC = f;
            this.f15036qkFVOXoBRSAaY = f2;
            int i = R.id.transition_position;
            int[] iArr = (int[]) view2.getTag(i);
            this.f15032ixm = iArr;
            if (iArr != null) {
                view2.setTag(i, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15033puWeUzyhK = true;
            this.f15030EcrQTnpuWeUzy.setTranslationX(this.f15035jtfZsNJMlC);
            this.f15030EcrQTnpuWeUzy.setTranslationY(this.f15036qkFVOXoBRSAaY);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (z) {
                return;
            }
            this.f15030EcrQTnpuWeUzy.setTranslationX(this.f15035jtfZsNJMlC);
            this.f15030EcrQTnpuWeUzy.setTranslationY(this.f15036qkFVOXoBRSAaY);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo14986EcrQTnpuWeUzy(Transition transition) {
            m15178oBRSAaY();
            this.f15031RSAaYb = this.f15030EcrQTnpuWeUzy.getTranslationX();
            this.f15037oBRSAaY = this.f15030EcrQTnpuWeUzy.getTranslationY();
            this.f15030EcrQTnpuWeUzy.setTranslationX(this.f15035jtfZsNJMlC);
            this.f15030EcrQTnpuWeUzy.setTranslationY(this.f15036qkFVOXoBRSAaY);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo14987RSAaYb(Transition transition) {
            mo14988ixm(transition, false);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo14988ixm(Transition transition, boolean z) {
            if (this.f15033puWeUzyhK) {
                return;
            }
            this.f15034zyhKqkFVOX.setTag(R.id.transition_position, null);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo14989puWeUzyhK(Transition transition) {
            this.f15030EcrQTnpuWeUzy.setTranslationX(this.f15031RSAaYb);
            this.f15030EcrQTnpuWeUzy.setTranslationY(this.f15037oBRSAaY);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo14990zyhKqkFVOX(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo14991jtfZsNJMlC(Transition transition) {
            this.f15033puWeUzyhK = true;
            this.f15030EcrQTnpuWeUzy.setTranslationX(this.f15035jtfZsNJMlC);
            this.f15030EcrQTnpuWeUzy.setTranslationY(this.f15036qkFVOXoBRSAaY);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public /* synthetic */ void mo14992qkFVOXoBRSAaY(Transition transition, boolean z) {
            AbstractC0452bn.m19725EcrQTnpuWeUzy(this, transition, z);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m15178oBRSAaY() {
            if (this.f15032ixm == null) {
                this.f15032ixm = new int[2];
            }
            this.f15030EcrQTnpuWeUzy.getLocationOnScreen(this.f15032ixm);
            this.f15034zyhKqkFVOX.setTag(R.id.transition_position, this.f15032ixm);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }
    }
}
