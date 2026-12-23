package androidx.core.graphics.drawable;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class RoundedBitmapDrawable extends Drawable {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f4970EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f4971DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final BitmapShader f4972RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f4973fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f4974lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Paint f4975ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final RectF f4976puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Bitmap f4977zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f4978YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float f4979jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Rect f4980qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Matrix f4981oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m4398ixm(float f) {
        return f > 0.05f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f4977zyhKqkFVOX;
        if (bitmap == null) {
            return;
        }
        m4402oBRSAaY();
        if (this.f4975ixm.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f4980qkFVOXoBRSAaY, this.f4975ixm);
            return;
        }
        RectF rectF = this.f4976puWeUzyhK;
        float f = this.f4979jtfZsNJMlC;
        canvas.drawRoundRect(rectF, f, f, this.f4975ixm);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4975ixm.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f4975ixm.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f4971DjtfZs;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f4978YbLdHgwGPDjtfZsN;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f4970EcrQTnpuWeUzy != 119 || this.f4973fZsNJMl || (bitmap = this.f4977zyhKqkFVOX) == null || bitmap.hasAlpha() || this.f4975ixm.getAlpha() < 255 || m4398ixm(this.f4979jtfZsNJMlC)) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f4973fZsNJMl) {
            m4400RSAaYb();
        }
        this.f4974lCixm = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f4975ixm.getAlpha()) {
            this.f4975ixm.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4975ixm.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f4975ixm.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f4975ixm.setFilterBitmap(z);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo4399EcrQTnpuWeUzy(int i, int i2, int i3, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m4400RSAaYb() {
        this.f4979jtfZsNJMlC = Math.min(this.f4971DjtfZs, this.f4978YbLdHgwGPDjtfZsN) / 2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float m4401zyhKqkFVOX() {
        return this.f4979jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m4402oBRSAaY() {
        RoundedBitmapDrawable roundedBitmapDrawable;
        if (this.f4974lCixm) {
            if (this.f4973fZsNJMl) {
                int iMin = Math.min(this.f4978YbLdHgwGPDjtfZsN, this.f4971DjtfZs);
                roundedBitmapDrawable = this;
                roundedBitmapDrawable.mo4399EcrQTnpuWeUzy(this.f4970EcrQTnpuWeUzy, iMin, iMin, getBounds(), this.f4980qkFVOXoBRSAaY);
                int iMin2 = Math.min(roundedBitmapDrawable.f4980qkFVOXoBRSAaY.width(), roundedBitmapDrawable.f4980qkFVOXoBRSAaY.height());
                roundedBitmapDrawable.f4980qkFVOXoBRSAaY.inset(Math.max(0, (roundedBitmapDrawable.f4980qkFVOXoBRSAaY.width() - iMin2) / 2), Math.max(0, (roundedBitmapDrawable.f4980qkFVOXoBRSAaY.height() - iMin2) / 2));
                roundedBitmapDrawable.f4979jtfZsNJMlC = iMin2 * 0.5f;
            } else {
                roundedBitmapDrawable = this;
                roundedBitmapDrawable.mo4399EcrQTnpuWeUzy(roundedBitmapDrawable.f4970EcrQTnpuWeUzy, roundedBitmapDrawable.f4978YbLdHgwGPDjtfZsN, roundedBitmapDrawable.f4971DjtfZs, getBounds(), roundedBitmapDrawable.f4980qkFVOXoBRSAaY);
            }
            roundedBitmapDrawable.f4976puWeUzyhK.set(roundedBitmapDrawable.f4980qkFVOXoBRSAaY);
            if (roundedBitmapDrawable.f4972RSAaYb != null) {
                Matrix matrix = roundedBitmapDrawable.f4981oBRSAaY;
                RectF rectF = roundedBitmapDrawable.f4976puWeUzyhK;
                matrix.setTranslate(rectF.left, rectF.top);
                roundedBitmapDrawable.f4981oBRSAaY.preScale(roundedBitmapDrawable.f4976puWeUzyhK.width() / roundedBitmapDrawable.f4977zyhKqkFVOX.getWidth(), roundedBitmapDrawable.f4976puWeUzyhK.height() / roundedBitmapDrawable.f4977zyhKqkFVOX.getHeight());
                roundedBitmapDrawable.f4972RSAaYb.setLocalMatrix(roundedBitmapDrawable.f4981oBRSAaY);
                roundedBitmapDrawable.f4975ixm.setShader(roundedBitmapDrawable.f4972RSAaYb);
            }
            roundedBitmapDrawable.f4974lCixm = false;
        }
    }
}
