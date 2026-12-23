package com.dev47apps.obsdroidcam;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public class Zj extends LinearLayout {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public ImageView.ScaleType f18322lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f18323EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public CharSequence f18324VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final CheckableImageButton f18325RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f18326zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public View.OnLongClickListener f18327ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final TextView f18328EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public ColorStateList f18329LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public PorterDuff.Mode f18330jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final TextInputLayout f18331hKqkFVOX;

    public Zj(TextInputLayout textInputLayout, TintTypedArray tintTypedArray) {
        super(textInputLayout.getContext());
        this.f18331hKqkFVOX = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(AbstractC1114qe.design_text_input_start_icon, (ViewGroup) this, false);
        this.f18325RSAaY = checkableImageButton;
        kFVOXoBRSAaYb.m22651oBRSAaY(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f18328EcrQTnpuWeUz = appCompatTextView;
        m19522fZsNJMl(tintTypedArray);
        m19524lCixm(tintTypedArray);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        m19526RSAaY();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ColorStateList m19519EcrQTnpuWeUzy() {
        return this.f18328EcrQTnpuWeUz.getTextColors();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m19520DjtfZs(boolean z) {
        this.f18323EcrQTnpuWeU = z;
        m19538LdHgwGPDjtfZsNJM();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public TextView m19521RSAaYb() {
        return this.f18328EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m19522fZsNJMl(TintTypedArray tintTypedArray) {
        if (AbstractC0962n5.m20826qkFVOXoBRSAaY(getContext())) {
            ((ViewGroup.MarginLayoutParams) this.f18325RSAaY.getLayoutParams()).setMarginEnd(0);
        }
        m19527lCixm(null);
        m19542xm(null);
        int i = AbstractC1294ue.TextInputLayout_startIconTint;
        if (tintTypedArray.m1529DjtfZsNJMl(i)) {
            this.f18329LdHgwGPDjtfZsNJM = AbstractC0962n5.m20820EcrQTnpuWeUzy(getContext(), tintTypedArray, i);
        }
        int i2 = AbstractC1294ue.TextInputLayout_startIconTintMode;
        if (tintTypedArray.m1529DjtfZsNJMl(i2)) {
            this.f18330jtfZsNJMlC = AbstractC1531zq.m22046lCixm(tintTypedArray.m1535YbLdHgwGPDjtfZsN(i2, -1), null);
        }
        int i3 = AbstractC1294ue.TextInputLayout_startIconDrawable;
        if (tintTypedArray.m1529DjtfZsNJMl(i3)) {
            m19529DjtfZsNJMl(tintTypedArray.m1539qkFVOXoBRSAaY(i3));
            int i4 = AbstractC1294ue.TextInputLayout_startIconContentDescription;
            if (tintTypedArray.m1529DjtfZsNJMl(i4)) {
                m19544OXoBRSAaYbL(tintTypedArray.m1526EcrQTnpuWeU(i4));
            }
            m19545zyhKqkFVOX(tintTypedArray.m1534zyhKqkFVOX(AbstractC1294ue.TextInputLayout_startIconCheckable, true));
        }
        m19532ixm(tintTypedArray.m1538jtfZsNJMlC(AbstractC1294ue.TextInputLayout_startIconMinSize, getResources().getDimensionPixelSize(AbstractC0934me.mtrl_min_touch_target_size)));
        int i5 = AbstractC1294ue.TextInputLayout_startIconScaleType;
        if (tintTypedArray.m1529DjtfZsNJMl(i5)) {
            m19528sNJMlCixm(kFVOXoBRSAaYb.m22642EcrQTnpuWeUzy(tintTypedArray.m1535YbLdHgwGPDjtfZsN(i5, -1)));
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m19523EcrQTnpuWeU(ColorStateList colorStateList) {
        this.f18328EcrQTnpuWeUz.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m19524lCixm(TintTypedArray tintTypedArray) {
        this.f18328EcrQTnpuWeUz.setVisibility(8);
        this.f18328EcrQTnpuWeUz.setId(AbstractC1024oe.textinput_prefix_text);
        this.f18328EcrQTnpuWeUz.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f18328EcrQTnpuWeUz.setAccessibilityLiveRegion(1);
        m19530RSAaYbLdHgwGP(tintTypedArray.m1536zyhKq(AbstractC1294ue.TextInputLayout_prefixTextAppearance, 0));
        int i = AbstractC1294ue.TextInputLayout_prefixTextColor;
        if (tintTypedArray.m1529DjtfZsNJMl(i)) {
            m19523EcrQTnpuWeU(tintTypedArray.m1532ixm(i));
        }
        m19539zyhKq(tintTypedArray.m1526EcrQTnpuWeU(AbstractC1294ue.TextInputLayout_prefixText));
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m19525VOXoBRSAa(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (this.f18328EcrQTnpuWeUz.getVisibility() != 0) {
            accessibilityNodeInfoCompat.m5406fZsNJMl(this.f18325RSAaY);
        } else {
            accessibilityNodeInfoCompat.m5324yhKqkFVOX(this.f18328EcrQTnpuWeUz);
            accessibilityNodeInfoCompat.m5406fZsNJMl(this.f18328EcrQTnpuWeUz);
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m19526RSAaY() {
        EditText editText = this.f18331hKqkFVOX.f49593LdHgwGPDjtfZsNJM;
        if (editText == null) {
            return;
        }
        this.f18328EcrQTnpuWeUz.setPaddingRelative(m19537YbLdHgwGPDjtfZsN() ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(AbstractC0934me.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m19527lCixm(View.OnClickListener onClickListener) {
        kFVOXoBRSAaYb.m22647puWeUzyhK(this.f18325RSAaY, onClickListener, this.f18327ZsNJMlCixm);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m19528sNJMlCixm(ImageView.ScaleType scaleType) {
        this.f18322lCixm = scaleType;
        kFVOXoBRSAaYb.m22644fZsNJMl(this.f18325RSAaY, scaleType);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m19529DjtfZsNJMl(Drawable drawable) {
        this.f18325RSAaY.setImageDrawable(drawable);
        if (drawable != null) {
            kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f18331hKqkFVOX, this.f18325RSAaY, this.f18329LdHgwGPDjtfZsNJM, this.f18330jtfZsNJMlC);
            m19534EcrQTnpuWeUz(true);
            m19531qkFVOXoB();
        } else {
            m19534EcrQTnpuWeUz(false);
            m19527lCixm(null);
            m19542xm(null);
            m19544OXoBRSAaYbL(null);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m19530RSAaYbLdHgwGP(int i) {
        TextViewCompat.m5664zyhKq(this.f18328EcrQTnpuWeUz, i);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m19531qkFVOXoB() {
        kFVOXoBRSAaYb.m22643RSAaYb(this.f18331hKqkFVOX, this.f18325RSAaY, this.f18329LdHgwGPDjtfZsNJM);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m19532ixm(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != this.f18326zyhKqkFVO) {
            this.f18326zyhKqkFVO = i;
            kFVOXoBRSAaYb.m22650qkFVOXoBRSAaY(this.f18325RSAaY, i);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m19533ixm() {
        return getPaddingStart() + this.f18328EcrQTnpuWeUz.getPaddingStart() + (m19537YbLdHgwGPDjtfZsN() ? this.f18325RSAaY.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.f18325RSAaY.getLayoutParams()).getMarginEnd() : 0);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m19534EcrQTnpuWeUz(boolean z) {
        if (m19537YbLdHgwGPDjtfZsN() != z) {
            this.f18325RSAaY.setVisibility(z ? 0 : 8);
            m19526RSAaY();
            m19538LdHgwGPDjtfZsNJM();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ImageView.ScaleType m19535puWeUzyhK() {
        return this.f18322lCixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public CharSequence m19536zyhKqkFVOX() {
        return this.f18324VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m19537YbLdHgwGPDjtfZsN() {
        return this.f18325RSAaY.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m19538LdHgwGPDjtfZsNJM() {
        int i = (this.f18324VOXoBRSAa == null || this.f18323EcrQTnpuWeU) ? 8 : 0;
        setVisibility((this.f18325RSAaY.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.f18328EcrQTnpuWeUz.setVisibility(i);
        this.f18331hKqkFVOX.m46471oBRSAaYb();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m19539zyhKq(CharSequence charSequence) {
        this.f18324VOXoBRSAa = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f18328EcrQTnpuWeUz.setText(charSequence);
        m19538LdHgwGPDjtfZsNJM();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m19540AaYbLdHgwGPDjtfZ(ColorStateList colorStateList) {
        if (this.f18329LdHgwGPDjtfZsNJM != colorStateList) {
            this.f18329LdHgwGPDjtfZsNJM = colorStateList;
            kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f18331hKqkFVOX, this.f18325RSAaY, colorStateList, this.f18330jtfZsNJMlC);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Drawable m19541jtfZsNJMlC() {
        return this.f18325RSAaY.getDrawable();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m19542xm(View.OnLongClickListener onLongClickListener) {
        this.f18327ZsNJMlCixm = onLongClickListener;
        kFVOXoBRSAaYb.m22645lCixm(this.f18325RSAaY, onLongClickListener);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m19543qkFVOXoBRSAaY() {
        return this.f18326zyhKqkFVO;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m19544OXoBRSAaYbL(CharSequence charSequence) {
        if (m19546oBRSAaY() != charSequence) {
            this.f18325RSAaY.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m19545zyhKqkFVOX(boolean z) {
        this.f18325RSAaY.setCheckable(z);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public CharSequence m19546oBRSAaY() {
        return this.f18325RSAaY.getContentDescription();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m19547hKqkFVOX(PorterDuff.Mode mode) {
        if (this.f18330jtfZsNJMlC != mode) {
            this.f18330jtfZsNJMlC = mode;
            kFVOXoBRSAaYb.m22648zyhKqkFVOX(this.f18331hKqkFVOX, this.f18325RSAaY, this.f18329LdHgwGPDjtfZsNJM, mode);
        }
    }
}
