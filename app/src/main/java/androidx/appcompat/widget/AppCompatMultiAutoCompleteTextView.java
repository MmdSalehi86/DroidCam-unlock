package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.MultiAutoCompleteTextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableCompoundDrawablesView;
import com.dev47apps.obsdroidcam.zyhKqkFV;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatMultiAutoCompleteTextView extends MultiAutoCompleteTextView implements TintableBackgroundView, EmojiCompatConfigurationView, TintableCompoundDrawablesView {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final int[] f1203RSAaY = {R.attr.popupBackground};

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AppCompatEmojiEditTextHelper f1204VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AppCompatTextHelper f1205EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AppCompatBackgroundHelper f1206hKqkFVOX;

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1207EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f1208RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f1209ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f1210zyhKqkFVOX = false;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f1211oBRSAaY;

        public void mapProperties(PropertyMapper propertyMapper) {
            this.f1207EcrQTnpuWeUzy = propertyMapper.mapObject("backgroundTint", androidx.appcompat.R.attr.backgroundTint);
            this.f1209ixm = propertyMapper.mapObject("backgroundTintMode", androidx.appcompat.R.attr.backgroundTintMode);
            this.f1208RSAaYb = propertyMapper.mapObject("drawableTint", androidx.appcompat.R.attr.drawableTint);
            this.f1211oBRSAaY = propertyMapper.mapObject("drawableTintMode", androidx.appcompat.R.attr.drawableTintMode);
            this.f1210zyhKqkFVOX = true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void readProperties(AppCompatMultiAutoCompleteTextView appCompatMultiAutoCompleteTextView, PropertyReader propertyReader) {
            if (!this.f1210zyhKqkFVOX) {
                throw zyhKqkFV.m23769zyhKqkFVOX();
            }
            propertyReader.readObject(this.f1207EcrQTnpuWeUzy, appCompatMultiAutoCompleteTextView.getBackgroundTintList());
            propertyReader.readObject(this.f1209ixm, appCompatMultiAutoCompleteTextView.getBackgroundTintMode());
            propertyReader.readObject(this.f1208RSAaYb, appCompatMultiAutoCompleteTextView.getCompoundDrawableTintList());
            propertyReader.readObject(this.f1211oBRSAaY, appCompatMultiAutoCompleteTextView.getCompoundDrawableTintMode());
        }
    }

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.autoCompleteTextViewStyle);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1206hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1002EcrQTnpuWeUzy();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1205EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1133EcrQTnpuWeUzy();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1206hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1006ixm();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1206hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1003RSAaYb();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1205EcrQTnpuWeUz.m1135fZsNJMl();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1205EcrQTnpuWeUz.m1150YbLdHgwGPDjtfZsN();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.f1204VOXoBRSAa.m1061RSAaYb(AppCompatHintHelper.m1071zyhKqkFVOX(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1206hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1010jtfZsNJMlC(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1206hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1011qkFVOXoBRSAaY(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1205EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1205EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.f1204VOXoBRSAa.m1064oBRSAaY(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f1204VOXoBRSAa.m1063zyhKqkFVOX(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1206hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1005lCixm(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1206hKqkFVOX;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1004fZsNJMl(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1205EcrQTnpuWeUz.m1141sNJMlCixm(colorStateList);
        this.f1205EcrQTnpuWeUz.m1133EcrQTnpuWeUzy();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1205EcrQTnpuWeUz.m1153AaYbLdHgwGPDjtfZ(mode);
        this.f1205EcrQTnpuWeUz.m1133EcrQTnpuWeUzy();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper appCompatTextHelper = this.f1205EcrQTnpuWeUz;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1158zyhKqkFVOX(context, i);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m1086zyhKqkFVOX(AppCompatEmojiEditTextHelper appCompatEmojiEditTextHelper) {
        KeyListener keyListener = getKeyListener();
        if (appCompatEmojiEditTextHelper.m1060EcrQTnpuWeUzy(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerM1063zyhKqkFVOX = appCompatEmojiEditTextHelper.m1063zyhKqkFVOX(keyListener);
            if (keyListenerM1063zyhKqkFVOX == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerM1063zyhKqkFVOX);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m1516EcrQTnpuWeUzy(context), attributeSet, i);
        ThemeUtils.m1513zyhKqkFVOX(this, getContext());
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(getContext(), attributeSet, f1203RSAaY, i, 0);
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(0)) {
            setDropDownBackgroundDrawable(tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(0));
        }
        tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f1206hKqkFVOX = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1012oBRSAaY(attributeSet, i);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f1205EcrQTnpuWeUz = appCompatTextHelper;
        appCompatTextHelper.m1144qkFVOXoB(attributeSet, i);
        appCompatTextHelper.m1133EcrQTnpuWeUzy();
        AppCompatEmojiEditTextHelper appCompatEmojiEditTextHelper = new AppCompatEmojiEditTextHelper(this);
        this.f1204VOXoBRSAa = appCompatEmojiEditTextHelper;
        appCompatEmojiEditTextHelper.m1062ixm(attributeSet, i);
        m1086zyhKqkFVOX(appCompatEmojiEditTextHelper);
    }
}
