package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class TypefaceEmojiSpan extends EmojiSpan {

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static Paint f6123zyhKqkFVO;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public TextPaint f6124jtfZsNJMlC;

    public TypefaceEmojiSpan(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        super(typefaceEmojiRasterizer);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Paint m6195oBRSAaY() {
        if (f6123zyhKqkFVO == null) {
            TextPaint textPaint = new TextPaint();
            f6123zyhKqkFVO = textPaint;
            textPaint.setColor(EmojiCompat.m6067ixm().m6073RSAaYb());
            f6123zyhKqkFVO.setStyle(Paint.Style.FILL);
        }
        return f6123zyhKqkFVO;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaintM6197ixm = m6197ixm(charSequence, i, i2, paint);
        if (textPaintM6197ixm != null && textPaintM6197ixm.bgColor != 0) {
            m6196RSAaYb(canvas, textPaintM6197ixm, f, f + m6136EcrQTnpuWeUzy(), i3, i5);
        }
        Paint paint2 = textPaintM6197ixm;
        if (EmojiCompat.m6067ixm().m6074fZsNJMl()) {
            canvas.drawRect(f, i3, f + m6136EcrQTnpuWeUzy(), i5, m6195oBRSAaY());
        }
        TypefaceEmojiRasterizer typefaceEmojiRasterizerM6137zyhKqkFVOX = m6137zyhKqkFVOX();
        float f2 = i4;
        if (paint2 == null) {
            paint2 = paint;
        }
        typefaceEmojiRasterizerM6137zyhKqkFVOX.m6190zyhKqkFVOX(canvas, f, f2, paint2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m6196RSAaYb(Canvas canvas, TextPaint textPaint, float f, float f2, float f3, float f4) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f, f3, f2, f4, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final TextPaint m6197ixm(CharSequence charSequence, int i, int i2, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f6124jtfZsNJMlC;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f6124jtfZsNJMlC = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }
}
