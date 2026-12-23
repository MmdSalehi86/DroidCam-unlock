package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.R;
import androidx.core.graphics.Insets;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import com.dev47apps.obsdroidcam.AbstractC1217sr;
import com.dev47apps.obsdroidcam.AbstractC1262tr;
import com.dev47apps.obsdroidcam.AbstractC1307ur;
import com.dev47apps.obsdroidcam.AbstractC1352vr;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsAnimationCompat {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Impl f5433zyhKqkFVOX;

    public static abstract class Callback {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f5436EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public WindowInsets f5437zyhKqkFVOX;

        @Retention(RetentionPolicy.SOURCE)
        public @interface DispatchMode {
        }

        public Callback(int i) {
            this.f5436EcrQTnpuWeUzy = i;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo5194EcrQTnpuWeUzy(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract WindowInsetsCompat mo5195RSAaYb(WindowInsetsCompat windowInsetsCompat, List list);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo5196ixm(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int m5197zyhKqkFVOX() {
            return this.f5436EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public BoundsCompat mo5198oBRSAaY(WindowInsetsAnimationCompat windowInsetsAnimationCompat, BoundsCompat boundsCompat) {
            return boundsCompat;
        }
    }

    public static class Impl {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f5438EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final long f5439RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Interpolator f5440ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f5441zyhKqkFVOX;

        public Impl(int i, Interpolator interpolator, long j) {
            this.f5441zyhKqkFVOX = i;
            this.f5440ixm = interpolator;
            this.f5439RSAaYb = j;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float mo5199EcrQTnpuWeUzy() {
            Interpolator interpolator = this.f5440ixm;
            return interpolator != null ? interpolator.getInterpolation(this.f5438EcrQTnpuWeUzy) : this.f5438EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo5200RSAaYb(float f) {
            this.f5438EcrQTnpuWeUzy = f;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int mo5201ixm() {
            return this.f5441zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long mo5202zyhKqkFVOX() {
            return this.f5439RSAaYb;
        }
    }

    public static class Impl21 extends Impl {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final Interpolator f5444oBRSAaY = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final Interpolator f5442jtfZsNJMlC = new FastOutLinearInInterpolator();

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static final Interpolator f5443qkFVOXoBRSAaY = new DecelerateInterpolator();

        public static class Impl21OnApplyWindowInsetsListener implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public WindowInsetsCompat f5445EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final Callback f5446zyhKqkFVOX;

            public Impl21OnApplyWindowInsetsListener(View view, Callback callback) {
                this.f5446zyhKqkFVOX = callback;
                WindowInsetsCompat windowInsetsCompatM4954zyhKqkFVO = ViewCompat.m4954zyhKqkFVO(view);
                this.f5445EcrQTnpuWeUzy = windowInsetsCompatM4954zyhKqkFVO != null ? new WindowInsetsCompat.Builder(windowInsetsCompatM4954zyhKqkFVO).m5250zyhKqkFVOX() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(final View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f5445EcrQTnpuWeUzy = WindowInsetsCompat.m5223sNJMlCixm(windowInsets, view);
                    return Impl21.m5208qkFVOXoB(view, windowInsets);
                }
                final WindowInsetsCompat windowInsetsCompatM5223sNJMlCixm = WindowInsetsCompat.m5223sNJMlCixm(windowInsets, view);
                if (this.f5445EcrQTnpuWeUzy == null) {
                    this.f5445EcrQTnpuWeUzy = ViewCompat.m4954zyhKqkFVO(view);
                }
                if (this.f5445EcrQTnpuWeUzy == null) {
                    this.f5445EcrQTnpuWeUzy = windowInsetsCompatM5223sNJMlCixm;
                    return Impl21.m5208qkFVOXoB(view, windowInsets);
                }
                Callback callbackM5211zyhKq = Impl21.m5211zyhKq(view);
                if (callbackM5211zyhKq != null && Objects.equals(callbackM5211zyhKq.f5437zyhKqkFVOX, windowInsets)) {
                    return Impl21.m5208qkFVOXoB(view, windowInsets);
                }
                final int iM5214oBRSAaY = Impl21.m5214oBRSAaY(windowInsetsCompatM5223sNJMlCixm, this.f5445EcrQTnpuWeUzy);
                if (iM5214oBRSAaY == 0) {
                    return Impl21.m5208qkFVOXoB(view, windowInsets);
                }
                final WindowInsetsCompat windowInsetsCompat = this.f5445EcrQTnpuWeUzy;
                final WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(iM5214oBRSAaY, Impl21.m5213qkFVOXoBRSAaY(iM5214oBRSAaY, windowInsetsCompatM5223sNJMlCixm, windowInsetsCompat), 160L);
                windowInsetsAnimationCompat.m5189oBRSAaY(0.0f);
                final ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(windowInsetsAnimationCompat.m5188zyhKqkFVOX());
                final BoundsCompat boundsCompatM5212jtfZsNJMlC = Impl21.m5212jtfZsNJMlC(windowInsetsCompatM5223sNJMlCixm, windowInsetsCompat, iM5214oBRSAaY);
                Impl21.m5204fZsNJMl(view, windowInsetsAnimationCompat, windowInsets, false);
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        windowInsetsAnimationCompat.m5189oBRSAaY(valueAnimator.getAnimatedFraction());
                        Impl21.m5210YbLdHgwGPDjtfZsN(view, Impl21.m5207RSAaYbLdHgwGP(windowInsetsCompatM5223sNJMlCixm, windowInsetsCompat, windowInsetsAnimationCompat.m5186EcrQTnpuWeUzy(), iM5214oBRSAaY), Collections.singletonList(windowInsetsAnimationCompat));
                    }
                });
                duration.addListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        windowInsetsAnimationCompat.m5189oBRSAaY(1.0f);
                        Impl21.m5206lCixm(view, windowInsetsAnimationCompat);
                    }
                });
                OneShotPreDrawListener.m4901zyhKqkFVOX(view, new Runnable() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Impl21.m5203DjtfZs(view, windowInsetsAnimationCompat, boundsCompatM5212jtfZsNJMlC);
                        duration.start();
                    }
                });
                this.f5445EcrQTnpuWeUzy = windowInsetsCompatM5223sNJMlCixm;
                return Impl21.m5208qkFVOXoB(view, windowInsets);
            }
        }

        public Impl21(int i, Interpolator interpolator, long j) {
            super(i, interpolator, j);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static void m5203DjtfZs(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, BoundsCompat boundsCompat) {
            Callback callbackM5211zyhKq = m5211zyhKq(view);
            if (callbackM5211zyhKq != null) {
                callbackM5211zyhKq.mo5198oBRSAaY(windowInsetsAnimationCompat, boundsCompat);
                if (callbackM5211zyhKq.m5197zyhKqkFVOX() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m5203DjtfZs(viewGroup.getChildAt(i), windowInsetsAnimationCompat, boundsCompat);
                }
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static void m5204fZsNJMl(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsets windowInsets, boolean z) {
            Callback callbackM5211zyhKq = m5211zyhKq(view);
            if (callbackM5211zyhKq != null) {
                callbackM5211zyhKq.f5437zyhKqkFVOX = windowInsets;
                if (!z) {
                    callbackM5211zyhKq.mo5196ixm(windowInsetsAnimationCompat);
                    z = callbackM5211zyhKq.m5197zyhKqkFVOX() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m5204fZsNJMl(viewGroup.getChildAt(i), windowInsetsAnimationCompat, windowInsets, z);
                }
            }
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public static void m5205EcrQTnpuWeU(View view, Callback callback) {
            Object tag = view.getTag(R.id.tag_on_apply_window_listener);
            if (callback == null) {
                view.setTag(R.id.tag_window_insets_animation_callback, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerM5209puWeUzyhK = m5209puWeUzyhK(view, callback);
            view.setTag(R.id.tag_window_insets_animation_callback, onApplyWindowInsetsListenerM5209puWeUzyhK);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerM5209puWeUzyhK);
            }
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static void m5206lCixm(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            Callback callbackM5211zyhKq = m5211zyhKq(view);
            if (callbackM5211zyhKq != null) {
                callbackM5211zyhKq.mo5194EcrQTnpuWeUzy(windowInsetsAnimationCompat);
                if (callbackM5211zyhKq.m5197zyhKqkFVOX() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m5206lCixm(viewGroup.getChildAt(i), windowInsetsAnimationCompat);
                }
            }
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public static WindowInsetsCompat m5207RSAaYbLdHgwGP(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, float f, int i) {
            WindowInsetsCompat.Builder builder = new WindowInsetsCompat.Builder(windowInsetsCompat);
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) == 0) {
                    builder.m5247EcrQTnpuWeUzy(i2, windowInsetsCompat.m5241jtfZsNJMlC(i2));
                } else {
                    Insets insetsM5241jtfZsNJMlC = windowInsetsCompat.m5241jtfZsNJMlC(i2);
                    Insets insetsM5241jtfZsNJMlC2 = windowInsetsCompat2.m5241jtfZsNJMlC(i2);
                    float f2 = 1.0f - f;
                    builder.m5247EcrQTnpuWeUzy(i2, WindowInsetsCompat.m5224zyhKq(insetsM5241jtfZsNJMlC, (int) (((double) ((insetsM5241jtfZsNJMlC.f4910zyhKqkFVOX - insetsM5241jtfZsNJMlC2.f4910zyhKqkFVOX) * f2)) + 0.5d), (int) (((double) ((insetsM5241jtfZsNJMlC.f4907EcrQTnpuWeUzy - insetsM5241jtfZsNJMlC2.f4907EcrQTnpuWeUzy) * f2)) + 0.5d), (int) (((double) ((insetsM5241jtfZsNJMlC.f4909ixm - insetsM5241jtfZsNJMlC2.f4909ixm) * f2)) + 0.5d), (int) (((double) ((insetsM5241jtfZsNJMlC.f4908RSAaYb - insetsM5241jtfZsNJMlC2.f4908RSAaYb) * f2)) + 0.5d)));
                }
            }
            return builder.m5250zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static WindowInsets m5208qkFVOXoB(View view, WindowInsets windowInsets) {
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static View.OnApplyWindowInsetsListener m5209puWeUzyhK(View view, Callback callback) {
            return new Impl21OnApplyWindowInsetsListener(view, callback);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static void m5210YbLdHgwGPDjtfZsN(View view, WindowInsetsCompat windowInsetsCompat, List list) {
            Callback callbackM5211zyhKq = m5211zyhKq(view);
            if (callbackM5211zyhKq != null) {
                windowInsetsCompat = callbackM5211zyhKq.mo5195RSAaYb(windowInsetsCompat, list);
                if (callbackM5211zyhKq.m5197zyhKqkFVOX() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    m5210YbLdHgwGPDjtfZsN(viewGroup.getChildAt(i), windowInsetsCompat, list);
                }
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static Callback m5211zyhKq(View view) {
            Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
            if (tag instanceof Impl21OnApplyWindowInsetsListener) {
                return ((Impl21OnApplyWindowInsetsListener) tag).f5446zyhKqkFVOX;
            }
            return null;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static BoundsCompat m5212jtfZsNJMlC(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int i) {
            Insets insetsM5241jtfZsNJMlC = windowInsetsCompat.m5241jtfZsNJMlC(i);
            Insets insetsM5241jtfZsNJMlC2 = windowInsetsCompat2.m5241jtfZsNJMlC(i);
            return new BoundsCompat(Insets.m4239EcrQTnpuWeUzy(Math.min(insetsM5241jtfZsNJMlC.f4910zyhKqkFVOX, insetsM5241jtfZsNJMlC2.f4910zyhKqkFVOX), Math.min(insetsM5241jtfZsNJMlC.f4907EcrQTnpuWeUzy, insetsM5241jtfZsNJMlC2.f4907EcrQTnpuWeUzy), Math.min(insetsM5241jtfZsNJMlC.f4909ixm, insetsM5241jtfZsNJMlC2.f4909ixm), Math.min(insetsM5241jtfZsNJMlC.f4908RSAaYb, insetsM5241jtfZsNJMlC2.f4908RSAaYb)), Insets.m4239EcrQTnpuWeUzy(Math.max(insetsM5241jtfZsNJMlC.f4910zyhKqkFVOX, insetsM5241jtfZsNJMlC2.f4910zyhKqkFVOX), Math.max(insetsM5241jtfZsNJMlC.f4907EcrQTnpuWeUzy, insetsM5241jtfZsNJMlC2.f4907EcrQTnpuWeUzy), Math.max(insetsM5241jtfZsNJMlC.f4909ixm, insetsM5241jtfZsNJMlC2.f4909ixm), Math.max(insetsM5241jtfZsNJMlC.f4908RSAaYb, insetsM5241jtfZsNJMlC2.f4908RSAaYb)));
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static Interpolator m5213qkFVOXoBRSAaY(int i, WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2) {
            if ((i & 8) != 0) {
                return windowInsetsCompat.m5241jtfZsNJMlC(WindowInsetsCompat.Type.m5284EcrQTnpuWeUzy()).f4908RSAaYb > windowInsetsCompat2.m5241jtfZsNJMlC(WindowInsetsCompat.Type.m5284EcrQTnpuWeUzy()).f4908RSAaYb ? f5444oBRSAaY : f5442jtfZsNJMlC;
            }
            return f5443qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static int m5214oBRSAaY(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2) {
            int i = 0;
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if (!windowInsetsCompat.m5241jtfZsNJMlC(i2).equals(windowInsetsCompat2.m5241jtfZsNJMlC(i2))) {
                    i |= i2;
                }
            }
            return i;
        }
    }

    public WindowInsetsAnimationCompat(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f5433zyhKqkFVOX = new Impl30(i, interpolator, j);
        } else {
            this.f5433zyhKqkFVOX = new Impl21(i, interpolator, j);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m5184RSAaYb(View view, Callback callback) {
        if (Build.VERSION.SDK_INT >= 30) {
            Impl30.m5215puWeUzyhK(view, callback);
        } else {
            Impl21.m5205EcrQTnpuWeU(view, callback);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static WindowInsetsAnimationCompat m5185jtfZsNJMlC(WindowInsetsAnimation windowInsetsAnimation) {
        return new WindowInsetsAnimationCompat(windowInsetsAnimation);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float m5186EcrQTnpuWeUzy() {
        return this.f5433zyhKqkFVOX.mo5199EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m5187ixm() {
        return this.f5433zyhKqkFVOX.mo5201ixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public long m5188zyhKqkFVOX() {
        return this.f5433zyhKqkFVOX.mo5202zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m5189oBRSAaY(float f) {
        this.f5433zyhKqkFVOX.mo5200RSAaYb(f);
    }

    public static class Impl30 extends Impl {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final WindowInsetsAnimation f5461oBRSAaY;

        public static class ProxyCallback extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public List f5462EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public final HashMap f5463RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public ArrayList f5464ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final Callback f5465zyhKqkFVOX;

            public ProxyCallback(Callback callback) {
                super(callback.m5197zyhKqkFVOX());
                this.f5463RSAaYb = new HashMap();
                this.f5465zyhKqkFVOX = callback;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f5465zyhKqkFVOX.mo5194EcrQTnpuWeUzy(m5219zyhKqkFVOX(windowInsetsAnimation));
                this.f5463RSAaYb.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f5465zyhKqkFVOX.mo5196ixm(m5219zyhKqkFVOX(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f5464ixm;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f5464ixm = arrayList2;
                    this.f5462EcrQTnpuWeUzy = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationM21692zyhKqkFVOX = AbstractC1352vr.m21692zyhKqkFVOX(list.get(size));
                    WindowInsetsAnimationCompat windowInsetsAnimationCompatM5219zyhKqkFVOX = m5219zyhKqkFVOX(windowInsetsAnimationM21692zyhKqkFVOX);
                    windowInsetsAnimationCompatM5219zyhKqkFVOX.m5189oBRSAaY(windowInsetsAnimationM21692zyhKqkFVOX.getFraction());
                    this.f5464ixm.add(windowInsetsAnimationCompatM5219zyhKqkFVOX);
                }
                return this.f5465zyhKqkFVOX.mo5195RSAaYb(WindowInsetsCompat.m5225xm(windowInsets), this.f5462EcrQTnpuWeUzy).m5232lCixm();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f5465zyhKqkFVOX.mo5198oBRSAaY(m5219zyhKqkFVOX(windowInsetsAnimation), BoundsCompat.m5190RSAaYb(bounds)).m5192ixm();
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final WindowInsetsAnimationCompat m5219zyhKqkFVOX(WindowInsetsAnimation windowInsetsAnimation) {
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) this.f5463RSAaYb.get(windowInsetsAnimation);
                if (windowInsetsAnimationCompat != null) {
                    return windowInsetsAnimationCompat;
                }
                WindowInsetsAnimationCompat windowInsetsAnimationCompatM5185jtfZsNJMlC = WindowInsetsAnimationCompat.m5185jtfZsNJMlC(windowInsetsAnimation);
                this.f5463RSAaYb.put(windowInsetsAnimation, windowInsetsAnimationCompatM5185jtfZsNJMlC);
                return windowInsetsAnimationCompatM5185jtfZsNJMlC;
            }
        }

        public Impl30(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f5461oBRSAaY = windowInsetsAnimation;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static void m5215puWeUzyhK(View view, Callback callback) {
            view.setWindowInsetsAnimationCallback(callback != null ? new ProxyCallback(callback) : null);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static Insets m5216jtfZsNJMlC(WindowInsetsAnimation.Bounds bounds) {
            return Insets.m4240RSAaYb(bounds.getUpperBound());
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static Insets m5217qkFVOXoBRSAaY(WindowInsetsAnimation.Bounds bounds) {
            return Insets.m4240RSAaYb(bounds.getLowerBound());
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static WindowInsetsAnimation.Bounds m5218oBRSAaY(BoundsCompat boundsCompat) {
            AbstractC1307ur.m21621zyhKqkFVOX();
            return AbstractC1262tr.m21549zyhKqkFVOX(boundsCompat.m5193zyhKqkFVOX().m4243oBRSAaY(), boundsCompat.m5191EcrQTnpuWeUzy().m4243oBRSAaY());
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public float mo5199EcrQTnpuWeUzy() {
            return this.f5461oBRSAaY.getInterpolatedFraction();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo5200RSAaYb(float f) {
            this.f5461oBRSAaY.setFraction(f);
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public int mo5201ixm() {
            return this.f5461oBRSAaY.getTypeMask();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public long mo5202zyhKqkFVOX() {
            return this.f5461oBRSAaY.getDurationMillis();
        }

        public Impl30(int i, Interpolator interpolator, long j) {
            this(AbstractC1217sr.m21391zyhKqkFVOX(i, interpolator, j));
        }
    }

    public static final class BoundsCompat {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Insets f5434EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Insets f5435zyhKqkFVOX;

        public BoundsCompat(Insets insets, Insets insets2) {
            this.f5435zyhKqkFVOX = insets;
            this.f5434EcrQTnpuWeUzy = insets2;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static BoundsCompat m5190RSAaYb(WindowInsetsAnimation.Bounds bounds) {
            return new BoundsCompat(bounds);
        }

        public String toString() {
            return "Bounds{lower=" + this.f5435zyhKqkFVOX + " upper=" + this.f5434EcrQTnpuWeUzy + "}";
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Insets m5191EcrQTnpuWeUzy() {
            return this.f5434EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public WindowInsetsAnimation.Bounds m5192ixm() {
            return Impl30.m5218oBRSAaY(this);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Insets m5193zyhKqkFVOX() {
            return this.f5435zyhKqkFVOX;
        }

        public BoundsCompat(WindowInsetsAnimation.Bounds bounds) {
            this.f5435zyhKqkFVOX = Impl30.m5217qkFVOXoBRSAaY(bounds);
            this.f5434EcrQTnpuWeUzy = Impl30.m5216jtfZsNJMlC(bounds);
        }
    }

    public WindowInsetsAnimationCompat(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f5433zyhKqkFVOX = new Impl30(windowInsetsAnimation);
        }
    }
}
