package androidx.constraintlayout.utils.widget;

import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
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
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public float f4033lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public float f4034xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public float f4035OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public float f4036EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ImageMatrix f4037RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public ViewOutlineProvider f4038XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Drawable f4039zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public RectF f4040eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public float f4041ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public Drawable[] f4042OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public float f4043sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public Path f4044Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public LayerDrawable f4045YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f4046LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public float f4047VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Drawable f4048jtfZsNJMlC;

    public static class ImageMatrix {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public float[] f4054zyhKqkFVOX = new float[20];

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ColorMatrix f4051EcrQTnpuWeUzy = new ColorMatrix();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ColorMatrix f4053ixm = new ColorMatrix();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f4052RSAaYb = 1.0f;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f4057oBRSAaY = 1.0f;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public float f4055jtfZsNJMlC = 1.0f;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public float f4056qkFVOXoBRSAaY = 1.0f;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m3262EcrQTnpuWeUzy(float f) {
            float f2 = 1.0f - f;
            float f3 = 0.2999f * f2;
            float f4 = 0.587f * f2;
            float f5 = f2 * 0.114f;
            float[] fArr = this.f4054zyhKqkFVOX;
            fArr[0] = f3 + f;
            fArr[1] = f4;
            fArr[2] = f5;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f3;
            fArr[6] = f4 + f;
            fArr[7] = f5;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f3;
            fArr[11] = f4;
            fArr[12] = f5 + f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m3263RSAaYb(float f) {
            float fLog;
            float fPow;
            float fLog2;
            if (f <= 0.0f) {
                f = 0.01f;
            }
            float f2 = (5000.0f / f) / 100.0f;
            if (f2 > 66.0f) {
                double d = f2 - 60.0f;
                fPow = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f2)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f2 < 66.0f) {
                fLog2 = f2 > 19.0f ? (((float) Math.log(f2 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
            } else {
                fLog2 = 255.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            float[] fArr = this.f4054zyhKqkFVOX;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m3264ixm(ImageView imageView) {
            boolean z;
            this.f4051EcrQTnpuWeUzy.reset();
            float f = this.f4057oBRSAaY;
            boolean z2 = true;
            if (f != 1.0f) {
                m3262EcrQTnpuWeUzy(f);
                this.f4051EcrQTnpuWeUzy.set(this.f4054zyhKqkFVOX);
                z = true;
            } else {
                z = false;
            }
            float f2 = this.f4055jtfZsNJMlC;
            if (f2 != 1.0f) {
                this.f4053ixm.setScale(f2, f2, f2, 1.0f);
                this.f4051EcrQTnpuWeUzy.postConcat(this.f4053ixm);
                z = true;
            }
            float f3 = this.f4056qkFVOXoBRSAaY;
            if (f3 != 1.0f) {
                m3263RSAaYb(f3);
                this.f4053ixm.set(this.f4054zyhKqkFVOX);
                this.f4051EcrQTnpuWeUzy.postConcat(this.f4053ixm);
                z = true;
            }
            float f4 = this.f4052RSAaYb;
            if (f4 != 1.0f) {
                m3265zyhKqkFVOX(f4);
                this.f4053ixm.set(this.f4054zyhKqkFVOX);
                this.f4051EcrQTnpuWeUzy.postConcat(this.f4053ixm);
            } else {
                z2 = z;
            }
            if (z2) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f4051EcrQTnpuWeUzy));
            } else {
                imageView.clearColorFilter();
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m3265zyhKqkFVOX(float f) {
            float[] fArr = this.f4054zyhKqkFVOX;
            fArr[0] = f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }
    }

    private void setOverlay(boolean z) {
        this.f4046LdHgwGPDjtfZsNJM = z;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private void m3260jtfZsNJMlC() {
        if (Float.isNaN(this.f4035OXoBRS) && Float.isNaN(this.f4034xb13f1487) && Float.isNaN(this.f4047VOXoBRSAaYb) && Float.isNaN(this.f4043sNJMlCixm)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m3261oBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    private void m3261oBRSAaY() {
        if (Float.isNaN(this.f4035OXoBRS) && Float.isNaN(this.f4034xb13f1487) && Float.isNaN(this.f4047VOXoBRSAaYb) && Float.isNaN(this.f4043sNJMlCixm)) {
            return;
        }
        float f = Float.isNaN(this.f4035OXoBRS) ? 0.0f : this.f4035OXoBRS;
        float f2 = Float.isNaN(this.f4034xb13f1487) ? 0.0f : this.f4034xb13f1487;
        float f3 = Float.isNaN(this.f4047VOXoBRSAaYb) ? 1.0f : this.f4047VOXoBRSAaYb;
        float f4 = Float.isNaN(this.f4043sNJMlCixm) ? 0.0f : this.f4043sNJMlCixm;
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

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f4037RSAaY.f4052RSAaYb;
    }

    public float getContrast() {
        return this.f4037RSAaY.f4055jtfZsNJMlC;
    }

    public float getCrossfade() {
        return this.f4033lCixm;
    }

    public float getImagePanX() {
        return this.f4035OXoBRS;
    }

    public float getImagePanY() {
        return this.f4034xb13f1487;
    }

    public float getImageRotate() {
        return this.f4043sNJMlCixm;
    }

    public float getImageZoom() {
        return this.f4047VOXoBRSAaYb;
    }

    public float getRound() {
        return this.f4036EcrQTnpuWeU;
    }

    public float getRoundPercent() {
        return this.f4041ZsNJMlCixm;
    }

    public float getSaturation() {
        return this.f4037RSAaY.f4057oBRSAaY;
    }

    public float getWarmth() {
        return this.f4037RSAaY.f4056qkFVOXoBRSAaY;
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        m3261oBRSAaY();
    }

    public void setAltImageResource(int i) {
        Drawable drawableMutate = AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i).mutate();
        this.f4048jtfZsNJMlC = drawableMutate;
        Drawable[] drawableArr = this.f4042OXoBRSAa;
        drawableArr[0] = this.f4039zyhKqkFVO;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f4042OXoBRSAa);
        this.f4045YbLdHgw = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f4033lCixm);
    }

    public void setBrightness(float f) {
        ImageMatrix imageMatrix = this.f4037RSAaY;
        imageMatrix.f4052RSAaYb = f;
        imageMatrix.m3264ixm(this);
    }

    public void setContrast(float f) {
        ImageMatrix imageMatrix = this.f4037RSAaY;
        imageMatrix.f4055jtfZsNJMlC = f;
        imageMatrix.m3264ixm(this);
    }

    public void setCrossfade(float f) {
        this.f4033lCixm = f;
        if (this.f4042OXoBRSAa != null) {
            if (!this.f4046LdHgwGPDjtfZsNJM) {
                this.f4045YbLdHgw.getDrawable(0).setAlpha((int) ((1.0f - this.f4033lCixm) * 255.0f));
            }
            this.f4045YbLdHgw.getDrawable(1).setAlpha((int) (this.f4033lCixm * 255.0f));
            super.setImageDrawable(this.f4045YbLdHgw);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f4048jtfZsNJMlC == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f4039zyhKqkFVO = drawableMutate;
        Drawable[] drawableArr = this.f4042OXoBRSAa;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f4048jtfZsNJMlC;
        LayerDrawable layerDrawable = new LayerDrawable(this.f4042OXoBRSAa);
        this.f4045YbLdHgw = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f4033lCixm);
    }

    public void setImagePanX(float f) {
        this.f4035OXoBRS = f;
        m3260jtfZsNJMlC();
    }

    public void setImagePanY(float f) {
        this.f4034xb13f1487 = f;
        m3260jtfZsNJMlC();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        if (this.f4048jtfZsNJMlC == null) {
            super.setImageResource(i);
            return;
        }
        Drawable drawableMutate = AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i).mutate();
        this.f4039zyhKqkFVO = drawableMutate;
        Drawable[] drawableArr = this.f4042OXoBRSAa;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f4048jtfZsNJMlC;
        LayerDrawable layerDrawable = new LayerDrawable(this.f4042OXoBRSAa);
        this.f4045YbLdHgw = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f4033lCixm);
    }

    public void setImageRotate(float f) {
        this.f4043sNJMlCixm = f;
        m3260jtfZsNJMlC();
    }

    public void setImageZoom(float f) {
        this.f4047VOXoBRSAaYb = f;
        m3260jtfZsNJMlC();
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f4036EcrQTnpuWeU = f;
            float f2 = this.f4041ZsNJMlCixm;
            this.f4041ZsNJMlCixm = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f4036EcrQTnpuWeU != f;
        this.f4036EcrQTnpuWeU = f;
        if (f != 0.0f) {
            if (this.f4044Cixm == null) {
                this.f4044Cixm = new Path();
            }
            if (this.f4040eUzyhK == null) {
                this.f4040eUzyhK = new RectF();
            }
            if (this.f4038XoBRSAaYbLdHgw == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f4036EcrQTnpuWeU);
                    }
                };
                this.f4038XoBRSAaYbLdHgw = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.f4040eUzyhK.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f4044Cixm.reset();
            Path path = this.f4044Cixm;
            RectF rectF = this.f4040eUzyhK;
            float f3 = this.f4036EcrQTnpuWeU;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f4041ZsNJMlCixm != f;
        this.f4041ZsNJMlCixm = f;
        if (f != 0.0f) {
            if (this.f4044Cixm == null) {
                this.f4044Cixm = new Path();
            }
            if (this.f4040eUzyhK == null) {
                this.f4040eUzyhK = new RectF();
            }
            if (this.f4038XoBRSAaYbLdHgw == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = ImageFilterView.this.getWidth();
                        int height = ImageFilterView.this.getHeight();
                        outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.f4041ZsNJMlCixm) / 2.0f);
                    }
                };
                this.f4038XoBRSAaYbLdHgw = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f4041ZsNJMlCixm) / 2.0f;
            this.f4040eUzyhK.set(0.0f, 0.0f, width, height);
            this.f4044Cixm.reset();
            this.f4044Cixm.addRoundRect(this.f4040eUzyhK, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        ImageMatrix imageMatrix = this.f4037RSAaY;
        imageMatrix.f4057oBRSAaY = f;
        imageMatrix.m3264ixm(this);
    }

    public void setWarmth(float f) {
        ImageMatrix imageMatrix = this.f4037RSAaY;
        imageMatrix.f4056qkFVOXoBRSAaY = f;
        imageMatrix.m3264ixm(this);
    }
}
