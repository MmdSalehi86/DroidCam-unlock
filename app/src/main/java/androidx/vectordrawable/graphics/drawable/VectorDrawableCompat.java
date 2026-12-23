package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.collection.ArrayMap;
import androidx.core.content.res.ComplexColorCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.media3.extractor.flv.ME.GTuSOo;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class VectorDrawableCompat extends VectorDrawableCommon {

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final PorterDuff.Mode f15112Cixm = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final float[] f15113lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Rect f15114EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public PorterDuffColorFilter f15115VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ColorFilter f15116RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public Drawable.ConstantState f15117zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Matrix f15118ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public VectorDrawableCompatState f15119EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f15120LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f15121jtfZsNJMlC;

    public static class VClipPath extends VPath {
        public VClipPath() {
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        private void m15273jtfZsNJMlC(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f15147EcrQTnpuWeUzy = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f15150zyhKqkFVOX = PathParser.m4249RSAaYb(string2);
            }
            this.f15149ixm = TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VPath
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean mo15274ixm() {
            return true;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m15275oBRSAaY(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (TypedArrayUtils.m4197fZsNJMl(xmlPullParser, "pathData")) {
                TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15080RSAaYb);
                m15273jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser);
                typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
            }
        }

        public VClipPath(VClipPath vClipPath) {
            super(vClipPath);
        }
    }

    public static abstract class VObject {
        private VObject() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo15276EcrQTnpuWeUzy(int[] iArr) {
            return false;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo15278zyhKqkFVOX() {
            return false;
        }
    }

    public static class VectorDrawableCompatState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public VPathRenderer f15168EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public Paint f15169DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public PorterDuff.Mode f15170RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f15171fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f15172lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public ColorStateList f15173ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public PorterDuff.Mode f15174puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f15175zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean f15176YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Bitmap f15177jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public ColorStateList f15178qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f15179oBRSAaY;

        public VectorDrawableCompatState(VectorDrawableCompatState vectorDrawableCompatState) {
            this.f15173ixm = null;
            this.f15170RSAaYb = VectorDrawableCompat.f15112Cixm;
            if (vectorDrawableCompatState != null) {
                this.f15175zyhKqkFVOX = vectorDrawableCompatState.f15175zyhKqkFVOX;
                VPathRenderer vPathRenderer = new VPathRenderer(vectorDrawableCompatState.f15168EcrQTnpuWeUzy);
                this.f15168EcrQTnpuWeUzy = vPathRenderer;
                if (vectorDrawableCompatState.f15168EcrQTnpuWeUzy.f15167oBRSAaY != null) {
                    vPathRenderer.f15167oBRSAaY = new Paint(vectorDrawableCompatState.f15168EcrQTnpuWeUzy.f15167oBRSAaY);
                }
                if (vectorDrawableCompatState.f15168EcrQTnpuWeUzy.f15154RSAaYb != null) {
                    this.f15168EcrQTnpuWeUzy.f15154RSAaYb = new Paint(vectorDrawableCompatState.f15168EcrQTnpuWeUzy.f15154RSAaYb);
                }
                this.f15173ixm = vectorDrawableCompatState.f15173ixm;
                this.f15170RSAaYb = vectorDrawableCompatState.f15170RSAaYb;
                this.f15179oBRSAaY = vectorDrawableCompatState.f15179oBRSAaY;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15175zyhKqkFVOX;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new VectorDrawableCompat(this);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m15293EcrQTnpuWeUzy() {
            return !this.f15176YbLdHgwGPDjtfZsN && this.f15178qkFVOXoBRSAaY == this.f15173ixm && this.f15174puWeUzyhK == this.f15170RSAaYb && this.f15171fZsNJMl == this.f15179oBRSAaY && this.f15172lCixm == this.f15168EcrQTnpuWeUzy.getRootAlpha();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m15294RSAaYb(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f15177jtfZsNJMlC, (Rect) null, rect, m15302oBRSAaY(colorFilter));
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m15295fZsNJMl(int i, int i2) {
            this.f15177jtfZsNJMlC.eraseColor(0);
            this.f15168EcrQTnpuWeUzy.m15287EcrQTnpuWeUzy(new Canvas(this.f15177jtfZsNJMlC), i, i2, null);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m15296lCixm() {
            this.f15178qkFVOXoBRSAaY = this.f15173ixm;
            this.f15174puWeUzyhK = this.f15170RSAaYb;
            this.f15172lCixm = this.f15168EcrQTnpuWeUzy.getRootAlpha();
            this.f15171fZsNJMl = this.f15179oBRSAaY;
            this.f15176YbLdHgwGPDjtfZsN = false;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m15297ixm(int i, int i2) {
            if (this.f15177jtfZsNJMlC == null || !m15299zyhKqkFVOX(i, i2)) {
                this.f15177jtfZsNJMlC = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.f15176YbLdHgwGPDjtfZsN = true;
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean m15298puWeUzyhK(int[] iArr) {
            boolean zM15291qkFVOXoBRSAaY = this.f15168EcrQTnpuWeUzy.m15291qkFVOXoBRSAaY(iArr);
            this.f15176YbLdHgwGPDjtfZsN |= zM15291qkFVOXoBRSAaY;
            return zM15291qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m15299zyhKqkFVOX(int i, int i2) {
            return i == this.f15177jtfZsNJMlC.getWidth() && i2 == this.f15177jtfZsNJMlC.getHeight();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean m15300jtfZsNJMlC() {
            return this.f15168EcrQTnpuWeUzy.getRootAlpha() < 255;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean m15301qkFVOXoBRSAaY() {
            return this.f15168EcrQTnpuWeUzy.m15290jtfZsNJMlC();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Paint m15302oBRSAaY(ColorFilter colorFilter) {
            if (!m15300jtfZsNJMlC() && colorFilter == null) {
                return null;
            }
            if (this.f15169DjtfZs == null) {
                Paint paint = new Paint();
                this.f15169DjtfZs = paint;
                paint.setFilterBitmap(true);
            }
            this.f15169DjtfZs.setAlpha(this.f15168EcrQTnpuWeUzy.getRootAlpha());
            this.f15169DjtfZs.setColorFilter(colorFilter);
            return this.f15169DjtfZs;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new VectorDrawableCompat(this);
        }

        public VectorDrawableCompatState() {
            this.f15173ixm = null;
            this.f15170RSAaYb = VectorDrawableCompat.f15112Cixm;
            this.f15168EcrQTnpuWeUzy = new VPathRenderer();
        }
    }

    public VectorDrawableCompat() {
        this.f15121jtfZsNJMlC = true;
        this.f15113lCixm = new float[9];
        this.f15118ZsNJMlCixm = new Matrix();
        this.f15114EcrQTnpuWeU = new Rect();
        this.f15119EcrQTnpuWeUz = new VectorDrawableCompatState();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static VectorDrawableCompat m15263EcrQTnpuWeUzy(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f15111hKqkFVOX = ResourcesCompat.m4179oBRSAaY(resources, i, theme);
            vectorDrawableCompat.f15117zyhKqkFVO = new VectorDrawableDelegateState(vectorDrawableCompat.f15111hKqkFVOX.getConstantState());
            return vectorDrawableCompat;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m15264ixm(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static VectorDrawableCompat m15264ixm(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
        vectorDrawableCompat.inflate(resources, xmlPullParser, attributeSet, theme);
        return vectorDrawableCompat;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m15265zyhKqkFVOX(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static PorterDuff.Mode m15266qkFVOXoBRSAaY(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable == null) {
            return false;
        }
        DrawableCompat.m4330EcrQTnpuWeUzy(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f15114EcrQTnpuWeU);
        if (this.f15114EcrQTnpuWeU.width() <= 0 || this.f15114EcrQTnpuWeU.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f15116RSAaY;
        if (colorFilter == null) {
            colorFilter = this.f15115VOXoBRSAa;
        }
        canvas.getMatrix(this.f15118ZsNJMlCixm);
        this.f15118ZsNJMlCixm.getValues(this.f15113lCixm);
        float fAbs = Math.abs(this.f15113lCixm[0]);
        float fAbs2 = Math.abs(this.f15113lCixm[4]);
        float fAbs3 = Math.abs(this.f15113lCixm[1]);
        float fAbs4 = Math.abs(this.f15113lCixm[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f15114EcrQTnpuWeU.width() * fAbs);
        int iHeight = (int) (this.f15114EcrQTnpuWeU.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f15114EcrQTnpuWeU;
        canvas.translate(rect.left, rect.top);
        if (m15271jtfZsNJMlC()) {
            canvas.translate(this.f15114EcrQTnpuWeU.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f15114EcrQTnpuWeU.offsetTo(0, 0);
        this.f15119EcrQTnpuWeUz.m15297ixm(iMin, iMin2);
        if (!this.f15121jtfZsNJMlC) {
            this.f15119EcrQTnpuWeUz.m15295fZsNJMl(iMin, iMin2);
        } else if (!this.f15119EcrQTnpuWeUz.m15293EcrQTnpuWeUzy()) {
            this.f15119EcrQTnpuWeUz.m15295fZsNJMl(iMin, iMin2);
            this.f15119EcrQTnpuWeUz.m15296lCixm();
        }
        this.f15119EcrQTnpuWeUz.m15294RSAaYb(canvas, colorFilter, this.f15114EcrQTnpuWeU);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? DrawableCompat.m4332RSAaYb(drawable) : this.f15119EcrQTnpuWeUz.f15168EcrQTnpuWeUzy.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f15119EcrQTnpuWeUz.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? DrawableCompat.m4347oBRSAaY(drawable) : this.f15116RSAaY;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f15111hKqkFVOX != null && Build.VERSION.SDK_INT >= 24) {
            return new VectorDrawableDelegateState(this.f15111hKqkFVOX.getConstantState());
        }
        this.f15119EcrQTnpuWeUz.f15175zyhKqkFVOX = getChangingConfigurations();
        return this.f15119EcrQTnpuWeUz;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f15119EcrQTnpuWeUz.f15168EcrQTnpuWeUzy.f15155fZsNJMl;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f15119EcrQTnpuWeUz.f15168EcrQTnpuWeUzy.f15157lCixm;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? DrawableCompat.m4339puWeUzyhK(drawable) : this.f15119EcrQTnpuWeUz.f15179oBRSAaY;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f15119EcrQTnpuWeUz;
        if (vectorDrawableCompatState == null) {
            return false;
        }
        if (vectorDrawableCompatState.m15301qkFVOXoBRSAaY()) {
            return true;
        }
        ColorStateList colorStateList = this.f15119EcrQTnpuWeUz.f15173ixm;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f15120LdHgwGPDjtfZsNJM && super.mutate() == this) {
            this.f15119EcrQTnpuWeUz = new VectorDrawableCompatState(this.f15119EcrQTnpuWeUz);
            this.f15120LdHgwGPDjtfZsNJM = true;
        }
        return this;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f15119EcrQTnpuWeUz;
        ColorStateList colorStateList = vectorDrawableCompatState.f15173ixm;
        if (colorStateList == null || (mode = vectorDrawableCompatState.f15170RSAaYb) == null) {
            z = false;
        } else {
            this.f15115VOXoBRSAa = m15268fZsNJMl(this.f15115VOXoBRSAa, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!vectorDrawableCompatState.m15301qkFVOXoBRSAaY() || !vectorDrawableCompatState.m15298puWeUzyhK(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f15119EcrQTnpuWeUz.f15168EcrQTnpuWeUzy.getRootAlpha() != i) {
            this.f15119EcrQTnpuWeUz.f15168EcrQTnpuWeUzy.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4333fZsNJMl(drawable, z);
        } else {
            this.f15119EcrQTnpuWeUz.f15179oBRSAaY = z;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4342zyhKq(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4336RSAaYbLdHgwGP(drawable, colorStateList);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f15119EcrQTnpuWeUz;
        if (vectorDrawableCompatState.f15173ixm != colorStateList) {
            vectorDrawableCompatState.f15173ixm = colorStateList;
            this.f15115VOXoBRSAa = m15268fZsNJMl(this.f15115VOXoBRSAa, colorStateList, vectorDrawableCompatState.f15170RSAaYb);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4334EcrQTnpuWeU(drawable, mode);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f15119EcrQTnpuWeUz;
        if (vectorDrawableCompatState.f15170RSAaYb != mode) {
            vectorDrawableCompatState.f15170RSAaYb = mode;
            this.f15115VOXoBRSAa = m15268fZsNJMl(this.f15115VOXoBRSAa, vectorDrawableCompatState.f15173ixm, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f15111hKqkFVOX;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Object m15267RSAaYb(String str) {
        return this.f15119EcrQTnpuWeUz.f15168EcrQTnpuWeUzy.f15156EcrQTnpuWeU.get(str);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public PorterDuffColorFilter m15268fZsNJMl(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m15270puWeUzyhK(boolean z) {
        this.f15121jtfZsNJMlC = z;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m15271jtfZsNJMlC() {
        return isAutoMirrored() && DrawableCompat.m4343jtfZsNJMlC(this) == 1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m15272oBRSAaY(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        VectorDrawableCompatState vectorDrawableCompatState = this.f15119EcrQTnpuWeUz;
        VPathRenderer vPathRenderer = vectorDrawableCompatState.f15168EcrQTnpuWeUzy;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(vPathRenderer.f15161puWeUzyhK);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                VGroup vGroup = (VGroup) arrayDeque.peek();
                if ("path".equals(name)) {
                    VFullPath vFullPath = new VFullPath();
                    vFullPath.m15280qkFVOXoBRSAaY(resources, attributeSet, theme, xmlPullParser);
                    vGroup.f15134EcrQTnpuWeUzy.add(vFullPath);
                    if (vFullPath.getPathName() != null) {
                        vPathRenderer.f15156EcrQTnpuWeU.put(vFullPath.getPathName(), vFullPath);
                    }
                    vectorDrawableCompatState.f15175zyhKqkFVOX = vFullPath.f15148RSAaYb | vectorDrawableCompatState.f15175zyhKqkFVOX;
                    z = false;
                } else if ("clip-path".equals(name)) {
                    VClipPath vClipPath = new VClipPath();
                    vClipPath.m15275oBRSAaY(resources, attributeSet, theme, xmlPullParser);
                    vGroup.f15134EcrQTnpuWeUzy.add(vClipPath);
                    if (vClipPath.getPathName() != null) {
                        vPathRenderer.f15156EcrQTnpuWeU.put(vClipPath.getPathName(), vClipPath);
                    }
                    vectorDrawableCompatState.f15175zyhKqkFVOX = vClipPath.f15148RSAaYb | vectorDrawableCompatState.f15175zyhKqkFVOX;
                } else if ("group".equals(name)) {
                    VGroup vGroup2 = new VGroup();
                    vGroup2.m15283ixm(resources, attributeSet, theme, xmlPullParser);
                    vGroup.f15134EcrQTnpuWeUzy.add(vGroup2);
                    arrayDeque.push(vGroup2);
                    if (vGroup2.getGroupName() != null) {
                        vPathRenderer.f15156EcrQTnpuWeU.put(vGroup2.getGroupName(), vGroup2);
                    }
                    vectorDrawableCompatState.f15175zyhKqkFVOX = vGroup2.f15143YbLdHgwGPDjtfZsN | vectorDrawableCompatState.f15175zyhKqkFVOX;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    public static class VectorDrawableDelegateState extends Drawable.ConstantState {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Drawable.ConstantState f15180zyhKqkFVOX;

        public VectorDrawableDelegateState(Drawable.ConstantState constantState) {
            this.f15180zyhKqkFVOX = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f15180zyhKqkFVOX.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15180zyhKqkFVOX.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f15111hKqkFVOX = (VectorDrawable) this.f15180zyhKqkFVOX.newDrawable();
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f15111hKqkFVOX = (VectorDrawable) this.f15180zyhKqkFVOX.newDrawable(resources);
            return vectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.f15111hKqkFVOX = (VectorDrawable) this.f15180zyhKqkFVOX.newDrawable(resources, theme);
            return vectorDrawableCompat;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f15116RSAaY = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m15269lCixm(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        VectorDrawableCompatState vectorDrawableCompatState = this.f15119EcrQTnpuWeUz;
        VPathRenderer vPathRenderer = vectorDrawableCompatState.f15168EcrQTnpuWeUzy;
        vectorDrawableCompatState.f15170RSAaYb = m15266qkFVOXoBRSAaY(TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListM4199ixm = TypedArrayUtils.m4199ixm(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListM4199ixm != null) {
            vectorDrawableCompatState.f15173ixm = colorStateListM4199ixm;
        }
        vectorDrawableCompatState.f15179oBRSAaY = TypedArrayUtils.m4201zyhKqkFVOX(typedArray, xmlPullParser, "autoMirrored", 5, vectorDrawableCompatState.f15179oBRSAaY);
        vPathRenderer.f15163YbLdHgwGPDjtfZsN = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "viewportWidth", 7, vPathRenderer.f15163YbLdHgwGPDjtfZsN);
        float fM4203jtfZsNJMlC = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "viewportHeight", 8, vPathRenderer.f15153DjtfZs);
        vPathRenderer.f15153DjtfZs = fM4203jtfZsNJMlC;
        if (vPathRenderer.f15163YbLdHgwGPDjtfZsN <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM4203jtfZsNJMlC <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        vPathRenderer.f15157lCixm = typedArray.getDimension(3, vPathRenderer.f15157lCixm);
        float dimension = typedArray.getDimension(2, vPathRenderer.f15155fZsNJMl);
        vPathRenderer.f15155fZsNJMl = dimension;
        if (vPathRenderer.f15157lCixm <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + GTuSOo.dYMNpuGFGDmAu);
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        vPathRenderer.setAlpha(TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "alpha", 4, vPathRenderer.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            vPathRenderer.f15164zyhKq = string;
            vPathRenderer.f15156EcrQTnpuWeU.put(string, vPathRenderer);
        }
    }

    public static abstract class VPath extends VObject {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public String f15147EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f15148RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f15149ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public PathParser.PathDataNode[] f15150zyhKqkFVOX;

        public VPath() {
            super();
            this.f15150zyhKqkFVOX = null;
            this.f15149ixm = 0;
        }

        public PathParser.PathDataNode[] getPathData() {
            return this.f15150zyhKqkFVOX;
        }

        public String getPathName() {
            return this.f15147EcrQTnpuWeUzy;
        }

        public void setPathData(PathParser.PathDataNode[] pathDataNodeArr) {
            if (PathParser.m4248EcrQTnpuWeUzy(this.f15150zyhKqkFVOX, pathDataNodeArr)) {
                PathParser.m4255YbLdHgwGPDjtfZsN(this.f15150zyhKqkFVOX, pathDataNodeArr);
            } else {
                this.f15150zyhKqkFVOX = PathParser.m4256jtfZsNJMlC(pathDataNodeArr);
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m15285RSAaYb(Path path) {
            path.reset();
            PathParser.PathDataNode[] pathDataNodeArr = this.f15150zyhKqkFVOX;
            if (pathDataNodeArr != null) {
                PathParser.PathDataNode.m4261lCixm(pathDataNodeArr, path);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo15274ixm() {
            return false;
        }

        public VPath(VPath vPath) {
            super();
            this.f15150zyhKqkFVOX = null;
            this.f15149ixm = 0;
            this.f15147EcrQTnpuWeUzy = vPath.f15147EcrQTnpuWeUzy;
            this.f15148RSAaYb = vPath.f15148RSAaYb;
            this.f15150zyhKqkFVOX = PathParser.m4256jtfZsNJMlC(vPath.f15150zyhKqkFVOX);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15111hKqkFVOX;
        if (drawable != null) {
            DrawableCompat.m4344qkFVOXoBRSAaY(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        VectorDrawableCompatState vectorDrawableCompatState = this.f15119EcrQTnpuWeUz;
        vectorDrawableCompatState.f15168EcrQTnpuWeUzy = new VPathRenderer();
        TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15085zyhKqkFVOX);
        m15269lCixm(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, theme);
        typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        vectorDrawableCompatState.f15175zyhKqkFVOX = getChangingConfigurations();
        vectorDrawableCompatState.f15176YbLdHgwGPDjtfZsN = true;
        m15272oBRSAaY(resources, xmlPullParser, attributeSet, theme);
        this.f15115VOXoBRSAa = m15268fZsNJMl(this.f15115VOXoBRSAa, vectorDrawableCompatState.f15173ixm, vectorDrawableCompatState.f15170RSAaYb);
    }

    public VectorDrawableCompat(VectorDrawableCompatState vectorDrawableCompatState) {
        this.f15121jtfZsNJMlC = true;
        this.f15113lCixm = new float[9];
        this.f15118ZsNJMlCixm = new Matrix();
        this.f15114EcrQTnpuWeU = new Rect();
        this.f15119EcrQTnpuWeUz = vectorDrawableCompatState;
        this.f15115VOXoBRSAa = m15268fZsNJMl(this.f15115VOXoBRSAa, vectorDrawableCompatState.f15173ixm, vectorDrawableCompatState.f15170RSAaYb);
    }

    public static class VFullPath extends VPath {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public float f15122DjtfZs;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float f15123fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public float f15124EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public float f15125lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public Paint.Join f15126RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public float f15127qkFVOXoB;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public ComplexColorCompat f15128puWeUzyhK;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public float f15129YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public Paint.Cap f15130zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public ComplexColorCompat f15131jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public float f15132qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int[] f15133oBRSAaY;

        public VFullPath() {
            this.f15132qkFVOXoBRSAaY = 0.0f;
            this.f15125lCixm = 1.0f;
            this.f15123fZsNJMl = 1.0f;
            this.f15129YbLdHgwGPDjtfZsN = 0.0f;
            this.f15122DjtfZs = 1.0f;
            this.f15127qkFVOXoB = 0.0f;
            this.f15130zyhKq = Paint.Cap.BUTT;
            this.f15126RSAaYbLdHgwGP = Paint.Join.MITER;
            this.f15124EcrQTnpuWeU = 4.0f;
        }

        public float getFillAlpha() {
            return this.f15123fZsNJMl;
        }

        public int getFillColor() {
            return this.f15128puWeUzyhK.m4138oBRSAaY();
        }

        public float getStrokeAlpha() {
            return this.f15125lCixm;
        }

        public int getStrokeColor() {
            return this.f15131jtfZsNJMlC.m4138oBRSAaY();
        }

        public float getStrokeWidth() {
            return this.f15132qkFVOXoBRSAaY;
        }

        public float getTrimPathEnd() {
            return this.f15122DjtfZs;
        }

        public float getTrimPathOffset() {
            return this.f15127qkFVOXoB;
        }

        public float getTrimPathStart() {
            return this.f15129YbLdHgwGPDjtfZsN;
        }

        public void setFillAlpha(float f) {
            this.f15123fZsNJMl = f;
        }

        public void setFillColor(int i) {
            this.f15128puWeUzyhK.m4136YbLdHgwGPDjtfZsN(i);
        }

        public void setStrokeAlpha(float f) {
            this.f15125lCixm = f;
        }

        public void setStrokeColor(int i) {
            this.f15131jtfZsNJMlC.m4136YbLdHgwGPDjtfZsN(i);
        }

        public void setStrokeWidth(float f) {
            this.f15132qkFVOXoBRSAaY = f;
        }

        public void setTrimPathEnd(float f) {
            this.f15122DjtfZs = f;
        }

        public void setTrimPathOffset(float f) {
            this.f15127qkFVOXoB = f;
        }

        public void setTrimPathStart(float f) {
            this.f15129YbLdHgwGPDjtfZsN = f;
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean mo15276EcrQTnpuWeUzy(int[] iArr) {
            return this.f15131jtfZsNJMlC.m4133fZsNJMl(iArr) | this.f15128puWeUzyhK.m4133fZsNJMl(iArr);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m15277puWeUzyhK(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f15133oBRSAaY = null;
            if (TypedArrayUtils.m4197fZsNJMl(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f15147EcrQTnpuWeUzy = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f15150zyhKqkFVOX = PathParser.m4249RSAaYb(string2);
                }
                this.f15128puWeUzyhK = TypedArrayUtils.m4205oBRSAaY(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f15123fZsNJMl = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "fillAlpha", 12, this.f15123fZsNJMl);
                this.f15130zyhKq = m15281oBRSAaY(TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f15130zyhKq);
                this.f15126RSAaYbLdHgwGP = m15279jtfZsNJMlC(TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f15126RSAaYbLdHgwGP);
                this.f15124EcrQTnpuWeU = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f15124EcrQTnpuWeU);
                this.f15131jtfZsNJMlC = TypedArrayUtils.m4205oBRSAaY(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f15125lCixm = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "strokeAlpha", 11, this.f15125lCixm);
                this.f15132qkFVOXoBRSAaY = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "strokeWidth", 4, this.f15132qkFVOXoBRSAaY);
                this.f15122DjtfZs = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "trimPathEnd", 6, this.f15122DjtfZs);
                this.f15127qkFVOXoB = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "trimPathOffset", 7, this.f15127qkFVOXoB);
                this.f15129YbLdHgwGPDjtfZsN = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "trimPathStart", 5, this.f15129YbLdHgwGPDjtfZsN);
                this.f15149ixm = TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, "fillType", 13, this.f15149ixm);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean mo15278zyhKqkFVOX() {
            return this.f15128puWeUzyhK.m4134lCixm() || this.f15131jtfZsNJMlC.m4134lCixm();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Paint.Join m15279jtfZsNJMlC(int i, Paint.Join join) {
            if (i == 0) {
                return Paint.Join.MITER;
            }
            if (i != 1) {
                return i != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m15280qkFVOXoBRSAaY(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15083ixm);
            m15277puWeUzyhK(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, theme);
            typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Paint.Cap m15281oBRSAaY(int i, Paint.Cap cap) {
            if (i == 0) {
                return Paint.Cap.BUTT;
            }
            if (i != 1) {
                return i != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        public VFullPath(VFullPath vFullPath) {
            super(vFullPath);
            this.f15132qkFVOXoBRSAaY = 0.0f;
            this.f15125lCixm = 1.0f;
            this.f15123fZsNJMl = 1.0f;
            this.f15129YbLdHgwGPDjtfZsN = 0.0f;
            this.f15122DjtfZs = 1.0f;
            this.f15127qkFVOXoB = 0.0f;
            this.f15130zyhKq = Paint.Cap.BUTT;
            this.f15126RSAaYbLdHgwGP = Paint.Join.MITER;
            this.f15124EcrQTnpuWeU = 4.0f;
            this.f15133oBRSAaY = vFullPath.f15133oBRSAaY;
            this.f15131jtfZsNJMlC = vFullPath.f15131jtfZsNJMlC;
            this.f15132qkFVOXoBRSAaY = vFullPath.f15132qkFVOXoBRSAaY;
            this.f15125lCixm = vFullPath.f15125lCixm;
            this.f15128puWeUzyhK = vFullPath.f15128puWeUzyhK;
            this.f15149ixm = vFullPath.f15149ixm;
            this.f15123fZsNJMl = vFullPath.f15123fZsNJMl;
            this.f15129YbLdHgwGPDjtfZsN = vFullPath.f15129YbLdHgwGPDjtfZsN;
            this.f15122DjtfZs = vFullPath.f15122DjtfZs;
            this.f15127qkFVOXoB = vFullPath.f15127qkFVOXoB;
            this.f15130zyhKq = vFullPath.f15130zyhKq;
            this.f15126RSAaYbLdHgwGP = vFullPath.f15126RSAaYbLdHgwGP;
            this.f15124EcrQTnpuWeU = vFullPath.f15124EcrQTnpuWeU;
        }
    }

    public static class VPathRenderer {

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public static final Matrix f15151zyhKqkFVOX = new Matrix();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Path f15152EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public float f15153DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Paint f15154RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float f15155fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final ArrayMap f15156EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public float f15157lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public Boolean f15158RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f15159qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Matrix f15160ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final VGroup f15161puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Path f15162zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public float f15163YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public String f15164zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public PathMeasure f15165jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f15166qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Paint f15167oBRSAaY;

        public VPathRenderer() {
            this.f15160ixm = new Matrix();
            this.f15157lCixm = 0.0f;
            this.f15155fZsNJMl = 0.0f;
            this.f15163YbLdHgwGPDjtfZsN = 0.0f;
            this.f15153DjtfZs = 0.0f;
            this.f15159qkFVOXoB = 255;
            this.f15164zyhKq = null;
            this.f15158RSAaYbLdHgwGP = null;
            this.f15156EcrQTnpuWeU = new ArrayMap();
            this.f15161puWeUzyhK = new VGroup();
            this.f15162zyhKqkFVOX = new Path();
            this.f15152EcrQTnpuWeUzy = new Path();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static float m15286zyhKqkFVOX(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f15159qkFVOXoB;
        }

        public void setAlpha(float f) {
            setRootAlpha((int) (f * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.f15159qkFVOXoB = i;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m15287EcrQTnpuWeUzy(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            m15289ixm(this.f15161puWeUzyhK, f15151zyhKqkFVOX, canvas, i, i2, colorFilter);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m15288RSAaYb(VGroup vGroup, VPath vPath, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f = i / this.f15163YbLdHgwGPDjtfZsN;
            float f2 = i2 / this.f15153DjtfZs;
            float fMin = Math.min(f, f2);
            Matrix matrix = vGroup.f15142zyhKqkFVOX;
            this.f15160ixm.set(matrix);
            this.f15160ixm.postScale(f, f2);
            float fM15292oBRSAaY = m15292oBRSAaY(matrix);
            if (fM15292oBRSAaY == 0.0f) {
                return;
            }
            vPath.m15285RSAaYb(this.f15162zyhKqkFVOX);
            Path path = this.f15162zyhKqkFVOX;
            this.f15152EcrQTnpuWeUzy.reset();
            if (vPath.mo15274ixm()) {
                this.f15152EcrQTnpuWeUzy.setFillType(vPath.f15149ixm == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f15152EcrQTnpuWeUzy.addPath(path, this.f15160ixm);
                canvas.clipPath(this.f15152EcrQTnpuWeUzy);
                return;
            }
            VFullPath vFullPath = (VFullPath) vPath;
            float f3 = vFullPath.f15129YbLdHgwGPDjtfZsN;
            if (f3 != 0.0f || vFullPath.f15122DjtfZs != 1.0f) {
                float f4 = vFullPath.f15127qkFVOXoB;
                float f5 = (f3 + f4) % 1.0f;
                float f6 = (vFullPath.f15122DjtfZs + f4) % 1.0f;
                if (this.f15165jtfZsNJMlC == null) {
                    this.f15165jtfZsNJMlC = new PathMeasure();
                }
                this.f15165jtfZsNJMlC.setPath(this.f15162zyhKqkFVOX, false);
                float length = this.f15165jtfZsNJMlC.getLength();
                float f7 = f5 * length;
                float f8 = f6 * length;
                path.reset();
                if (f7 > f8) {
                    this.f15165jtfZsNJMlC.getSegment(f7, length, path, true);
                    this.f15165jtfZsNJMlC.getSegment(0.0f, f8, path, true);
                } else {
                    this.f15165jtfZsNJMlC.getSegment(f7, f8, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f15152EcrQTnpuWeUzy.addPath(path, this.f15160ixm);
            if (vFullPath.f15128puWeUzyhK.m4132DjtfZs()) {
                ComplexColorCompat complexColorCompat = vFullPath.f15128puWeUzyhK;
                if (this.f15167oBRSAaY == null) {
                    Paint paint = new Paint(1);
                    this.f15167oBRSAaY = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f15167oBRSAaY;
                if (complexColorCompat.m4135puWeUzyhK()) {
                    Shader shaderM4137jtfZsNJMlC = complexColorCompat.m4137jtfZsNJMlC();
                    shaderM4137jtfZsNJMlC.setLocalMatrix(this.f15160ixm);
                    paint2.setShader(shaderM4137jtfZsNJMlC);
                    paint2.setAlpha(Math.round(vFullPath.f15123fZsNJMl * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(VectorDrawableCompat.m15265zyhKqkFVOX(complexColorCompat.m4138oBRSAaY(), vFullPath.f15123fZsNJMl));
                }
                paint2.setColorFilter(colorFilter);
                this.f15152EcrQTnpuWeUzy.setFillType(vFullPath.f15149ixm == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f15152EcrQTnpuWeUzy, paint2);
            }
            if (vFullPath.f15131jtfZsNJMlC.m4132DjtfZs()) {
                ComplexColorCompat complexColorCompat2 = vFullPath.f15131jtfZsNJMlC;
                if (this.f15154RSAaYb == null) {
                    Paint paint3 = new Paint(1);
                    this.f15154RSAaYb = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f15154RSAaYb;
                Paint.Join join = vFullPath.f15126RSAaYbLdHgwGP;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = vFullPath.f15130zyhKq;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(vFullPath.f15124EcrQTnpuWeU);
                if (complexColorCompat2.m4135puWeUzyhK()) {
                    Shader shaderM4137jtfZsNJMlC2 = complexColorCompat2.m4137jtfZsNJMlC();
                    shaderM4137jtfZsNJMlC2.setLocalMatrix(this.f15160ixm);
                    paint4.setShader(shaderM4137jtfZsNJMlC2);
                    paint4.setAlpha(Math.round(vFullPath.f15125lCixm * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(VectorDrawableCompat.m15265zyhKqkFVOX(complexColorCompat2.m4138oBRSAaY(), vFullPath.f15125lCixm));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(vFullPath.f15132qkFVOXoBRSAaY * fMin * fM15292oBRSAaY);
                canvas.drawPath(this.f15152EcrQTnpuWeUzy, paint4);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m15289ixm(VGroup vGroup, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            VGroup vGroup2 = vGroup;
            vGroup2.f15142zyhKqkFVOX.set(matrix);
            vGroup2.f15142zyhKqkFVOX.preConcat(vGroup2.f15137fZsNJMl);
            canvas.save();
            int i3 = 0;
            while (i3 < vGroup2.f15134EcrQTnpuWeUzy.size()) {
                VObject vObject = (VObject) vGroup2.f15134EcrQTnpuWeUzy.get(i3);
                if (vObject instanceof VGroup) {
                    m15289ixm((VGroup) vObject, vGroup2.f15142zyhKqkFVOX, canvas, i, i2, colorFilter);
                } else if (vObject instanceof VPath) {
                    m15288RSAaYb(vGroup2, (VPath) vObject, canvas, i, i2, colorFilter);
                }
                i3++;
                vGroup2 = vGroup;
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean m15290jtfZsNJMlC() {
            if (this.f15158RSAaYbLdHgwGP == null) {
                this.f15158RSAaYbLdHgwGP = Boolean.valueOf(this.f15161puWeUzyhK.mo15278zyhKqkFVOX());
            }
            return this.f15158RSAaYbLdHgwGP.booleanValue();
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean m15291qkFVOXoBRSAaY(int[] iArr) {
            return this.f15161puWeUzyhK.mo15276EcrQTnpuWeUzy(iArr);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final float m15292oBRSAaY(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fM15286zyhKqkFVOX = m15286zyhKqkFVOX(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fM15286zyhKqkFVOX) / fMax;
            }
            return 0.0f;
        }

        public VPathRenderer(VPathRenderer vPathRenderer) {
            this.f15160ixm = new Matrix();
            this.f15157lCixm = 0.0f;
            this.f15155fZsNJMl = 0.0f;
            this.f15163YbLdHgwGPDjtfZsN = 0.0f;
            this.f15153DjtfZs = 0.0f;
            this.f15159qkFVOXoB = 255;
            this.f15164zyhKq = null;
            this.f15158RSAaYbLdHgwGP = null;
            ArrayMap arrayMap = new ArrayMap();
            this.f15156EcrQTnpuWeU = arrayMap;
            this.f15161puWeUzyhK = new VGroup(vPathRenderer.f15161puWeUzyhK, arrayMap);
            this.f15162zyhKqkFVOX = new Path(vPathRenderer.f15162zyhKqkFVOX);
            this.f15152EcrQTnpuWeUzy = new Path(vPathRenderer.f15152EcrQTnpuWeUzy);
            this.f15157lCixm = vPathRenderer.f15157lCixm;
            this.f15155fZsNJMl = vPathRenderer.f15155fZsNJMl;
            this.f15163YbLdHgwGPDjtfZsN = vPathRenderer.f15163YbLdHgwGPDjtfZsN;
            this.f15153DjtfZs = vPathRenderer.f15153DjtfZs;
            this.f15166qkFVOXoBRSAaY = vPathRenderer.f15166qkFVOXoBRSAaY;
            this.f15159qkFVOXoB = vPathRenderer.f15159qkFVOXoB;
            this.f15164zyhKq = vPathRenderer.f15164zyhKq;
            String str = vPathRenderer.f15164zyhKq;
            if (str != null) {
                arrayMap.put(str, this);
            }
            this.f15158RSAaYbLdHgwGP = vPathRenderer.f15158RSAaYbLdHgwGP;
        }
    }

    public static class VGroup extends VObject {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final ArrayList f15134EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int[] f15135DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f15136RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final Matrix f15137fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public float f15138lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public String f15139qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f15140ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public float f15141puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Matrix f15142zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f15143YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public float f15144jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public float f15145qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f15146oBRSAaY;

        public VGroup(VGroup vGroup, ArrayMap arrayMap) {
            VPath vClipPath;
            super();
            this.f15142zyhKqkFVOX = new Matrix();
            this.f15134EcrQTnpuWeUzy = new ArrayList();
            this.f15140ixm = 0.0f;
            this.f15136RSAaYb = 0.0f;
            this.f15146oBRSAaY = 0.0f;
            this.f15144jtfZsNJMlC = 1.0f;
            this.f15145qkFVOXoBRSAaY = 1.0f;
            this.f15141puWeUzyhK = 0.0f;
            this.f15138lCixm = 0.0f;
            Matrix matrix = new Matrix();
            this.f15137fZsNJMl = matrix;
            this.f15139qkFVOXoB = null;
            this.f15140ixm = vGroup.f15140ixm;
            this.f15136RSAaYb = vGroup.f15136RSAaYb;
            this.f15146oBRSAaY = vGroup.f15146oBRSAaY;
            this.f15144jtfZsNJMlC = vGroup.f15144jtfZsNJMlC;
            this.f15145qkFVOXoBRSAaY = vGroup.f15145qkFVOXoBRSAaY;
            this.f15141puWeUzyhK = vGroup.f15141puWeUzyhK;
            this.f15138lCixm = vGroup.f15138lCixm;
            this.f15135DjtfZs = vGroup.f15135DjtfZs;
            String str = vGroup.f15139qkFVOXoB;
            this.f15139qkFVOXoB = str;
            this.f15143YbLdHgwGPDjtfZsN = vGroup.f15143YbLdHgwGPDjtfZsN;
            if (str != null) {
                arrayMap.put(str, this);
            }
            matrix.set(vGroup.f15137fZsNJMl);
            ArrayList arrayList = vGroup.f15134EcrQTnpuWeUzy;
            for (int i = 0; i < arrayList.size(); i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof VGroup) {
                    this.f15134EcrQTnpuWeUzy.add(new VGroup((VGroup) obj, arrayMap));
                } else {
                    if (obj instanceof VFullPath) {
                        vClipPath = new VFullPath((VFullPath) obj);
                    } else {
                        if (!(obj instanceof VClipPath)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        vClipPath = new VClipPath((VClipPath) obj);
                    }
                    this.f15134EcrQTnpuWeUzy.add(vClipPath);
                    Object obj2 = vClipPath.f15147EcrQTnpuWeUzy;
                    if (obj2 != null) {
                        arrayMap.put(obj2, vClipPath);
                    }
                }
            }
        }

        public String getGroupName() {
            return this.f15139qkFVOXoB;
        }

        public Matrix getLocalMatrix() {
            return this.f15137fZsNJMl;
        }

        public float getPivotX() {
            return this.f15136RSAaYb;
        }

        public float getPivotY() {
            return this.f15146oBRSAaY;
        }

        public float getRotation() {
            return this.f15140ixm;
        }

        public float getScaleX() {
            return this.f15144jtfZsNJMlC;
        }

        public float getScaleY() {
            return this.f15145qkFVOXoBRSAaY;
        }

        public float getTranslateX() {
            return this.f15141puWeUzyhK;
        }

        public float getTranslateY() {
            return this.f15138lCixm;
        }

        public void setPivotX(float f) {
            if (f != this.f15136RSAaYb) {
                this.f15136RSAaYb = f;
                m15282RSAaYb();
            }
        }

        public void setPivotY(float f) {
            if (f != this.f15146oBRSAaY) {
                this.f15146oBRSAaY = f;
                m15282RSAaYb();
            }
        }

        public void setRotation(float f) {
            if (f != this.f15140ixm) {
                this.f15140ixm = f;
                m15282RSAaYb();
            }
        }

        public void setScaleX(float f) {
            if (f != this.f15144jtfZsNJMlC) {
                this.f15144jtfZsNJMlC = f;
                m15282RSAaYb();
            }
        }

        public void setScaleY(float f) {
            if (f != this.f15145qkFVOXoBRSAaY) {
                this.f15145qkFVOXoBRSAaY = f;
                m15282RSAaYb();
            }
        }

        public void setTranslateX(float f) {
            if (f != this.f15141puWeUzyhK) {
                this.f15141puWeUzyhK = f;
                m15282RSAaYb();
            }
        }

        public void setTranslateY(float f) {
            if (f != this.f15138lCixm) {
                this.f15138lCixm = f;
                m15282RSAaYb();
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo15276EcrQTnpuWeUzy(int[] iArr) {
            boolean zMo15276EcrQTnpuWeUzy = false;
            for (int i = 0; i < this.f15134EcrQTnpuWeUzy.size(); i++) {
                zMo15276EcrQTnpuWeUzy |= ((VObject) this.f15134EcrQTnpuWeUzy.get(i)).mo15276EcrQTnpuWeUzy(iArr);
            }
            return zMo15276EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m15282RSAaYb() {
            this.f15137fZsNJMl.reset();
            this.f15137fZsNJMl.postTranslate(-this.f15136RSAaYb, -this.f15146oBRSAaY);
            this.f15137fZsNJMl.postScale(this.f15144jtfZsNJMlC, this.f15145qkFVOXoBRSAaY);
            this.f15137fZsNJMl.postRotate(this.f15140ixm, 0.0f, 0.0f);
            this.f15137fZsNJMl.postTranslate(this.f15141puWeUzyhK + this.f15136RSAaYb, this.f15138lCixm + this.f15146oBRSAaY);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m15283ixm(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15078EcrQTnpuWeUzy);
            m15284oBRSAaY(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser);
            typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        }

        @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.VObject
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo15278zyhKqkFVOX() {
            for (int i = 0; i < this.f15134EcrQTnpuWeUzy.size(); i++) {
                if (((VObject) this.f15134EcrQTnpuWeUzy.get(i)).mo15278zyhKqkFVOX()) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m15284oBRSAaY(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f15135DjtfZs = null;
            this.f15140ixm = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "rotation", 5, this.f15140ixm);
            this.f15136RSAaYb = typedArray.getFloat(1, this.f15136RSAaYb);
            this.f15146oBRSAaY = typedArray.getFloat(2, this.f15146oBRSAaY);
            this.f15144jtfZsNJMlC = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "scaleX", 3, this.f15144jtfZsNJMlC);
            this.f15145qkFVOXoBRSAaY = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "scaleY", 4, this.f15145qkFVOXoBRSAaY);
            this.f15141puWeUzyhK = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "translateX", 6, this.f15141puWeUzyhK);
            this.f15138lCixm = TypedArrayUtils.m4203jtfZsNJMlC(typedArray, xmlPullParser, "translateY", 7, this.f15138lCixm);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f15139qkFVOXoB = string;
            }
            m15282RSAaYb();
        }

        public VGroup() {
            super();
            this.f15142zyhKqkFVOX = new Matrix();
            this.f15134EcrQTnpuWeUzy = new ArrayList();
            this.f15140ixm = 0.0f;
            this.f15136RSAaYb = 0.0f;
            this.f15146oBRSAaY = 0.0f;
            this.f15144jtfZsNJMlC = 1.0f;
            this.f15145qkFVOXoBRSAaY = 1.0f;
            this.f15141puWeUzyhK = 0.0f;
            this.f15138lCixm = 0.0f;
            this.f15137fZsNJMl = new Matrix();
            this.f15139qkFVOXoB = null;
        }
    }
}
