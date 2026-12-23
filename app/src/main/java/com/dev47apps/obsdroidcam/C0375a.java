package com.dev47apps.obsdroidcam;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.textfield.TextInputLayout;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0375a {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f18344EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Animator f18345DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final TimeInterpolator f18346RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f18347fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public CharSequence f18348EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public LinearLayout f18349lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public ColorStateList f18350VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Typeface f18351RSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f18352lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public CharSequence f18353sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public CharSequence f18354DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f18355RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final float f18356qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f18357ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f18358ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f18359EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final TextInputLayout f18360puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f18361zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public FrameLayout f18362YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f18363zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean f18364AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final TimeInterpolator f18365jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public ColorStateList f18366xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Context f18367qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public TextView f18368OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f18369zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final TimeInterpolator f18370oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public TextView f18371hKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.a$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends View.AccessibilityDelegate {
        public EcrQTnpuWeUzy() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = C0375a.this.f18360puWeUzyhK.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.a$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ TextView f18373EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final /* synthetic */ TextView f18374RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final /* synthetic */ int f18375ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ int f18376zyhKqkFVOX;

        public zyhKqkFVOX(int i, TextView textView, int i2, TextView textView2) {
            this.f18376zyhKqkFVOX = i;
            this.f18373EcrQTnpuWeUzy = textView;
            this.f18375ixm = i2;
            this.f18374RSAaYb = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C0375a.this.f18363zyhKq = this.f18376zyhKqkFVOX;
            C0375a.this.f18345DjtfZs = null;
            TextView textView = this.f18373EcrQTnpuWeUzy;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f18375ixm == 1 && C0375a.this.f18368OXoBRSAaYbL != null) {
                    C0375a.this.f18368OXoBRSAaYbL.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f18374RSAaYb;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f18374RSAaYb.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f18374RSAaYb;
            if (textView != null) {
                textView.setVisibility(0);
                this.f18374RSAaYb.setAlpha(0.0f);
            }
        }
    }

    public C0375a(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f18367qkFVOXoBRSAaY = context;
        this.f18360puWeUzyhK = textInputLayout;
        this.f18356qkFVOXoB = context.getResources().getDimensionPixelSize(AbstractC0934me.design_textinput_caption_translate_y);
        int i = AbstractC0844ke.motionDurationShort4;
        this.f18361zyhKqkFVOX = F8.m17442jtfZsNJMlC(context, i, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE);
        this.f18344EcrQTnpuWeUzy = F8.m17442jtfZsNJMlC(context, AbstractC0844ke.motionDurationMedium4, 167);
        this.f18358ixm = F8.m17442jtfZsNJMlC(context, i, 167);
        int i2 = AbstractC0844ke.motionEasingEmphasizedDecelerateInterpolator;
        this.f18346RSAaYb = F8.m17443qkFVOXoBRSAaY(context, i2, AbstractC2237xd714511d.f22986RSAaYb);
        TimeInterpolator timeInterpolator = AbstractC2237xd714511d.f22988zyhKqkFVOX;
        this.f18370oBRSAaY = F8.m17443qkFVOXoBRSAaY(context, i2, timeInterpolator);
        this.f18365jtfZsNJMlC = F8.m17443qkFVOXoBRSAaY(context, AbstractC0844ke.motionEasingLinearInterpolator, timeInterpolator);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m19562DjtfZs() {
        return m19602hKqkFVOX(this.f18355RSAaYbLdHgwGP);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void m19563lCixm(CharSequence charSequence) {
        this.f18354DjtfZsNJMl = charSequence;
        TextView textView = this.f18368OXoBRSAaYbL;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ObjectAnimator m19564fZsNJMl(TextView textView, boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z ? this.f18344EcrQTnpuWeUzy : this.f18358ixm);
        objectAnimatorOfFloat.setInterpolator(z ? this.f18370oBRSAaY : this.f18365jtfZsNJMlC);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m19565xb13f1487(ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public CharSequence m19566EcrQTnpuWeU() {
        return this.f18348EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m19567OXoBRS(Typeface typeface) {
        if (typeface != this.f18351RSAaY) {
            this.f18351RSAaY = typeface;
            m19588YbLdHgw(this.f18368OXoBRSAaYbL, typeface);
            m19588YbLdHgw(this.f18371hKqkFVOX, typeface);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m19568lCixm(List list, boolean z, TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            ObjectAnimator objectAnimatorM19564fZsNJMl = m19564fZsNJMl(textView, i3 == i);
            if (i == i3 && i2 != 0) {
                objectAnimatorM19564fZsNJMl.setStartDelay(this.f18358ixm);
            }
            list.add(objectAnimatorM19564fZsNJMl);
            if (i3 != i || i2 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorM19590YbLdHgwGPDjtfZsN = m19590YbLdHgwGPDjtfZsN(textView);
            objectAnimatorM19590YbLdHgwGPDjtfZsN.setStartDelay(this.f18358ixm);
            list.add(objectAnimatorM19590YbLdHgwGPDjtfZsN);
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m19569zyhKq(CharSequence charSequence) {
        m19589puWeUzyhK();
        this.f18353sNJMlCixm = charSequence;
        this.f18371hKqkFVOX.setText(charSequence);
        int i = this.f18363zyhKq;
        if (i != 2) {
            this.f18355RSAaYbLdHgwGP = 2;
        }
        m19581YbLdHgwGPDjtfZsN(i, this.f18355RSAaYbLdHgwGP, m19600VOXoBRSAaYb(this.f18371hKqkFVOX, charSequence));
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m19570EcrQTnpuWeU(int i) {
        this.f18352lCixm = i;
        TextView textView = this.f18368OXoBRSAaYbL;
        if (textView != null) {
            this.f18360puWeUzyhK.m46440Cixm(textView, i);
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean m19571VOXoBRSAa() {
        return this.f18369zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean m19572RSAaY() {
        return this.f18364AaYbLdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m19573XoBRSAaYbLdHgw(int i) {
        this.f18359EcrQTnpuWeUz = i;
        TextView textView = this.f18371hKqkFVOX;
        if (textView != null) {
            TextViewCompat.m5664zyhKq(textView, i);
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m19574zyhKqkFVO(int i) {
        this.f18357ixm = i;
        TextView textView = this.f18368OXoBRSAaYbL;
        if (textView != null) {
            textView.setAccessibilityLiveRegion(i);
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int m19575lCixm() {
        TextView textView = this.f18371hKqkFVOX;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m19576eUzyhK(boolean z) {
        if (this.f18364AaYbLdHgwGPDjtfZ == z) {
            return;
        }
        m19589puWeUzyhK();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f18367qkFVOXoBRSAaY);
            this.f18371hKqkFVOX = appCompatTextView;
            appCompatTextView.setId(AbstractC1024oe.textinput_helper_text);
            this.f18371hKqkFVOX.setTextAlignment(5);
            Typeface typeface = this.f18351RSAaY;
            if (typeface != null) {
                this.f18371hKqkFVOX.setTypeface(typeface);
            }
            this.f18371hKqkFVOX.setVisibility(4);
            this.f18371hKqkFVOX.setAccessibilityLiveRegion(1);
            m19573XoBRSAaYbLdHgw(this.f18359EcrQTnpuWeUz);
            m19580OXoBRSAa(this.f18350VOXoBRSAa);
            m19599oBRSAaY(this.f18371hKqkFVOX, 1);
            this.f18371hKqkFVOX.setAccessibilityDelegate(new EcrQTnpuWeUzy());
        } else {
            m19593AaYbLdHgwGPDjtfZ();
            m19591LdHgwGPDjtfZsNJM(this.f18371hKqkFVOX, 1);
            this.f18371hKqkFVOX = null;
            this.f18360puWeUzyhK.m46444xm();
            this.f18360puWeUzyhK.m46457Cixm();
        }
        this.f18364AaYbLdHgwGPDjtfZ = z;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m19577ZsNJMlCixm(boolean z) {
        if (this.f18369zyhKqkFVOX == z) {
            return;
        }
        m19589puWeUzyhK();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f18367qkFVOXoBRSAaY);
            this.f18368OXoBRSAaYbL = appCompatTextView;
            appCompatTextView.setId(AbstractC1024oe.textinput_error);
            this.f18368OXoBRSAaYbL.setTextAlignment(5);
            Typeface typeface = this.f18351RSAaY;
            if (typeface != null) {
                this.f18368OXoBRSAaYbL.setTypeface(typeface);
            }
            m19570EcrQTnpuWeU(this.f18352lCixm);
            m19585Cixm(this.f18366xm);
            m19563lCixm(this.f18354DjtfZsNJMl);
            m19574zyhKqkFVO(this.f18357ixm);
            this.f18368OXoBRSAaYbL.setVisibility(4);
            m19599oBRSAaY(this.f18368OXoBRSAaYbL, 0);
        } else {
            m19578sNJMlCixm();
            m19591LdHgwGPDjtfZsNJM(this.f18368OXoBRSAaYbL, 0);
            this.f18368OXoBRSAaYbL = null;
            this.f18360puWeUzyhK.m46444xm();
            this.f18360puWeUzyhK.m46457Cixm();
        }
        this.f18369zyhKqkFVOX = z;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m19578sNJMlCixm() {
        this.f18348EcrQTnpuWeU = null;
        m19589puWeUzyhK();
        if (this.f18363zyhKq == 1) {
            if (!this.f18364AaYbLdHgwGPDjtfZ || TextUtils.isEmpty(this.f18353sNJMlCixm)) {
                this.f18355RSAaYbLdHgwGP = 0;
            } else {
                this.f18355RSAaYbLdHgwGP = 2;
            }
        }
        m19581YbLdHgwGPDjtfZsN(this.f18363zyhKq, this.f18355RSAaYbLdHgwGP, m19600VOXoBRSAaYb(this.f18368OXoBRSAaYbL, ""));
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public CharSequence m19579DjtfZsNJMl() {
        return this.f18353sNJMlCixm;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m19580OXoBRSAa(ColorStateList colorStateList) {
        this.f18350VOXoBRSAa = colorStateList;
        TextView textView = this.f18371hKqkFVOX;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m19581YbLdHgwGPDjtfZsN(int i, int i2, boolean z) {
        C0375a c0375a;
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f18345DjtfZs = animatorSet;
            ArrayList arrayList = new ArrayList();
            c0375a = this;
            c0375a.m19568lCixm(arrayList, this.f18364AaYbLdHgwGPDjtfZ, this.f18371hKqkFVOX, 2, i, i2);
            c0375a.m19568lCixm(arrayList, c0375a.f18369zyhKqkFVOX, c0375a.f18368OXoBRSAaYbL, 1, i, i2);
            XoB.m24890zyhKqkFVOX(animatorSet, arrayList);
            animatorSet.addListener(c0375a.new zyhKqkFVOX(i2, m19583qkFVOXoB(i), i, m19583qkFVOXoB(i2)));
            animatorSet.start();
        } else {
            c0375a = this;
            m19601jtfZsNJMlC(i, i2);
        }
        c0375a.f18360puWeUzyhK.m46444xm();
        c0375a.f18360puWeUzyhK.m46408yhKqkFVOXoB(z);
        c0375a.f18360puWeUzyhK.m46457Cixm();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public CharSequence m19582RSAaYbLdHgwGP() {
        return this.f18354DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final TextView m19583qkFVOXoB(int i) {
        if (i == 1) {
            return this.f18368OXoBRSAaYbL;
        }
        if (i != 2) {
            return null;
        }
        return this.f18371hKqkFVOX;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m19584sNJMlCixm(CharSequence charSequence) {
        m19589puWeUzyhK();
        this.f18348EcrQTnpuWeU = charSequence;
        this.f18368OXoBRSAaYbL.setText(charSequence);
        int i = this.f18363zyhKq;
        if (i != 1) {
            this.f18355RSAaYbLdHgwGP = 1;
        }
        m19581YbLdHgwGPDjtfZsN(i, this.f18355RSAaYbLdHgwGP, m19600VOXoBRSAaYb(this.f18368OXoBRSAaYbL, charSequence));
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m19585Cixm(ColorStateList colorStateList) {
        this.f18366xm = colorStateList;
        TextView textView = this.f18368OXoBRSAaYbL;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public View m19586ixm() {
        return this.f18371hKqkFVOX;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean m19587EcrQTnpuWeUz(int i) {
        return i == 0 || i == 1;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m19588YbLdHgw(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m19589puWeUzyhK() {
        Animator animator = this.f18345DjtfZs;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final ObjectAnimator m19590YbLdHgwGPDjtfZsN(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f18356qkFVOXoB, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f18361zyhKqkFVOX);
        objectAnimatorOfFloat.setInterpolator(this.f18346RSAaYb);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m19591LdHgwGPDjtfZsNJM(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.f18349lCixm == null) {
            return;
        }
        if (!m19587EcrQTnpuWeUz(i) || (frameLayout = this.f18362YbLdHgwGPDjtfZsN) == null) {
            this.f18349lCixm.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i2 = this.f18347fZsNJMl - 1;
        this.f18347fZsNJMl = i2;
        m19565xb13f1487(this.f18349lCixm, i2);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int m19592zyhKq() {
        return this.f18357ixm;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m19593AaYbLdHgwGPDjtfZ() {
        m19589puWeUzyhK();
        int i = this.f18363zyhKq;
        if (i == 2) {
            this.f18355RSAaYbLdHgwGP = 0;
        }
        m19581YbLdHgwGPDjtfZsN(i, this.f18355RSAaYbLdHgwGP, m19600VOXoBRSAaYb(this.f18371hKqkFVOX, ""));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m19594jtfZsNJMlC() {
        if (m19596qkFVOXoBRSAaY()) {
            EditText editText = this.f18360puWeUzyhK.getEditText();
            boolean zM20826qkFVOXoBRSAaY = AbstractC0962n5.m20826qkFVOXoBRSAaY(this.f18367qkFVOXoBRSAaY);
            LinearLayout linearLayout = this.f18349lCixm;
            int i = AbstractC0934me.material_helper_text_font_1_3_padding_horizontal;
            linearLayout.setPaddingRelative(m19595xm(zM20826qkFVOXoBRSAaY, i, editText.getPaddingStart()), m19595xm(zM20826qkFVOXoBRSAaY, AbstractC0934me.material_helper_text_font_1_3_padding_top, this.f18367qkFVOXoBRSAaY.getResources().getDimensionPixelSize(AbstractC0934me.material_helper_text_default_padding_top)), m19595xm(zM20826qkFVOXoBRSAaY, i, editText.getPaddingEnd()), 0);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final int m19595xm(boolean z, int i, int i2) {
        return z ? this.f18367qkFVOXoBRSAaY.getResources().getDimensionPixelSize(i) : i2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m19596qkFVOXoBRSAaY() {
        return (this.f18349lCixm == null || this.f18360puWeUzyhK.getEditText() == null) ? false : true;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public ColorStateList m19597OXoBRSAaYbL() {
        TextView textView = this.f18368OXoBRSAaYbL;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int m19598zyhKqkFVOX() {
        TextView textView = this.f18368OXoBRSAaYbL;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m19599oBRSAaY(TextView textView, int i) {
        if (this.f18349lCixm == null && this.f18362YbLdHgwGPDjtfZsN == null) {
            LinearLayout linearLayout = new LinearLayout(this.f18367qkFVOXoBRSAaY);
            this.f18349lCixm = linearLayout;
            linearLayout.setOrientation(0);
            this.f18360puWeUzyhK.addView(this.f18349lCixm, -1, -2);
            this.f18362YbLdHgwGPDjtfZsN = new FrameLayout(this.f18367qkFVOXoBRSAaY);
            this.f18349lCixm.addView(this.f18362YbLdHgwGPDjtfZsN, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f18360puWeUzyhK.getEditText() != null) {
                m19594jtfZsNJMlC();
            }
        }
        if (m19587EcrQTnpuWeUz(i)) {
            this.f18362YbLdHgwGPDjtfZsN.setVisibility(0);
            this.f18362YbLdHgwGPDjtfZsN.addView(textView);
        } else {
            this.f18349lCixm.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f18349lCixm.setVisibility(0);
        this.f18347fZsNJMl++;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final boolean m19600VOXoBRSAaYb(TextView textView, CharSequence charSequence) {
        if (this.f18360puWeUzyhK.isLaidOut() && this.f18360puWeUzyhK.isEnabled()) {
            return (this.f18355RSAaYbLdHgwGP == this.f18363zyhKq && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m19601jtfZsNJMlC(int i, int i2) {
        TextView textViewM19583qkFVOXoB;
        TextView textViewM19583qkFVOXoB2;
        if (i == i2) {
            return;
        }
        if (i2 != 0 && (textViewM19583qkFVOXoB2 = m19583qkFVOXoB(i2)) != null) {
            textViewM19583qkFVOXoB2.setVisibility(0);
            textViewM19583qkFVOXoB2.setAlpha(1.0f);
        }
        if (i != 0 && (textViewM19583qkFVOXoB = m19583qkFVOXoB(i)) != null) {
            textViewM19583qkFVOXoB.setVisibility(4);
            if (i == 1) {
                textViewM19583qkFVOXoB.setText((CharSequence) null);
            }
        }
        this.f18363zyhKq = i2;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean m19602hKqkFVOX(int i) {
        return (i != 1 || this.f18368OXoBRSAaYbL == null || TextUtils.isEmpty(this.f18348EcrQTnpuWeU)) ? false : true;
    }
}
