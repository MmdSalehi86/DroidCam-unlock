package com.dev47apps.obsdroidcam;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᩁîᎴQⱞøጸT㛟nṈÌ㖨pハu㸦W㙯õᳶeᡸU㩱È㒵É㠺Úイz㻉û㛏yⴐÅᚢÃᅊÄⰽïᦽÝᤗh㓎ô㮞K㡊Ï㡽Â㫌q㹭Íᔜk㐍FኮV, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1772x24f88646 extends AbstractC2309tfZsNJMl {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f21494DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final View.OnFocusChangeListener f21495fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public AccessibilityManager f21496EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final View.OnClickListener f21497lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f21498RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f21499qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AutoCompleteTextView f21500puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final AccessibilityManager.TouchExplorationStateChangeListener f21501YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f21502zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f21503jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final TimeInterpolator f21504qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public ValueAnimator f21505OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ValueAnimator f21506zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f21507oBRSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᩁîᎴQⱞøጸT㛟nṈÌ㖨pハu㸦W㙯õᳶeᡸU㩱È㒵É㠺Úイz㻉û㛏yⴐÅᚢÃᅊÄⰽïᦽÝᤗh㓎ô㮞K㡊Ï㡽Â㫌q㹭Íᔜk㐍FኮV$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends AnimatorListenerAdapter {
        public zyhKqkFVOX() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1772x24f88646.this.m25499OXoBRSAaYbL();
            C1772x24f88646.this.f21505OXoBRSAaYbL.start();
        }
    }

    public C1772x24f88646(com.google.android.material.textfield.zyhKqkFVOX zyhkqkfvox) {
        super(zyhkqkfvox);
        this.f21497lCixm = new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.がkᅖF㞰VゲçㆶOᳬÕ㖷Ø㵴XᐞÞ㝐öჷÒⷁäᙶo㡺Bᖩíὄü㠵ÎᐜÔ㔸ýᎧR㿇S㦒AᛛÑᓒaᣜêᑴã㮜æ㨁YᢓÐእbᲣÓᤑLញd㞋Hⰸì
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f22194hKqkFVOX.m23436XoBRSAaYbLdHgw();
            }
        };
        this.f21495fZsNJMl = new View.OnFocusChangeListener() { // from class: com.dev47apps.obsdroidcam.㔵cἰr㲭îỔQᣭø㘍T㝾nḞÌẸpអuጿW㥂õᅲe㴵U
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                C1772x24f88646.m23431hKqkFVOX(this.f22565hKqkFVOX, view, z);
            }
        };
        this.f21501YbLdHgwGPDjtfZsN = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: com.dev47apps.obsdroidcam.㳞áᾬG㶳P㢅Dᵴj㽱Ç㥀tⳘâ㥕Ûᴣf㹕ÁᾮàḷZℍè㭰Ù㨔s㝅N
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                C1772x24f88646.m23425sNJMlCixm(this.f23350zyhKqkFVOX, z);
            }
        };
        this.f21498RSAaYbLdHgwGP = Long.MAX_VALUE;
        Context context = zyhkqkfvox.getContext();
        int i = AbstractC0844ke.motionDurationShort3;
        this.f21503jtfZsNJMlC = F8.m17442jtfZsNJMlC(context, i, 67);
        this.f21507oBRSAaY = F8.m17442jtfZsNJMlC(zyhkqkfvox.getContext(), i, 50);
        this.f21504qkFVOXoBRSAaY = F8.m17443qkFVOXoBRSAaY(zyhkqkfvox.getContext(), AbstractC0844ke.motionEasingLinearInterpolator, AbstractC2237xd714511d.f22988zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    private void m23422lCixm() {
        this.f21505OXoBRSAaYbL = m23437zyhKqkFVO(this.f21503jtfZsNJMlC, 0.0f, 1.0f);
        ValueAnimator valueAnimatorM23437zyhKqkFVO = m23437zyhKqkFVO(this.f21507oBRSAaY, 1.0f, 0.0f);
        this.f21506zyhKqkFVOX = valueAnimatorM23437zyhKqkFVO;
        valueAnimatorM23437zyhKqkFVO.addListener(new zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static /* synthetic */ void m23423VOXoBRSAa(C1772x24f88646 c1772x24f88646) {
        c1772x24f88646.m23438eUzyhK();
        c1772x24f88646.m23435EcrQTnpuWeU(false);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static /* synthetic */ void m23425sNJMlCixm(C1772x24f88646 c1772x24f88646, boolean z) {
        AutoCompleteTextView autoCompleteTextView = c1772x24f88646.f21500puWeUzyhK;
        if (autoCompleteTextView == null || EcrQTnpuWeUzyh.m23585zyhKqkFVOX(autoCompleteTextView)) {
            return;
        }
        c1772x24f88646.f23059RSAaYb.setImportantForAccessibility(z ? 2 : 1);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static /* synthetic */ boolean m23426EcrQTnpuWeUz(C1772x24f88646 c1772x24f88646, View view, MotionEvent motionEvent) {
        c1772x24f88646.getClass();
        if (motionEvent.getAction() == 1) {
            if (c1772x24f88646.m23439ZsNJMlCixm()) {
                c1772x24f88646.f21499qkFVOXoB = false;
            }
            c1772x24f88646.m23436XoBRSAaYbLdHgw();
            c1772x24f88646.m23438eUzyhK();
        }
        return false;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static /* synthetic */ void m23428AaYbLdHgwGPDjtfZ(C1772x24f88646 c1772x24f88646, ValueAnimator valueAnimator) {
        c1772x24f88646.getClass();
        c1772x24f88646.f23059RSAaYb.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static /* synthetic */ void m23429xm(C1772x24f88646 c1772x24f88646) {
        boolean zIsPopupShowing = c1772x24f88646.f21500puWeUzyhK.isPopupShowing();
        c1772x24f88646.m23435EcrQTnpuWeU(zIsPopupShowing);
        c1772x24f88646.f21499qkFVOXoB = zIsPopupShowing;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static AutoCompleteTextView m23430jtfZsNJMlC(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static /* synthetic */ void m23431hKqkFVOX(C1772x24f88646 c1772x24f88646, View view, boolean z) {
        c1772x24f88646.f21494DjtfZs = z;
        c1772x24f88646.m25499OXoBRSAaYbL();
        if (z) {
            return;
        }
        c1772x24f88646.m23435EcrQTnpuWeU(false);
        c1772x24f88646.f21499qkFVOXoB = false;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo18438DjtfZs() {
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo18439RSAaYb() {
        return AbstractC0979ne.mtrl_dropdown_arrow;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean mo23432fZsNJMl() {
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void mo23433EcrQTnpuWeU(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f21496EcrQTnpuWeU.isEnabled() || EcrQTnpuWeUzyh.m23585zyhKqkFVOX(this.f21500puWeUzyhK)) {
            return;
        }
        boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f21502zyhKq && !this.f21500puWeUzyhK.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z) {
            m23436XoBRSAaYbLdHgw();
            m23438eUzyhK();
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean mo23434lCixm(int i) {
        return i != 0;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m23435EcrQTnpuWeU(boolean z) {
        if (this.f21502zyhKq != z) {
            this.f21502zyhKq = z;
            this.f21505OXoBRSAaYbL.cancel();
            this.f21506zyhKqkFVOX.start();
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m23436XoBRSAaYbLdHgw() {
        if (this.f21500puWeUzyhK == null) {
            return;
        }
        if (m23439ZsNJMlCixm()) {
            this.f21499qkFVOXoB = false;
        }
        if (this.f21499qkFVOXoB) {
            this.f21499qkFVOXoB = false;
            return;
        }
        m23435EcrQTnpuWeU(!this.f21502zyhKq);
        if (!this.f21502zyhKq) {
            this.f21500puWeUzyhK.dismissDropDown();
        } else {
            this.f21500puWeUzyhK.requestFocus();
            this.f21500puWeUzyhK.showDropDown();
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final ValueAnimator m23437zyhKqkFVO(int i, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f21504qkFVOXoBRSAaY);
        valueAnimatorOfFloat.setDuration(i);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.dev47apps.obsdroidcam.ⵅw㞥áⱔGὅPၦDㅥjᆸÇᝩt㱜âᙜÛၼfᄝÁᵱà㿢Zᶲè㳆Ù
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1772x24f88646.m23428AaYbLdHgwGPDjtfZ(this.f22165zyhKqkFVOX, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo18440lCixm() {
        AutoCompleteTextView autoCompleteTextView = this.f21500puWeUzyhK;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f21500puWeUzyhK.setOnDismissListener(null);
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m23438eUzyhK() {
        this.f21499qkFVOXoB = true;
        this.f21498RSAaYbLdHgwGP = SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean m23439ZsNJMlCixm() {
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f21498RSAaYbLdHgwGP;
        return jUptimeMillis < 0 || jUptimeMillis > 300;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo18442DjtfZsNJMl() {
        m23422lCixm();
        this.f21496EcrQTnpuWeU = (AccessibilityManager) this.f23060ixm.getSystemService("accessibility");
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void mo23440RSAaYbLdHgwGP(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (!EcrQTnpuWeUzyh.m23585zyhKqkFVOX(this.f21500puWeUzyhK)) {
            accessibilityNodeInfoCompat.m5333x30d4d93a(Spinner.class.getName());
        }
        if (accessibilityNodeInfoCompat.m5404Cixm()) {
            accessibilityNodeInfoCompat.m5397Cixm(null);
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo18443qkFVOXoB() {
        return this.f21502zyhKq;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m23441Cixm() {
        this.f21500puWeUzyhK.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.㢳Z㾐èᛵÙ㑗s㫃N㠣J㾩Àጌð㖙Mᆯé㴃úᑖl㮣þⰾù
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C1772x24f88646.m23426EcrQTnpuWeUz(this.f23022hKqkFVOX, view, motionEvent);
            }
        });
        this.f21500puWeUzyhK.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.dev47apps.obsdroidcam.ဎéᐮú㺀l㶋þ㣶ù㱑ò㐄ÿάCᶊµᎱñ㢶å㪋i㘔xὺmⳔËጞëၡ㱴ὢᱦ㮆㨰ᴖ㥁ỺⰂⱊ㴾㹆㕾㖵㾍㗬
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                C1772x24f88646.m23423VOXoBRSAa(this.f20459zyhKqkFVOX);
            }
        });
        this.f21500puWeUzyhK.setThreshold(0);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean mo23442ixm() {
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo18444ixm() {
        return AbstractC1159re.exposed_dropdown_menu_content_description;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AccessibilityManager.TouchExplorationStateChangeListener mo23443puWeUzyhK() {
        return this.f21501YbLdHgwGPDjtfZsN;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo22756zyhKqkFVOX(Editable editable) {
        if (this.f21496EcrQTnpuWeU.isTouchExplorationEnabled() && EcrQTnpuWeUzyh.m23585zyhKqkFVOX(this.f21500puWeUzyhK) && !this.f23059RSAaYb.hasFocus()) {
            this.f21500puWeUzyhK.dismissDropDown();
        }
        this.f21500puWeUzyhK.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.ᮘhⱤôᅢKᭆÏⴵÂᝨqጹÍ㡬k㑏FᾺVㆳçᴘO㪀ÕᮻØᆥXᾫÞ㓹ö㑢Ò㒀ä㷾oⱓBᜮí㳏ü㜯Î㡣Ô㥎ý
            @Override // java.lang.Runnable
            public final void run() {
                C1772x24f88646.m23429xm(this.f21525hKqkFVOX);
            }
        });
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean mo23444YbLdHgwGPDjtfZsN() {
        return this.f21494DjtfZs;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo18445zyhKq(EditText editText) {
        this.f21500puWeUzyhK = m23430jtfZsNJMlC(editText);
        m23441Cixm();
        this.f23061zyhKqkFVOX.setErrorIconDrawable((Drawable) null);
        if (!EcrQTnpuWeUzyh.m23585zyhKqkFVOX(editText) && this.f21496EcrQTnpuWeU.isTouchExplorationEnabled()) {
            this.f23059RSAaYb.setImportantForAccessibility(2);
        }
        this.f23061zyhKqkFVOX.setEndIconVisible(true);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public View.OnClickListener mo18446jtfZsNJMlC() {
        return this.f21497lCixm;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2309tfZsNJMl
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public View.OnFocusChangeListener mo22760oBRSAaY() {
        return this.f21495fZsNJMl;
    }
}
