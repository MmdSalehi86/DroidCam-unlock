package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.CheckBox;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableCompoundButton;
import androidx.core.widget.TintableCompoundDrawablesView;
import com.dev47apps.obsdroidcam.zyhKqkFV;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox implements TintableCompoundButton, TintableBackgroundView, EmojiCompatConfigurationView, TintableCompoundDrawablesView {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AppCompatTextHelper f1123VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public AppCompatEmojiTextHelper f1124RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final AppCompatBackgroundHelper f1125EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AppCompatCompoundButtonHelper f1126hKqkFVOX;

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1127EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f1128RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f1129ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f1130zyhKqkFVOX = false;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f1131jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f1132qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f1133oBRSAaY;

        public void mapProperties(PropertyMapper propertyMapper) {
            this.f1127EcrQTnpuWeUzy = propertyMapper.mapObject("backgroundTint", R.attr.backgroundTint);
            this.f1129ixm = propertyMapper.mapObject("backgroundTintMode", R.attr.backgroundTintMode);
            this.f1128RSAaYb = propertyMapper.mapObject("buttonTint", R.attr.buttonTint);
            this.f1133oBRSAaY = propertyMapper.mapObject("buttonTintMode", R.attr.buttonTintMode);
            this.f1131jtfZsNJMlC = propertyMapper.mapObject("drawableTint", R.attr.drawableTint);
            this.f1132qkFVOXoBRSAaY = propertyMapper.mapObject("drawableTintMode", R.attr.drawableTintMode);
            this.f1130zyhKqkFVOX = true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void readProperties(AppCompatCheckBox appCompatCheckBox, PropertyReader propertyReader) {
            if (!this.f1130zyhKqkFVOX) {
                throw zyhKqkFV.m23769zyhKqkFVOX();
            }
            propertyReader.readObject(this.f1127EcrQTnpuWeUzy, appCompatCheckBox.getBackgroundTintList());
            propertyReader.readObject(this.f1129ixm, appCompatCheckBox.getBackgroundTintMode());
            propertyReader.readObject(this.f1128RSAaYb, appCompatCheckBox.getButtonTintList());
            propertyReader.readObject(this.f1133oBRSAaY, appCompatCheckBox.getButtonTintMode());
            propertyReader.readObject(this.f1131jtfZsNJMlC, appCompatCheckBox.getCompoundDrawableTintList());
            propertyReader.readObject(this.f1132qkFVOXoBRSAaY, appCompatCheckBox.getCompoundDrawableTintMode());
        }
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f1124RSAaY == null) {
            this.f1124RSAaY = new AppCompatEmojiTextHelper(this);
        }
        return this.f1124RSAaY;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1125EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1002EcrQTnpuWeUzy();
        }
        AppCompatTextHelper appCompatTextHelper = this.f1123VOXoBRSAa;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1133EcrQTnpuWeUzy();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1125EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1006ixm();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1125EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.m1003RSAaYb();
        }
        return null;
    }

    @Override // androidx.core.widget.TintableCompoundButton
    public ColorStateList getSupportButtonTintList() {
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f1126hKqkFVOX;
        if (appCompatCompoundButtonHelper != null) {
            return appCompatCompoundButtonHelper.m1024EcrQTnpuWeUzy();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f1126hKqkFVOX;
        if (appCompatCompoundButtonHelper != null) {
            return appCompatCompoundButtonHelper.m1026ixm();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1123VOXoBRSAa.m1135fZsNJMl();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1123VOXoBRSAa.m1150YbLdHgwGPDjtfZsN();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m1066RSAaYb(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1125EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1010jtfZsNJMlC(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1125EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1011qkFVOXoBRSAaY(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f1126hKqkFVOX;
        if (appCompatCompoundButtonHelper != null) {
            appCompatCompoundButtonHelper.m1030oBRSAaY();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1123VOXoBRSAa;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f1123VOXoBRSAa;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.m1136EcrQTnpuWeU();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m1070oBRSAaY(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m1068zyhKqkFVOX(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1125EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1005lCixm(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f1125EcrQTnpuWeUz;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.m1004fZsNJMl(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f1126hKqkFVOX;
        if (appCompatCompoundButtonHelper != null) {
            appCompatCompoundButtonHelper.m1028jtfZsNJMlC(colorStateList);
        }
    }

    @Override // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = this.f1126hKqkFVOX;
        if (appCompatCompoundButtonHelper != null) {
            appCompatCompoundButtonHelper.m1029qkFVOXoBRSAaY(mode);
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f1123VOXoBRSAa.m1141sNJMlCixm(colorStateList);
        this.f1123VOXoBRSAa.m1133EcrQTnpuWeUzy();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f1123VOXoBRSAa.m1153AaYbLdHgwGPDjtfZ(mode);
        this.f1123VOXoBRSAa.m1133EcrQTnpuWeUzy();
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m1516EcrQTnpuWeUzy(context), attributeSet, i);
        ThemeUtils.m1513zyhKqkFVOX(this, getContext());
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper = new AppCompatCompoundButtonHelper(this);
        this.f1126hKqkFVOX = appCompatCompoundButtonHelper;
        appCompatCompoundButtonHelper.m1025RSAaYb(attributeSet, i);
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f1125EcrQTnpuWeUz = appCompatBackgroundHelper;
        appCompatBackgroundHelper.m1012oBRSAaY(attributeSet, i);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f1123VOXoBRSAa = appCompatTextHelper;
        appCompatTextHelper.m1144qkFVOXoB(attributeSet, i);
        getEmojiTextViewHelper().m1067ixm(attributeSet, i);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }
}
