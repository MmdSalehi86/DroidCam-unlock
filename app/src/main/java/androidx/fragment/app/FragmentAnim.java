package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.core.view.OneShotPreDrawListener;
import androidx.fragment.R;
import androidx.media3.extractor.flv.ME.GTuSOo;

/* JADX INFO: loaded from: classes.dex */
class FragmentAnim {
    private FragmentAnim() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006f A[Catch: RuntimeException -> 0x0075, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0075, blocks: (B:32:0x0069, B:34:0x006f), top: B:45:0x0069 }] */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static AnimationOrAnimator m6629EcrQTnpuWeUzy(Context context, Fragment fragment, boolean z, boolean z2) {
        Animator animatorLoadAnimator;
        int iM6526ZsNJMlCixm = fragment.m6526ZsNJMlCixm();
        int iM6632zyhKqkFVOX = m6632zyhKqkFVOX(fragment, z, z2);
        fragment.m6524Cixm(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.f6440zyhK;
        if (viewGroup != null) {
            int i = R.id.visible_removing_fragment_view_tag;
            if (viewGroup.getTag(i) != null) {
                fragment.f6440zyhK.setTag(i, null);
            }
        }
        ViewGroup viewGroup2 = fragment.f6440zyhK;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationM6579bLdHgwGPDjtfZs = fragment.m6579bLdHgwGPDjtfZs(iM6526ZsNJMlCixm, z, iM6632zyhKqkFVOX);
        if (animationM6579bLdHgwGPDjtfZs != null) {
            return new AnimationOrAnimator(animationM6579bLdHgwGPDjtfZs);
        }
        Animator animatorM6491LdHgwGPDj = fragment.m6491LdHgwGPDj(iM6526ZsNJMlCixm, z, iM6632zyhKqkFVOX);
        if (animatorM6491LdHgwGPDj != null) {
            return new AnimationOrAnimator(animatorM6491LdHgwGPDj);
        }
        if (iM6632zyhKqkFVOX == 0 && iM6526ZsNJMlCixm != 0) {
            iM6632zyhKqkFVOX = m6630RSAaYb(context, iM6526ZsNJMlCixm, z);
        }
        if (iM6632zyhKqkFVOX != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iM6632zyhKqkFVOX));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iM6632zyhKqkFVOX);
                    if (animationLoadAnimation != null) {
                        return new AnimationOrAnimator(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM6632zyhKqkFVOX);
                        if (animatorLoadAnimator != null) {
                            return new AnimationOrAnimator(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e2) {
                        if (zEquals) {
                            throw e2;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iM6632zyhKqkFVOX);
                        if (animationLoadAnimation2 != null) {
                            return new AnimationOrAnimator(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iM6632zyhKqkFVOX);
                if (animatorLoadAnimator != null) {
                    return new AnimationOrAnimator(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m6630RSAaYb(Context context, int i, boolean z) {
        if (i == 4097) {
            return z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
        }
        if (i == 8194) {
            return z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
        }
        if (i == 8197) {
            return z ? m6631ixm(context, android.R.attr.activityCloseEnterAnimation) : m6631ixm(context, android.R.attr.activityCloseExitAnimation);
        }
        if (i == 4099) {
            return z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
        }
        if (i != 4100) {
            return -1;
        }
        return z ? m6631ixm(context, android.R.attr.activityOpenEnterAnimation) : m6631ixm(context, android.R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m6631ixm(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m6632zyhKqkFVOX(Fragment fragment, boolean z, boolean z2) {
        if (z2) {
            return z ? fragment.m6519eUzyhK() : fragment.m6532OXoBRSAa();
        }
        return z ? fragment.m6571xm() : fragment.m6603hKqkFVOX();
    }

    public static class AnimationOrAnimator {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Animator f6500EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Animation f6501zyhKqkFVOX;

        public AnimationOrAnimator(Animation animation) {
            this.f6501zyhKqkFVOX = animation;
            this.f6500EcrQTnpuWeUzy = null;
            if (animation == null) {
                throw new IllegalStateException(GTuSOo.ucOhwXHEHAc);
            }
        }

        public AnimationOrAnimator(Animator animator) {
            this.f6501zyhKqkFVOX = null;
            this.f6500EcrQTnpuWeUzy = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    public static class EndViewTransitionAnimation extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public boolean f6502VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public boolean f6503RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final View f6504EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public boolean f6505LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final ViewGroup f6506hKqkFVOX;

        public EndViewTransitionAnimation(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f6505LdHgwGPDjtfZsNJM = true;
            this.f6506hKqkFVOX = viewGroup;
            this.f6504EcrQTnpuWeUz = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.f6505LdHgwGPDjtfZsNJM = true;
            if (this.f6502VOXoBRSAa) {
                return !this.f6503RSAaY;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f6502VOXoBRSAa = true;
                OneShotPreDrawListener.m4901zyhKqkFVOX(this.f6506hKqkFVOX, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f6502VOXoBRSAa || !this.f6505LdHgwGPDjtfZsNJM) {
                this.f6506hKqkFVOX.endViewTransition(this.f6504EcrQTnpuWeUz);
                this.f6503RSAaY = true;
            } else {
                this.f6505LdHgwGPDjtfZsNJM = false;
                this.f6506hKqkFVOX.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.f6505LdHgwGPDjtfZsNJM = true;
            if (this.f6502VOXoBRSAa) {
                return !this.f6503RSAaY;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f6502VOXoBRSAa = true;
                OneShotPreDrawListener.m4901zyhKqkFVOX(this.f6506hKqkFVOX, this);
            }
            return true;
        }
    }
}
