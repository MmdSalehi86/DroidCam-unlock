package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0452bn;

/* JADX INFO: loaded from: classes.dex */
public class Fade extends Visibility {

    public static class FadeAnimatorListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f14864EcrQTnpuWeUzy = false;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final View f14865zyhKqkFVOX;

        public FadeAnimatorListener(View view) {
            this.f14865zyhKqkFVOX = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ViewUtils.m15190jtfZsNJMlC(this.f14865zyhKqkFVOX, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f14865zyhKqkFVOX.hasOverlappingRendering() && this.f14865zyhKqkFVOX.getLayerType() == 0) {
                this.f14864EcrQTnpuWeUzy = true;
                this.f14865zyhKqkFVOX.setLayerType(2, null);
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo14986EcrQTnpuWeUzy(Transition transition) {
            this.f14865zyhKqkFVOX.setTag(R.id.transition_pause_alpha, Float.valueOf(this.f14865zyhKqkFVOX.getVisibility() == 0 ? ViewUtils.m15184EcrQTnpuWeUzy(this.f14865zyhKqkFVOX) : 0.0f));
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo14987RSAaYb(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public /* synthetic */ void mo14988ixm(Transition transition, boolean z) {
            AbstractC0452bn.m19726zyhKqkFVOX(this, transition, z);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo14989puWeUzyhK(Transition transition) {
            this.f14865zyhKqkFVOX.setTag(R.id.transition_pause_alpha, null);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo14990zyhKqkFVOX(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo14991jtfZsNJMlC(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo14992qkFVOXoBRSAaY(Transition transition, boolean z) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (this.f14864EcrQTnpuWeUzy) {
                this.f14865zyhKqkFVOX.setLayerType(0, null);
            }
            if (z) {
                return;
            }
            ViewUtils.m15190jtfZsNJMlC(this.f14865zyhKqkFVOX, 1.0f);
            ViewUtils.m15189zyhKqkFVOX(this.f14865zyhKqkFVOX);
        }
    }

    public Fade(int i) {
        m15215yhKqkFVOXoB(i);
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public static float m15034yhKqkFVOX(TransitionValues transitionValues, float f) {
        Float f2;
        return (transitionValues == null || (f2 = (Float) transitionValues.f15025zyhKqkFVOX.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo14971DjtfZs(TransitionValues transitionValues) {
        super.mo14971DjtfZs(transitionValues);
        Float fValueOf = (Float) transitionValues.f15023EcrQTnpuWeUzy.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = transitionValues.f15023EcrQTnpuWeUzy.getVisibility() == 0 ? Float.valueOf(ViewUtils.m15184EcrQTnpuWeUzy(transitionValues.f15023EcrQTnpuWeUzy)) : Float.valueOf(0.0f);
        }
        transitionValues.f15025zyhKqkFVOX.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public Animator mo15031fZsNJMlCixm(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ViewUtils.m15187ixm(view);
        return m15035Cixm(view, m15034yhKqkFVOX(transitionValues, 0.0f), 1.0f);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f */
    public Animator mo15032HgwGPDjtf(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ViewUtils.m15187ixm(view);
        Animator animatorM15035Cixm = m15035Cixm(view, m15034yhKqkFVOX(transitionValues, 1.0f), 0.0f);
        if (animatorM15035Cixm == null) {
            ViewUtils.m15190jtfZsNJMlC(view, m15034yhKqkFVOX(transitionValues2, 1.0f));
        }
        return animatorM15035Cixm;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final Animator m15035Cixm(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        ViewUtils.m15190jtfZsNJMlC(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) ViewUtils.f15044EcrQTnpuWeUzy, f2);
        FadeAnimatorListener fadeAnimatorListener = new FadeAnimatorListener(view);
        objectAnimatorOfFloat.addListener(fadeAnimatorListener);
        m15127LdHgwGPDjtfZsNJM().mo15125zyhKqkFVOX(fadeAnimatorListener);
        return objectAnimatorOfFloat;
    }

    public Fade() {
    }
}
