package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class Explode extends Visibility {

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public int[] f14863xm = new int[2];

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public static final TimeInterpolator f14862qkFVOXoB = new DecelerateInterpolator();

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public static final TimeInterpolator f14861fZsNJMlCixm = new AccelerateInterpolator();

    public Explode() {
        mo15142jtfZsNJMl(new CircularPropagation());
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public static float m15028yhKqkFVOX(View view, int i, int i2) {
        return m15030Cixm(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    private void m15029xm(TransitionValues transitionValues) {
        View view = transitionValues.f15023EcrQTnpuWeUzy;
        view.getLocationOnScreen(this.f14863xm);
        int[] iArr = this.f14863xm;
        int i = iArr[0];
        int i2 = iArr[1];
        transitionValues.f15025zyhKqkFVOX.put("android:explode:screenBounds", new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public static float m15030Cixm(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo14971DjtfZs(TransitionValues transitionValues) {
        super.mo14971DjtfZs(transitionValues);
        m15029xm(transitionValues);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public Animator mo15031fZsNJMlCixm(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null) {
            return null;
        }
        Rect rect = (Rect) transitionValues2.f15025zyhKqkFVOX.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m15033bLdHgwGPDjtfZs(viewGroup, rect, this.f14863xm);
        int[] iArr = this.f14863xm;
        return TranslationAnimationCreator.m15177zyhKqkFVOX(view, transitionValues2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f14862qkFVOXoB, this);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public Animator mo15032HgwGPDjtf(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        float f;
        float f2;
        if (transitionValues == null) {
            return null;
        }
        Rect rect = (Rect) transitionValues.f15025zyhKqkFVOX.get("android:explode:screenBounds");
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.f15023EcrQTnpuWeUzy.getTag(R.id.transition_position);
        if (iArr != null) {
            int i3 = iArr[0];
            f = (i3 - rect.left) + translationX;
            int i4 = iArr[1];
            f2 = (i4 - rect.top) + translationY;
            rect.offsetTo(i3, i4);
        } else {
            f = translationX;
            f2 = translationY;
        }
        m15033bLdHgwGPDjtfZs(viewGroup, rect, this.f14863xm);
        int[] iArr2 = this.f14863xm;
        return TranslationAnimationCreator.m15177zyhKqkFVOX(view, transitionValues, i, i2, translationX, translationY, f + iArr2[0], f2 + iArr2[1], f14861fZsNJMlCixm, this);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo14975qkFVOXoBRSAaY(TransitionValues transitionValues) {
        super.mo14975qkFVOXoBRSAaY(transitionValues);
        m15029xm(transitionValues);
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m15033bLdHgwGPDjtfZs(View view, Rect rect, int[] iArr) {
        int iCenterY;
        int width;
        view.getLocationOnScreen(this.f14863xm);
        int[] iArr2 = this.f14863xm;
        int i = iArr2[0];
        int i2 = iArr2[1];
        Rect rectM15121ixm = m15121ixm();
        if (rectM15121ixm == null) {
            width = (view.getWidth() / 2) + i + Math.round(view.getTranslationX());
            iCenterY = (view.getHeight() / 2) + i2 + Math.round(view.getTranslationY());
        } else {
            int iCenterX = rectM15121ixm.centerX();
            iCenterY = rectM15121ixm.centerY();
            width = iCenterX;
        }
        float fCenterX = rect.centerX() - width;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fM15030Cixm = m15030Cixm(fCenterX, fCenterY);
        float fM15028yhKqkFVOX = m15028yhKqkFVOX(view, width - i, iCenterY - i2);
        iArr[0] = Math.round((fCenterX / fM15030Cixm) * fM15028yhKqkFVOX);
        iArr[1] = Math.round(fM15028yhKqkFVOX * (fCenterY / fM15030Cixm));
    }
}
