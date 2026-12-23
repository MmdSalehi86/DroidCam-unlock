package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.StateSet;
import com.applovin.shadow.okio.internal.Buffer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MotionScene {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public StateSet f3875EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f3876DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f3877RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f3878fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public MotionLayout.MotionTracker f3879EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public SparseIntArray f3880lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public float f3881DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f3882RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public MotionEvent f3883qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public float f3884ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Transition f3885ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public SparseArray f3886puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MotionLayout f3887zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f3888YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f3889zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Transition f3890jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ArrayList f3891qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final ViewTransitionController f3892OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f3893zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ArrayList f3894oBRSAaY;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int[] m3132DjtfZs() {
        int size = this.f3886puWeUzyhK.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.f3886puWeUzyhK.keyAt(i);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean m3133lCixm(int i) {
        int i2 = this.f3880lCixm.get(i);
        int size = this.f3880lCixm.size();
        while (i2 > 0) {
            if (i2 == i) {
                return true;
            }
            int i3 = size - 1;
            if (size < 0) {
                return true;
            }
            i2 = this.f3880lCixm.get(i2);
            size = i3;
        }
        return false;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m3134RSAaYb(MotionLayout motionLayout, int i) {
        ArrayList arrayList = this.f3894oBRSAaY;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Transition transition = (Transition) obj;
            if (transition.f3904qkFVOXoB.size() > 0) {
                ArrayList arrayList2 = transition.f3904qkFVOXoB;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    ((Transition.TransitionOnClick) obj2).m3206ixm(motionLayout);
                }
            }
        }
        ArrayList arrayList3 = this.f3891qkFVOXoBRSAaY;
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            Transition transition2 = (Transition) obj3;
            if (transition2.f3904qkFVOXoB.size() > 0) {
                ArrayList arrayList4 = transition2.f3904qkFVOXoB;
                int size4 = arrayList4.size();
                int i5 = 0;
                while (i5 < size4) {
                    Object obj4 = arrayList4.get(i5);
                    i5++;
                    ((Transition.TransitionOnClick) obj4).m3206ixm(motionLayout);
                }
            }
        }
        ArrayList arrayList5 = this.f3894oBRSAaY;
        int size5 = arrayList5.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj5 = arrayList5.get(i6);
            i6++;
            Transition transition3 = (Transition) obj5;
            if (transition3.f3904qkFVOXoB.size() > 0) {
                ArrayList arrayList6 = transition3.f3904qkFVOXoB;
                int size6 = arrayList6.size();
                int i7 = 0;
                while (i7 < size6) {
                    Object obj6 = arrayList6.get(i7);
                    i7++;
                    ((Transition.TransitionOnClick) obj6).m3207zyhKqkFVOX(motionLayout, i, transition3);
                }
            }
        }
        ArrayList arrayList7 = this.f3891qkFVOXoBRSAaY;
        int size7 = arrayList7.size();
        int i8 = 0;
        while (i8 < size7) {
            Object obj7 = arrayList7.get(i8);
            i8++;
            Transition transition4 = (Transition) obj7;
            if (transition4.f3904qkFVOXoB.size() > 0) {
                ArrayList arrayList8 = transition4.f3904qkFVOXoB;
                int size8 = arrayList8.size();
                int i9 = 0;
                while (i9 < size8) {
                    Object obj8 = arrayList8.get(i9);
                    i9++;
                    ((Transition.TransitionOnClick) obj8).m3207zyhKqkFVOX(motionLayout, i, transition4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ConstraintSet m3135fZsNJMl(int i) {
        return m3161YbLdHgwGPDjtfZsN(i, -1, -1);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void m3136xb13f1487(boolean z) {
        this.f3893zyhKqkFVOX = z;
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return;
        }
        this.f3885ixm.f3898DjtfZs.m3214lCixm(this.f3893zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public Interpolator m3137EcrQTnpuWeU() {
        int i = this.f3885ixm.f3914oBRSAaY;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(this.f3887zyhKqkFVOX.getContext(), this.f3885ixm.f3911qkFVOXoBRSAaY);
        }
        if (i == -1) {
            final Easing easingM2434ixm = Easing.m2434ixm(this.f3885ixm.f3910jtfZsNJMlC);
            return new Interpolator() { // from class: androidx.constraintlayout.motion.widget.MotionScene.1
                @Override // android.animation.TimeInterpolator
                public float getInterpolation(float f) {
                    return (float) easingM2434ixm.mo2436zyhKqkFVOX(f);
                }
            };
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i == 5) {
            return new OvershootInterpolator();
        }
        if (i != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m3138OXoBRS(int i) {
        Transition transition = this.f3885ixm;
        if (transition != null) {
            transition.m3198EcrQTnpuWeUz(i);
        } else {
            this.f3888YbLdHgwGPDjtfZsN = i;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int m3139lCixm() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return 0;
        }
        return this.f3885ixm.f3898DjtfZs.m3208EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m3140zyhKq() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return;
        }
        this.f3885ixm.f3898DjtfZs.m3225AaYbLdHgwGPDjtfZ();
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m3141EcrQTnpuWeU(float f, float f2) {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return;
        }
        this.f3885ixm.f3898DjtfZs.m3229OXoBRSAaYbL(f, f2);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public float m3142VOXoBRSAa() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return 0.0f;
        }
        return this.f3885ixm.f3898DjtfZs.m3218qkFVOXoB();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public float m3143RSAaY() {
        Transition transition = this.f3885ixm;
        if (transition != null) {
            return transition.f3902lCixm;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m3144XoBRSAaYbLdHgw(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        MotionLayout.MotionTracker motionTracker;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.f3879EcrQTnpuWeU == null) {
            this.f3879EcrQTnpuWeU = this.f3887zyhKqkFVOX.m3055HgwGPDjtf();
        }
        this.f3879EcrQTnpuWeU.mo3096EcrQTnpuWeUzy(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            boolean z = false;
            if (action == 0) {
                this.f3881DjtfZsNJMl = motionEvent.getRawX();
                this.f3884ixm = motionEvent.getRawY();
                this.f3883qkFVOXoB = motionEvent;
                this.f3889zyhKq = false;
                if (this.f3885ixm.f3898DjtfZs != null) {
                    RectF rectFM3210RSAaYb = this.f3885ixm.f3898DjtfZs.m3210RSAaYb(this.f3887zyhKqkFVOX, rectF);
                    if (rectFM3210RSAaYb != null && !rectFM3210RSAaYb.contains(this.f3883qkFVOXoB.getX(), this.f3883qkFVOXoB.getY())) {
                        this.f3883qkFVOXoB = null;
                        this.f3889zyhKq = true;
                        return;
                    }
                    RectF rectFM3224zyhKq = this.f3885ixm.f3898DjtfZs.m3224zyhKq(this.f3887zyhKqkFVOX, rectF);
                    if (rectFM3224zyhKq == null || rectFM3224zyhKq.contains(this.f3883qkFVOXoB.getX(), this.f3883qkFVOXoB.getY())) {
                        this.f3882RSAaYbLdHgwGP = false;
                    } else {
                        this.f3882RSAaYbLdHgwGP = true;
                    }
                    this.f3885ixm.f3898DjtfZs.m3219ixm(this.f3881DjtfZsNJMl, this.f3884ixm);
                    return;
                }
                return;
            }
            if (action == 2 && !this.f3889zyhKq) {
                float rawY = motionEvent.getRawY() - this.f3884ixm;
                float rawX = motionEvent.getRawX() - this.f3881DjtfZsNJMl;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.f3883qkFVOXoB) == null) {
                    return;
                }
                Transition transitionM3167qkFVOXoBRSAaY = m3167qkFVOXoBRSAaY(i, rawX, rawY, motionEvent2);
                if (transitionM3167qkFVOXoBRSAaY != null) {
                    motionLayout.setTransition(transitionM3167qkFVOXoBRSAaY);
                    RectF rectFM3224zyhKq2 = this.f3885ixm.f3898DjtfZs.m3224zyhKq(this.f3887zyhKqkFVOX, rectF);
                    if (rectFM3224zyhKq2 != null && !rectFM3224zyhKq2.contains(this.f3883qkFVOXoB.getX(), this.f3883qkFVOXoB.getY())) {
                        z = true;
                    }
                    this.f3882RSAaYbLdHgwGP = z;
                    this.f3885ixm.f3898DjtfZs.m3215sNJMlCixm(this.f3881DjtfZsNJMl, this.f3884ixm);
                }
            }
        }
        if (this.f3889zyhKq) {
            return;
        }
        Transition transition = this.f3885ixm;
        if (transition != null && transition.f3898DjtfZs != null && !this.f3882RSAaYbLdHgwGP) {
            this.f3885ixm.f3898DjtfZs.m3212EcrQTnpuWeU(motionEvent, this.f3879EcrQTnpuWeU, i, this);
        }
        this.f3881DjtfZsNJMl = motionEvent.getRawX();
        this.f3884ixm = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (motionTracker = this.f3879EcrQTnpuWeU) == null) {
            return;
        }
        motionTracker.mo3099zyhKqkFVOX();
        this.f3879EcrQTnpuWeU = null;
        int i2 = motionLayout.f3763Cixm;
        if (i2 != -1) {
            m3165jtfZsNJMlC(motionLayout, i2);
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public List m3145zyhKqkFVO(int i) {
        int iM3166xm = m3166xm(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f3894oBRSAaY;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            Transition transition = (Transition) obj;
            if (transition.f3899RSAaYb == iM3166xm || transition.f3905ixm == iM3166xm) {
                arrayList.add(transition);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public float m3146lCixm(float f, float f2) {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return 0.0f;
        }
        return this.f3885ixm.f3898DjtfZs.m3221puWeUzyhK(f, f2);
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m3147eUzyhK(int i, MotionLayout motionLayout) {
        ConstraintSet constraintSet = (ConstraintSet) this.f3886puWeUzyhK.get(i);
        constraintSet.f4283EcrQTnpuWeUzy = constraintSet.f4286zyhKqkFVOX;
        int i2 = this.f3880lCixm.get(i);
        if (i2 > 0) {
            m3147eUzyhK(i2, motionLayout);
            ConstraintSet constraintSet2 = (ConstraintSet) this.f3886puWeUzyhK.get(i2);
            if (constraintSet2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + Debug.m2923ixm(this.f3887zyhKqkFVOX.getContext(), i2));
                return;
            }
            constraintSet.f4283EcrQTnpuWeUzy += "/" + constraintSet2.f4283EcrQTnpuWeUzy;
            constraintSet.m3351XoBRSAaYbLdHgw(constraintSet2);
        } else {
            constraintSet.f4283EcrQTnpuWeUzy += "  layout";
            constraintSet.m3358Cixm(motionLayout);
        }
        constraintSet.m3361puWeUzyhK(constraintSet);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean m3148ZsNJMlCixm() {
        return this.f3879EcrQTnpuWeU != null;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int m3149sNJMlCixm() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return 0;
        }
        return this.f3885ixm.f3898DjtfZs.m3213lCixm();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public float m3150DjtfZsNJMl() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return 0.0f;
        }
        return this.f3885ixm.f3898DjtfZs.m3226jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m3151OXoBRSAa(MotionLayout motionLayout) {
        for (int i = 0; i < this.f3886puWeUzyhK.size(); i++) {
            int iKeyAt = this.f3886puWeUzyhK.keyAt(i);
            if (m3133lCixm(iKeyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            m3147eUzyhK(iKeyAt, motionLayout);
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean m3152YbLdHgwGPDjtfZsN() {
        ArrayList arrayList = this.f3894oBRSAaY;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((Transition) obj).f3898DjtfZs != null) {
                return true;
            }
        }
        Transition transition = this.f3885ixm;
        return (transition == null || transition.f3898DjtfZs == null) ? false : true;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int m3153RSAaYbLdHgwGP() {
        Transition transition = this.f3885ixm;
        if (transition == null) {
            return -1;
        }
        return transition.f3905ixm;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ArrayList m3154qkFVOXoB() {
        return this.f3894oBRSAaY;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m3155sNJMlCixm(Transition transition) {
        this.f3885ixm = transition;
        if (transition == null || transition.f3898DjtfZs == null) {
            return;
        }
        this.f3885ixm.f3898DjtfZs.m3214lCixm(this.f3893zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m3156Cixm(float f, float f2) {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return;
        }
        this.f3885ixm.f3898DjtfZs.m3216DjtfZsNJMl(f, f2);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m3157ixm() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return false;
        }
        return this.f3885ixm.f3898DjtfZs.m3228qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float m3158EcrQTnpuWeUz() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return 0.0f;
        }
        return this.f3885ixm.f3898DjtfZs.m3209DjtfZs();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void m3159YbLdHgw(int i, ConstraintSet constraintSet) {
        this.f3886puWeUzyhK.put(i, constraintSet);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int m3160puWeUzyhK() {
        Transition transition = this.f3885ixm;
        if (transition != null) {
            return transition.f3901EcrQTnpuWeU;
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ConstraintSet m3161YbLdHgwGPDjtfZsN(int i, int i2, int i3) {
        int iM3400EcrQTnpuWeUzy;
        if (this.f3878fZsNJMl) {
            System.out.println("id " + i);
            System.out.println("size " + this.f3886puWeUzyhK.size());
        }
        StateSet stateSet = this.f3875EcrQTnpuWeUzy;
        if (stateSet != null && (iM3400EcrQTnpuWeUzy = stateSet.m3400EcrQTnpuWeUzy(i, i2, i3)) != -1) {
            i = iM3400EcrQTnpuWeUzy;
        }
        if (this.f3886puWeUzyhK.get(i) != null) {
            return (ConstraintSet) this.f3886puWeUzyhK.get(i);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + Debug.m2923ixm(this.f3887zyhKqkFVOX.getContext(), i) + " In MotionScene");
        SparseArray sparseArray = this.f3886puWeUzyhK;
        return (ConstraintSet) sparseArray.get(sparseArray.keyAt(0));
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int m3162LdHgwGPDjtfZsNJM() {
        Transition transition = this.f3885ixm;
        if (transition == null) {
            return -1;
        }
        return transition.f3899RSAaYb;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int m3163zyhKq() {
        Transition transition = this.f3885ixm;
        return transition != null ? transition.f3906puWeUzyhK : this.f3888YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public float m3164AaYbLdHgwGPDjtfZ() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return 0.0f;
        }
        return this.f3885ixm.f3898DjtfZs.m3211fZsNJMl();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m3165jtfZsNJMlC(MotionLayout motionLayout, int i) {
        Transition transition;
        if (m3148ZsNJMlCixm() || this.f3877RSAaYb) {
            return false;
        }
        ArrayList arrayList = this.f3894oBRSAaY;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Transition transition2 = (Transition) obj;
            if (transition2.f3909zyhKq != 0 && ((transition = this.f3885ixm) != transition2 || !transition.m3204hKqkFVOX(2))) {
                if (i == transition2.f3899RSAaYb && (transition2.f3909zyhKq == 4 || transition2.f3909zyhKq == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(transition2);
                    if (transition2.f3909zyhKq == 4) {
                        motionLayout.m3047fZsNJMlCix();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.m3051kFVOXoBRSAaY(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                        motionLayout.m3070oBRSAaYbLdHgwGPD();
                    }
                    return true;
                }
                if (i == transition2.f3905ixm && (transition2.f3909zyhKq == 3 || transition2.f3909zyhKq == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(transition2);
                    if (transition2.f3909zyhKq == 3) {
                        motionLayout.m3059EcrQTnpuWeUzyhK();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.m3051kFVOXoBRSAaY(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                        motionLayout.m3070oBRSAaYbLdHgwGPD();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final int m3166xm(int i) {
        int iM3400EcrQTnpuWeUzy;
        StateSet stateSet = this.f3875EcrQTnpuWeUzy;
        return (stateSet == null || (iM3400EcrQTnpuWeUzy = stateSet.m3400EcrQTnpuWeUzy(i, -1, -1)) == -1) ? i : iM3400EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Transition m3167qkFVOXoBRSAaY(int i, float f, float f2, MotionEvent motionEvent) {
        if (i == -1) {
            return this.f3885ixm;
        }
        List<Transition> listM3145zyhKqkFVO = m3145zyhKqkFVO(i);
        RectF rectF = new RectF();
        float f3 = 0.0f;
        Transition transition = null;
        for (Transition transition2 : listM3145zyhKqkFVO) {
            if (!transition2.f3903RSAaYbLdHgwGP && transition2.f3898DjtfZs != null) {
                transition2.f3898DjtfZs.m3214lCixm(this.f3893zyhKqkFVOX);
                RectF rectFM3224zyhKq = transition2.f3898DjtfZs.m3224zyhKq(this.f3887zyhKqkFVOX, rectF);
                if (rectFM3224zyhKq == null || motionEvent == null || rectFM3224zyhKq.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF rectFM3210RSAaYb = transition2.f3898DjtfZs.m3210RSAaYb(this.f3887zyhKqkFVOX, rectF);
                    if (rectFM3210RSAaYb == null || motionEvent == null || rectFM3210RSAaYb.contains(motionEvent.getX(), motionEvent.getY())) {
                        float fM3222zyhKqkFVOX = transition2.f3898DjtfZs.m3222zyhKqkFVOX(f, f2);
                        if (transition2.f3898DjtfZs.f3940DjtfZs && motionEvent != null) {
                            float x = motionEvent.getX() - transition2.f3898DjtfZs.f3945lCixm;
                            float y = motionEvent.getY() - transition2.f3898DjtfZs.f3943fZsNJMl;
                            fM3222zyhKqkFVOX = ((float) (Math.atan2(f2 + y, f + x) - Math.atan2(x, y))) * 10.0f;
                        }
                        float f4 = fM3222zyhKqkFVOX * (transition2.f3905ixm == i ? -1.0f : 1.1f);
                        if (f4 > f3) {
                            transition = transition2;
                            f3 = f4;
                        }
                    }
                }
            }
        }
        return transition;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public float m3168OXoBRSAaYbL() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return 0.0f;
        }
        return this.f3885ixm.f3898DjtfZs.m3231oBRSAaY();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m3169zyhKqkFVOX(MotionController motionController) {
        Transition transition = this.f3885ixm;
        int i = 0;
        if (transition != null) {
            ArrayList arrayList = transition.f3908YbLdHgwGPDjtfZsN;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((KeyFrames) obj).m2943EcrQTnpuWeUzy(motionController);
            }
            return;
        }
        Transition transition2 = this.f3890jtfZsNJMlC;
        if (transition2 != null) {
            ArrayList arrayList2 = transition2.f3908YbLdHgwGPDjtfZsN;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((KeyFrames) obj2).m2943EcrQTnpuWeUzy(motionController);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m3170oBRSAaY(int i, MotionController motionController) {
        return this.f3892OXoBRSAaYbL.m3248ixm(i, motionController);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0037  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0075 A[SYNTHETIC] */
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public void m3171VOXoBRSAaYb(int i, int i2) {
        int iM3400EcrQTnpuWeUzy;
        int iM3400EcrQTnpuWeUzy2;
        Transition transition;
        ArrayList arrayList;
        int size;
        int i3;
        int i4;
        Transition transition2;
        ArrayList arrayList2;
        int size2;
        Transition transition3;
        Transition transition4;
        Transition transition5;
        StateSet stateSet = this.f3875EcrQTnpuWeUzy;
        if (stateSet != null) {
            iM3400EcrQTnpuWeUzy = stateSet.m3400EcrQTnpuWeUzy(i, -1, -1);
            if (iM3400EcrQTnpuWeUzy == -1) {
                iM3400EcrQTnpuWeUzy = i;
            }
            iM3400EcrQTnpuWeUzy2 = this.f3875EcrQTnpuWeUzy.m3400EcrQTnpuWeUzy(i2, -1, -1);
            if (iM3400EcrQTnpuWeUzy2 == -1) {
            }
            transition = this.f3885ixm;
            if (transition == null && transition.f3905ixm == i2 && this.f3885ixm.f3899RSAaYb == i) {
                return;
            }
            arrayList = this.f3894oBRSAaY;
            size = arrayList.size();
            i3 = 0;
            i4 = 0;
            while (true) {
                if (i4 < size) {
                    transition2 = this.f3890jtfZsNJMlC;
                    arrayList2 = this.f3891qkFVOXoBRSAaY;
                    size2 = arrayList2.size();
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        transition4 = (Transition) obj;
                        if (transition4.f3905ixm == i2) {
                            transition2 = transition4;
                        }
                    }
                    transition3 = new Transition(this, transition2);
                    transition3.f3899RSAaYb = iM3400EcrQTnpuWeUzy;
                    transition3.f3905ixm = iM3400EcrQTnpuWeUzy2;
                    if (iM3400EcrQTnpuWeUzy != -1) {
                        this.f3894oBRSAaY.add(transition3);
                    }
                    this.f3885ixm = transition3;
                    return;
                }
                Object obj2 = arrayList.get(i4);
                i4++;
                transition5 = (Transition) obj2;
                if ((transition5.f3905ixm != iM3400EcrQTnpuWeUzy2 && transition5.f3899RSAaYb == iM3400EcrQTnpuWeUzy) || (transition5.f3905ixm == i2 && transition5.f3899RSAaYb == i)) {
                    break;
                }
            }
            this.f3885ixm = transition5;
            if (transition5 != null || transition5.f3898DjtfZs == null) {
            }
            this.f3885ixm.f3898DjtfZs.m3214lCixm(this.f3893zyhKqkFVOX);
            return;
        }
        iM3400EcrQTnpuWeUzy = i;
        iM3400EcrQTnpuWeUzy2 = i2;
        transition = this.f3885ixm;
        if (transition == null) {
        }
        arrayList = this.f3894oBRSAaY;
        size = arrayList.size();
        i3 = 0;
        i4 = 0;
        while (true) {
            if (i4 < size) {
                transition2 = this.f3890jtfZsNJMlC;
                arrayList2 = this.f3891qkFVOXoBRSAaY;
                size2 = arrayList2.size();
                while (i3 < size2) {
                    Object obj3 = arrayList2.get(i3);
                    i3++;
                    transition4 = (Transition) obj3;
                    if (transition4.f3905ixm == i2) {
                        transition2 = transition4;
                    }
                }
                transition3 = new Transition(this, transition2);
                transition3.f3899RSAaYb = iM3400EcrQTnpuWeUzy;
                transition3.f3905ixm = iM3400EcrQTnpuWeUzy2;
                if (iM3400EcrQTnpuWeUzy != -1) {
                    this.f3894oBRSAaY.add(transition3);
                }
                this.f3885ixm = transition3;
                return;
            }
            Object obj4 = arrayList.get(i4);
            i4++;
            transition5 = (Transition) obj4;
            if (transition5.f3905ixm != iM3400EcrQTnpuWeUzy2) {
            }
        }
        this.f3885ixm = transition5;
        if (transition5 != null) {
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void m3172Cixm(int i, View... viewArr) {
        this.f3892OXoBRSAaYbL.m3252qkFVOXoBRSAaY(i, viewArr);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Transition m3173jtfZsNJMlC(int i) {
        ArrayList arrayList = this.f3894oBRSAaY;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Transition transition = (Transition) obj;
            if (transition.f3907zyhKqkFVOX == i) {
                return transition;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public float m3174hKqkFVOX() {
        Transition transition = this.f3885ixm;
        if (transition == null || transition.f3898DjtfZs == null) {
            return 0.0f;
        }
        return this.f3885ixm.f3898DjtfZs.m3223YbLdHgwGPDjtfZsN();
    }

    public static class Transition {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f3897EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public TouchResponse f3898DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f3899RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final MotionScene f3900fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f3901EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public float f3902lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean f3903RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public ArrayList f3904qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f3905ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f3906puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f3907zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public ArrayList f3908YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f3909zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public String f3910jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f3911qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f3912OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f3913zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f3914oBRSAaY;

        public static class TransitionOnClick implements View.OnClickListener {

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public int f3915VOXoBRSAa;

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public int f3916EcrQTnpuWeUz;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final Transition f3917hKqkFVOX;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.f3917hKqkFVOX.f3900fZsNJMl.f3887zyhKqkFVOX;
                if (motionLayout.m3062sNJMlC()) {
                    if (this.f3917hKqkFVOX.f3899RSAaYb == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.m3073x9b5a29ab(this.f3917hKqkFVOX.f3905ixm);
                            return;
                        }
                        Transition transition = new Transition(this.f3917hKqkFVOX.f3900fZsNJMl, this.f3917hKqkFVOX);
                        transition.f3899RSAaYb = currentState;
                        transition.f3905ixm = this.f3917hKqkFVOX.f3905ixm;
                        motionLayout.setTransition(transition);
                        motionLayout.m3047fZsNJMlCix();
                        return;
                    }
                    Transition transition2 = this.f3917hKqkFVOX.f3900fZsNJMl.f3885ixm;
                    int i = this.f3915VOXoBRSAa;
                    boolean z = false;
                    boolean z2 = ((i & 1) == 0 && (i & 256) == 0) ? false : true;
                    boolean z3 = ((i & 16) == 0 && (i & Buffer.SEGMENTING_THRESHOLD) == 0) ? false : true;
                    if (z2 && z3) {
                        Transition transition3 = this.f3917hKqkFVOX.f3900fZsNJMl.f3885ixm;
                        Transition transition4 = this.f3917hKqkFVOX;
                        if (transition3 != transition4) {
                            motionLayout.setTransition(transition4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z3 = false;
                            z = z2;
                        }
                    } else {
                        z = z2;
                    }
                    if (m3205EcrQTnpuWeUzy(transition2, motionLayout)) {
                        if (z && (this.f3915VOXoBRSAa & 1) != 0) {
                            motionLayout.setTransition(this.f3917hKqkFVOX);
                            motionLayout.m3047fZsNJMlCix();
                            return;
                        }
                        if (z3 && (this.f3915VOXoBRSAa & 16) != 0) {
                            motionLayout.setTransition(this.f3917hKqkFVOX);
                            motionLayout.m3059EcrQTnpuWeUzyhK();
                        } else if (z && (this.f3915VOXoBRSAa & 256) != 0) {
                            motionLayout.setTransition(this.f3917hKqkFVOX);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z3 || (this.f3915VOXoBRSAa & Buffer.SEGMENTING_THRESHOLD) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.f3917hKqkFVOX);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public boolean m3205EcrQTnpuWeUzy(Transition transition, MotionLayout motionLayout) {
                Transition transition2 = this.f3917hKqkFVOX;
                if (transition2 == transition) {
                    return true;
                }
                int i = transition2.f3905ixm;
                int i2 = this.f3917hKqkFVOX.f3899RSAaYb;
                if (i2 == -1) {
                    return motionLayout.f3763Cixm != i;
                }
                int i3 = motionLayout.f3763Cixm;
                return i3 == i2 || i3 == i;
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public void m3206ixm(MotionLayout motionLayout) {
                int i = this.f3916EcrQTnpuWeUz;
                if (i == -1) {
                    return;
                }
                View viewFindViewById = motionLayout.findViewById(i);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.f3916EcrQTnpuWeUz);
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public void m3207zyhKqkFVOX(MotionLayout motionLayout, int i, Transition transition) {
                int i2 = this.f3916EcrQTnpuWeUz;
                View viewFindViewById = motionLayout;
                if (i2 != -1) {
                    viewFindViewById = motionLayout.findViewById(i2);
                }
                if (viewFindViewById == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.f3916EcrQTnpuWeUz);
                    return;
                }
                int i3 = transition.f3899RSAaYb;
                int i4 = transition.f3905ixm;
                if (i3 == -1) {
                    viewFindViewById.setOnClickListener(this);
                    return;
                }
                int i5 = this.f3915VOXoBRSAa;
                boolean z = false;
                boolean z2 = ((i5 & 1) != 0 && i == i3) | ((i5 & 1) != 0 && i == i3) | ((i5 & 256) != 0 && i == i3) | ((i5 & 16) != 0 && i == i4);
                if ((i5 & Buffer.SEGMENTING_THRESHOLD) != 0 && i == i4) {
                    z = true;
                }
                if (z2 || z) {
                    viewFindViewById.setOnClickListener(this);
                }
            }
        }

        public Transition(MotionScene motionScene, Transition transition) {
            this.f3907zyhKqkFVOX = -1;
            this.f3897EcrQTnpuWeUzy = false;
            this.f3905ixm = -1;
            this.f3899RSAaYb = -1;
            this.f3914oBRSAaY = 0;
            this.f3910jtfZsNJMlC = null;
            this.f3911qkFVOXoBRSAaY = -1;
            this.f3906puWeUzyhK = Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE;
            this.f3902lCixm = 0.0f;
            this.f3908YbLdHgwGPDjtfZsN = new ArrayList();
            this.f3898DjtfZs = null;
            this.f3904qkFVOXoB = new ArrayList();
            this.f3909zyhKq = 0;
            this.f3903RSAaYbLdHgwGP = false;
            this.f3901EcrQTnpuWeU = -1;
            this.f3913zyhKqkFVOX = 0;
            this.f3912OXoBRSAaYbL = 0;
            this.f3900fZsNJMl = motionScene;
            this.f3906puWeUzyhK = motionScene.f3888YbLdHgwGPDjtfZsN;
            if (transition != null) {
                this.f3901EcrQTnpuWeU = transition.f3901EcrQTnpuWeU;
                this.f3914oBRSAaY = transition.f3914oBRSAaY;
                this.f3910jtfZsNJMlC = transition.f3910jtfZsNJMlC;
                this.f3911qkFVOXoBRSAaY = transition.f3911qkFVOXoBRSAaY;
                this.f3906puWeUzyhK = transition.f3906puWeUzyhK;
                this.f3908YbLdHgwGPDjtfZsN = transition.f3908YbLdHgwGPDjtfZsN;
                this.f3902lCixm = transition.f3902lCixm;
                this.f3913zyhKqkFVOX = transition.f3913zyhKqkFVOX;
            }
        }

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public void m3192VOXoBRSAa(boolean z) {
            this.f3903RSAaYbLdHgwGP = !z;
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public void m3193RSAaY(int i, String str, int i2) {
            this.f3914oBRSAaY = i;
            this.f3910jtfZsNJMlC = str;
            this.f3911qkFVOXoBRSAaY = i2;
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public int m3194lCixm() {
            return this.f3913zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public TouchResponse m3195sNJMlCixm() {
            return this.f3898DjtfZs;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public int m3196DjtfZsNJMl() {
            return this.f3909zyhKq;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public int m3197ixm() {
            return this.f3905ixm;
        }

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public void m3198EcrQTnpuWeUz(int i) {
            this.f3906puWeUzyhK = Math.max(i, 8);
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public void m3199LdHgwGPDjtfZsNJM(int i) {
            TouchResponse touchResponseM3195sNJMlCixm = m3195sNJMlCixm();
            if (touchResponseM3195sNJMlCixm != null) {
                touchResponseM3195sNJMlCixm.m3227xm(i);
            }
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public boolean m3200AaYbLdHgwGPDjtfZ() {
            return !this.f3903RSAaYbLdHgwGP;
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public int m3201xm() {
            return this.f3899RSAaYb;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public void m3202OXoBRSAaYbL(KeyFrames keyFrames) {
            this.f3908YbLdHgwGPDjtfZsN.add(keyFrames);
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public void m3203jtfZsNJMlC(int i) {
            this.f3901EcrQTnpuWeU = i;
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public boolean m3204hKqkFVOX(int i) {
            return (i & this.f3912OXoBRSAaYbL) != 0;
        }

        public Transition(int i, MotionScene motionScene, int i2, int i3) {
            this.f3907zyhKqkFVOX = -1;
            this.f3897EcrQTnpuWeUzy = false;
            this.f3905ixm = -1;
            this.f3899RSAaYb = -1;
            this.f3914oBRSAaY = 0;
            this.f3910jtfZsNJMlC = null;
            this.f3911qkFVOXoBRSAaY = -1;
            this.f3906puWeUzyhK = Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE;
            this.f3902lCixm = 0.0f;
            this.f3908YbLdHgwGPDjtfZsN = new ArrayList();
            this.f3898DjtfZs = null;
            this.f3904qkFVOXoB = new ArrayList();
            this.f3909zyhKq = 0;
            this.f3903RSAaYbLdHgwGP = false;
            this.f3901EcrQTnpuWeU = -1;
            this.f3913zyhKqkFVOX = 0;
            this.f3912OXoBRSAaYbL = 0;
            this.f3907zyhKqkFVOX = i;
            this.f3900fZsNJMl = motionScene;
            this.f3899RSAaYb = i2;
            this.f3905ixm = i3;
            this.f3906puWeUzyhK = motionScene.f3888YbLdHgwGPDjtfZsN;
            this.f3913zyhKqkFVOX = motionScene.f3876DjtfZs;
        }
    }
}
