package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0452bn;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class Visibility extends Transition {

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static final String[] f15058oBRSAaYb = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public int f15059AaYbLdH = 3;

    public static class DisappearListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f15060EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean f15061RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ViewGroup f15062ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final View f15063zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f15064jtfZsNJMlC = false;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f15065oBRSAaY;

        public DisappearListener(View view, int i, boolean z) {
            this.f15063zyhKqkFVOX = view;
            this.f15060EcrQTnpuWeUzy = i;
            this.f15062ixm = (ViewGroup) view.getParent();
            this.f15061RSAaYb = z;
            m15219lCixm(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15064jtfZsNJMlC = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m15220oBRSAaY();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo14986EcrQTnpuWeUzy(Transition transition) {
            m15219lCixm(false);
            if (this.f15064jtfZsNJMlC) {
                return;
            }
            ViewUtils.m15191qkFVOXoBRSAaY(this.f15063zyhKqkFVOX, this.f15060EcrQTnpuWeUzy);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo14987RSAaYb(Transition transition) {
            transition.mo15117Cixm(this);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m15219lCixm(boolean z) {
            ViewGroup viewGroup;
            if (!this.f15061RSAaYb || this.f15065oBRSAaY == z || (viewGroup = this.f15062ixm) == null) {
                return;
            }
            this.f15065oBRSAaY = z;
            ViewGroupUtils.m15180ixm(viewGroup, z);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public /* synthetic */ void mo14988ixm(Transition transition, boolean z) {
            AbstractC0452bn.m19726zyhKqkFVOX(this, transition, z);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo14989puWeUzyhK(Transition transition) {
            m15219lCixm(true);
            if (this.f15064jtfZsNJMlC) {
                return;
            }
            ViewUtils.m15191qkFVOXoBRSAaY(this.f15063zyhKqkFVOX, 0);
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
        public /* synthetic */ void mo14992qkFVOXoBRSAaY(Transition transition, boolean z) {
            AbstractC0452bn.m19725EcrQTnpuWeUzy(this, transition, z);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m15220oBRSAaY() {
            if (!this.f15064jtfZsNJMlC) {
                ViewUtils.m15191qkFVOXoBRSAaY(this.f15063zyhKqkFVOX, this.f15060EcrQTnpuWeUzy);
                ViewGroup viewGroup = this.f15062ixm;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m15219lCixm(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (z) {
                return;
            }
            m15220oBRSAaY();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z) {
            if (z) {
                ViewUtils.m15191qkFVOXoBRSAaY(this.f15063zyhKqkFVOX, 0);
                ViewGroup viewGroup = this.f15062ixm;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    public class OverlayListener extends AnimatorListenerAdapter implements Transition.TransitionListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final View f15066EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f15067RSAaYb = true;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final View f15068ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ViewGroup f15069zyhKqkFVOX;

        public OverlayListener(ViewGroup viewGroup, View view, View view2) {
            this.f15069zyhKqkFVOX = viewGroup;
            this.f15066EcrQTnpuWeUzy = view;
            this.f15068ixm = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m15221oBRSAaY();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f15069zyhKqkFVOX.getOverlay().remove(this.f15066EcrQTnpuWeUzy);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f15066EcrQTnpuWeUzy.getParent() == null) {
                this.f15069zyhKqkFVOX.getOverlay().add(this.f15066EcrQTnpuWeUzy);
            } else {
                Visibility.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z) {
            if (z) {
                this.f15068ixm.setTag(R.id.save_overlay_view, this.f15066EcrQTnpuWeUzy);
                this.f15069zyhKqkFVOX.getOverlay().add(this.f15066EcrQTnpuWeUzy);
                this.f15067RSAaYb = true;
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo14986EcrQTnpuWeUzy(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo14987RSAaYb(Transition transition) {
            transition.mo15117Cixm(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public /* synthetic */ void mo14988ixm(Transition transition, boolean z) {
            AbstractC0452bn.m19726zyhKqkFVOX(this, transition, z);
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo14989puWeUzyhK(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo14990zyhKqkFVOX(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo14991jtfZsNJMlC(Transition transition) {
            if (this.f15067RSAaYb) {
                m15221oBRSAaY();
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public /* synthetic */ void mo14992qkFVOXoBRSAaY(Transition transition, boolean z) {
            AbstractC0452bn.m19725EcrQTnpuWeUzy(this, transition, z);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m15221oBRSAaY() {
            this.f15068ixm.setTag(R.id.save_overlay_view, null);
            this.f15069zyhKqkFVOX.getOverlay().remove(this.f15066EcrQTnpuWeUzy);
            this.f15067RSAaYb = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            if (z) {
                return;
            }
            m15221oBRSAaY();
        }
    }

    public static class VisibilityInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f15071EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f15072RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f15073ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f15074zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public ViewGroup f15075jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public ViewGroup f15076oBRSAaY;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    private void m15214xm(TransitionValues transitionValues) {
        transitionValues.f15025zyhKqkFVOX.put("android:visibility:visibility", Integer.valueOf(transitionValues.f15023EcrQTnpuWeUzy.getVisibility()));
        transitionValues.f15025zyhKqkFVOX.put("android:visibility:parent", transitionValues.f15023EcrQTnpuWeUzy.getParent());
        int[] iArr = new int[2];
        transitionValues.f15023EcrQTnpuWeUzy.getLocationOnScreen(iArr);
        transitionValues.f15025zyhKqkFVOX.put("android:visibility:screenLocation", iArr);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public void m15215yhKqkFVOXoB(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f15059AaYbLdH = i;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo14971DjtfZs(TransitionValues transitionValues) {
        m15214xm(transitionValues);
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public Animator mo15031fZsNJMlCixm(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public Animator mo14972EcrQTnpuWeU(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityInfoM15216qkFVOXoB = m15216qkFVOXoB(transitionValues, transitionValues2);
        if (!visibilityInfoM15216qkFVOXoB.f15074zyhKqkFVOX) {
            return null;
        }
        if (visibilityInfoM15216qkFVOXoB.f15076oBRSAaY == null && visibilityInfoM15216qkFVOXoB.f15075jtfZsNJMlC == null) {
            return null;
        }
        return visibilityInfoM15216qkFVOXoB.f15071EcrQTnpuWeUzy ? m15217sNJMlC(viewGroup, transitionValues, visibilityInfoM15216qkFVOXoB.f15073ixm, transitionValues2, visibilityInfoM15216qkFVOXoB.f15072RSAaYb) : m15218oBRSAaYbLdHgwGPD(viewGroup, transitionValues, visibilityInfoM15216qkFVOXoB.f15073ixm, transitionValues2, visibilityInfoM15216qkFVOXoB.f15072RSAaYb);
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f */
    public Animator mo15032HgwGPDjtf(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final VisibilityInfo m15216qkFVOXoB(TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityInfo = new VisibilityInfo();
        visibilityInfo.f15074zyhKqkFVOX = false;
        visibilityInfo.f15071EcrQTnpuWeUzy = false;
        if (transitionValues == null || !transitionValues.f15025zyhKqkFVOX.containsKey("android:visibility:visibility")) {
            visibilityInfo.f15073ixm = -1;
            visibilityInfo.f15076oBRSAaY = null;
        } else {
            visibilityInfo.f15073ixm = ((Integer) transitionValues.f15025zyhKqkFVOX.get("android:visibility:visibility")).intValue();
            visibilityInfo.f15076oBRSAaY = (ViewGroup) transitionValues.f15025zyhKqkFVOX.get("android:visibility:parent");
        }
        if (transitionValues2 == null || !transitionValues2.f15025zyhKqkFVOX.containsKey("android:visibility:visibility")) {
            visibilityInfo.f15072RSAaYb = -1;
            visibilityInfo.f15075jtfZsNJMlC = null;
        } else {
            visibilityInfo.f15072RSAaYb = ((Integer) transitionValues2.f15025zyhKqkFVOX.get("android:visibility:visibility")).intValue();
            visibilityInfo.f15075jtfZsNJMlC = (ViewGroup) transitionValues2.f15025zyhKqkFVOX.get("android:visibility:parent");
        }
        if (transitionValues != null && transitionValues2 != null) {
            int i = visibilityInfo.f15073ixm;
            int i2 = visibilityInfo.f15072RSAaYb;
            if (i != i2 || visibilityInfo.f15076oBRSAaY != visibilityInfo.f15075jtfZsNJMlC) {
                if (i != i2) {
                    if (i == 0) {
                        visibilityInfo.f15071EcrQTnpuWeUzy = false;
                        visibilityInfo.f15074zyhKqkFVOX = true;
                        return visibilityInfo;
                    }
                    if (i2 == 0) {
                        visibilityInfo.f15071EcrQTnpuWeUzy = true;
                        visibilityInfo.f15074zyhKqkFVOX = true;
                        return visibilityInfo;
                    }
                } else {
                    if (visibilityInfo.f15075jtfZsNJMlC == null) {
                        visibilityInfo.f15071EcrQTnpuWeUzy = false;
                        visibilityInfo.f15074zyhKqkFVOX = true;
                        return visibilityInfo;
                    }
                    if (visibilityInfo.f15076oBRSAaY == null) {
                        visibilityInfo.f15071EcrQTnpuWeUzy = true;
                        visibilityInfo.f15074zyhKqkFVOX = true;
                        return visibilityInfo;
                    }
                }
            }
        } else {
            if (transitionValues == null && visibilityInfo.f15072RSAaYb == 0) {
                visibilityInfo.f15071EcrQTnpuWeUzy = true;
                visibilityInfo.f15074zyhKqkFVOX = true;
                return visibilityInfo;
            }
            if (transitionValues2 == null && visibilityInfo.f15073ixm == 0) {
                visibilityInfo.f15071EcrQTnpuWeUzy = false;
                visibilityInfo.f15074zyhKqkFVOX = true;
            }
        }
        return visibilityInfo;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public String[] mo14974YbLdHgw() {
        return f15058oBRSAaYb;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public Animator m15217sNJMlC(ViewGroup viewGroup, TransitionValues transitionValues, int i, TransitionValues transitionValues2, int i2) {
        if ((this.f15059AaYbLdH & 1) != 1 || transitionValues2 == null) {
            return null;
        }
        if (transitionValues == null) {
            View view = (View) transitionValues2.f15023EcrQTnpuWeUzy.getParent();
            if (m15216qkFVOXoB(m15112sNJMlCixm(view, false), m15100OXoBRS(view, false)).f15074zyhKqkFVOX) {
                return null;
            }
        }
        return mo15031fZsNJMlCixm(viewGroup, transitionValues2.f15023EcrQTnpuWeUzy, transitionValues, transitionValues2);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo14975qkFVOXoBRSAaY(TransitionValues transitionValues) {
        m15214xm(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public boolean mo15137VOXoBRSAaYb(TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null && transitionValues2 == null) {
            return false;
        }
        if (transitionValues != null && transitionValues2 != null && transitionValues2.f15025zyhKqkFVOX.containsKey("android:visibility:visibility") != transitionValues.f15025zyhKqkFVOX.containsKey("android:visibility:visibility")) {
            return false;
        }
        VisibilityInfo visibilityInfoM15216qkFVOXoB = m15216qkFVOXoB(transitionValues, transitionValues2);
        return visibilityInfoM15216qkFVOXoB.f15074zyhKqkFVOX && (visibilityInfoM15216qkFVOXoB.f15073ixm == 0 || visibilityInfoM15216qkFVOXoB.f15072RSAaYb == 0);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public Animator m15218oBRSAaYbLdHgwGPD(ViewGroup viewGroup, TransitionValues transitionValues, int i, TransitionValues transitionValues2, int i2) {
        View view;
        boolean z;
        View view2;
        boolean z2;
        if ((this.f15059AaYbLdH & 2) != 2 || transitionValues == null) {
            return null;
        }
        View view3 = transitionValues.f15023EcrQTnpuWeUzy;
        View viewM15174zyhKqkFVOX = transitionValues2 != null ? transitionValues2.f15023EcrQTnpuWeUzy : null;
        int i3 = R.id.save_overlay_view;
        View view4 = (View) view3.getTag(i3);
        if (view4 != null) {
            view2 = null;
            z2 = true;
        } else {
            if (viewM15174zyhKqkFVOX == null || viewM15174zyhKqkFVOX.getParent() == null) {
                if (viewM15174zyhKqkFVOX != null) {
                    view = null;
                    z = false;
                } else {
                    viewM15174zyhKqkFVOX = null;
                    view = null;
                    z = true;
                }
            } else if (i2 == 4 || view3 == viewM15174zyhKqkFVOX) {
                view = viewM15174zyhKqkFVOX;
                z = false;
                viewM15174zyhKqkFVOX = null;
            } else {
                viewM15174zyhKqkFVOX = null;
                view = null;
                z = true;
            }
            if (z) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (m15216qkFVOXoB(m15100OXoBRS(view5, true), m15112sNJMlCixm(view5, true)).f15074zyhKqkFVOX) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.f14958x6428a58a) {
                            }
                        } else {
                            viewM15174zyhKqkFVOX = TransitionUtils.m15174zyhKqkFVOX(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewM15174zyhKqkFVOX;
                    view2 = view6;
                    z2 = false;
                }
                view2 = view;
                z2 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewM15174zyhKqkFVOX;
                view2 = view7;
                z2 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            ViewUtils.m15191qkFVOXoBRSAaY(view2, 0);
            Animator animatorMo15032HgwGPDjtf = mo15032HgwGPDjtf(viewGroup, view2, transitionValues, transitionValues2);
            if (animatorMo15032HgwGPDjtf == null) {
                ViewUtils.m15191qkFVOXoBRSAaY(view2, visibility);
                return animatorMo15032HgwGPDjtf;
            }
            DisappearListener disappearListener = new DisappearListener(view2, i2, true);
            animatorMo15032HgwGPDjtf.addListener(disappearListener);
            m15127LdHgwGPDjtfZsNJM().mo15125zyhKqkFVOX(disappearListener);
            return animatorMo15032HgwGPDjtf;
        }
        if (!z2) {
            int[] iArr = (int[]) transitionValues.f15025zyhKqkFVOX.get("android:visibility:screenLocation");
            int i4 = iArr[0];
            int i5 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i4 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i5 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorMo15032HgwGPDjtf2 = mo15032HgwGPDjtf(viewGroup, view4, transitionValues, transitionValues2);
        if (!z2) {
            if (animatorMo15032HgwGPDjtf2 == null) {
                viewGroup.getOverlay().remove(view4);
                return animatorMo15032HgwGPDjtf2;
            }
            view3.setTag(i3, view4);
            OverlayListener overlayListener = new OverlayListener(viewGroup, view4, view3);
            animatorMo15032HgwGPDjtf2.addListener(overlayListener);
            animatorMo15032HgwGPDjtf2.addPauseListener(overlayListener);
            m15127LdHgwGPDjtfZsNJM().mo15125zyhKqkFVOX(overlayListener);
        }
        return animatorMo15032HgwGPDjtf2;
    }
}
