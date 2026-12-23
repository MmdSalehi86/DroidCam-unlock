package com.dev47apps.obsdroidcam;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.ListPopupWindow;
import com.google.android.material.textfield.TextInputLayout;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Y4 extends AppCompatAutoCompleteTextView {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int f18194lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ColorStateList f18195EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public ColorStateList f18196XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Rect f18197zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final float f18198ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f18199Cixm;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final ListPopupWindow f18200LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final AccessibilityManager f18201jtfZsNJMlC;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Y4$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends ArrayAdapter {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public ColorStateList f18203EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public ColorStateList f18204hKqkFVOX;

        public EcrQTnpuWeUzy(Context context, int i, String[] strArr) {
            super(context, i, strArr);
            m19406jtfZsNJMlC();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                textView.setBackground(Y4.this.getText().toString().contentEquals(textView.getText()) ? m19402EcrQTnpuWeUzy() : null);
            }
            return view2;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Drawable m19402EcrQTnpuWeUzy() {
            if (!m19404ixm()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(Y4.this.f18199Cixm);
            if (this.f18203EcrQTnpuWeUz == null) {
                return colorDrawable;
            }
            colorDrawable.setTintList(this.f18204hKqkFVOX);
            return new RippleDrawable(this.f18203EcrQTnpuWeUz, colorDrawable, null);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean m19403RSAaYb() {
            return Y4.this.f18196XoBRSAaYbLdHgw != null;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean m19404ixm() {
            return Y4.this.f18199Cixm != 0;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ColorStateList m19405zyhKqkFVOX() {
            if (!m19404ixm() || !m19403RSAaYb()) {
                return null;
            }
            int[] iArr = {android.R.attr.state_hovered, -16842919};
            int[] iArr2 = {android.R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{AbstractC0827k5.m20607lCixm(Y4.this.f18199Cixm, Y4.this.f18196XoBRSAaYbLdHgw.getColorForState(iArr2, 0)), AbstractC0827k5.m20607lCixm(Y4.this.f18199Cixm, Y4.this.f18196XoBRSAaYbLdHgw.getColorForState(iArr, 0)), Y4.this.f18199Cixm});
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m19406jtfZsNJMlC() {
            this.f18203EcrQTnpuWeUz = m19407oBRSAaY();
            this.f18204hKqkFVOX = m19405zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final ColorStateList m19407oBRSAaY() {
            if (!m19403RSAaYb()) {
                return null;
            }
            int[] iArr = {android.R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{Y4.this.f18196XoBRSAaYbLdHgw.getColorForState(iArr, 0), 0});
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Y4$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements AdapterView.OnItemClickListener {
        public zyhKqkFVOX() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            Y4 y4 = Y4.this;
            Object objM1329lCixm = i < 0 ? y4.f18200LdHgwGPDjtfZsNJM.m1329lCixm() : y4.getAdapter().getItem(i);
            Y4 y5 = Y4.this;
            y5.setText(y5.convertSelectionToString(objM1329lCixm), false);
            AdapterView.OnItemClickListener onItemClickListener = Y4.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i < 0) {
                    view = Y4.this.f18200LdHgwGPDjtfZsNJM.m1343AaYbLdHgwGPDjtfZ();
                    i = Y4.this.f18200LdHgwGPDjtfZsNJM.m1332sNJMlCixm();
                    j = Y4.this.f18200LdHgwGPDjtfZsNJM.m1344xm();
                }
                onItemClickListener.onItemClick(Y4.this.f18200LdHgwGPDjtfZsNJM.mo718lCixm(), view, i, j);
            }
            Y4.this.f18200LdHgwGPDjtfZsNJM.dismiss();
        }
    }

    public Y4(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.autoCompleteTextViewStyle);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (m19401qkFVOXoBRSAaY()) {
            this.f18200LdHgwGPDjtfZsNJM.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f18195EcrQTnpuWeU;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM19400jtfZsNJMlC = m19400jtfZsNJMlC();
        return (textInputLayoutM19400jtfZsNJMlC == null || !textInputLayoutM19400jtfZsNJMlC.m46467Cixm()) ? super.getHint() : textInputLayoutM19400jtfZsNJMlC.getHint();
    }

    public float getPopupElevation() {
        return this.f18198ZsNJMlCixm;
    }

    public int getSimpleItemSelectedColor() {
        return this.f18199Cixm;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f18196XoBRSAaYbLdHgw;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM19400jtfZsNJMlC = m19400jtfZsNJMlC();
        if (textInputLayoutM19400jtfZsNJMlC != null && textInputLayoutM19400jtfZsNJMlC.m46467Cixm() && super.getHint() == null && H4.m17619EcrQTnpuWeUzy()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f18200LdHgwGPDjtfZsNJM.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m19396fZsNJMl()), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (m19401qkFVOXoBRSAaY()) {
            return;
        }
        super.onWindowFocusChanged(z);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f18200LdHgwGPDjtfZsNJM.mo1114RSAaYbLdHgwGP(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        ListPopupWindow listPopupWindow = this.f18200LdHgwGPDjtfZsNJM;
        if (listPopupWindow != null) {
            listPopupWindow.m1320fZsNJMl(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f18195EcrQTnpuWeU = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C1007o5) {
            ((C1007o5) dropDownBackground).m20973Cixm(this.f18195EcrQTnpuWeU);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f18200LdHgwGPDjtfZsNJM.m1334OXoBRSAa(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i) {
        super.setRawInputType(i);
        m19399YbLdHgwGPDjtfZsN();
    }

    public void setSimpleItemSelectedColor(int i) {
        this.f18199Cixm = i;
        if (getAdapter() instanceof EcrQTnpuWeUzy) {
            ((EcrQTnpuWeUzy) getAdapter()).m19406jtfZsNJMlC();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f18196XoBRSAaYbLdHgw = colorStateList;
        if (getAdapter() instanceof EcrQTnpuWeUzy) {
            ((EcrQTnpuWeUzy) getAdapter()).m19406jtfZsNJMlC();
        }
    }

    public void setSimpleItems(int i) {
        setSimpleItems(getResources().getStringArray(i));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (m19401qkFVOXoBRSAaY()) {
            this.f18200LdHgwGPDjtfZsNJM.show();
        } else {
            super.showDropDown();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m19396fZsNJMl() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutM19400jtfZsNJMlC = m19400jtfZsNJMlC();
        int i = 0;
        if (adapter == null || textInputLayoutM19400jtfZsNJMlC == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f18200LdHgwGPDjtfZsNJM.m1332sNJMlCixm()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutM19400jtfZsNJMlC);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableM1345qkFVOXoBRSAaY = this.f18200LdHgwGPDjtfZsNJM.m1345qkFVOXoBRSAaY();
        if (drawableM1345qkFVOXoBRSAaY != null) {
            drawableM1345qkFVOXoBRSAaY.getPadding(this.f18197zyhKqkFVO);
            Rect rect = this.f18197zyhKqkFVO;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutM19400jtfZsNJMlC.getEndIconView().getMeasuredWidth();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m19397lCixm() {
        AccessibilityManager accessibilityManager = this.f18201jtfZsNJMlC;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m19398puWeUzyhK() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f18201jtfZsNJMlC;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f18201jtfZsNJMlC.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m19399YbLdHgwGPDjtfZsN() {
        TextInputLayout textInputLayoutM19400jtfZsNJMlC = m19400jtfZsNJMlC();
        if (textInputLayoutM19400jtfZsNJMlC != null) {
            textInputLayoutM19400jtfZsNJMlC.m46411fZsNJMlCixm();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final TextInputLayout m19400jtfZsNJMlC() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m19401qkFVOXoBRSAaY() {
        return m19397lCixm() || m19398puWeUzyhK();
    }

    public Y4(Context context, AttributeSet attributeSet, int i) {
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, 0), attributeSet, i);
        this.f18197zyhKqkFVO = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context2, attributeSet, AbstractC1294ue.MaterialAutoCompleteTextView, i, androidx.appcompat.R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        int i2 = AbstractC1294ue.MaterialAutoCompleteTextView_android_inputType;
        if (typedArrayM20378lCixm.hasValue(i2) && typedArrayM20378lCixm.getInt(i2, 0) == 0) {
            setKeyListener(null);
        }
        this.f18194lCixm = typedArrayM20378lCixm.getResourceId(AbstractC1294ue.MaterialAutoCompleteTextView_simpleItemLayout, AbstractC1114qe.mtrl_auto_complete_simple_item);
        this.f18198ZsNJMlCixm = typedArrayM20378lCixm.getDimensionPixelOffset(AbstractC1294ue.MaterialAutoCompleteTextView_android_popupElevation, AbstractC0934me.mtrl_exposed_dropdown_menu_popup_elevation);
        int i3 = AbstractC1294ue.MaterialAutoCompleteTextView_dropDownBackgroundTint;
        if (typedArrayM20378lCixm.hasValue(i3)) {
            this.f18195EcrQTnpuWeU = ColorStateList.valueOf(typedArrayM20378lCixm.getColor(i3, 0));
        }
        this.f18199Cixm = typedArrayM20378lCixm.getColor(AbstractC1294ue.MaterialAutoCompleteTextView_simpleItemSelectedColor, 0);
        this.f18196XoBRSAaYbLdHgw = AbstractC0962n5.m20824zyhKqkFVOX(context2, typedArrayM20378lCixm, AbstractC1294ue.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor);
        this.f18201jtfZsNJMlC = (AccessibilityManager) context2.getSystemService("accessibility");
        ListPopupWindow listPopupWindow = new ListPopupWindow(context2);
        this.f18200LdHgwGPDjtfZsNJM = listPopupWindow;
        listPopupWindow.m1336Cixm(true);
        listPopupWindow.m1341LdHgwGPDjtfZsNJM(this);
        listPopupWindow.m1324EcrQTnpuWeU(2);
        listPopupWindow.mo1114RSAaYbLdHgwGP(getAdapter());
        listPopupWindow.m1330eUzyhK(new zyhKqkFVOX());
        int i4 = AbstractC1294ue.MaterialAutoCompleteTextView_simpleItems;
        if (typedArrayM20378lCixm.hasValue(i4)) {
            setSimpleItems(typedArrayM20378lCixm.getResourceId(i4, 0));
        }
        typedArrayM20378lCixm.recycle();
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new EcrQTnpuWeUzy(getContext(), this.f18194lCixm, strArr));
    }
}
