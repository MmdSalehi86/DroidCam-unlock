package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.SharedValues;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class ViewTransitionController {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ArrayList f4009EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f4010RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public HashSet f4011ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MotionLayout f4012zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ArrayList f4013jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ArrayList f4014oBRSAaY;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.ViewTransitionController$1, reason: invalid class name */
    class AnonymousClass1 implements SharedValues.SharedValuesListener {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m3246EcrQTnpuWeUzy() {
        ArrayList arrayList = this.f4014oBRSAaY;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ViewTransition.Animate) obj).m3244zyhKqkFVOX();
        }
        this.f4014oBRSAaY.removeAll(this.f4013jtfZsNJMlC);
        this.f4013jtfZsNJMlC.clear();
        if (this.f4014oBRSAaY.isEmpty()) {
            this.f4014oBRSAaY = null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m3247RSAaYb() {
        this.f4012zyhKqkFVOX.invalidate();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m3248ixm(int i, MotionController motionController) {
        ArrayList arrayList = this.f4009EcrQTnpuWeUzy;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ViewTransition viewTransition = (ViewTransition) obj;
            if (viewTransition.m3240oBRSAaY() == i) {
                viewTransition.f3987jtfZsNJMlC.m2946zyhKqkFVOX(motionController);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m3249puWeUzyhK(ViewTransition viewTransition, View... viewArr) {
        int currentState = this.f4012zyhKqkFVOX.getCurrentState();
        if (viewTransition.f3991oBRSAaY == 2) {
            viewTransition.m3236ixm(this, this.f4012zyhKqkFVOX, currentState, null, viewArr);
            return;
        }
        if (currentState != -1) {
            ConstraintSet constraintSetM3046AaYbLdH = this.f4012zyhKqkFVOX.m3046AaYbLdH(currentState);
            if (constraintSetM3046AaYbLdH == null) {
                return;
            }
            viewTransition.m3236ixm(this, this.f4012zyhKqkFVOX, currentState, constraintSetM3046AaYbLdH, viewArr);
            return;
        }
        Log.w(this.f4010RSAaYb, "No support for ViewTransition within transition yet. Currently: " + this.f4012zyhKqkFVOX.toString());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m3250zyhKqkFVOX(ViewTransition.Animate animate) {
        if (this.f4014oBRSAaY == null) {
            this.f4014oBRSAaY = new ArrayList();
        }
        this.f4014oBRSAaY.add(animate);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m3251jtfZsNJMlC(MotionEvent motionEvent) {
        ViewTransitionController viewTransitionController = this;
        int currentState = viewTransitionController.f4012zyhKqkFVOX.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (viewTransitionController.f4011ixm == null) {
            viewTransitionController.f4011ixm = new HashSet();
            ArrayList arrayList = viewTransitionController.f4009EcrQTnpuWeUzy;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ViewTransition viewTransition = (ViewTransition) obj;
                int childCount = viewTransitionController.f4012zyhKqkFVOX.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewTransitionController.f4012zyhKqkFVOX.getChildAt(i2);
                    if (viewTransition.m3239qkFVOXoBRSAaY(childAt)) {
                        childAt.getId();
                        viewTransitionController.f4011ixm.add(childAt);
                    }
                }
            }
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList arrayList2 = viewTransitionController.f4014oBRSAaY;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            ArrayList arrayList3 = viewTransitionController.f4014oBRSAaY;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                ((ViewTransition.Animate) obj2).m3242RSAaYb(action, x, y);
            }
        }
        if (action == 0 || action == 1) {
            ConstraintSet constraintSetM3046AaYbLdH = viewTransitionController.f4012zyhKqkFVOX.m3046AaYbLdH(currentState);
            ArrayList arrayList4 = viewTransitionController.f4009EcrQTnpuWeUzy;
            int size3 = arrayList4.size();
            int i4 = 0;
            while (i4 < size3) {
                int i5 = i4 + 1;
                ViewTransition viewTransition2 = (ViewTransition) arrayList4.get(i4);
                if (viewTransition2.m3237puWeUzyhK(action)) {
                    for (View view : viewTransitionController.f4011ixm) {
                        if (viewTransition2.m3239qkFVOXoBRSAaY(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x, (int) y)) {
                                viewTransition2.m3236ixm(viewTransitionController, viewTransitionController.f4012zyhKqkFVOX, currentState, constraintSetM3046AaYbLdH, view);
                            }
                            viewTransitionController = this;
                        }
                    }
                }
                viewTransitionController = this;
                i4 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m3252qkFVOXoBRSAaY(int i, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4009EcrQTnpuWeUzy;
        int size = arrayList2.size();
        ViewTransition viewTransition = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ViewTransition viewTransition2 = (ViewTransition) obj;
            if (viewTransition2.m3240oBRSAaY() == i) {
                for (View view : viewArr) {
                    if (viewTransition2.m3234RSAaYb(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    m3249puWeUzyhK(viewTransition2, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                viewTransition = viewTransition2;
            }
        }
        if (viewTransition == null) {
            Log.e(this.f4010RSAaYb, " Could not find ViewTransition");
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m3253oBRSAaY(ViewTransition.Animate animate) {
        this.f4013jtfZsNJMlC.add(animate);
    }
}
