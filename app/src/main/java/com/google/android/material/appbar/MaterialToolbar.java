package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import com.dev47apps.obsdroidcam.AbstractC0674gm;
import com.dev47apps.obsdroidcam.AbstractC1052p5;
import com.dev47apps.obsdroidcam.AbstractC1232t5;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1700kFVOXoB;
import com.dev47apps.obsdroidcam.C1007o5;
import com.dev47apps.obsdroidcam.Lm;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public Boolean f48978yhKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public Integer f48979fZsNJMlCixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public boolean f48980HgwGPDjtf;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public boolean f48981sNJMlC;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public ImageView.ScaleType f48982oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public static final int f48977Cixm = AbstractC1249te.Widget_MaterialComponents_Toolbar;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public static final ImageView.ScaleType[] f48976yhKqkFVOX = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f48982oBRSAaYbLdHgwGPD;
    }

    public Integer getNavigationIconTint() {
        return this.f48979fZsNJMlCixm;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC1052p5.m21121oBRSAaY(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m45717tfZsNJMlCixm();
        m45712vIEcrQTnpuWeU();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        AbstractC1052p5.m21117RSAaYb(this, f);
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.f48978yhKqkFVOXoB;
        if (bool == null || bool.booleanValue() != z) {
            this.f48978yhKqkFVOXoB = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f48982oBRSAaYbLdHgwGPD != scaleType) {
            this.f48982oBRSAaYbLdHgwGPD = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m45714YbLdHgwG(drawable));
    }

    public void setNavigationIconTint(int i) {
        this.f48979fZsNJMlCixm = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.f48980HgwGPDjtf != z) {
            this.f48980HgwGPDjtf = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.f48981sNJMlC != z) {
            this.f48981sNJMlC = z;
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m45712vIEcrQTnpuWeU() {
        ImageView imageViewM18062EcrQTnpuWeUzy = Lm.m18062EcrQTnpuWeUzy(this);
        if (imageViewM18062EcrQTnpuWeUzy != null) {
            Boolean bool = this.f48978yhKqkFVOXoB;
            if (bool != null) {
                imageViewM18062EcrQTnpuWeUzy.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f48982oBRSAaYbLdHgwGPD;
            if (scaleType != null) {
                imageViewM18062EcrQTnpuWeUzy.setScaleType(scaleType);
            }
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final void m45713LdHgwGPDjtfZ(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i += iMax;
            i2 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i, view.getTop(), i2, view.getBottom());
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final Drawable m45714YbLdHgwG(Drawable drawable) {
        if (drawable == null || this.f48979fZsNJMlCixm == null) {
            return drawable;
        }
        Drawable drawableM4345OXoBRSAaYbL = DrawableCompat.m4345OXoBRSAaYbL(drawable.mutate());
        drawableM4345OXoBRSAaYbL.setTint(this.f48979fZsNJMlCixm.intValue());
        return drawableM4345OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final Pair m45715ixm(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m45716Cixm(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : AbstractC1700kFVOXoB.m23056jtfZsNJMlC(background);
        if (colorStateListValueOf != null) {
            C1007o5 c1007o5 = new C1007o5();
            c1007o5.m20973Cixm(colorStateListValueOf);
            c1007o5.m20955zyhKq(context);
            c1007o5.m20947(getElevation());
            setBackground(c1007o5);
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m45717tfZsNJMlCixm() {
        if (this.f48981sNJMlC || this.f48980HgwGPDjtf) {
            TextView textViewM18066oBRSAaY = Lm.m18066oBRSAaY(this);
            TextView textViewM18064ixm = Lm.m18064ixm(this);
            if (textViewM18066oBRSAaY == null && textViewM18064ixm == null) {
                return;
            }
            Pair pairM45715ixm = m45715ixm(textViewM18066oBRSAaY, textViewM18064ixm);
            if (this.f48981sNJMlC && textViewM18066oBRSAaY != null) {
                m45713LdHgwGPDjtfZ(textViewM18066oBRSAaY, pairM45715ixm);
            }
            if (!this.f48980HgwGPDjtf || textViewM18064ixm == null) {
                return;
            }
            m45713LdHgwGPDjtfZ(textViewM18064ixm, pairM45715ixm);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        int i2 = f48977Cixm;
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context2, attributeSet, AbstractC1294ue.MaterialToolbar, i, i2, new int[0]);
        int i3 = AbstractC1294ue.MaterialToolbar_navigationIconTint;
        if (typedArrayM20378lCixm.hasValue(i3)) {
            setNavigationIconTint(typedArrayM20378lCixm.getColor(i3, -1));
        }
        this.f48981sNJMlC = typedArrayM20378lCixm.getBoolean(AbstractC1294ue.MaterialToolbar_titleCentered, false);
        this.f48980HgwGPDjtf = typedArrayM20378lCixm.getBoolean(AbstractC1294ue.MaterialToolbar_subtitleCentered, false);
        int i4 = typedArrayM20378lCixm.getInt(AbstractC1294ue.MaterialToolbar_logoScaleType, -1);
        if (i4 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f48976yhKqkFVOX;
            if (i4 < scaleTypeArr.length) {
                this.f48982oBRSAaYbLdHgwGPD = scaleTypeArr[i4];
            }
        }
        int i5 = AbstractC1294ue.MaterialToolbar_logoAdjustViewBounds;
        if (typedArrayM20378lCixm.hasValue(i5)) {
            this.f48978yhKqkFVOXoB = Boolean.valueOf(typedArrayM20378lCixm.getBoolean(i5, false));
        }
        typedArrayM20378lCixm.recycle();
        m45716Cixm(context2);
    }
}
