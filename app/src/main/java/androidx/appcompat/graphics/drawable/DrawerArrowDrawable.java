package androidx.appcompat.graphics.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class DrawerArrowDrawable extends Drawable {

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final float f594qkFVOXoB = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float f595EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f596DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float f597RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public float f598fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f599lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public float f600ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f601puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Paint f602zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public float f603YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f604jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Path f605qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public float f606oBRSAaY;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ArrowDirection {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static float m625zyhKqkFVOX(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = this.f596DjtfZs;
        boolean z = false;
        if (i != 0 && (i == 1 || (i == 3 ? DrawableCompat.m4343jtfZsNJMlC(this) == 0 : DrawableCompat.m4343jtfZsNJMlC(this) == 1))) {
            z = true;
        }
        float f = this.f595EcrQTnpuWeUzy;
        float fM625zyhKqkFVOX = m625zyhKqkFVOX(this.f600ixm, (float) Math.sqrt(f * f * 2.0f), this.f598fZsNJMl);
        float fM625zyhKqkFVOX2 = m625zyhKqkFVOX(this.f600ixm, this.f597RSAaYb, this.f598fZsNJMl);
        float fRound = Math.round(m625zyhKqkFVOX(0.0f, this.f603YbLdHgwGPDjtfZsN, this.f598fZsNJMl));
        float fM625zyhKqkFVOX3 = m625zyhKqkFVOX(0.0f, f594qkFVOXoB, this.f598fZsNJMl);
        float fM625zyhKqkFVOX4 = m625zyhKqkFVOX(z ? 0.0f : -180.0f, z ? 180.0f : 0.0f, this.f598fZsNJMl);
        double d = fM625zyhKqkFVOX;
        double d2 = fM625zyhKqkFVOX3;
        boolean z2 = z;
        float fRound2 = Math.round(Math.cos(d2) * d);
        float fRound3 = Math.round(d * Math.sin(d2));
        this.f605qkFVOXoBRSAaY.rewind();
        float fM625zyhKqkFVOX5 = m625zyhKqkFVOX(this.f606oBRSAaY + this.f602zyhKqkFVOX.getStrokeWidth(), -this.f603YbLdHgwGPDjtfZsN, this.f598fZsNJMl);
        float f2 = (-fM625zyhKqkFVOX2) / 2.0f;
        this.f605qkFVOXoBRSAaY.moveTo(f2 + fRound, 0.0f);
        this.f605qkFVOXoBRSAaY.rLineTo(fM625zyhKqkFVOX2 - (fRound * 2.0f), 0.0f);
        this.f605qkFVOXoBRSAaY.moveTo(f2, fM625zyhKqkFVOX5);
        this.f605qkFVOXoBRSAaY.rLineTo(fRound2, fRound3);
        this.f605qkFVOXoBRSAaY.moveTo(f2, -fM625zyhKqkFVOX5);
        this.f605qkFVOXoBRSAaY.rLineTo(fRound2, -fRound3);
        this.f605qkFVOXoBRSAaY.close();
        canvas.save();
        float strokeWidth = this.f602zyhKqkFVOX.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f3 = this.f606oBRSAaY;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (f3 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + f3);
        if (this.f604jtfZsNJMlC) {
            canvas.rotate(fM625zyhKqkFVOX4 * (this.f599lCixm ^ z2 ? -1 : 1));
        } else if (z2) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f605qkFVOXoBRSAaY, this.f602zyhKqkFVOX);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f601puWeUzyhK;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f601puWeUzyhK;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.f602zyhKqkFVOX.getAlpha()) {
            this.f602zyhKqkFVOX.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f602zyhKqkFVOX.setColorFilter(colorFilter);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m626EcrQTnpuWeUzy(float f) {
        if (this.f598fZsNJMl != f) {
            this.f598fZsNJMl = f;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m627ixm(boolean z) {
        if (this.f599lCixm != z) {
            this.f599lCixm = z;
            invalidateSelf();
        }
    }
}
