package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.Button;
import androidx.appcompat.R;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCompoundDrawablesView;
import com.dev47apps.obsdroidcam.zyhKqkFV;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button implements TintableBackgroundView, AutoSizeableTextView, TintableCompoundDrawablesView, EmojiCompatConfigurationView {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public AppCompatEmojiTextHelper f1110VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AppCompatTextHelper f1111EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AppCompatBackgroundHelper f1112hKqkFVOX;

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1113EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f1114RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f1115lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f1116ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f1117puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f1118zyhKqkFVOX = false;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f1119jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f1120qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f1121oBRSAaY;

        public void mapProperties(PropertyMapper propertyMapper) {
            this.f1113EcrQTnpuWeUzy = propertyMapper.mapInt("autoSizeMaxTextSize", R.attr.autoSizeMaxTextSize);
            this.f1116ixm = propertyMapper.mapInt("autoSizeMinTextSize", R.attr.autoSizeMinTextSize);
            this.f1114RSAaYb = propertyMapper.mapInt("autoSizeStepGranularity", R.attr.autoSizeStepGranularity);
            this.f1121oBRSAaY = propertyMapper.mapIntEnum("autoSizeTextType", R.attr.autoSizeTextType, new IntFunction<String>() { // from class: androidx.appcompat.widget.AppCompatButton.InspectionCompanion.1
                @Override // java.util.function.IntFunction
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public String apply(int i) {
                    if (i != 0) {
                        return i != 1 ? String.valueOf(i) : "uniform";
                    }
                    return "none";
                }
            });
            this.f1119jtfZsNJMlC = propertyMapper.mapObject("backgroundTint", R.attr.backgroundTint);
            this.f1120qkFVOXoBRSAaY = propertyMapper.mapObject("backgroundTintMode", R.attr.backgroundTintMode);
            this.f1117puWeUzyhK = propertyMapper.mapObject("drawableTint", R.attr.drawableTint);
            this.f1115lCixm = propertyMapper.mapObject("drawableTintMode", R.attr.drawableTintMode);
            this.f1118zyhKqkFVOX = true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void readProperties(AppCompatButton appCompatButton, PropertyReader propertyReader) {
            if (!this.f1118zyhKqkFVOX) {
                throw zyhKqkFV.m23769zyhKqkFVOX();
            }
            propertyReader.readInt(this.f1113EcrQTnpuWeUzy, appCompatButton.getAutoSizeMaxTextSize());
            propertyReader.readInt(this.f1116ixm, appCompatButton.getAutoSizeMinTextSize());
            propertyReader.readInt(this.f1114RSAaYb, appCompatButton.getAutoSizeStepGranularity());
            propertyReader.readIntEnum(this.f1121oBRSAaY, appCompatButton.getAutoSizeTextType());
            propertyReader.readObject(this.f1119jtfZsNJMlC, appCompatButton.getBackgroundTintList());
            propertyReader.readObject(this.f1120qkFVOXoBRSAaY, appCompatButton.getBackgroundTintMode());
            propertyReader.readObject(this.f1117puWeUzyhK, appCompatButton.getCompoundDrawableTintList());
            propertyReader.readObject(this.f1115lCixm, appCompatButton.getCompoundDrawableTintMode());
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f1110VOXoBRSAa == null) {
            this.f1110VOXoBRSAa = new AppCompatEmojiTextHelper(this);
        }
        return this.f1110VOXoBRSAa;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1112hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1002EcrQTnpuWeUzy();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1133EcrQTnpuWeUzy();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (ViewUtils.f1819ixm) {
            return super.getAutoSizeMaxTextSize();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1159oBRSAaY();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (ViewUtils.f1819ixm) {
            return super.getAutoSizeMinTextSize();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1154jtfZsNJMlC();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (ViewUtils.f1819ixm) {
            return super.getAutoSizeStepGranularity();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1156qkFVOXoBRSAaY();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (ViewUtils.f1819ixm) {
            return super.getAutoSizeTextAvailableSizes();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        return appCompatTextHelper != null ? appCompatTextHelper.m1148puWeUzyhK() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (ViewUtils.f1819ixm) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.m1137lCixm();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.m5656EcrQTnpuWeU(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1112hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1006ixm();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1112hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1003RSAaYb();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1111EcrQTnpuWeUz.m1135fZsNJMl();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1111EcrQTnpuWeUz.m1150YbLdHgwGPDjtfZsN();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1143RSAaYbLdHgwGP(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper == null || ViewUtils.f1819ixm || !appCompatTextHelper.m1134DjtfZs()) {
            return;
        }
        this.f1111EcrQTnpuWeUz.m1146ixm();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m1066RSAaYb(z);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (ViewUtils.f1819ixm) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1145ixm(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (ViewUtils.f1819ixm) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1140lCixm(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (ViewUtils.f1819ixm) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1155xm(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1112hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1010jtfZsNJMlC(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1112hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1011qkFVOXoBRSAaY(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m5667zyhKqkFVOX(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m1070oBRSAaY(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m1068zyhKqkFVOX(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1142DjtfZsNJMl(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1112hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1005lCixm(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1112hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1004fZsNJMl(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1111EcrQTnpuWeUz.m1141sNJMlCixm(colorStateList);
        this.f1111EcrQTnpuWeUz.m1133EcrQTnpuWeUzy();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1111EcrQTnpuWeUz.m1153AaYbLdHgwGPDjtfZ(mode);
        this.f1111EcrQTnpuWeUz.m1133EcrQTnpuWeUzy();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1158zyhKqkFVOX(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (ViewUtils.f1819ixm) {
            super.setTextSize(i, f);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f1111EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1138VOXoBRSAa(i, f);
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m1516EcrQTnpuWeUzy(context), attributeSet, i);
        ThemeUtils.m1513zyhKqkFVOX(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f1112hKqkFVOX = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1012oBRSAaY(attributeSet, i);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f1111EcrQTnpuWeUz = appCompatTextHelper;
        appCompatTextHelper.m1144qkFVOXoB(attributeSet, i);
        appCompatTextHelper.m1133EcrQTnpuWeUzy();
        getEmojiTextViewHelper().m1067ixm(attributeSet, i);
    }
}
