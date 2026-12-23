package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.widget.CompoundButtonCompat;
import androidx.media3.extractor.flv.ME.GTuSOo;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.i5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0739i5 extends AppCompatCheckBox {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static final int f19176vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static final int[][] f19178YbLdHgwG;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static final int[] f19180tfZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f19181lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public PorterDuff.Mode f19182xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public ColorStateList f19183OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f19184zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f19185EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public Drawable f19186XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public ColorStateList f19187zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public Drawable f19188eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f19189ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final AnimatedVectorDrawableCompat f19190x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f19191OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public CharSequence f19192YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int[] f19193sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public CharSequence f19194Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public ColorStateList f19195YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final LinkedHashSet f19196LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final Animatable2Compat.AnimationCallback f19197ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f19198VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public CompoundButton.OnCheckedChangeListener f19199Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final LinkedHashSet f19200jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static final int f19179Cixm = AbstractC1249te.Widget_MaterialComponents_CompoundButton_CheckBox;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static final int[] f19177LdHgwGPDjtfZ = {AbstractC0844ke.state_indeterminate};

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.i5$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy extends View.BaseSavedState {
        public static final Parcelable.Creator<EcrQTnpuWeUzy> CREATOR = new zyhKqkFVOX();

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f19201hKqkFVOX;

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.i5$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public EcrQTnpuWeUzy[] newArray(int i) {
                return new EcrQTnpuWeUzy[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public EcrQTnpuWeUzy createFromParcel(Parcel parcel) {
                return new EcrQTnpuWeUzy(parcel, null);
            }
        }

        public /* synthetic */ EcrQTnpuWeUzy(Parcel parcel, zyhKqkFVOX zyhkqkfvox) {
            this(parcel);
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + m20458zyhKqkFVOX() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.f19201hKqkFVOX));
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String m20458zyhKqkFVOX() {
            int i = this.f19201hKqkFVOX;
            if (i != 1) {
                return i != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        public EcrQTnpuWeUzy(Parcelable parcelable) {
            super(parcelable);
        }

        public EcrQTnpuWeUzy(Parcel parcel) {
            super(parcel);
            this.f19201hKqkFVOX = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.i5$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX extends Animatable2Compat.AnimationCallback {
        public zyhKqkFVOX() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo15229EcrQTnpuWeUzy(Drawable drawable) {
            super.mo15229EcrQTnpuWeUzy(drawable);
            ColorStateList colorStateList = C0739i5.this.f19195YbLdHgw;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo15230ixm(Drawable drawable) {
            super.mo15230ixm(drawable);
            C0739i5 c0739i5 = C0739i5.this;
            ColorStateList colorStateList = c0739i5.f19195YbLdHgw;
            if (colorStateList != null) {
                drawable.setTint(colorStateList.getColorForState(c0739i5.f19193sNJMlCixm, C0739i5.this.f19195YbLdHgw.getDefaultColor()));
            }
        }
    }

    public C0739i5(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.checkboxStyle);
    }

    private String getButtonStateDescription() {
        int i = this.f19198VOXoBRSAaYb;
        if (i == 1) {
            return getResources().getString(AbstractC1159re.mtrl_checkbox_state_description_checked);
        }
        return i == 0 ? getResources().getString(AbstractC1159re.mtrl_checkbox_state_description_unchecked) : getResources().getString(AbstractC1159re.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f19187zyhKqkFVO == null) {
            int[][] iArr = f19178YbLdHgwG;
            int[] iArr2 = new int[iArr.length];
            int iM20605RSAaYb = AbstractC0827k5.m20605RSAaYb(this, androidx.appcompat.R.attr.colorControlActivated);
            int iM20605RSAaYb2 = AbstractC0827k5.m20605RSAaYb(this, androidx.appcompat.R.attr.colorError);
            int iM20605RSAaYb3 = AbstractC0827k5.m20605RSAaYb(this, AbstractC0844ke.colorSurface);
            int iM20605RSAaYb4 = AbstractC0827k5.m20605RSAaYb(this, AbstractC0844ke.colorOnSurface);
            iArr2[0] = AbstractC0827k5.m20606fZsNJMl(iM20605RSAaYb3, iM20605RSAaYb2, 1.0f);
            iArr2[1] = AbstractC0827k5.m20606fZsNJMl(iM20605RSAaYb3, iM20605RSAaYb, 1.0f);
            iArr2[2] = AbstractC0827k5.m20606fZsNJMl(iM20605RSAaYb3, iM20605RSAaYb4, 0.54f);
            iArr2[3] = AbstractC0827k5.m20606fZsNJMl(iM20605RSAaYb3, iM20605RSAaYb4, 0.38f);
            iArr2[4] = AbstractC0827k5.m20606fZsNJMl(iM20605RSAaYb3, iM20605RSAaYb4, 0.38f);
            this.f19187zyhKqkFVO = new ColorStateList(iArr, iArr2);
        }
        return this.f19187zyhKqkFVO;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f19195YbLdHgw;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f19186XoBRSAaYbLdHgw;
    }

    public Drawable getButtonIconDrawable() {
        return this.f19188eUzyhK;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f19183OXoBRS;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f19182xb13f1487;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f19195YbLdHgw;
    }

    public int getCheckedState() {
        return this.f19198VOXoBRSAaYb;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f19194Cixm;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f19198VOXoBRSAaYb == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19181lCixm && this.f19195YbLdHgw == null && this.f19183OXoBRS == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f19177LdHgwGPDjtfZ);
        }
        if (m20452RSAaYb()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f19180tfZsNJMlCixm);
        }
        this.f19193sNJMlCixm = AbstractC1700kFVOXoB.m23058oBRSAaY(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawableM5572zyhKqkFVOX;
        if (!this.f19189ZsNJMlCixm || !TextUtils.isEmpty(getText()) || (drawableM5572zyhKqkFVOX = CompoundButtonCompat.m5572zyhKqkFVOX(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableM5572zyhKqkFVOX.getIntrinsicWidth()) / 2) * (AbstractC1531zq.m22048puWeUzyhK(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableM5572zyhKqkFVOX.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && m20452RSAaYb()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f19194Cixm));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof EcrQTnpuWeUzy)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        EcrQTnpuWeUzy ecrQTnpuWeUzy = (EcrQTnpuWeUzy) parcelable;
        super.onRestoreInstanceState(ecrQTnpuWeUzy.getSuperState());
        setCheckedState(ecrQTnpuWeUzy.f19201hKqkFVOX);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy(super.onSaveInstanceState());
        ecrQTnpuWeUzy.f19201hKqkFVOX = getCheckedState();
        return ecrQTnpuWeUzy;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f19188eUzyhK = drawable;
        m20457oBRSAaY();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f19183OXoBRS == colorStateList) {
            return;
        }
        this.f19183OXoBRS = colorStateList;
        m20457oBRSAaY();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f19182xb13f1487 == mode) {
            return;
        }
        this.f19182xb13f1487 = mode;
        m20457oBRSAaY();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f19195YbLdHgw == colorStateList) {
            return;
        }
        this.f19195YbLdHgw = colorStateList;
        m20457oBRSAaY();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m20457oBRSAaY();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.f19189ZsNJMlCixm = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        AutofillManager autofillManagerM20324zyhKqkFVOX;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f19198VOXoBRSAaYb != i) {
            this.f19198VOXoBRSAaYb = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            m20455jtfZsNJMlC();
            if (this.f19184zyhKq) {
                return;
            }
            this.f19184zyhKq = true;
            LinkedHashSet linkedHashSet = this.f19200jtfZsNJMlC;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
                    throw null;
                }
            }
            if (this.f19198VOXoBRSAaYb != 2 && (onCheckedChangeListener = this.f19199Cixm) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillManagerM20324zyhKqkFVOX = AbstractC0649g5.m20324zyhKqkFVOX(getContext().getSystemService(AbstractC0604f5.m20286zyhKqkFVOX()))) != null) {
                autofillManagerM20324zyhKqkFVOX.notifyValueChanged(this);
            }
            this.f19184zyhKq = false;
        }
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f19194Cixm = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.f19185EcrQTnpuWeU == z) {
            return;
        }
        this.f19185EcrQTnpuWeU = z;
        refreshDrawableState();
        Iterator it = this.f19196LdHgwGPDjtfZsNJM.iterator();
        if (it.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f19199Cixm = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f19192YbLdHgwGPDjtfZsN = charSequence;
        if (charSequence == null) {
            m20455jtfZsNJMlC();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f19181lCixm = z;
        if (z) {
            CompoundButtonCompat.m5570RSAaYb(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.m5570RSAaYb(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m20452RSAaYb() {
        return this.f19185EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m20453ixm(TintTypedArray tintTypedArray) {
        return tintTypedArray.m1536zyhKq(AbstractC1294ue.MaterialCheckBox_android_button, 0) == f19176vIEcrQTnpuWeU && tintTypedArray.m1536zyhKq(AbstractC1294ue.MaterialCheckBox_buttonCompat, 0) == 0;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m20454puWeUzyhK() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f19186XoBRSAaYbLdHgw;
        if (drawable != null && (colorStateList2 = this.f19195YbLdHgw) != null) {
            drawable.setTintList(colorStateList2);
        }
        Drawable drawable2 = this.f19188eUzyhK;
        if (drawable2 == null || (colorStateList = this.f19183OXoBRS) == null) {
            return;
        }
        drawable2.setTintList(colorStateList);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m20455jtfZsNJMlC() {
        if (Build.VERSION.SDK_INT < 30 || this.f19192YbLdHgwGPDjtfZsN != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m20456qkFVOXoBRSAaY() {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat;
        if (this.f19191OXoBRSAa) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat2 = this.f19190x6428a58a;
            if (animatedVectorDrawableCompat2 != null) {
                animatedVectorDrawableCompat2.m15238qkFVOXoBRSAaY(this.f19197ixm);
                this.f19190x6428a58a.m15236ixm(this.f19197ixm);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.f19186XoBRSAaYbLdHgw;
                if (!(drawable instanceof AnimatedStateListDrawable) || (animatedVectorDrawableCompat = this.f19190x6428a58a) == null) {
                    return;
                }
                int i = AbstractC1024oe.checked;
                int i2 = AbstractC1024oe.unchecked;
                ((AnimatedStateListDrawable) drawable).addTransition(i, i2, animatedVectorDrawableCompat, false);
                ((AnimatedStateListDrawable) this.f19186XoBRSAaYbLdHgw).addTransition(AbstractC1024oe.indeterminate, i2, this.f19190x6428a58a, false);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m20457oBRSAaY() {
        this.f19186XoBRSAaYbLdHgw = AbstractC1700kFVOXoB.m23052ixm(this.f19186XoBRSAaYbLdHgw, this.f19195YbLdHgw, CompoundButtonCompat.m5571ixm(this));
        this.f19188eUzyhK = AbstractC1700kFVOXoB.m23052ixm(this.f19188eUzyhK, this.f19183OXoBRS, this.f19182xb13f1487);
        m20456qkFVOXoBRSAaY();
        m20454puWeUzyhK();
        super.setButtonDrawable(AbstractC1700kFVOXoB.m23054zyhKqkFVOX(this.f19186XoBRSAaYbLdHgw, this.f19188eUzyhK));
        refreshDrawableState();
    }

    static {
        int i = AbstractC0844ke.state_error;
        f19180tfZsNJMlCixm = new int[]{i};
        f19178YbLdHgwG = new int[][]{new int[]{android.R.attr.state_enabled, i}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
        f19176vIEcrQTnpuWeU = Resources.getSystem().getIdentifier(GTuSOo.TMMTNXCQJtJqYH, "drawable", "android");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0739i5(Context context, AttributeSet attributeSet, int i) {
        int i2 = f19179Cixm;
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, i2), attributeSet, i);
        this.f19196LdHgwGPDjtfZsNJM = new LinkedHashSet();
        this.f19200jtfZsNJMlC = new LinkedHashSet();
        this.f19190x6428a58a = AnimatedVectorDrawableCompat.m15235zyhKqkFVOX(getContext(), AbstractC0979ne.mtrl_checkbox_button_checked_unchecked);
        this.f19197ixm = new zyhKqkFVOX();
        Context context2 = getContext();
        this.f19186XoBRSAaYbLdHgw = CompoundButtonCompat.m5572zyhKqkFVOX(this);
        this.f19195YbLdHgw = getSuperButtonTintList();
        setSupportButtonTintList(null);
        TintTypedArray tintTypedArrayM20377fZsNJMl = AbstractC0674gm.m20377fZsNJMl(context2, attributeSet, AbstractC1294ue.MaterialCheckBox, i, i2, new int[0]);
        this.f19188eUzyhK = tintTypedArrayM20377fZsNJMl.m1539qkFVOXoBRSAaY(AbstractC1294ue.MaterialCheckBox_buttonIcon);
        if (this.f19186XoBRSAaYbLdHgw != null && AbstractC0674gm.m20383qkFVOXoBRSAaY(context2) && m20453ixm(tintTypedArrayM20377fZsNJMl)) {
            super.setButtonDrawable((Drawable) null);
            this.f19186XoBRSAaYbLdHgw = AppCompatResources.m558EcrQTnpuWeUzy(context2, AbstractC0979ne.mtrl_checkbox_button);
            this.f19191OXoBRSAa = true;
            if (this.f19188eUzyhK == null) {
                this.f19188eUzyhK = AppCompatResources.m558EcrQTnpuWeUzy(context2, AbstractC0979ne.mtrl_checkbox_button_icon);
            }
        }
        this.f19183OXoBRS = AbstractC0962n5.m20820EcrQTnpuWeUzy(context2, tintTypedArrayM20377fZsNJMl, AbstractC1294ue.MaterialCheckBox_buttonIconTint);
        this.f19182xb13f1487 = AbstractC1531zq.m22046lCixm(tintTypedArrayM20377fZsNJMl.m1535YbLdHgwGPDjtfZsN(AbstractC1294ue.MaterialCheckBox_buttonIconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f19181lCixm = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.MaterialCheckBox_useMaterialThemeColors, false);
        this.f19189ZsNJMlCixm = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.MaterialCheckBox_centerIfNoTextEnabled, true);
        this.f19185EcrQTnpuWeU = tintTypedArrayM20377fZsNJMl.m1534zyhKqkFVOX(AbstractC1294ue.MaterialCheckBox_errorShown, false);
        this.f19194Cixm = tintTypedArrayM20377fZsNJMl.m1526EcrQTnpuWeU(AbstractC1294ue.MaterialCheckBox_errorAccessibilityLabel);
        int i3 = AbstractC1294ue.MaterialCheckBox_checkedState;
        if (tintTypedArrayM20377fZsNJMl.m1529DjtfZsNJMl(i3)) {
            setCheckedState(tintTypedArrayM20377fZsNJMl.m1535YbLdHgwGPDjtfZsN(i3, 0));
        }
        tintTypedArrayM20377fZsNJMl.m1537AaYbLdHgwGPDjtfZ();
        m20457oBRSAaY();
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f19186XoBRSAaYbLdHgw = drawable;
        this.f19191OXoBRSAa = false;
        m20457oBRSAaY();
    }
}
