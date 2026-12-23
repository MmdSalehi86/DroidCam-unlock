package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.CheckedTextView;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCheckedTextView;
import androidx.core.widget.TintableCompoundDrawablesView;
import com.dev47apps.obsdroidcam.zyhKqkFV;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView implements TintableCheckedTextView, TintableBackgroundView, EmojiCompatConfigurationView, TintableCompoundDrawablesView {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AppCompatTextHelper f1134VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public AppCompatEmojiTextHelper f1135RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AppCompatBackgroundHelper f1136EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AppCompatCheckedTextViewHelper f1137hKqkFVOX;

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1138EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f1139RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f1140ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f1141zyhKqkFVOX = false;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f1142jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f1143qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f1144oBRSAaY;

        public void mapProperties(PropertyMapper propertyMapper) {
            this.f1138EcrQTnpuWeUzy = propertyMapper.mapObject("backgroundTint", R.attr.backgroundTint);
            this.f1140ixm = propertyMapper.mapObject("backgroundTintMode", R.attr.backgroundTintMode);
            this.f1139RSAaYb = propertyMapper.mapObject("checkMarkTint", R.attr.checkMarkTint);
            this.f1144oBRSAaY = propertyMapper.mapObject("checkMarkTintMode", R.attr.checkMarkTintMode);
            this.f1142jtfZsNJMlC = propertyMapper.mapObject("drawableTint", R.attr.drawableTint);
            this.f1143qkFVOXoBRSAaY = propertyMapper.mapObject("drawableTintMode", R.attr.drawableTintMode);
            this.f1141zyhKqkFVOX = true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void readProperties(AppCompatCheckedTextView appCompatCheckedTextView, PropertyReader propertyReader) {
            if (!this.f1141zyhKqkFVOX) {
                throw zyhKqkFV.m23769zyhKqkFVOX();
            }
            propertyReader.readObject(this.f1138EcrQTnpuWeUzy, appCompatCheckedTextView.getBackgroundTintList());
            propertyReader.readObject(this.f1140ixm, appCompatCheckedTextView.getBackgroundTintMode());
            propertyReader.readObject(this.f1139RSAaYb, appCompatCheckedTextView.getCheckMarkTintList());
            propertyReader.readObject(this.f1144oBRSAaY, appCompatCheckedTextView.getCheckMarkTintMode());
            propertyReader.readObject(this.f1142jtfZsNJMlC, appCompatCheckedTextView.getCompoundDrawableTintList());
            propertyReader.readObject(this.f1143qkFVOXoBRSAaY, appCompatCheckedTextView.getCompoundDrawableTintMode());
        }
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f1135RSAaY == null) {
            this.f1135RSAaY = new AppCompatEmojiTextHelper(this);
        }
        return this.f1135RSAaY;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatTextHelper appCompatTextHelper = this.f1134VOXoBRSAa;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1133EcrQTnpuWeUzy();
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1136EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1002EcrQTnpuWeUzy();
        }
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f1137hKqkFVOX;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.m1020zyhKqkFVOX();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.m5656EcrQTnpuWeU(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1136EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1006ixm();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1136EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1003RSAaYb();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f1137hKqkFVOX;
        if (appCompatCheckedTextViewHelper != null) {
            return appCompatCheckedTextViewHelper.m1017EcrQTnpuWeUzy();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f1137hKqkFVOX;
        if (appCompatCheckedTextViewHelper != null) {
            return appCompatCheckedTextViewHelper.m1019ixm();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1134VOXoBRSAa.m1135fZsNJMl();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1134VOXoBRSAa.m1150YbLdHgwGPDjtfZsN();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AppCompatHintHelper.m1071zyhKqkFVOX(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m1066RSAaYb(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1136EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1010jtfZsNJMlC(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1136EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1011qkFVOXoBRSAaY(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f1137hKqkFVOX;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.m1023oBRSAaY();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1134VOXoBRSAa;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1134VOXoBRSAa;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m5667zyhKqkFVOX(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m1070oBRSAaY(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1136EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1005lCixm(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1136EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1004fZsNJMl(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f1137hKqkFVOX;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.m1021jtfZsNJMlC(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = this.f1137hKqkFVOX;
        if (appCompatCheckedTextViewHelper != null) {
            appCompatCheckedTextViewHelper.m1022qkFVOXoBRSAaY(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1134VOXoBRSAa.m1141sNJMlCixm(colorStateList);
        this.f1134VOXoBRSAa.m1133EcrQTnpuWeUzy();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1134VOXoBRSAa.m1153AaYbLdHgwGPDjtfZ(mode);
        this.f1134VOXoBRSAa.m1133EcrQTnpuWeUzy();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper appCompatTextHelper = this.f1134VOXoBRSAa;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1158zyhKqkFVOX(context, i);
        }
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m1516EcrQTnpuWeUzy(context), attributeSet, i);
        ThemeUtils.m1513zyhKqkFVOX(this, getContext());
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f1134VOXoBRSAa = appCompatTextHelper;
        appCompatTextHelper.m1144qkFVOXoB(attributeSet, i);
        appCompatTextHelper.m1133EcrQTnpuWeUzy();
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f1136EcrQTnpuWeUz = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1012oBRSAaY(attributeSet, i);
        AppCompatCheckedTextViewHelper appCompatCheckedTextViewHelper = new AppCompatCheckedTextViewHelper(this);
        this.f1137hKqkFVOX = appCompatCheckedTextViewHelper;
        appCompatCheckedTextViewHelper.m1018RSAaYb(attributeSet, i);
        getEmojiTextViewHelper().m1067ixm(attributeSet, i);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }
}
