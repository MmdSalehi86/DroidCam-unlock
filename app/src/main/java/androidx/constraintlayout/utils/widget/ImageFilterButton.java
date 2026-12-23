package androidx.constraintlayout.utils.widget;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageButton;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Path f4015lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public float f4016xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public float f4017OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public RectF f4018EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ImageFilterView.ImageMatrix f4019RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public LayerDrawable f4020XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public float f4021zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f4022eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ViewOutlineProvider f4023ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public Drawable f4024OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public float f4025sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public Drawable[] f4026Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public Drawable f4027YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public float f4028LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public float f4029VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float f4030jtfZsNJMlC;

    private void setOverlay(boolean z) {
        this.f4022eUzyhK = z;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.f4019RSAaY.f4055jtfZsNJMlC;
    }

    public float getCrossfade() {
        return this.f4028LdHgwGPDjtfZsNJM;
    }

    public float getImagePanX() {
        return this.f4017OXoBRS;
    }

    public float getImagePanY() {
        return this.f4016xb13f1487;
    }

    public float getImageRotate() {
        return this.f4025sNJMlCixm;
    }

    public float getImageZoom() {
        return this.f4029VOXoBRSAaYb;
    }

    public float getRound() {
        return this.f4021zyhKqkFVO;
    }

    public float getRoundPercent() {
        return this.f4030jtfZsNJMlC;
    }

    public float getSaturation() {
        return this.f4019RSAaY.f4057oBRSAaY;
    }

    public float getWarmth() {
        return this.f4019RSAaY.f4056qkFVOXoBRSAaY;
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        m3257ixm();
    }

    public void setAltImageResource(int i) {
        Drawable drawableMutate = AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i).mutate();
        this.f4024OXoBRSAa = drawableMutate;
        Drawable[] drawableArr = this.f4026Cixm;
        drawableArr[0] = this.f4027YbLdHgw;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f4026Cixm);
        this.f4020XoBRSAaYbLdHgw = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f4028LdHgwGPDjtfZsNJM);
    }

    public void setBrightness(float f) {
        ImageFilterView.ImageMatrix imageMatrix = this.f4019RSAaY;
        imageMatrix.f4052RSAaYb = f;
        imageMatrix.m3264ixm(this);
    }

    public void setContrast(float f) {
        ImageFilterView.ImageMatrix imageMatrix = this.f4019RSAaY;
        imageMatrix.f4055jtfZsNJMlC = f;
        imageMatrix.m3264ixm(this);
    }

    public void setCrossfade(float f) {
        this.f4028LdHgwGPDjtfZsNJM = f;
        if (this.f4026Cixm != null) {
            if (!this.f4022eUzyhK) {
                this.f4020XoBRSAaYbLdHgw.getDrawable(0).setAlpha((int) ((1.0f - this.f4028LdHgwGPDjtfZsNJM) * 255.0f));
            }
            this.f4020XoBRSAaYbLdHgw.getDrawable(1).setAlpha((int) (this.f4028LdHgwGPDjtfZsNJM * 255.0f));
            super.setImageDrawable(this.f4020XoBRSAaYbLdHgw);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f4024OXoBRSAa == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f4027YbLdHgw = drawableMutate;
        Drawable[] drawableArr = this.f4026Cixm;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f4024OXoBRSAa;
        LayerDrawable layerDrawable = new LayerDrawable(this.f4026Cixm);
        this.f4020XoBRSAaYbLdHgw = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f4028LdHgwGPDjtfZsNJM);
    }

    public void setImagePanX(float f) {
        this.f4017OXoBRS = f;
        m3256RSAaYb();
    }

    public void setImagePanY(float f) {
        this.f4016xb13f1487 = f;
        m3256RSAaYb();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i) {
        if (this.f4024OXoBRSAa == null) {
            super.setImageResource(i);
            return;
        }
        Drawable drawableMutate = AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i).mutate();
        this.f4027YbLdHgw = drawableMutate;
        Drawable[] drawableArr = this.f4026Cixm;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f4024OXoBRSAa;
        LayerDrawable layerDrawable = new LayerDrawable(this.f4026Cixm);
        this.f4020XoBRSAaYbLdHgw = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f4028LdHgwGPDjtfZsNJM);
    }

    public void setImageRotate(float f) {
        this.f4025sNJMlCixm = f;
        m3256RSAaYb();
    }

    public void setImageZoom(float f) {
        this.f4029VOXoBRSAaYb = f;
        m3256RSAaYb();
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f4021zyhKqkFVO = f;
            float f2 = this.f4030jtfZsNJMlC;
            this.f4030jtfZsNJMlC = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f4021zyhKqkFVO != f;
        this.f4021zyhKqkFVO = f;
        if (f != 0.0f) {
            if (this.f4015lCixm == null) {
                this.f4015lCixm = new Path();
            }
            if (this.f4018EcrQTnpuWeU == null) {
                this.f4018EcrQTnpuWeU = new RectF();
            }
            if (this.f4023ZsNJMlCixm == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f4021zyhKqkFVO);
                    }
                };
                this.f4023ZsNJMlCixm = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.f4018EcrQTnpuWeU.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f4015lCixm.reset();
            Path path = this.f4015lCixm;
            RectF rectF = this.f4018EcrQTnpuWeU;
            float f3 = this.f4021zyhKqkFVO;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f4030jtfZsNJMlC != f;
        this.f4030jtfZsNJMlC = f;
        if (f != 0.0f) {
            if (this.f4015lCixm == null) {
                this.f4015lCixm = new Path();
            }
            if (this.f4018EcrQTnpuWeU == null) {
                this.f4018EcrQTnpuWeU = new RectF();
            }
            if (this.f4023ZsNJMlCixm == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = ImageFilterButton.this.getWidth();
                        int height = ImageFilterButton.this.getHeight();
                        outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterButton.this.f4030jtfZsNJMlC) / 2.0f);
                    }
                };
                this.f4023ZsNJMlCixm = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f4030jtfZsNJMlC) / 2.0f;
            this.f4018EcrQTnpuWeU.set(0.0f, 0.0f, width, height);
            this.f4015lCixm.reset();
            this.f4015lCixm.addRoundRect(this.f4018EcrQTnpuWeU, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        ImageFilterView.ImageMatrix imageMatrix = this.f4019RSAaY;
        imageMatrix.f4057oBRSAaY = f;
        imageMatrix.m3264ixm(this);
    }

    public void setWarmth(float f) {
        ImageFilterView.ImageMatrix imageMatrix = this.f4019RSAaY;
        imageMatrix.f4056qkFVOXoBRSAaY = f;
        imageMatrix.m3264ixm(this);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m3256RSAaYb() {
        if (Float.isNaN(this.f4017OXoBRS) && Float.isNaN(this.f4016xb13f1487) && Float.isNaN(this.f4029VOXoBRSAaYb) && Float.isNaN(this.f4025sNJMlCixm)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m3257ixm();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m3257ixm() {
        if (Float.isNaN(this.f4017OXoBRS) && Float.isNaN(this.f4016xb13f1487) && Float.isNaN(this.f4029VOXoBRSAaYb) && Float.isNaN(this.f4025sNJMlCixm)) {
            return;
        }
        float f = Float.isNaN(this.f4017OXoBRS) ? 0.0f : this.f4017OXoBRS;
        float f2 = Float.isNaN(this.f4016xb13f1487) ? 0.0f : this.f4016xb13f1487;
        float f3 = Float.isNaN(this.f4029VOXoBRSAaYb) ? 1.0f : this.f4029VOXoBRSAaYb;
        float f4 = Float.isNaN(this.f4025sNJMlCixm) ? 0.0f : this.f4025sNJMlCixm;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f5 = f3 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f5, f5);
        float f6 = intrinsicWidth * f5;
        float f7 = f5 * intrinsicHeight;
        matrix.postTranslate((((f * (width - f6)) + width) - f6) * 0.5f, (((f2 * (height - f7)) + height) - f7) * 0.5f);
        matrix.postRotate(f4, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
