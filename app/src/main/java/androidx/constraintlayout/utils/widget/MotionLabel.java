package androidx.constraintlayout.utils.widget;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.FloatLayout;

/* JADX INFO: loaded from: classes.dex */
public class MotionLabel extends View implements FloatLayout {

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static String f4073AaYbLdH = "MotionLabel";

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public BitmapShader f4074vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public Rect f4075RSAaYbLdHg;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public float f4076hKqkFVOXoB;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public ViewOutlineProvider f4077lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public float f4078EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public Matrix f4079;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public float f4080x30d4d93a;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f4081xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public Paint f4082Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f4083OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public Layout f4084zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public float f4085EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f4086VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public float f4087LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f4088RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public float f4089XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public float f4090zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public Paint f4091kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public String f4092eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public float f4093SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public RectF f4094ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f4095x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f4096OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f4097YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public float f4098Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f4099sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public float f4100Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Path f4101EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public Bitmap f4102YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public Rect f4103YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public float f4104zyhK;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f4105LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public float f4106MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public float f4107ixm;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public float f4108JMlC;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f4109VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int f4110Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float f4111jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public float f4112Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public Matrix f4113tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public float f4114jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public TextPaint f4115hKqkFVOX;

    private float getHorizontalOffset() {
        float f = Float.isNaN(this.f4100Cixm) ? 1.0f : this.f4085EcrQTnpuWeU / this.f4100Cixm;
        TextPaint textPaint = this.f4115hKqkFVOX;
        String str = this.f4092eUzyhK;
        return (((((Float.isNaN(this.f4112Cixm) ? getMeasuredWidth() : this.f4112Cixm) - getPaddingLeft()) - getPaddingRight()) - (f * textPaint.measureText(str, 0, str.length()))) * (this.f4093SAaYbLdH + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f = Float.isNaN(this.f4100Cixm) ? 1.0f : this.f4085EcrQTnpuWeU / this.f4100Cixm;
        Paint.FontMetrics fontMetrics = this.f4115hKqkFVOX.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.f4087LdHgwGPDjtfZ) ? getMeasuredHeight() : this.f4087LdHgwGPDjtfZ) - getPaddingTop()) - getPaddingBottom();
        float f2 = fontMetrics.descent;
        float f3 = fontMetrics.ascent;
        return (((measuredHeight - ((f2 - f3) * f)) * (1.0f - this.f4104zyhK)) / 2.0f) - (f * f3);
    }

    public float getRound() {
        return this.f4090zyhKqkFVO;
    }

    public float getRoundPercent() {
        return this.f4111jtfZsNJMlC;
    }

    public float getScaleFromTextSize() {
        return this.f4100Cixm;
    }

    public float getTextBackgroundPanX() {
        return this.f4078EcrQTnpuW;
    }

    public float getTextBackgroundPanY() {
        return this.f4076hKqkFVOXoB;
    }

    public float getTextBackgroundRotate() {
        return this.f4080x30d4d93a;
    }

    public float getTextBackgroundZoom() {
        return this.f4114jtfZsNJMl;
    }

    public int getTextOutlineColor() {
        return this.f4088RSAaY;
    }

    public float getTextPanX() {
        return this.f4093SAaYbLdH;
    }

    public float getTextPanY() {
        return this.f4104zyhK;
    }

    public float getTextureHeight() {
        return this.f4098Cixm;
    }

    public float getTextureWidth() {
        return this.f4106MlCixm;
    }

    public Typeface getTypeface() {
        return this.f4115hKqkFVOX.getTypeface();
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        boolean zIsNaN = Float.isNaN(this.f4100Cixm);
        float f = zIsNaN ? 1.0f : this.f4085EcrQTnpuWeU / this.f4100Cixm;
        this.f4112Cixm = i3 - i;
        this.f4087LdHgwGPDjtfZ = i4 - i2;
        if (this.f4095x6428a58a) {
            if (this.f4075RSAaYbLdHg == null) {
                this.f4091kFVOXoBRSAaY = new Paint();
                this.f4075RSAaYbLdHg = new Rect();
                this.f4091kFVOXoBRSAaY.set(this.f4115hKqkFVOX);
                this.f4108JMlC = this.f4091kFVOXoBRSAaY.getTextSize();
            }
            Paint paint = this.f4091kFVOXoBRSAaY;
            String str = this.f4092eUzyhK;
            paint.getTextBounds(str, 0, str.length(), this.f4075RSAaYbLdHg);
            int iWidth = this.f4075RSAaYbLdHg.width();
            int iHeight = (int) (this.f4075RSAaYbLdHg.height() * 1.3f);
            float f2 = (this.f4112Cixm - this.f4081xb13f1487) - this.f4083OXoBRS;
            float f3 = (this.f4087LdHgwGPDjtfZ - this.f4099sNJMlCixm) - this.f4109VOXoBRSAaYb;
            if (zIsNaN) {
                float f4 = iWidth;
                float f5 = iHeight;
                if (f4 * f3 > f5 * f2) {
                    this.f4115hKqkFVOX.setTextSize((this.f4108JMlC * f2) / f4);
                } else {
                    this.f4115hKqkFVOX.setTextSize((this.f4108JMlC * f3) / f5);
                }
            } else {
                float f6 = iWidth;
                float f7 = iHeight;
                f = f6 * f3 > f7 * f2 ? f2 / f6 : f3 / f7;
            }
        }
        if (this.f4105LdHgwGPDjtfZsNJM || !zIsNaN) {
            m3270RSAaYb(i, i2, i3, i4);
            m3272oBRSAaY(f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f = Float.isNaN(this.f4100Cixm) ? 1.0f : this.f4085EcrQTnpuWeU / this.f4100Cixm;
        super.onDraw(canvas);
        if (!this.f4105LdHgwGPDjtfZsNJM && f == 1.0f) {
            canvas.drawText(this.f4092eUzyhK, this.f4107ixm + this.f4083OXoBRS + getHorizontalOffset(), this.f4109VOXoBRSAaYb + getVerticalOffset(), this.f4115hKqkFVOX);
            return;
        }
        if (this.f4096OXoBRSAa) {
            m3272oBRSAaY(f);
        }
        if (this.f4113tfZsNJMlCixm == null) {
            this.f4113tfZsNJMlCixm = new Matrix();
        }
        if (!this.f4105LdHgwGPDjtfZsNJM) {
            float horizontalOffset = this.f4083OXoBRS + getHorizontalOffset();
            float verticalOffset = this.f4109VOXoBRSAaYb + getVerticalOffset();
            this.f4113tfZsNJMlCixm.reset();
            this.f4113tfZsNJMlCixm.preTranslate(horizontalOffset, verticalOffset);
            this.f4101EcrQTnpuWeUz.transform(this.f4113tfZsNJMlCixm);
            this.f4115hKqkFVOX.setColor(this.f4086VOXoBRSAa);
            this.f4115hKqkFVOX.setStyle(Paint.Style.FILL_AND_STROKE);
            this.f4115hKqkFVOX.setStrokeWidth(this.f4089XoBRSAaYbLdHgw);
            canvas.drawPath(this.f4101EcrQTnpuWeUz, this.f4115hKqkFVOX);
            this.f4113tfZsNJMlCixm.reset();
            this.f4113tfZsNJMlCixm.preTranslate(-horizontalOffset, -verticalOffset);
            this.f4101EcrQTnpuWeUz.transform(this.f4113tfZsNJMlCixm);
            return;
        }
        this.f4082Cixm.set(this.f4115hKqkFVOX);
        this.f4113tfZsNJMlCixm.reset();
        float horizontalOffset2 = this.f4083OXoBRS + getHorizontalOffset();
        float verticalOffset2 = this.f4109VOXoBRSAaYb + getVerticalOffset();
        this.f4113tfZsNJMlCixm.postTranslate(horizontalOffset2, verticalOffset2);
        this.f4113tfZsNJMlCixm.preScale(f, f);
        this.f4101EcrQTnpuWeUz.transform(this.f4113tfZsNJMlCixm);
        if (this.f4074vIEcrQTnpuWeU != null) {
            this.f4115hKqkFVOX.setFilterBitmap(true);
            this.f4115hKqkFVOX.setShader(this.f4074vIEcrQTnpuWeU);
        } else {
            this.f4115hKqkFVOX.setColor(this.f4086VOXoBRSAa);
        }
        this.f4115hKqkFVOX.setStyle(Paint.Style.FILL);
        this.f4115hKqkFVOX.setStrokeWidth(this.f4089XoBRSAaYbLdHgw);
        canvas.drawPath(this.f4101EcrQTnpuWeUz, this.f4115hKqkFVOX);
        if (this.f4074vIEcrQTnpuWeU != null) {
            this.f4115hKqkFVOX.setShader(null);
        }
        this.f4115hKqkFVOX.setColor(this.f4088RSAaY);
        this.f4115hKqkFVOX.setStyle(Paint.Style.STROKE);
        this.f4115hKqkFVOX.setStrokeWidth(this.f4089XoBRSAaYbLdHgw);
        canvas.drawPath(this.f4101EcrQTnpuWeUz, this.f4115hKqkFVOX);
        this.f4113tfZsNJMlCixm.reset();
        this.f4113tfZsNJMlCixm.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.f4101EcrQTnpuWeUz.transform(this.f4113tfZsNJMlCixm);
        this.f4115hKqkFVOX.set(this.f4082Cixm);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.f4095x6428a58a = false;
        this.f4083OXoBRS = getPaddingLeft();
        this.f4081xb13f1487 = getPaddingRight();
        this.f4109VOXoBRSAaYb = getPaddingTop();
        this.f4099sNJMlCixm = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.f4115hKqkFVOX;
            String str = this.f4092eUzyhK;
            textPaint.getTextBounds(str, 0, str.length(), this.f4103YbLdHgw);
            if (mode != 1073741824) {
                size = (int) (this.f4103YbLdHgw.width() + 0.99999f);
            }
            size += this.f4083OXoBRS + this.f4081xb13f1487;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.f4115hKqkFVOX.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.f4109VOXoBRSAaYb + this.f4099sNJMlCixm + fontMetricsInt;
            }
        } else if (this.f4110Cixm != 0) {
            this.f4095x6428a58a = true;
        }
        setMeasuredDimension(size, size2);
    }

    public void setGravity(int i) {
        if ((i & 8388615) == 0) {
            i |= 8388611;
        }
        if ((i & 112) == 0) {
            i |= 48;
        }
        if (i != this.f4097YbLdHgwGPDjtfZsN) {
            invalidate();
        }
        this.f4097YbLdHgwGPDjtfZsN = i;
        int i2 = i & 112;
        if (i2 == 48) {
            this.f4104zyhK = -1.0f;
        } else if (i2 != 80) {
            this.f4104zyhK = 0.0f;
        } else {
            this.f4104zyhK = 1.0f;
        }
        int i3 = i & 8388615;
        if (i3 != 3) {
            if (i3 != 5) {
                if (i3 != 8388611) {
                    if (i3 != 8388613) {
                        this.f4093SAaYbLdH = 0.0f;
                        return;
                    }
                }
            }
            this.f4093SAaYbLdH = 1.0f;
            return;
        }
        this.f4093SAaYbLdH = -1.0f;
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.f4090zyhKqkFVO = f;
            float f2 = this.f4111jtfZsNJMlC;
            this.f4111jtfZsNJMlC = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.f4090zyhKqkFVO != f;
        this.f4090zyhKqkFVO = f;
        if (f != 0.0f) {
            if (this.f4101EcrQTnpuWeUz == null) {
                this.f4101EcrQTnpuWeUz = new Path();
            }
            if (this.f4094ZsNJMlCixm == null) {
                this.f4094ZsNJMlCixm = new RectF();
            }
            if (this.f4077lCixm == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.MotionLabel.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.f4090zyhKqkFVO);
                    }
                };
                this.f4077lCixm = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.f4094ZsNJMlCixm.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f4101EcrQTnpuWeUz.reset();
            Path path = this.f4101EcrQTnpuWeUz;
            RectF rectF = this.f4094ZsNJMlCixm;
            float f3 = this.f4090zyhKqkFVO;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.f4111jtfZsNJMlC != f;
        this.f4111jtfZsNJMlC = f;
        if (f != 0.0f) {
            if (this.f4101EcrQTnpuWeUz == null) {
                this.f4101EcrQTnpuWeUz = new Path();
            }
            if (this.f4094ZsNJMlCixm == null) {
                this.f4094ZsNJMlCixm = new RectF();
            }
            if (this.f4077lCixm == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.MotionLabel.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = MotionLabel.this.getWidth();
                        int height = MotionLabel.this.getHeight();
                        outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * MotionLabel.this.f4111jtfZsNJMlC) / 2.0f);
                    }
                };
                this.f4077lCixm = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f4111jtfZsNJMlC) / 2.0f;
            this.f4094ZsNJMlCixm.set(0.0f, 0.0f, width, height);
            this.f4101EcrQTnpuWeUz.reset();
            this.f4101EcrQTnpuWeUz.addRoundRect(this.f4094ZsNJMlCixm, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f) {
        this.f4100Cixm = f;
    }

    public void setText(CharSequence charSequence) {
        this.f4092eUzyhK = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f) {
        this.f4078EcrQTnpuW = f;
        m3271jtfZsNJMlC();
        invalidate();
    }

    public void setTextBackgroundPanY(float f) {
        this.f4076hKqkFVOXoB = f;
        m3271jtfZsNJMlC();
        invalidate();
    }

    public void setTextBackgroundRotate(float f) {
        this.f4080x30d4d93a = f;
        m3271jtfZsNJMlC();
        invalidate();
    }

    public void setTextBackgroundZoom(float f) {
        this.f4114jtfZsNJMl = f;
        m3271jtfZsNJMlC();
        invalidate();
    }

    public void setTextFillColor(int i) {
        this.f4086VOXoBRSAa = i;
        invalidate();
    }

    public void setTextOutlineColor(int i) {
        this.f4088RSAaY = i;
        this.f4105LdHgwGPDjtfZsNJM = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f) {
        this.f4089XoBRSAaYbLdHgw = f;
        this.f4105LdHgwGPDjtfZsNJM = true;
        if (Float.isNaN(f)) {
            this.f4089XoBRSAaYbLdHgw = 1.0f;
            this.f4105LdHgwGPDjtfZsNJM = false;
        }
        invalidate();
    }

    public void setTextPanX(float f) {
        this.f4093SAaYbLdH = f;
        invalidate();
    }

    public void setTextPanY(float f) {
        this.f4104zyhK = f;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f4085EcrQTnpuWeU = f;
        Log.v(f4073AaYbLdH, Debug.m2924zyhKqkFVOX() + "  " + f + " / " + this.f4100Cixm);
        TextPaint textPaint = this.f4115hKqkFVOX;
        if (!Float.isNaN(this.f4100Cixm)) {
            f = this.f4100Cixm;
        }
        textPaint.setTextSize(f);
        m3272oBRSAaY(Float.isNaN(this.f4100Cixm) ? 1.0f : this.f4085EcrQTnpuWeU / this.f4100Cixm);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f) {
        this.f4098Cixm = f;
        m3271jtfZsNJMlC();
        invalidate();
    }

    public void setTextureWidth(float f) {
        this.f4106MlCixm = f;
        m3271jtfZsNJMlC();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (this.f4115hKqkFVOX.getTypeface() != typeface) {
            this.f4115hKqkFVOX.setTypeface(typeface);
            if (this.f4084zyhKq != null) {
                this.f4084zyhKq = null;
                requestLayout();
                invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m3270RSAaYb(float f, float f2, float f3, float f4) {
        if (this.f4079 == null) {
            return;
        }
        this.f4112Cixm = f3 - f;
        this.f4087LdHgwGPDjtfZ = f4 - f2;
        m3271jtfZsNJMlC();
    }

    @Override // androidx.constraintlayout.motion.widget.FloatLayout
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2928zyhKqkFVOX(float f, float f2, float f3, float f4) {
        int i = (int) (f + 0.5f);
        this.f4107ixm = f - i;
        int i2 = (int) (f3 + 0.5f);
        int i3 = i2 - i;
        int i4 = (int) (f4 + 0.5f);
        int i5 = (int) (0.5f + f2);
        int i6 = i4 - i5;
        float f5 = f3 - f;
        this.f4112Cixm = f5;
        float f6 = f4 - f2;
        this.f4087LdHgwGPDjtfZ = f6;
        m3270RSAaYb(f, f2, f3, f4);
        if (getMeasuredHeight() == i6 && getMeasuredWidth() == i3) {
            super.layout(i, i5, i2, i4);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
            super.layout(i, i5, i2, i4);
        }
        if (this.f4095x6428a58a) {
            if (this.f4075RSAaYbLdHg == null) {
                this.f4091kFVOXoBRSAaY = new Paint();
                this.f4075RSAaYbLdHg = new Rect();
                this.f4091kFVOXoBRSAaY.set(this.f4115hKqkFVOX);
                this.f4108JMlC = this.f4091kFVOXoBRSAaY.getTextSize();
            }
            this.f4112Cixm = f5;
            this.f4087LdHgwGPDjtfZ = f6;
            Paint paint = this.f4091kFVOXoBRSAaY;
            String str = this.f4092eUzyhK;
            paint.getTextBounds(str, 0, str.length(), this.f4075RSAaYbLdHg);
            int iWidth = this.f4075RSAaYbLdHg.width();
            float fHeight = this.f4075RSAaYbLdHg.height() * 1.3f;
            float f7 = (f5 - this.f4081xb13f1487) - this.f4083OXoBRS;
            float f8 = (f6 - this.f4099sNJMlCixm) - this.f4109VOXoBRSAaYb;
            float f9 = iWidth;
            if (f9 * f8 > fHeight * f7) {
                this.f4115hKqkFVOX.setTextSize((this.f4108JMlC * f7) / f9);
            } else {
                this.f4115hKqkFVOX.setTextSize((this.f4108JMlC * f8) / fHeight);
            }
            if (this.f4105LdHgwGPDjtfZsNJM || !Float.isNaN(this.f4100Cixm)) {
                m3272oBRSAaY(Float.isNaN(this.f4100Cixm) ? 1.0f : this.f4085EcrQTnpuWeU / this.f4100Cixm);
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m3271jtfZsNJMlC() {
        float f = Float.isNaN(this.f4078EcrQTnpuW) ? 0.0f : this.f4078EcrQTnpuW;
        float f2 = Float.isNaN(this.f4076hKqkFVOXoB) ? 0.0f : this.f4076hKqkFVOXoB;
        float f3 = Float.isNaN(this.f4114jtfZsNJMl) ? 1.0f : this.f4114jtfZsNJMl;
        float f4 = Float.isNaN(this.f4080x30d4d93a) ? 0.0f : this.f4080x30d4d93a;
        this.f4079.reset();
        float width = this.f4102YbLdHgwG.getWidth();
        float height = this.f4102YbLdHgwG.getHeight();
        float f5 = Float.isNaN(this.f4106MlCixm) ? this.f4112Cixm : this.f4106MlCixm;
        float f6 = Float.isNaN(this.f4098Cixm) ? this.f4087LdHgwGPDjtfZ : this.f4098Cixm;
        float f7 = f3 * (width * f6 < height * f5 ? f5 / width : f6 / height);
        this.f4079.postScale(f7, f7);
        float f8 = width * f7;
        float f9 = f5 - f8;
        float f10 = f7 * height;
        float f11 = f6 - f10;
        if (!Float.isNaN(this.f4098Cixm)) {
            f11 = this.f4098Cixm / 2.0f;
        }
        if (!Float.isNaN(this.f4106MlCixm)) {
            f9 = this.f4106MlCixm / 2.0f;
        }
        this.f4079.postTranslate((((f * f9) + f5) - f8) * 0.5f, (((f2 * f11) + f6) - f10) * 0.5f);
        this.f4079.postRotate(f4, f5 / 2.0f, f6 / 2.0f);
        this.f4074vIEcrQTnpuWeU.setLocalMatrix(this.f4079);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m3272oBRSAaY(float f) {
        if (this.f4105LdHgwGPDjtfZsNJM || f != 1.0f) {
            this.f4101EcrQTnpuWeUz.reset();
            String str = this.f4092eUzyhK;
            int length = str.length();
            this.f4115hKqkFVOX.getTextBounds(str, 0, length, this.f4103YbLdHgw);
            this.f4115hKqkFVOX.getTextPath(str, 0, length, 0.0f, 0.0f, this.f4101EcrQTnpuWeUz);
            if (f != 1.0f) {
                Log.v(f4073AaYbLdH, Debug.m2924zyhKqkFVOX() + " scale " + f);
                Matrix matrix = new Matrix();
                matrix.postScale(f, f);
                this.f4101EcrQTnpuWeUz.transform(matrix);
            }
            Rect rect = this.f4103YbLdHgw;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.f4096OXoBRSAa = false;
        }
    }
}
