package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.core.graphics.PaintCompat;

/* JADX INFO: loaded from: classes.dex */
class DefaultGlyphChecker implements EmojiCompat.GlyphChecker {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final ThreadLocal f6021EcrQTnpuWeUzy = new ThreadLocal();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TextPaint f6022zyhKqkFVOX;

    public DefaultGlyphChecker() {
        TextPaint textPaint = new TextPaint();
        this.f6022zyhKqkFVOX = textPaint;
        textPaint.setTextSize(10.0f);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static StringBuilder m6063EcrQTnpuWeUzy() {
        ThreadLocal threadLocal = f6021EcrQTnpuWeUzy;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.EmojiCompat.GlyphChecker
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean mo6064zyhKqkFVOX(CharSequence charSequence, int i, int i2, int i3) {
        StringBuilder sbM6063EcrQTnpuWeUzy = m6063EcrQTnpuWeUzy();
        sbM6063EcrQTnpuWeUzy.setLength(0);
        while (i < i2) {
            sbM6063EcrQTnpuWeUzy.append(charSequence.charAt(i));
            i++;
        }
        return PaintCompat.m4245zyhKqkFVOX(this.f6022zyhKqkFVOX, sbM6063EcrQTnpuWeUzy.toString());
    }
}
