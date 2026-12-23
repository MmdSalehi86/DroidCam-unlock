package androidx.core.text;

import android.os.Build;
import android.os.Trace;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import com.dev47apps.obsdroidcam.AbstractC0216Fc;
import com.dev47apps.obsdroidcam.AbstractC0224Gc;
import com.dev47apps.obsdroidcam.AbstractC0264Lc;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class PrecomputedTextCompat implements Spannable {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final Object f5208LdHgwGPDjtfZsNJM = new Object();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int[] f5209VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final PrecomputedText f5210RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Params f5211EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Spannable f5212hKqkFVOX;

    public static class Api28Impl {
        private Api28Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Spannable m4694zyhKqkFVOX(PrecomputedText precomputedText) {
            return precomputedText;
        }
    }

    public static class PrecomputedTextFutureTask extends FutureTask<PrecomputedTextCompat> {

        public static class PrecomputedTextCallback implements Callable<PrecomputedTextCompat> {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public CharSequence f5222EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Params f5223zyhKqkFVOX;

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public PrecomputedTextCompat call() {
                return PrecomputedTextCompat.m4691zyhKqkFVOX(this.f5222EcrQTnpuWeUzy, this.f5223zyhKqkFVOX);
            }
        }
    }

    public PrecomputedTextCompat(CharSequence charSequence, Params params, int[] iArr) {
        this.f5212hKqkFVOX = new SpannableString(charSequence);
        this.f5211EcrQTnpuWeUz = params;
        this.f5209VOXoBRSAa = iArr;
        this.f5210RSAaY = null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static PrecomputedTextCompat m4691zyhKqkFVOX(CharSequence charSequence, Params params) {
        PrecomputedText.Params params2;
        Preconditions.m4747puWeUzyhK(charSequence);
        Preconditions.m4747puWeUzyhK(params);
        try {
            Trace.beginSection("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && (params2 = params.f5217oBRSAaY) != null) {
                return new PrecomputedTextCompat(PrecomputedText.create(charSequence, params2), params);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int iIndexOf = TextUtils.indexOf(charSequence, '\n', i, length);
                i = iIndexOf < 0 ? length : iIndexOf + 1;
                arrayList.add(Integer.valueOf(i));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), params.m4699oBRSAaY(), Integer.MAX_VALUE).setBreakStrategy(params.m4695EcrQTnpuWeUzy()).setHyphenationFrequency(params.m4697ixm()).setTextDirection(params.m4696RSAaYb()).build();
            return new PrecomputedTextCompat(charSequence, params, iArr);
        } finally {
            Trace.endSection();
        }
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f5212hKqkFVOX.charAt(i);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f5212hKqkFVOX.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f5212hKqkFVOX.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f5212hKqkFVOX.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i, int i2, Class cls) {
        return Build.VERSION.SDK_INT >= 29 ? this.f5210RSAaY.getSpans(i, i2, cls) : this.f5212hKqkFVOX.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f5212hKqkFVOX.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f5212hKqkFVOX.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f5210RSAaY.removeSpan(obj);
        } else {
            this.f5212hKqkFVOX.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f5210RSAaY.setSpan(obj, i, i2, i3);
        } else {
            this.f5212hKqkFVOX.setSpan(obj, i, i2, i3);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f5212hKqkFVOX.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f5212hKqkFVOX.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Params m4692EcrQTnpuWeUzy() {
        return this.f5211EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public PrecomputedText m4693ixm() {
        if (AbstractC0216Fc.m17450zyhKqkFVOX(this.f5212hKqkFVOX)) {
            return AbstractC0224Gc.m17568zyhKqkFVOX(this.f5212hKqkFVOX);
        }
        return null;
    }

    public PrecomputedTextCompat(PrecomputedText precomputedText, Params params) {
        this.f5212hKqkFVOX = Api28Impl.m4694zyhKqkFVOX(precomputedText);
        this.f5211EcrQTnpuWeUz = params;
        this.f5209VOXoBRSAa = null;
        this.f5210RSAaY = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    public static final class Params {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TextDirectionHeuristic f5213EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f5214RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f5215ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TextPaint f5216zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final PrecomputedText.Params f5217oBRSAaY;

        public static class Builder {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final TextPaint f5221zyhKqkFVOX;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public int f5220ixm = 1;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public int f5219RSAaYb = 1;

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public TextDirectionHeuristic f5218EcrQTnpuWeUzy = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public Builder(TextPaint textPaint) {
                this.f5221zyhKqkFVOX = textPaint;
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public Builder m4700EcrQTnpuWeUzy(int i) {
                this.f5220ixm = i;
                return this;
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public Builder m4701RSAaYb(TextDirectionHeuristic textDirectionHeuristic) {
                this.f5218EcrQTnpuWeUzy = textDirectionHeuristic;
                return this;
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public Builder m4702ixm(int i) {
                this.f5219RSAaYb = i;
                return this;
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Params m4703zyhKqkFVOX() {
                return new Params(this.f5221zyhKqkFVOX, this.f5218EcrQTnpuWeUzy, this.f5220ixm, this.f5219RSAaYb);
            }
        }

        public Params(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f5217oBRSAaY = AbstractC0264Lc.m18021zyhKqkFVOX(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f5217oBRSAaY = null;
            }
            this.f5216zyhKqkFVOX = textPaint;
            this.f5213EcrQTnpuWeUzy = textDirectionHeuristic;
            this.f5215ixm = i;
            this.f5214RSAaYb = i2;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return m4698zyhKqkFVOX(params) && this.f5213EcrQTnpuWeUzy == params.m4696RSAaYb();
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? ObjectsCompat.m4733EcrQTnpuWeUzy(Float.valueOf(this.f5216zyhKqkFVOX.getTextSize()), Float.valueOf(this.f5216zyhKqkFVOX.getTextScaleX()), Float.valueOf(this.f5216zyhKqkFVOX.getTextSkewX()), Float.valueOf(this.f5216zyhKqkFVOX.getLetterSpacing()), Integer.valueOf(this.f5216zyhKqkFVOX.getFlags()), this.f5216zyhKqkFVOX.getTextLocales(), this.f5216zyhKqkFVOX.getTypeface(), Boolean.valueOf(this.f5216zyhKqkFVOX.isElegantTextHeight()), this.f5213EcrQTnpuWeUzy, Integer.valueOf(this.f5215ixm), Integer.valueOf(this.f5214RSAaYb)) : ObjectsCompat.m4733EcrQTnpuWeUzy(Float.valueOf(this.f5216zyhKqkFVOX.getTextSize()), Float.valueOf(this.f5216zyhKqkFVOX.getTextScaleX()), Float.valueOf(this.f5216zyhKqkFVOX.getTextSkewX()), Float.valueOf(this.f5216zyhKqkFVOX.getLetterSpacing()), Integer.valueOf(this.f5216zyhKqkFVOX.getFlags()), this.f5216zyhKqkFVOX.getTextLocale(), this.f5216zyhKqkFVOX.getTypeface(), Boolean.valueOf(this.f5216zyhKqkFVOX.isElegantTextHeight()), this.f5213EcrQTnpuWeUzy, Integer.valueOf(this.f5215ixm), Integer.valueOf(this.f5214RSAaYb));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f5216zyhKqkFVOX.getTextSize());
            sb.append(", textScaleX=" + this.f5216zyhKqkFVOX.getTextScaleX());
            sb.append(", textSkewX=" + this.f5216zyhKqkFVOX.getTextSkewX());
            int i = Build.VERSION.SDK_INT;
            sb.append(", letterSpacing=" + this.f5216zyhKqkFVOX.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f5216zyhKqkFVOX.isElegantTextHeight());
            if (i >= 24) {
                sb.append(", textLocale=" + this.f5216zyhKqkFVOX.getTextLocales());
            } else {
                sb.append(", textLocale=" + this.f5216zyhKqkFVOX.getTextLocale());
            }
            sb.append(", typeface=" + this.f5216zyhKqkFVOX.getTypeface());
            if (i >= 26) {
                sb.append(", variationSettings=" + this.f5216zyhKqkFVOX.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f5213EcrQTnpuWeUzy);
            sb.append(", breakStrategy=" + this.f5215ixm);
            sb.append(", hyphenationFrequency=" + this.f5214RSAaYb);
            sb.append("}");
            return sb.toString();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m4695EcrQTnpuWeUzy() {
            return this.f5215ixm;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public TextDirectionHeuristic m4696RSAaYb() {
            return this.f5213EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m4697ixm() {
            return this.f5214RSAaYb;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m4698zyhKqkFVOX(Params params) {
            int i = Build.VERSION.SDK_INT;
            if (this.f5215ixm != params.m4695EcrQTnpuWeUzy() || this.f5214RSAaYb != params.m4697ixm() || this.f5216zyhKqkFVOX.getTextSize() != params.m4699oBRSAaY().getTextSize() || this.f5216zyhKqkFVOX.getTextScaleX() != params.m4699oBRSAaY().getTextScaleX() || this.f5216zyhKqkFVOX.getTextSkewX() != params.m4699oBRSAaY().getTextSkewX() || this.f5216zyhKqkFVOX.getLetterSpacing() != params.m4699oBRSAaY().getLetterSpacing() || !TextUtils.equals(this.f5216zyhKqkFVOX.getFontFeatureSettings(), params.m4699oBRSAaY().getFontFeatureSettings()) || this.f5216zyhKqkFVOX.getFlags() != params.m4699oBRSAaY().getFlags()) {
                return false;
            }
            if (i >= 24) {
                if (!this.f5216zyhKqkFVOX.getTextLocales().equals(params.m4699oBRSAaY().getTextLocales())) {
                    return false;
                }
            } else if (!this.f5216zyhKqkFVOX.getTextLocale().equals(params.m4699oBRSAaY().getTextLocale())) {
                return false;
            }
            if (this.f5216zyhKqkFVOX.getTypeface() == null) {
                return params.m4699oBRSAaY().getTypeface() == null;
            }
            return this.f5216zyhKqkFVOX.getTypeface().equals(params.m4699oBRSAaY().getTypeface());
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public TextPaint m4699oBRSAaY() {
            return this.f5216zyhKqkFVOX;
        }

        public Params(PrecomputedText.Params params) {
            this.f5216zyhKqkFVOX = params.getTextPaint();
            this.f5213EcrQTnpuWeUzy = params.getTextDirection();
            this.f5215ixm = params.getBreakStrategy();
            this.f5214RSAaYb = params.getHyphenationFrequency();
            this.f5217oBRSAaY = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
