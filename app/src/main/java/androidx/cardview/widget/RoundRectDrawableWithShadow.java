package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class RoundRectDrawableWithShadow extends Drawable {

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static RoundRectHelper f2048OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final double f2049zyhKqkFVOX = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Paint f2050EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f2051DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Paint f2052RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public float f2053fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f2054EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public float f2055lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f2056RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int f2057qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Paint f2058ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public float f2059puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f2060zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ColorStateList f2061YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int f2062zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float f2063jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Path f2064qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final RectF f2065oBRSAaY;

    public interface RoundRectHelper {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo1841zyhKqkFVOX(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static float m1867RSAaYb(float f, float f2, boolean z) {
        return z ? (float) (((double) (f * 1.5f)) + ((1.0d - f2049zyhKqkFVOX) * ((double) f2))) : f * 1.5f;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static float m1868ixm(float f, float f2, boolean z) {
        return z ? (float) (((double) f) + ((1.0d - f2049zyhKqkFVOX) * ((double) f2))) : f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f2051DjtfZs) {
            m1879zyhKqkFVOX(getBounds());
            this.f2051DjtfZs = false;
        }
        canvas.translate(0.0f, this.f2053fZsNJMl / 2.0f);
        m1886oBRSAaY(canvas);
        canvas.translate(0.0f, (-this.f2053fZsNJMl) / 2.0f);
        f2048OXoBRSAaYbL.mo1841zyhKqkFVOX(canvas, this.f2065oBRSAaY, this.f2063jtfZsNJMlC, this.f2050EcrQTnpuWeUzy);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(m1867RSAaYb(this.f2059puWeUzyhK, this.f2063jtfZsNJMlC, this.f2056RSAaYbLdHgwGP));
        int iCeil2 = (int) Math.ceil(m1868ixm(this.f2059puWeUzyhK, this.f2063jtfZsNJMlC, this.f2056RSAaYbLdHgwGP));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f2061YbLdHgwGPDjtfZsN;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f2051DjtfZs = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f2061YbLdHgwGPDjtfZsN;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f2050EcrQTnpuWeUzy.getColor() == colorForState) {
            return false;
        }
        this.f2050EcrQTnpuWeUzy.setColor(colorForState);
        this.f2051DjtfZs = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f2050EcrQTnpuWeUzy.setAlpha(i);
        this.f2058ixm.setAlpha(i);
        this.f2052RSAaYb.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2050EcrQTnpuWeUzy.setColorFilter(colorFilter);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m1869EcrQTnpuWeUzy() {
        float f = this.f2063jtfZsNJMlC;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.f2055lCixm;
        rectF2.inset(-f2, -f2);
        Path path = this.f2064qkFVOXoBRSAaY;
        if (path == null) {
            this.f2064qkFVOXoBRSAaY = new Path();
        } else {
            path.reset();
        }
        this.f2064qkFVOXoBRSAaY.setFillType(Path.FillType.EVEN_ODD);
        this.f2064qkFVOXoBRSAaY.moveTo(-this.f2063jtfZsNJMlC, 0.0f);
        this.f2064qkFVOXoBRSAaY.rLineTo(-this.f2055lCixm, 0.0f);
        this.f2064qkFVOXoBRSAaY.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f2064qkFVOXoBRSAaY.arcTo(rectF, 270.0f, -90.0f, false);
        this.f2064qkFVOXoBRSAaY.close();
        float f3 = this.f2063jtfZsNJMlC;
        float f4 = f3 / (this.f2055lCixm + f3);
        Paint paint = this.f2058ixm;
        float f5 = this.f2063jtfZsNJMlC + this.f2055lCixm;
        int i = this.f2057qkFVOXoB;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{i, i, this.f2062zyhKq}, new float[]{0.0f, f4, 1.0f}, tileMode));
        Paint paint2 = this.f2052RSAaYb;
        float f6 = this.f2063jtfZsNJMlC;
        float f7 = this.f2055lCixm;
        float f8 = (-f6) + f7;
        float f9 = (-f6) - f7;
        int i2 = this.f2057qkFVOXoB;
        paint2.setShader(new LinearGradient(0.0f, f8, 0.0f, f9, new int[]{i2, i2, this.f2062zyhKq}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        this.f2052RSAaYb.setAntiAlias(false);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public float m1870DjtfZs() {
        return this.f2053fZsNJMl;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public float m1871fZsNJMl() {
        float f = this.f2059puWeUzyhK;
        return (Math.max(f, this.f2063jtfZsNJMlC + this.f2060zyhKqkFVOX + ((f * 1.5f) / 2.0f)) * 2.0f) + (((this.f2059puWeUzyhK * 1.5f) + this.f2060zyhKqkFVOX) * 2.0f);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m1872EcrQTnpuWeU(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
        }
        float f2 = (int) (f + 0.5f);
        if (this.f2063jtfZsNJMlC == f2) {
            return;
        }
        this.f2063jtfZsNJMlC = f2;
        this.f2051DjtfZs = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public float m1873lCixm() {
        return this.f2059puWeUzyhK;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m1874DjtfZsNJMl(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
        float fM1877ixm = m1877ixm(f);
        float fM1877ixm2 = m1877ixm(f2);
        if (fM1877ixm > fM1877ixm2) {
            if (!this.f2054EcrQTnpuWeU) {
                this.f2054EcrQTnpuWeU = true;
            }
            fM1877ixm = fM1877ixm2;
        }
        if (this.f2053fZsNJMl == fM1877ixm && this.f2059puWeUzyhK == fM1877ixm2) {
            return;
        }
        this.f2053fZsNJMl = fM1877ixm;
        this.f2059puWeUzyhK = fM1877ixm2;
        this.f2055lCixm = (int) ((fM1877ixm * 1.5f) + this.f2060zyhKqkFVOX + 0.5f);
        this.f2051DjtfZs = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m1875RSAaYbLdHgwGP(ColorStateList colorStateList) {
        m1881zyhKq(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m1876qkFVOXoB(boolean z) {
        this.f2056RSAaYbLdHgwGP = z;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final int m1877ixm(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m1878puWeUzyhK(Rect rect) {
        getPadding(rect);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m1879zyhKqkFVOX(Rect rect) {
        float f = this.f2059puWeUzyhK;
        float f2 = 1.5f * f;
        this.f2065oBRSAaY.set(rect.left + f, rect.top + f2, rect.right - f, rect.bottom - f2);
        m1869EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public float m1880YbLdHgwGPDjtfZsN() {
        float f = this.f2059puWeUzyhK;
        return (Math.max(f, this.f2063jtfZsNJMlC + this.f2060zyhKqkFVOX + (f / 2.0f)) * 2.0f) + ((this.f2059puWeUzyhK + this.f2060zyhKqkFVOX) * 2.0f);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m1881zyhKq(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f2061YbLdHgwGPDjtfZsN = colorStateList;
        this.f2050EcrQTnpuWeUzy.setColor(colorStateList.getColorForState(getState(), this.f2061YbLdHgwGPDjtfZsN.getDefaultColor()));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ColorStateList m1882jtfZsNJMlC() {
        return this.f2061YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float m1883qkFVOXoBRSAaY() {
        return this.f2063jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m1884OXoBRSAaYbL(float f) {
        m1874DjtfZsNJMl(f, this.f2059puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m1885zyhKqkFVOX(float f) {
        m1874DjtfZsNJMl(this.f2053fZsNJMl, f);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m1886oBRSAaY(Canvas canvas) {
        Canvas canvas2;
        float f = this.f2063jtfZsNJMlC;
        float f2 = (-f) - this.f2055lCixm;
        float f3 = f + this.f2060zyhKqkFVOX + (this.f2053fZsNJMl / 2.0f);
        float f4 = 2.0f * f3;
        boolean z = this.f2065oBRSAaY.width() - f4 > 0.0f;
        boolean z2 = this.f2065oBRSAaY.height() - f4 > 0.0f;
        int iSave = canvas.save();
        RectF rectF = this.f2065oBRSAaY;
        canvas.translate(rectF.left + f3, rectF.top + f3);
        canvas.drawPath(this.f2064qkFVOXoBRSAaY, this.f2058ixm);
        if (z) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, f2, this.f2065oBRSAaY.width() - f4, -this.f2063jtfZsNJMlC, this.f2052RSAaYb);
        } else {
            canvas2 = canvas;
        }
        canvas2.restoreToCount(iSave);
        int iSave2 = canvas2.save();
        RectF rectF2 = this.f2065oBRSAaY;
        canvas2.translate(rectF2.right - f3, rectF2.bottom - f3);
        canvas2.rotate(180.0f);
        canvas2.drawPath(this.f2064qkFVOXoBRSAaY, this.f2058ixm);
        if (z) {
            canvas2.drawRect(0.0f, f2, this.f2065oBRSAaY.width() - f4, (-this.f2063jtfZsNJMlC) + this.f2055lCixm, this.f2052RSAaYb);
        }
        canvas2.restoreToCount(iSave2);
        int iSave3 = canvas2.save();
        RectF rectF3 = this.f2065oBRSAaY;
        canvas2.translate(rectF3.left + f3, rectF3.bottom - f3);
        canvas2.rotate(270.0f);
        canvas2.drawPath(this.f2064qkFVOXoBRSAaY, this.f2058ixm);
        if (z2) {
            canvas2.drawRect(0.0f, f2, this.f2065oBRSAaY.height() - f4, -this.f2063jtfZsNJMlC, this.f2052RSAaYb);
        }
        canvas2.restoreToCount(iSave3);
        int iSave4 = canvas2.save();
        RectF rectF4 = this.f2065oBRSAaY;
        canvas2.translate(rectF4.right - f3, rectF4.top + f3);
        canvas2.rotate(90.0f);
        canvas2.drawPath(this.f2064qkFVOXoBRSAaY, this.f2058ixm);
        if (z2) {
            canvas2.drawRect(0.0f, f2, this.f2065oBRSAaY.height() - f4, -this.f2063jtfZsNJMlC, this.f2052RSAaYb);
        }
        canvas2.restoreToCount(iSave4);
    }
}
