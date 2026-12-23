package androidx.constraintlayout.helper.widget;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.helper.widget.Carousel;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Carousel extends MotionHelper {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public float f3459vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public int f3460;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f3461xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f3462OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f3463zyhKq;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public int f3464LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public Runnable f3465SAaYbLdH;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f3466x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public Adapter f3467OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f3468YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public int f3469Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f3470sNJMlCixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public int f3471YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final ArrayList f3472YbLdHgw;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public int f3473MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f3474ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public MotionLayout f3475VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int f3476Cixm;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public float f3477Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public int f3478tfZsNJMlCixm;

    /* JADX INFO: renamed from: androidx.constraintlayout.helper.widget.Carousel$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ Carousel f3479hKqkFVOX;

        @Override // java.lang.Runnable
        public void run() {
            this.f3479hKqkFVOX.f3475VOXoBRSAaYb.setProgress(0.0f);
            this.f3479hKqkFVOX.m2883VOXoBRSAaYb();
            this.f3479hKqkFVOX.f3467OXoBRSAa.m2885zyhKqkFVOX(this.f3479hKqkFVOX.f3461xb13f1487);
            float velocity = this.f3479hKqkFVOX.f3475VOXoBRSAaYb.getVelocity();
            if (this.f3479hKqkFVOX.f3471YbLdHgwG != 2 || velocity <= this.f3479hKqkFVOX.f3459vIEcrQTnpuWeU || this.f3479hKqkFVOX.f3461xb13f1487 >= this.f3479hKqkFVOX.f3467OXoBRSAa.count() - 1) {
                return;
            }
            final float f = velocity * this.f3479hKqkFVOX.f3477Cixm;
            if (this.f3479hKqkFVOX.f3461xb13f1487 != 0 || this.f3479hKqkFVOX.f3462OXoBRS <= this.f3479hKqkFVOX.f3461xb13f1487) {
                if (this.f3479hKqkFVOX.f3461xb13f1487 != this.f3479hKqkFVOX.f3467OXoBRSAa.count() - 1 || this.f3479hKqkFVOX.f3462OXoBRS >= this.f3479hKqkFVOX.f3461xb13f1487) {
                    this.f3479hKqkFVOX.f3475VOXoBRSAaYb.post(new Runnable() { // from class: androidx.constraintlayout.helper.widget.Carousel.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass1.this.f3479hKqkFVOX.f3475VOXoBRSAaYb.m3049puWeUzyh(5, 1.0f, f);
                        }
                    });
                }
            }
        }
    }

    public interface Adapter {
        int count();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void m2884EcrQTnpuWeUzy(View view, int i);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void m2885zyhKqkFVOX(int i);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static /* synthetic */ void m2869lCixm(Carousel carousel) {
        carousel.f3475VOXoBRSAaYb.setTransitionDuration(carousel.f3469Cixm);
        if (carousel.f3460 < carousel.f3461xb13f1487) {
            carousel.f3475VOXoBRSAaYb.m3054zyhKq(carousel.f3466x6428a58a, carousel.f3469Cixm);
        } else {
            carousel.f3475VOXoBRSAaYb.m3054zyhKq(carousel.f3474ixm, carousel.f3469Cixm);
        }
    }

    public int getCount() {
        Adapter adapter = this.f3467OXoBRSAa;
        if (adapter != null) {
            return adapter.count();
        }
        return 0;
    }

    public int getCurrentIndex() {
        return this.f3461xb13f1487;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i = 0; i < this.f4150EcrQTnpuWeUz; i++) {
                int i2 = this.f4153hKqkFVOX[i];
                View viewM3303lCixm = motionLayout.m3303lCixm(i2);
                if (this.f3470sNJMlCixm == i2) {
                    this.f3464LdHgwGPDjtfZ = i;
                }
                this.f3472YbLdHgw.add(viewM3303lCixm);
            }
            this.f3475VOXoBRSAaYb = motionLayout;
            if (this.f3471YbLdHgwG == 2) {
                MotionScene.Transition transitionM3056xm = motionLayout.m3056xm(this.f3476Cixm);
                if (transitionM3056xm != null) {
                    transitionM3056xm.m3199LdHgwGPDjtfZsNJM(5);
                }
                MotionScene.Transition transitionM3056xm2 = this.f3475VOXoBRSAaYb.m3056xm(this.f3468YbLdHgwGPDjtfZsN);
                if (transitionM3056xm2 != null) {
                    transitionM3056xm2.m3199LdHgwGPDjtfZsNJM(5);
                }
            }
            m2883VOXoBRSAaYb();
        }
    }

    public void setAdapter(Adapter adapter) {
        this.f3467OXoBRSAa = adapter;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo2878RSAaYb(MotionLayout motionLayout, int i) {
        int i2 = this.f3461xb13f1487;
        this.f3462OXoBRS = i2;
        if (i == this.f3474ixm) {
            this.f3461xb13f1487 = i2 + 1;
        } else if (i == this.f3466x6428a58a) {
            this.f3461xb13f1487 = i2 - 1;
        }
        if (this.f3463zyhKq) {
            if (this.f3461xb13f1487 >= this.f3467OXoBRSAa.count()) {
                this.f3461xb13f1487 = 0;
            }
            if (this.f3461xb13f1487 < 0) {
                this.f3461xb13f1487 = this.f3467OXoBRSAa.count() - 1;
            }
        } else {
            if (this.f3461xb13f1487 >= this.f3467OXoBRSAa.count()) {
                this.f3461xb13f1487 = this.f3467OXoBRSAa.count() - 1;
            }
            if (this.f3461xb13f1487 < 0) {
                this.f3461xb13f1487 = 0;
            }
        }
        if (this.f3462OXoBRS != this.f3461xb13f1487) {
            this.f3475VOXoBRSAaYb.post(this.f3465SAaYbLdH);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final boolean m2879xb13f1487(int i, boolean z) {
        MotionLayout motionLayout;
        MotionScene.Transition transitionM3056xm;
        if (i == -1 || (motionLayout = this.f3475VOXoBRSAaYb) == null || (transitionM3056xm = motionLayout.m3056xm(i)) == null || z == transitionM3056xm.m3200AaYbLdHgwGPDjtfZ()) {
            return false;
        }
        transitionM3056xm.m3192VOXoBRSAa(z);
        return true;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean m2880zyhKq(View view, int i) {
        MotionLayout motionLayout = this.f3475VOXoBRSAaYb;
        if (motionLayout == null) {
            return false;
        }
        boolean zM2881sNJMlCixm = false;
        for (int i2 : motionLayout.getConstraintSetIds()) {
            zM2881sNJMlCixm |= m2881sNJMlCixm(i2, view, i);
        }
        return zM2881sNJMlCixm;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean m2881sNJMlCixm(int i, View view, int i2) {
        ConstraintSet.Constraint constraintM3352lCixm;
        ConstraintSet constraintSetM3046AaYbLdH = this.f3475VOXoBRSAaYb.m3046AaYbLdH(i);
        if (constraintSetM3046AaYbLdH == null || (constraintM3352lCixm = constraintSetM3046AaYbLdH.m3352lCixm(view.getId())) == null) {
            return false;
        }
        constraintM3352lCixm.f4291ixm.f4395ixm = 1;
        view.setVisibility(i2);
        return true;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo2882zyhKqkFVOX(MotionLayout motionLayout, int i, int i2, float f) {
        this.f3473MlCixm = i;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m2883VOXoBRSAaYb() {
        Adapter adapter = this.f3467OXoBRSAa;
        if (adapter == null || this.f3475VOXoBRSAaYb == null || adapter.count() == 0) {
            return;
        }
        int size = this.f3472YbLdHgw.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f3472YbLdHgw.get(i);
            int iCount = (this.f3461xb13f1487 + i) - this.f3464LdHgwGPDjtfZ;
            if (this.f3463zyhKq) {
                if (iCount < 0) {
                    int i2 = this.f3478tfZsNJMlCixm;
                    if (i2 != 4) {
                        m2880zyhKq(view, i2);
                    } else {
                        m2880zyhKq(view, 0);
                    }
                    if (iCount % this.f3467OXoBRSAa.count() == 0) {
                        this.f3467OXoBRSAa.m2884EcrQTnpuWeUzy(view, 0);
                    } else {
                        Adapter adapter2 = this.f3467OXoBRSAa;
                        adapter2.m2884EcrQTnpuWeUzy(view, adapter2.count() + (iCount % this.f3467OXoBRSAa.count()));
                    }
                } else if (iCount >= this.f3467OXoBRSAa.count()) {
                    if (iCount == this.f3467OXoBRSAa.count()) {
                        iCount = 0;
                    } else if (iCount > this.f3467OXoBRSAa.count()) {
                        iCount %= this.f3467OXoBRSAa.count();
                    }
                    int i3 = this.f3478tfZsNJMlCixm;
                    if (i3 != 4) {
                        m2880zyhKq(view, i3);
                    } else {
                        m2880zyhKq(view, 0);
                    }
                    this.f3467OXoBRSAa.m2884EcrQTnpuWeUzy(view, iCount);
                } else {
                    m2880zyhKq(view, 0);
                    this.f3467OXoBRSAa.m2884EcrQTnpuWeUzy(view, iCount);
                }
            } else if (iCount < 0) {
                m2880zyhKq(view, this.f3478tfZsNJMlCixm);
            } else if (iCount >= this.f3467OXoBRSAa.count()) {
                m2880zyhKq(view, this.f3478tfZsNJMlCixm);
            } else {
                m2880zyhKq(view, 0);
                this.f3467OXoBRSAa.m2884EcrQTnpuWeUzy(view, iCount);
            }
        }
        int i4 = this.f3460;
        if (i4 != -1 && i4 != this.f3461xb13f1487) {
            this.f3475VOXoBRSAaYb.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᑯî㣧QᔼøᝂTᾩn㔟Ìᰍp㑈uဎWᐮõ㺀e㶋U㣶È㱑É㐄ÚάzᶊûᎱy㢶Å㪋Ã㘔ÄὺïⳔÝጞhၡô㱴KὢÏ
                @Override // java.lang.Runnable
                public final void run() {
                    Carousel.m2869lCixm(this.f20831hKqkFVOX);
                }
            });
        } else if (i4 == this.f3461xb13f1487) {
            this.f3460 = -1;
        }
        if (this.f3468YbLdHgwGPDjtfZsN == -1 || this.f3476Cixm == -1) {
            Log.w("Carousel", "No backward or forward transitions defined for Carousel!");
            return;
        }
        if (this.f3463zyhKq) {
            return;
        }
        int iCount2 = this.f3467OXoBRSAa.count();
        if (this.f3461xb13f1487 == 0) {
            m2879xb13f1487(this.f3468YbLdHgwGPDjtfZsN, false);
        } else {
            m2879xb13f1487(this.f3468YbLdHgwGPDjtfZsN, true);
            this.f3475VOXoBRSAaYb.setTransition(this.f3468YbLdHgwGPDjtfZsN);
        }
        if (this.f3461xb13f1487 == iCount2 - 1) {
            m2879xb13f1487(this.f3476Cixm, false);
        } else {
            m2879xb13f1487(this.f3476Cixm, true);
            this.f3475VOXoBRSAaYb.setTransition(this.f3476Cixm);
        }
    }
}
