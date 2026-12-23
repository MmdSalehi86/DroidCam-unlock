package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class Slide extends Visibility {

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public CalculateSlide f14923xm = f14921bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public int f14924qkFVOXoB = 80;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public static final TimeInterpolator f14917fZsNJMlCixm = new DecelerateInterpolator();

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public static final TimeInterpolator f14919sNJMlC = new AccelerateInterpolator();

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public static final CalculateSlide f14918HgwGPDjtf = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.1
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float mo15085EcrQTnpuWeUzy(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public static final CalculateSlide f14922oBRSAaYbLdHgwGPD = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.2
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public float mo15085EcrQTnpuWeUzy(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    };

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public static final CalculateSlide f14916yhKqkFVOXoB = new CalculateSlideVertical() { // from class: androidx.transition.Slide.3
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public float mo15086zyhKqkFVOX(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    };

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public static final CalculateSlide f14920Cixm = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.4
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public float mo15085EcrQTnpuWeUzy(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public static final CalculateSlide f14915yhKqkFVOX = new CalculateSlideHorizontal() { // from class: androidx.transition.Slide.5
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public float mo15085EcrQTnpuWeUzy(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    };

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public static final CalculateSlide f14921bLdHgwGPDjtfZs = new CalculateSlideVertical() { // from class: androidx.transition.Slide.6
        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public float mo15086zyhKqkFVOX(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    };

    public interface CalculateSlide {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        float mo15085EcrQTnpuWeUzy(ViewGroup viewGroup, View view);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        float mo15086zyhKqkFVOX(ViewGroup viewGroup, View view);
    }

    public static abstract class CalculateSlideHorizontal implements CalculateSlide {
        private CalculateSlideHorizontal() {
        }

        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public float mo15086zyhKqkFVOX(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }
    }

    public static abstract class CalculateSlideVertical implements CalculateSlide {
        private CalculateSlideVertical() {
        }

        @Override // androidx.transition.Slide.CalculateSlide
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public float mo15085EcrQTnpuWeUzy(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GravityFlag {
    }

    public Slide() {
        m15084Cixm(80);
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    private void m15083xm(TransitionValues transitionValues) {
        int[] iArr = new int[2];
        transitionValues.f15023EcrQTnpuWeUzy.getLocationOnScreen(iArr);
        transitionValues.f15025zyhKqkFVOX.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo14971DjtfZs(TransitionValues transitionValues) {
        super.mo14971DjtfZs(transitionValues);
        m15083xm(transitionValues);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ */
    public Animator mo15031fZsNJMlCixm(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null) {
            return null;
        }
        int[] iArr = (int[]) transitionValues2.f15025zyhKqkFVOX.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return TranslationAnimationCreator.m15177zyhKqkFVOX(view, transitionValues2, iArr[0], iArr[1], this.f14923xm.mo15085EcrQTnpuWeUzy(viewGroup, view), this.f14923xm.mo15086zyhKqkFVOX(viewGroup, view), translationX, translationY, f14917fZsNJMlCixm, this);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f */
    public Animator mo15032HgwGPDjtf(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null) {
            return null;
        }
        int[] iArr = (int[]) transitionValues.f15025zyhKqkFVOX.get("android:slide:screenPosition");
        return TranslationAnimationCreator.m15177zyhKqkFVOX(view, transitionValues, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.f14923xm.mo15085EcrQTnpuWeUzy(viewGroup, view), this.f14923xm.mo15086zyhKqkFVOX(viewGroup, view), f14919sNJMlC, this);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo14975qkFVOXoBRSAaY(TransitionValues transitionValues) {
        super.mo14975qkFVOXoBRSAaY(transitionValues);
        m15083xm(transitionValues);
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public void m15084Cixm(int i) {
        if (i == 3) {
            this.f14923xm = f14918HgwGPDjtf;
        } else if (i == 5) {
            this.f14923xm = f14920Cixm;
        } else if (i == 48) {
            this.f14923xm = f14916yhKqkFVOXoB;
        } else if (i == 80) {
            this.f14923xm = f14921bLdHgwGPDjtfZs;
        } else if (i == 8388611) {
            this.f14923xm = f14922oBRSAaYbLdHgwGPD;
        } else {
            if (i != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.f14923xm = f14915yhKqkFVOX;
        }
        this.f14924qkFVOXoB = i;
        SidePropagation sidePropagation = new SidePropagation();
        sidePropagation.m15080fZsNJMl(i);
        mo15142jtfZsNJMl(sidePropagation);
    }
}
