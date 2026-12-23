package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.os.CancellationSignal;
import androidx.core.util.Preconditions;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* JADX INFO: renamed from: androidx.fragment.app.DefaultSpecialEffectsController$10, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass10 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f6337zyhKqkFVOX;

        static {
            int[] iArr = new int[SpecialEffectsController.Operation.State.values().length];
            f6337zyhKqkFVOX = iArr;
            try {
                iArr[SpecialEffectsController.Operation.State.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6337zyhKqkFVOX[SpecialEffectsController.Operation.State.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6337zyhKqkFVOX[SpecialEffectsController.Operation.State.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6337zyhKqkFVOX[SpecialEffectsController.Operation.State.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class AnimationInfo extends SpecialEffectsInfo {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f6372RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f6373ixm;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public FragmentAnim.AnimationOrAnimator f6374oBRSAaY;

        public AnimationInfo(SpecialEffectsController.Operation operation, CancellationSignal cancellationSignal, boolean z) {
            super(operation, cancellationSignal);
            this.f6372RSAaYb = false;
            this.f6373ixm = z;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public FragmentAnim.AnimationOrAnimator m6433oBRSAaY(Context context) {
            if (this.f6372RSAaYb) {
                return this.f6374oBRSAaY;
            }
            FragmentAnim.AnimationOrAnimator animationOrAnimatorM6629EcrQTnpuWeUzy = FragmentAnim.m6629EcrQTnpuWeUzy(context, m6434EcrQTnpuWeUzy().m6993jtfZsNJMlC(), m6434EcrQTnpuWeUzy().m6995oBRSAaY() == SpecialEffectsController.Operation.State.VISIBLE, this.f6373ixm);
            this.f6374oBRSAaY = animationOrAnimatorM6629EcrQTnpuWeUzy;
            this.f6372RSAaYb = true;
            return animationOrAnimatorM6629EcrQTnpuWeUzy;
        }
    }

    public static class SpecialEffectsInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final CancellationSignal f6375EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final SpecialEffectsController.Operation f6376zyhKqkFVOX;

        public SpecialEffectsInfo(SpecialEffectsController.Operation operation, CancellationSignal cancellationSignal) {
            this.f6376zyhKqkFVOX = operation;
            this.f6375EcrQTnpuWeUzy = cancellationSignal;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public SpecialEffectsController.Operation m6434EcrQTnpuWeUzy() {
            return this.f6376zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m6435RSAaYb() {
            SpecialEffectsController.Operation.State stateM6996puWeUzyhK = SpecialEffectsController.Operation.State.m6996puWeUzyhK(this.f6376zyhKqkFVOX.m6993jtfZsNJMlC().f6414Cixm);
            SpecialEffectsController.Operation.State stateM6995oBRSAaY = this.f6376zyhKqkFVOX.m6995oBRSAaY();
            if (stateM6996puWeUzyhK == stateM6995oBRSAaY) {
                return true;
            }
            SpecialEffectsController.Operation.State state = SpecialEffectsController.Operation.State.VISIBLE;
            return (stateM6996puWeUzyhK == state || stateM6995oBRSAaY == state) ? false : true;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public CancellationSignal m6436ixm() {
            return this.f6375EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m6437zyhKqkFVOX() {
            this.f6376zyhKqkFVOX.m6987RSAaYb(this.f6375EcrQTnpuWeUzy);
        }
    }

    public static class TransitionInfo extends SpecialEffectsInfo {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean f6377RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Object f6378ixm;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Object f6379oBRSAaY;

        public TransitionInfo(SpecialEffectsController.Operation operation, CancellationSignal cancellationSignal, boolean z, boolean z2) {
            super(operation, cancellationSignal);
            if (operation.m6995oBRSAaY() == SpecialEffectsController.Operation.State.VISIBLE) {
                this.f6378ixm = z ? operation.m6993jtfZsNJMlC().m6497OXoBRS() : operation.m6993jtfZsNJMlC().m6529sNJMlCixm();
                this.f6377RSAaYb = z ? operation.m6993jtfZsNJMlC().m6536RSAaYbLdHgwGP() : operation.m6993jtfZsNJMlC().m6564zyhKq();
            } else {
                this.f6378ixm = z ? operation.m6993jtfZsNJMlC().m6540sNJMlCixm() : operation.m6993jtfZsNJMlC().m6546EcrQTnpuWeUz();
                this.f6377RSAaYb = true;
            }
            if (!z2) {
                this.f6379oBRSAaY = null;
            } else if (z) {
                this.f6379oBRSAaY = operation.m6993jtfZsNJMlC().m6533YbLdHgwGPDjtfZsN();
            } else {
                this.f6379oBRSAaY = operation.m6993jtfZsNJMlC().m6501zyhKq();
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean m6438fZsNJMl() {
            return this.f6377RSAaYb;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean m6439lCixm() {
            return this.f6379oBRSAaY != null;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Object m6440puWeUzyhK() {
            return this.f6378ixm;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final FragmentTransitionImpl m6441jtfZsNJMlC(Object obj) {
            if (obj == null) {
                return null;
            }
            FragmentTransitionImpl fragmentTransitionImpl = FragmentTransition.f6693zyhKqkFVOX;
            if (fragmentTransitionImpl != null && fragmentTransitionImpl.mo6947oBRSAaY(obj)) {
                return fragmentTransitionImpl;
            }
            FragmentTransitionImpl fragmentTransitionImpl2 = FragmentTransition.f6692EcrQTnpuWeUzy;
            if (fragmentTransitionImpl2 != null && fragmentTransitionImpl2.mo6947oBRSAaY(obj)) {
                return fragmentTransitionImpl2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + m6434EcrQTnpuWeUzy().m6993jtfZsNJMlC() + " is not a valid framework Transition or AndroidX Transition");
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Object m6442qkFVOXoBRSAaY() {
            return this.f6379oBRSAaY;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public FragmentTransitionImpl m6443oBRSAaY() {
            FragmentTransitionImpl fragmentTransitionImplM6441jtfZsNJMlC = m6441jtfZsNJMlC(this.f6378ixm);
            FragmentTransitionImpl fragmentTransitionImplM6441jtfZsNJMlC2 = m6441jtfZsNJMlC(this.f6379oBRSAaY);
            if (fragmentTransitionImplM6441jtfZsNJMlC == null || fragmentTransitionImplM6441jtfZsNJMlC2 == null || fragmentTransitionImplM6441jtfZsNJMlC == fragmentTransitionImplM6441jtfZsNJMlC2) {
                return fragmentTransitionImplM6441jtfZsNJMlC != null ? fragmentTransitionImplM6441jtfZsNJMlC : fragmentTransitionImplM6441jtfZsNJMlC2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m6434EcrQTnpuWeUzy().m6993jtfZsNJMlC() + " returned Transition " + this.f6378ixm + " which uses a different Transition  type than its shared element transition " + this.f6379oBRSAaY);
        }
    }

    public DefaultSpecialEffectsController(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m6425lCixm(Map map, View view) {
        String strM4959ZsNJMlCixm = ViewCompat.m4959ZsNJMlCixm(view);
        if (strM4959ZsNJMlCixm != null) {
            map.put(strM4959ZsNJMlCixm, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    m6425lCixm(map, childAt);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m6426sNJMlCixm(List list, List list2, boolean z, Map map) {
        final SpecialEffectsController.Operation operation;
        final AnimationInfo animationInfo;
        final View view;
        final ViewGroup viewGroupM6975qkFVOXoB = m6975qkFVOXoB();
        Context context = viewGroupM6975qkFVOXoB.getContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        boolean z2 = false;
        while (it.hasNext()) {
            final AnimationInfo animationInfo2 = (AnimationInfo) it.next();
            if (animationInfo2.m6435RSAaYb()) {
                animationInfo2.m6437zyhKqkFVOX();
            } else {
                FragmentAnim.AnimationOrAnimator animationOrAnimatorM6433oBRSAaY = animationInfo2.m6433oBRSAaY(context);
                if (animationOrAnimatorM6433oBRSAaY == null) {
                    animationInfo2.m6437zyhKqkFVOX();
                } else {
                    final Animator animator = animationOrAnimatorM6433oBRSAaY.f6500EcrQTnpuWeUzy;
                    if (animator == null) {
                        arrayList.add(animationInfo2);
                    } else {
                        final SpecialEffectsController.Operation operationM6434EcrQTnpuWeUzy = animationInfo2.m6434EcrQTnpuWeUzy();
                        Fragment fragmentM6993jtfZsNJMlC = operationM6434EcrQTnpuWeUzy.m6993jtfZsNJMlC();
                        if (Boolean.TRUE.equals(map.get(operationM6434EcrQTnpuWeUzy))) {
                            if (FragmentManager.m6685fZsNJMl(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + fragmentM6993jtfZsNJMlC + " as this Fragment was involved in a Transition.");
                            }
                            animationInfo2.m6437zyhKqkFVOX();
                        } else {
                            final boolean z3 = operationM6434EcrQTnpuWeUzy.m6995oBRSAaY() == SpecialEffectsController.Operation.State.GONE;
                            if (z3) {
                                list2.remove(operationM6434EcrQTnpuWeUzy);
                            }
                            final View view2 = fragmentM6993jtfZsNJMlC.f6414Cixm;
                            viewGroupM6975qkFVOXoB.startViewTransition(view2);
                            final ViewGroup viewGroup = viewGroupM6975qkFVOXoB;
                            viewGroupM6975qkFVOXoB = viewGroup;
                            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.2
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator2) {
                                    viewGroup.endViewTransition(view2);
                                    if (z3) {
                                        operationM6434EcrQTnpuWeUzy.m6995oBRSAaY().m6998RSAaYb(view2);
                                    }
                                    animationInfo2.m6437zyhKqkFVOX();
                                    if (FragmentManager.m6685fZsNJMl(2)) {
                                        Log.v("FragmentManager", "Animator from operation " + operationM6434EcrQTnpuWeUzy + " has ended.");
                                    }
                                }
                            });
                            animator.setTarget(view2);
                            animator.start();
                            if (FragmentManager.m6685fZsNJMl(2)) {
                                Log.v("FragmentManager", "Animator from operation " + operationM6434EcrQTnpuWeUzy + " has started.");
                            }
                            animationInfo2.m6436ixm().m4541ixm(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.3
                                @Override // androidx.core.os.CancellationSignal.OnCancelListener
                                public void onCancel() {
                                    animator.end();
                                    if (FragmentManager.m6685fZsNJMl(2)) {
                                        Log.v("FragmentManager", "Animator from operation " + operationM6434EcrQTnpuWeUzy + " has been canceled.");
                                    }
                                }
                            });
                            z2 = true;
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            AnimationInfo animationInfo3 = (AnimationInfo) obj;
            SpecialEffectsController.Operation operationM6434EcrQTnpuWeUzy2 = animationInfo3.m6434EcrQTnpuWeUzy();
            Fragment fragmentM6993jtfZsNJMlC2 = operationM6434EcrQTnpuWeUzy2.m6993jtfZsNJMlC();
            if (z) {
                if (FragmentManager.m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentM6993jtfZsNJMlC2 + " as Animations cannot run alongside Transitions.");
                }
                animationInfo3.m6437zyhKqkFVOX();
            } else if (z2) {
                if (FragmentManager.m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentM6993jtfZsNJMlC2 + " as Animations cannot run alongside Animators.");
                }
                animationInfo3.m6437zyhKqkFVOX();
            } else {
                View view3 = fragmentM6993jtfZsNJMlC2.f6414Cixm;
                Animation animation = (Animation) Preconditions.m4747puWeUzyhK(((FragmentAnim.AnimationOrAnimator) Preconditions.m4747puWeUzyhK(animationInfo3.m6433oBRSAaY(context))).f6501zyhKqkFVOX);
                if (operationM6434EcrQTnpuWeUzy2.m6995oBRSAaY() != SpecialEffectsController.Operation.State.REMOVED) {
                    view3.startAnimation(animation);
                    animationInfo3.m6437zyhKqkFVOX();
                    operation = operationM6434EcrQTnpuWeUzy2;
                    animationInfo = animationInfo3;
                    view = view3;
                } else {
                    viewGroupM6975qkFVOXoB.startViewTransition(view3);
                    FragmentAnim.EndViewTransitionAnimation endViewTransitionAnimation = new FragmentAnim.EndViewTransitionAnimation(animation, viewGroupM6975qkFVOXoB, view3);
                    operation = operationM6434EcrQTnpuWeUzy2;
                    animationInfo = animationInfo3;
                    view = view3;
                    endViewTransitionAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.4
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation2) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation2) {
                            if (FragmentManager.m6685fZsNJMl(2)) {
                                Log.v("FragmentManager", "Animation from operation " + operation + " has reached onAnimationStart.");
                            }
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation2) {
                            viewGroupM6975qkFVOXoB.post(new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                    viewGroupM6975qkFVOXoB.endViewTransition(view);
                                    animationInfo.m6437zyhKqkFVOX();
                                }
                            });
                            if (FragmentManager.m6685fZsNJMl(2)) {
                                Log.v(SqRlGGiSd.DuOdzYPLiroqHO, "Animation from operation " + operation + " has ended.");
                            }
                        }
                    });
                    view.startAnimation(endViewTransitionAnimation);
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "Animation from operation " + operation + " has started.");
                    }
                }
                CancellationSignal cancellationSignalM6436ixm = animationInfo.m6436ixm();
                final AnimationInfo animationInfo4 = animationInfo;
                final SpecialEffectsController.Operation operation2 = operation;
                final View view4 = view;
                cancellationSignalM6436ixm.m4541ixm(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.5
                    @Override // androidx.core.os.CancellationSignal.OnCancelListener
                    public void onCancel() {
                        view4.clearAnimation();
                        viewGroupM6975qkFVOXoB.endViewTransition(view4);
                        animationInfo4.m6437zyhKqkFVOX();
                        if (FragmentManager.m6685fZsNJMl(2)) {
                            Log.v("FragmentManager", "Animation from operation " + operation2 + " has been cancelled.");
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m6427DjtfZsNJMl(SpecialEffectsController.Operation operation) {
        operation.m6995oBRSAaY().m6998RSAaYb(operation.m6993jtfZsNJMlC().f6414Cixm);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m6428ixm(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (ViewGroupCompat.m5135zyhKqkFVOX(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                m6428ixm(arrayList, childAt);
            }
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Map m6429AaYbLdHgwGPDjtfZ(List list, List list2, final boolean z, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
        String str;
        View view;
        String str2;
        ArrayList arrayList;
        String str3;
        Object objMo6943YbLdHgwGPDjtfZsN;
        Object objMo6943YbLdHgwGPDjtfZsN2;
        ArrayList arrayList2;
        View view2;
        View view3;
        ArrayList arrayList3;
        Object obj;
        HashMap map;
        boolean z2;
        SpecialEffectsController.Operation operation3;
        View view4;
        ArrayList arrayList4;
        ArrayMap arrayMap;
        HashMap map2;
        Rect rect;
        SharedElementCallback sharedElementCallbackM6567AaYbLdHgwGPDjtfZ;
        SharedElementCallback sharedElementCallbackM6503VOXoBRSAa;
        int i;
        final Rect rect2;
        final View view5;
        String strM6926EcrQTnpuWeUzy;
        int i2;
        final SpecialEffectsController.Operation operation4 = operation;
        final SpecialEffectsController.Operation operation5 = operation2;
        HashMap map3 = new HashMap();
        Iterator it = list.iterator();
        final FragmentTransitionImpl fragmentTransitionImpl = null;
        while (it.hasNext()) {
            TransitionInfo transitionInfo = (TransitionInfo) it.next();
            if (!transitionInfo.m6435RSAaYb()) {
                FragmentTransitionImpl fragmentTransitionImplM6443oBRSAaY = transitionInfo.m6443oBRSAaY();
                if (fragmentTransitionImpl == null) {
                    fragmentTransitionImpl = fragmentTransitionImplM6443oBRSAaY;
                } else if (fragmentTransitionImplM6443oBRSAaY != null && fragmentTransitionImpl != fragmentTransitionImplM6443oBRSAaY) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + transitionInfo.m6434EcrQTnpuWeUzy().m6993jtfZsNJMlC() + " returned Transition " + transitionInfo.m6440puWeUzyhK() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (fragmentTransitionImpl == null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                TransitionInfo transitionInfo2 = (TransitionInfo) it2.next();
                map3.put(transitionInfo2.m6434EcrQTnpuWeUzy(), Boolean.FALSE);
                transitionInfo2.m6437zyhKqkFVOX();
            }
            return map3;
        }
        View view6 = new View(m6975qkFVOXoB().getContext());
        Rect rect3 = new Rect();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayMap arrayMap2 = new ArrayMap();
        Iterator it3 = list.iterator();
        Object obj2 = null;
        View view7 = null;
        boolean z3 = false;
        while (true) {
            str = "FragmentManager";
            view = view7;
            if (!it3.hasNext()) {
                break;
            }
            TransitionInfo transitionInfo3 = (TransitionInfo) it3.next();
            if (!transitionInfo3.m6439lCixm() || operation4 == null || operation5 == null) {
                view4 = view6;
                arrayList4 = arrayList5;
                arrayMap = arrayMap2;
                map2 = map3;
                rect = rect3;
            } else {
                Object objMo6935lCixm = fragmentTransitionImpl.mo6935lCixm(fragmentTransitionImpl.mo6945jtfZsNJMlC(transitionInfo3.m6442qkFVOXoBRSAaY()));
                ArrayList arrayListM6583Cixm = operation5.m6993jtfZsNJMlC().m6583Cixm();
                ArrayList arrayListM6583Cixm2 = operation4.m6993jtfZsNJMlC().m6583Cixm();
                ArrayList arrayListM6531x6428a58a = operation4.m6993jtfZsNJMlC().m6531x6428a58a();
                HashMap map4 = map3;
                int i3 = 0;
                while (i3 < arrayListM6531x6428a58a.size()) {
                    int iIndexOf = arrayListM6583Cixm.indexOf(arrayListM6531x6428a58a.get(i3));
                    ArrayList arrayList7 = arrayListM6531x6428a58a;
                    if (iIndexOf != -1) {
                        arrayListM6583Cixm.set(iIndexOf, (String) arrayListM6583Cixm2.get(i3));
                    }
                    i3++;
                    arrayListM6531x6428a58a = arrayList7;
                }
                ArrayList arrayListM6531x6428a58a2 = operation5.m6993jtfZsNJMlC().m6531x6428a58a();
                if (z == 0) {
                    sharedElementCallbackM6567AaYbLdHgwGPDjtfZ = operation4.m6993jtfZsNJMlC().m6503VOXoBRSAa();
                    sharedElementCallbackM6503VOXoBRSAa = operation5.m6993jtfZsNJMlC().m6567AaYbLdHgwGPDjtfZ();
                } else {
                    sharedElementCallbackM6567AaYbLdHgwGPDjtfZ = operation4.m6993jtfZsNJMlC().m6567AaYbLdHgwGPDjtfZ();
                    sharedElementCallbackM6503VOXoBRSAa = operation5.m6993jtfZsNJMlC().m6503VOXoBRSAa();
                }
                View view8 = view6;
                int i4 = 0;
                for (int size = arrayListM6583Cixm.size(); i4 < size; size = size) {
                    arrayMap2.put((String) arrayListM6583Cixm.get(i4), (String) arrayListM6531x6428a58a2.get(i4));
                    i4++;
                }
                if (FragmentManager.m6685fZsNJMl(2)) {
                    Log.v("FragmentManager", ">>> entering view names <<<");
                    int i5 = 0;
                    for (int size2 = arrayListM6531x6428a58a2.size(); i5 < size2; size2 = size2) {
                        Object obj3 = arrayListM6531x6428a58a2.get(i5);
                        Log.v("FragmentManager", "Name: " + ((String) obj3));
                        i5++;
                    }
                    Log.v("FragmentManager", ">>> exiting view names <<<");
                    int i6 = 0;
                    for (int size3 = arrayListM6583Cixm.size(); i6 < size3; size3 = size3) {
                        Object obj4 = arrayListM6583Cixm.get(i6);
                        Log.v("FragmentManager", "Name: " + ((String) obj4));
                        i6++;
                    }
                }
                ArrayMap arrayMap3 = new ArrayMap();
                m6425lCixm(arrayMap3, operation4.m6993jtfZsNJMlC().f6414Cixm);
                arrayMap3.m1888RSAaYbLdHgwGP(arrayListM6583Cixm);
                if (sharedElementCallbackM6567AaYbLdHgwGPDjtfZ != null) {
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "Executing exit callback for operation " + operation4);
                    }
                    sharedElementCallbackM6567AaYbLdHgwGPDjtfZ.m4004RSAaYb(arrayListM6583Cixm, arrayMap3);
                    int size4 = arrayListM6583Cixm.size() - 1;
                    while (size4 >= 0) {
                        String str4 = (String) arrayListM6583Cixm.get(size4);
                        View view9 = (View) arrayMap3.get(str4);
                        if (view9 == null) {
                            arrayMap2.remove(str4);
                            i2 = size4;
                        } else {
                            i2 = size4;
                            if (!str4.equals(ViewCompat.m4959ZsNJMlCixm(view9))) {
                                arrayMap2.put(ViewCompat.m4959ZsNJMlCixm(view9), (String) arrayMap2.remove(str4));
                            }
                        }
                        size4 = i2 - 1;
                    }
                } else {
                    arrayMap2.m1888RSAaYbLdHgwGP(arrayMap3.keySet());
                }
                final ArrayMap arrayMap4 = new ArrayMap();
                m6425lCixm(arrayMap4, operation5.m6993jtfZsNJMlC().f6414Cixm);
                arrayMap4.m1888RSAaYbLdHgwGP(arrayListM6531x6428a58a2);
                arrayMap4.m1888RSAaYbLdHgwGP(arrayMap2.values());
                if (sharedElementCallbackM6503VOXoBRSAa != null) {
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        Log.v("FragmentManager", "Executing enter callback for operation " + operation5);
                    }
                    sharedElementCallbackM6503VOXoBRSAa.m4004RSAaYb(arrayListM6531x6428a58a2, arrayMap4);
                    for (int size5 = arrayListM6531x6428a58a2.size() - 1; size5 >= 0; size5--) {
                        String str5 = (String) arrayListM6531x6428a58a2.get(size5);
                        View view10 = (View) arrayMap4.get(str5);
                        if (view10 == null) {
                            String strM6926EcrQTnpuWeUzy2 = FragmentTransition.m6926EcrQTnpuWeUzy(arrayMap2, str5);
                            if (strM6926EcrQTnpuWeUzy2 != null) {
                                arrayMap2.remove(strM6926EcrQTnpuWeUzy2);
                            }
                        } else if (!str5.equals(ViewCompat.m4959ZsNJMlCixm(view10)) && (strM6926EcrQTnpuWeUzy = FragmentTransition.m6926EcrQTnpuWeUzy(arrayMap2, str5)) != null) {
                            arrayMap2.put(strM6926EcrQTnpuWeUzy, ViewCompat.m4959ZsNJMlCixm(view10));
                        }
                    }
                } else {
                    FragmentTransition.m6927RSAaYb(arrayMap2, arrayMap4);
                }
                m6431xm(arrayMap3, arrayMap2.keySet());
                m6431xm(arrayMap4, arrayMap2.values());
                if (arrayMap2.isEmpty()) {
                    arrayList5.clear();
                    arrayList6.clear();
                    arrayList4 = arrayList5;
                    arrayMap = arrayMap2;
                    arrayList6 = arrayList6;
                    view7 = view;
                    map2 = map4;
                    view4 = view8;
                    rect = rect3;
                    obj2 = null;
                } else {
                    FragmentTransition.m6929zyhKqkFVOX(operation5.m6993jtfZsNJMlC(), operation4.m6993jtfZsNJMlC(), z, arrayMap3, true);
                    OneShotPreDrawListener.m4901zyhKqkFVOX(m6975qkFVOXoB(), new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.6
                        @Override // java.lang.Runnable
                        public void run() {
                            FragmentTransition.m6929zyhKqkFVOX(operation5.m6993jtfZsNJMlC(), operation4.m6993jtfZsNJMlC(), z, arrayMap4, false);
                        }
                    });
                    arrayList5.addAll(arrayMap3.values());
                    if (arrayListM6583Cixm.isEmpty()) {
                        i = 0;
                    } else {
                        i = 0;
                        View view11 = (View) arrayMap3.get((String) arrayListM6583Cixm.get(0));
                        fragmentTransitionImpl.mo6934EcrQTnpuWeU(objMo6935lCixm, view11);
                        view = view11;
                    }
                    arrayList6.addAll(arrayMap4.values());
                    if (arrayListM6531x6428a58a2.isEmpty() || (view5 = (View) arrayMap4.get((String) arrayListM6531x6428a58a2.get(i))) == null) {
                        rect2 = rect3;
                    } else {
                        rect2 = rect3;
                        OneShotPreDrawListener.m4901zyhKqkFVOX(m6975qkFVOXoB(), new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.7
                            @Override // java.lang.Runnable
                            public void run() {
                                fragmentTransitionImpl.m6954puWeUzyhK(view5, rect2);
                            }
                        });
                        z3 = true;
                    }
                    fragmentTransitionImpl.mo6937DjtfZsNJMl(objMo6935lCixm, view8, arrayList5);
                    Rect rect4 = rect2;
                    arrayList4 = arrayList5;
                    rect = rect4;
                    arrayMap = arrayMap2;
                    view4 = view8;
                    fragmentTransitionImpl.mo6944zyhKq(objMo6935lCixm, null, null, null, null, objMo6935lCixm, arrayList6);
                    Boolean bool = Boolean.TRUE;
                    map2 = map4;
                    map2.put(operation4, bool);
                    map2.put(operation5, bool);
                    obj2 = objMo6935lCixm;
                }
                rect3 = rect;
                arrayList6 = arrayList6;
                map3 = map2;
                arrayMap2 = arrayMap;
                view6 = view4;
                arrayList5 = arrayList4;
            }
            view7 = view;
            rect3 = rect;
            arrayList6 = arrayList6;
            map3 = map2;
            arrayMap2 = arrayMap;
            view6 = view4;
            arrayList5 = arrayList4;
        }
        ArrayList arrayList8 = arrayList5;
        HashMap map5 = map3;
        Rect rect5 = rect3;
        ArrayList arrayList9 = arrayList8;
        View view12 = view6;
        ArrayMap arrayMap5 = arrayMap2;
        ArrayList arrayList10 = arrayList6;
        boolean z4 = true;
        ArrayList arrayList11 = new ArrayList();
        Iterator it4 = list.iterator();
        Object obj5 = null;
        Object obj6 = null;
        while (it4.hasNext()) {
            TransitionInfo transitionInfo4 = (TransitionInfo) it4.next();
            if (transitionInfo4.m6435RSAaYb()) {
                map5.put(transitionInfo4.m6434EcrQTnpuWeUzy(), Boolean.FALSE);
                transitionInfo4.m6437zyhKqkFVOX();
                z4 = true;
            } else {
                Object objMo6945jtfZsNJMlC = fragmentTransitionImpl.mo6945jtfZsNJMlC(transitionInfo4.m6440puWeUzyhK());
                SpecialEffectsController.Operation operationM6434EcrQTnpuWeUzy = transitionInfo4.m6434EcrQTnpuWeUzy();
                boolean z5 = obj2 != null && (operationM6434EcrQTnpuWeUzy == operation4 || operationM6434EcrQTnpuWeUzy == operation5);
                if (objMo6945jtfZsNJMlC == null) {
                    if (!z5) {
                        map5.put(operationM6434EcrQTnpuWeUzy, Boolean.FALSE);
                        transitionInfo4.m6437zyhKqkFVOX();
                    }
                    view2 = view12;
                    str3 = str;
                    arrayList = arrayList9;
                    map = map5;
                    arrayList2 = arrayList11;
                    view3 = view;
                    z2 = true;
                    arrayList3 = arrayList10;
                } else {
                    HashMap map6 = map5;
                    final ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = arrayList11;
                    m6428ixm(arrayList12, operationM6434EcrQTnpuWeUzy.m6993jtfZsNJMlC().f6414Cixm);
                    if (z5) {
                        if (operationM6434EcrQTnpuWeUzy == operation4) {
                            arrayList12.removeAll(arrayList9);
                        } else {
                            arrayList12.removeAll(arrayList10);
                        }
                    }
                    if (arrayList12.isEmpty()) {
                        fragmentTransitionImpl.mo6942zyhKqkFVOX(objMo6945jtfZsNJMlC, view12);
                        view2 = view12;
                        str3 = str;
                        arrayList = arrayList9;
                        operation3 = operationM6434EcrQTnpuWeUzy;
                        objMo6943YbLdHgwGPDjtfZsN2 = obj5;
                        objMo6943YbLdHgwGPDjtfZsN = obj6;
                        view3 = view;
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList10;
                        obj = objMo6945jtfZsNJMlC;
                        map = map6;
                        z2 = true;
                    } else {
                        fragmentTransitionImpl.mo6932EcrQTnpuWeUzy(objMo6945jtfZsNJMlC, arrayList12);
                        arrayList = arrayList9;
                        str3 = str;
                        objMo6943YbLdHgwGPDjtfZsN = obj6;
                        objMo6943YbLdHgwGPDjtfZsN2 = obj5;
                        arrayList2 = arrayList13;
                        view2 = view12;
                        view3 = view;
                        arrayList3 = arrayList10;
                        obj = objMo6945jtfZsNJMlC;
                        map = map6;
                        z2 = true;
                        fragmentTransitionImpl.mo6944zyhKq(obj, objMo6945jtfZsNJMlC, arrayList12, null, null, null, null);
                        if (operationM6434EcrQTnpuWeUzy.m6995oBRSAaY() == SpecialEffectsController.Operation.State.GONE) {
                            operation3 = operationM6434EcrQTnpuWeUzy;
                            list2.remove(operation3);
                            ArrayList arrayList14 = new ArrayList(arrayList12);
                            arrayList14.remove(operation3.m6993jtfZsNJMlC().f6414Cixm);
                            fragmentTransitionImpl.mo6939qkFVOXoB(obj, operation3.m6993jtfZsNJMlC().f6414Cixm, arrayList14);
                            OneShotPreDrawListener.m4901zyhKqkFVOX(m6975qkFVOXoB(), new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.8
                                @Override // java.lang.Runnable
                                public void run() {
                                    FragmentTransition.m6930oBRSAaY(arrayList12, 4);
                                }
                            });
                        } else {
                            operation3 = operationM6434EcrQTnpuWeUzy;
                        }
                    }
                    if (operation3.m6995oBRSAaY() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList2.addAll(arrayList12);
                        if (z3) {
                            fragmentTransitionImpl.mo6938RSAaYbLdHgwGP(obj, rect5);
                        }
                    } else {
                        fragmentTransitionImpl.mo6934EcrQTnpuWeU(obj, view3);
                    }
                    map.put(operation3, Boolean.TRUE);
                    if (transitionInfo4.m6438fZsNJMl()) {
                        objMo6943YbLdHgwGPDjtfZsN2 = fragmentTransitionImpl.mo6943YbLdHgwGPDjtfZsN(objMo6943YbLdHgwGPDjtfZsN2, obj, null);
                    } else {
                        objMo6943YbLdHgwGPDjtfZsN = fragmentTransitionImpl.mo6943YbLdHgwGPDjtfZsN(objMo6943YbLdHgwGPDjtfZsN, obj, null);
                    }
                    obj5 = objMo6943YbLdHgwGPDjtfZsN2;
                    obj6 = objMo6943YbLdHgwGPDjtfZsN;
                }
                operation4 = operation;
                operation5 = operation2;
                map5 = map;
                arrayList11 = arrayList2;
                arrayList10 = arrayList3;
                str = str3;
                z4 = z2;
                arrayList9 = arrayList;
                view = view3;
                view12 = view2;
            }
        }
        String str6 = str;
        ArrayList arrayList15 = arrayList10;
        ArrayList arrayList16 = arrayList9;
        HashMap map7 = map5;
        ArrayList arrayList17 = arrayList11;
        boolean z6 = z4;
        Object objMo6933fZsNJMl = fragmentTransitionImpl.mo6933fZsNJMl(obj5, obj6, obj2);
        if (objMo6933fZsNJMl == null) {
            return map7;
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            final TransitionInfo transitionInfo5 = (TransitionInfo) it5.next();
            if (!transitionInfo5.m6435RSAaYb()) {
                Object objM6440puWeUzyhK = transitionInfo5.m6440puWeUzyhK();
                final SpecialEffectsController.Operation operationM6434EcrQTnpuWeUzy2 = transitionInfo5.m6434EcrQTnpuWeUzy();
                boolean z7 = (obj2 == null || !(operationM6434EcrQTnpuWeUzy2 == operation || operationM6434EcrQTnpuWeUzy2 == operation2)) ? false : z6;
                if (objM6440puWeUzyhK == null && !z7) {
                    str2 = str6;
                } else if (ViewCompat.m4997VOXoBRSAaYb(m6975qkFVOXoB())) {
                    str2 = str6;
                    fragmentTransitionImpl.mo6946zyhKqkFVOX(transitionInfo5.m6434EcrQTnpuWeUzy().m6993jtfZsNJMlC(), objMo6933fZsNJMl, transitionInfo5.m6436ixm(), new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.9
                        @Override // java.lang.Runnable
                        public void run() {
                            transitionInfo5.m6437zyhKqkFVOX();
                            if (FragmentManager.m6685fZsNJMl(2)) {
                                Log.v("FragmentManager", "Transition for operation " + operationM6434EcrQTnpuWeUzy2 + "has completed");
                            }
                        }
                    });
                } else {
                    if (FragmentManager.m6685fZsNJMl(2)) {
                        str2 = str6;
                        Log.v(str2, "SpecialEffectsController: Container " + m6975qkFVOXoB() + " has not been laid out. Completing operation " + operationM6434EcrQTnpuWeUzy2);
                    } else {
                        str2 = str6;
                    }
                    transitionInfo5.m6437zyhKqkFVOX();
                }
                str6 = str2;
            }
        }
        String str7 = str6;
        if (!ViewCompat.m4997VOXoBRSAaYb(m6975qkFVOXoB())) {
            return map7;
        }
        FragmentTransition.m6930oBRSAaY(arrayList17, 4);
        ArrayList arrayListM6953DjtfZs = fragmentTransitionImpl.m6953DjtfZs(arrayList15);
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v(str7, ">>>>> Beginning transition <<<<<");
            Log.v(str7, ">>>>> SharedElementFirstOutViews <<<<<");
            int size6 = arrayList16.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj7 = arrayList16.get(i7);
                i7++;
                View view13 = (View) obj7;
                Log.v(str7, "View: " + view13 + " Name: " + ViewCompat.m4959ZsNJMlCixm(view13));
            }
            Log.v(str7, ">>>>> SharedElementLastInViews <<<<<");
            int size7 = arrayList15.size();
            int i8 = 0;
            while (i8 < size7) {
                Object obj8 = arrayList15.get(i8);
                i8++;
                View view14 = (View) obj8;
                Log.v(str7, "View: " + view14 + " Name: " + ViewCompat.m4959ZsNJMlCixm(view14));
            }
        }
        fragmentTransitionImpl.mo6941ixm(m6975qkFVOXoB(), objMo6933fZsNJMl);
        fragmentTransitionImpl.m6955OXoBRSAaYbL(m6975qkFVOXoB(), arrayList16, arrayList15, arrayListM6953DjtfZs, arrayMap5);
        FragmentTransition.m6930oBRSAaY(arrayList17, 0);
        fragmentTransitionImpl.mo6940ixm(obj2, arrayList16, arrayList15);
        return map7;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    @Override // androidx.fragment.app.SpecialEffectsController
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo6430jtfZsNJMlC(List list, boolean z) {
        int i;
        Iterator it = list.iterator();
        SpecialEffectsController.Operation operation = null;
        SpecialEffectsController.Operation operation2 = null;
        while (it.hasNext()) {
            SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) it.next();
            SpecialEffectsController.Operation.State stateM6996puWeUzyhK = SpecialEffectsController.Operation.State.m6996puWeUzyhK(operation3.m6993jtfZsNJMlC().f6414Cixm);
            int i2 = AnonymousClass10.f6337zyhKqkFVOX[operation3.m6995oBRSAaY().ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                if (stateM6996puWeUzyhK == SpecialEffectsController.Operation.State.VISIBLE && operation == null) {
                    operation = operation3;
                }
            } else if (i2 == 4 && stateM6996puWeUzyhK != SpecialEffectsController.Operation.State.VISIBLE) {
                operation2 = operation3;
            }
        }
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "Executing operations from " + operation + " to " + operation2);
        }
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList(list);
        m6432hKqkFVOX(list);
        Iterator it2 = list.iterator();
        while (true) {
            i = 0;
            z = false;
            boolean z2 = false;
            if (!it2.hasNext()) {
                break;
            }
            final SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) it2.next();
            CancellationSignal cancellationSignal = new CancellationSignal();
            operation4.m6988fZsNJMl(cancellationSignal);
            arrayList.add(new AnimationInfo(operation4, cancellationSignal, z));
            CancellationSignal cancellationSignal2 = new CancellationSignal();
            operation4.m6988fZsNJMl(cancellationSignal2);
            if (z) {
                if (operation4 == operation) {
                    z2 = true;
                }
            } else if (operation4 == operation2) {
                z2 = true;
            }
            arrayList2.add(new TransitionInfo(operation4, cancellationSignal2, z, z2));
            operation4.m6991zyhKqkFVOX(new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController.1
                @Override // java.lang.Runnable
                public void run() {
                    if (arrayList3.contains(operation4)) {
                        arrayList3.remove(operation4);
                        DefaultSpecialEffectsController.this.m6427DjtfZsNJMl(operation4);
                    }
                }
            });
        }
        Map mapM6429AaYbLdHgwGPDjtfZ = m6429AaYbLdHgwGPDjtfZ(arrayList2, arrayList3, z, operation, operation2);
        m6426sNJMlCixm(arrayList, arrayList3, mapM6429AaYbLdHgwGPDjtfZ.containsValue(Boolean.TRUE), mapM6429AaYbLdHgwGPDjtfZ);
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            m6427DjtfZsNJMl((SpecialEffectsController.Operation) obj);
        }
        arrayList3.clear();
        if (FragmentManager.m6685fZsNJMl(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + operation + " to " + operation2);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m6431xm(ArrayMap arrayMap, Collection collection) {
        Iterator it = arrayMap.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(ViewCompat.m4959ZsNJMlCixm((View) ((Map.Entry) it.next()).getValue()))) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m6432hKqkFVOX(List list) {
        Fragment fragmentM6993jtfZsNJMlC = ((SpecialEffectsController.Operation) list.get(list.size() - 1)).m6993jtfZsNJMlC();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) it.next();
            operation.m6993jtfZsNJMlC().f6445JMlC.f6482ixm = fragmentM6993jtfZsNJMlC.f6445JMlC.f6482ixm;
            operation.m6993jtfZsNJMlC().f6445JMlC.f6473RSAaYb = fragmentM6993jtfZsNJMlC.f6445JMlC.f6473RSAaYb;
            operation.m6993jtfZsNJMlC().f6445JMlC.f6492oBRSAaY = fragmentM6993jtfZsNJMlC.f6445JMlC.f6492oBRSAaY;
            operation.m6993jtfZsNJMlC().f6445JMlC.f6487jtfZsNJMlC = fragmentM6993jtfZsNJMlC.f6445JMlC.f6487jtfZsNJMlC;
        }
    }
}
