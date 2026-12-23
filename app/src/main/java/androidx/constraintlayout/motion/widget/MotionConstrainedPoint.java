package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.media3.extractor.flv.ME.GTuSOo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static String[] f3651 = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public Easing f3655OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public float f3656zyhKq;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f3658VOXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public float f3667YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public float f3668sNJMlCixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public float f3675VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public float f3676Cixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public float f3680hKqkFVOX = 1.0f;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f3670EcrQTnpuWeUz = 0;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f3660RSAaY = false;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public float f3673LdHgwGPDjtfZsNJM = 0.0f;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float f3677jtfZsNJMlC = 0.0f;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public float f3662zyhKqkFVO = 0.0f;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public float f3653lCixm = 0.0f;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public float f3664ZsNJMlCixm = 1.0f;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public float f3657EcrQTnpuWeU = 1.0f;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public float f3669Cixm = Float.NaN;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public float f3661XoBRSAaYbLdHgw = Float.NaN;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public float f3663eUzyhK = 0.0f;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public float f3666OXoBRSAa = 0.0f;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public float f3672YbLdHgw = 0.0f;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f3654xb13f1487 = 0;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public float f3665x6428a58a = Float.NaN;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public float f3674ixm = Float.NaN;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int f3678Cixm = -1;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public LinkedHashMap f3659LdHgwGPDjtfZ = new LinkedHashMap();

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public int f3679tfZsNJMlCixm = 0;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public double[] f3671YbLdHgwG = new double[18];

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public double[] f3652vIEcrQTnpuWeU = new double[18];

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m2954DjtfZs(float f, float f2, float f3, float f4) {
        this.f3668sNJMlCixm = f;
        this.f3656zyhKq = f2;
        this.f3667YbLdHgwGPDjtfZsN = f3;
        this.f3676Cixm = f4;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m2956fZsNJMl(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m2957EcrQTnpuWeU(Rect rect, ConstraintSet constraintSet, int i, int i2) {
        m2954DjtfZs(rect.left, rect.top, rect.width(), rect.height());
        m2960puWeUzyhK(constraintSet.m3354sNJMlCixm(i2));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return;
                    }
                }
            }
            float f = this.f3677jtfZsNJMlC + 90.0f;
            this.f3677jtfZsNJMlC = f;
            if (f > 180.0f) {
                this.f3677jtfZsNJMlC = f - 360.0f;
                return;
            }
            return;
        }
        this.f3677jtfZsNJMlC -= 90.0f;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(MotionConstrainedPoint motionConstrainedPoint) {
        return Float.compare(this.f3675VOXoBRSAaYb, motionConstrainedPoint.f3675VOXoBRSAaYb);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m2959qkFVOXoB(Rect rect, View view, int i, float f) {
        m2954DjtfZs(rect.left, rect.top, rect.width(), rect.height());
        m2963oBRSAaY(view);
        this.f3669Cixm = Float.NaN;
        this.f3661XoBRSAaYbLdHgw = Float.NaN;
        if (i == 1) {
            this.f3677jtfZsNJMlC = f - 90.0f;
        } else {
            if (i != 2) {
                return;
            }
            this.f3677jtfZsNJMlC = f + 90.0f;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m2960puWeUzyhK(ConstraintSet.Constraint constraint) {
        ConstraintSet.PropertySet propertySet = constraint.f4291ixm;
        int i = propertySet.f4395ixm;
        this.f3670EcrQTnpuWeUz = i;
        int i2 = propertySet.f4393EcrQTnpuWeUzy;
        this.f3658VOXoBRSAa = i2;
        this.f3680hKqkFVOX = (i2 == 0 || i != 0) ? propertySet.f4394RSAaYb : 0.0f;
        ConstraintSet.Transform transform = constraint.f4294jtfZsNJMlC;
        this.f3660RSAaY = transform.f4404qkFVOXoB;
        this.f3673LdHgwGPDjtfZsNJM = transform.f4409zyhKq;
        this.f3677jtfZsNJMlC = transform.f4399EcrQTnpuWeUzy;
        this.f3662zyhKqkFVO = transform.f4405ixm;
        this.f3653lCixm = transform.f4401RSAaYb;
        this.f3664ZsNJMlCixm = transform.f4412oBRSAaY;
        this.f3657EcrQTnpuWeU = transform.f4410jtfZsNJMlC;
        this.f3669Cixm = transform.f4411qkFVOXoBRSAaY;
        this.f3661XoBRSAaYbLdHgw = transform.f4406puWeUzyhK;
        this.f3663eUzyhK = transform.f4402fZsNJMl;
        this.f3666OXoBRSAa = transform.f4408YbLdHgwGPDjtfZsN;
        this.f3672YbLdHgw = transform.f4400DjtfZs;
        this.f3655OXoBRS = Easing.m2434ixm(constraint.f4290RSAaYb.f4381RSAaYb);
        ConstraintSet.Motion motion = constraint.f4290RSAaYb;
        this.f3665x6428a58a = motion.f4383lCixm;
        this.f3654xb13f1487 = motion.f4390jtfZsNJMlC;
        this.f3678Cixm = motion.f4379EcrQTnpuWeUzy;
        this.f3674ixm = constraint.f4291ixm.f4397oBRSAaY;
        for (String str : constraint.f4295qkFVOXoBRSAaY.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) constraint.f4295qkFVOXoBRSAaY.get(str);
            if (constraintAttribute.m3284qkFVOXoBRSAaY()) {
                this.f3659LdHgwGPDjtfZ.put(str, constraintAttribute);
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m2961YbLdHgwGPDjtfZsN(MotionConstrainedPoint motionConstrainedPoint, HashSet hashSet) {
        if (m2956fZsNJMl(this.f3680hKqkFVOX, motionConstrainedPoint.f3680hKqkFVOX)) {
            hashSet.add("alpha");
        }
        if (m2956fZsNJMl(this.f3673LdHgwGPDjtfZsNJM, motionConstrainedPoint.f3673LdHgwGPDjtfZsNJM)) {
            hashSet.add("elevation");
        }
        int i = this.f3658VOXoBRSAa;
        int i2 = motionConstrainedPoint.f3658VOXoBRSAa;
        if (i != i2 && this.f3670EcrQTnpuWeUz == 0 && (i == 0 || i2 == 0)) {
            hashSet.add("alpha");
        }
        if (m2956fZsNJMl(this.f3677jtfZsNJMlC, motionConstrainedPoint.f3677jtfZsNJMlC)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3665x6428a58a) || !Float.isNaN(motionConstrainedPoint.f3665x6428a58a)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3674ixm) || !Float.isNaN(motionConstrainedPoint.f3674ixm)) {
            hashSet.add("progress");
        }
        if (m2956fZsNJMl(this.f3662zyhKqkFVO, motionConstrainedPoint.f3662zyhKqkFVO)) {
            hashSet.add("rotationX");
        }
        if (m2956fZsNJMl(this.f3653lCixm, motionConstrainedPoint.f3653lCixm)) {
            hashSet.add("rotationY");
        }
        if (m2956fZsNJMl(this.f3669Cixm, motionConstrainedPoint.f3669Cixm)) {
            hashSet.add("transformPivotX");
        }
        if (m2956fZsNJMl(this.f3661XoBRSAaYbLdHgw, motionConstrainedPoint.f3661XoBRSAaYbLdHgw)) {
            hashSet.add("transformPivotY");
        }
        if (m2956fZsNJMl(this.f3664ZsNJMlCixm, motionConstrainedPoint.f3664ZsNJMlCixm)) {
            hashSet.add("scaleX");
        }
        if (m2956fZsNJMl(this.f3657EcrQTnpuWeU, motionConstrainedPoint.f3657EcrQTnpuWeU)) {
            hashSet.add("scaleY");
        }
        if (m2956fZsNJMl(this.f3663eUzyhK, motionConstrainedPoint.f3663eUzyhK)) {
            hashSet.add("translationX");
        }
        if (m2956fZsNJMl(this.f3666OXoBRSAa, motionConstrainedPoint.f3666OXoBRSAa)) {
            hashSet.add("translationY");
        }
        if (m2956fZsNJMl(this.f3672YbLdHgw, motionConstrainedPoint.f3672YbLdHgw)) {
            hashSet.add("translationZ");
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m2962zyhKqkFVOX(View view) {
        m2954DjtfZs(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        m2963oBRSAaY(view);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m2963oBRSAaY(View view) {
        this.f3658VOXoBRSAa = view.getVisibility();
        this.f3680hKqkFVOX = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f3660RSAaY = false;
        this.f3673LdHgwGPDjtfZsNJM = view.getElevation();
        this.f3677jtfZsNJMlC = view.getRotation();
        this.f3662zyhKqkFVO = view.getRotationX();
        this.f3653lCixm = view.getRotationY();
        this.f3664ZsNJMlCixm = view.getScaleX();
        this.f3657EcrQTnpuWeU = view.getScaleY();
        this.f3669Cixm = view.getPivotX();
        this.f3661XoBRSAaYbLdHgw = view.getPivotY();
        this.f3663eUzyhK = view.getTranslationX();
        this.f3666OXoBRSAa = view.getTranslationY();
        this.f3672YbLdHgw = view.getTranslationZ();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m2955RSAaYb(HashMap map, int i) {
        for (String str : map.keySet()) {
            ViewSpline viewSpline = (ViewSpline) map.get(str);
            str.getClass();
            byte b = -1;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        b = 0;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        b = 1;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        b = 2;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        b = 3;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        b = 4;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        b = 5;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b = 6;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b = 7;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        b = 8;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        b = 9;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        b = 10;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        b = 11;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        b = 12;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b = 13;
                    }
                    break;
            }
            float f = 1.0f;
            float f2 = 0.0f;
            switch (b) {
                case 0:
                    if (!Float.isNaN(this.f3662zyhKqkFVO)) {
                        f2 = this.f3662zyhKqkFVO;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 1:
                    if (!Float.isNaN(this.f3653lCixm)) {
                        f2 = this.f3653lCixm;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 2:
                    if (!Float.isNaN(this.f3663eUzyhK)) {
                        f2 = this.f3663eUzyhK;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 3:
                    if (!Float.isNaN(this.f3666OXoBRSAa)) {
                        f2 = this.f3666OXoBRSAa;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 4:
                    if (!Float.isNaN(this.f3672YbLdHgw)) {
                        f2 = this.f3672YbLdHgw;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 5:
                    if (!Float.isNaN(this.f3674ixm)) {
                        f2 = this.f3674ixm;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 6:
                    if (!Float.isNaN(this.f3664ZsNJMlCixm)) {
                        f = this.f3664ZsNJMlCixm;
                    }
                    viewSpline.mo2478ixm(i, f);
                    break;
                case 7:
                    if (!Float.isNaN(this.f3657EcrQTnpuWeU)) {
                        f = this.f3657EcrQTnpuWeU;
                    }
                    viewSpline.mo2478ixm(i, f);
                    break;
                case 8:
                    if (!Float.isNaN(this.f3669Cixm)) {
                        f2 = this.f3669Cixm;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 9:
                    if (!Float.isNaN(this.f3661XoBRSAaYbLdHgw)) {
                        f2 = this.f3661XoBRSAaYbLdHgw;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 10:
                    if (!Float.isNaN(this.f3677jtfZsNJMlC)) {
                        f2 = this.f3677jtfZsNJMlC;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 11:
                    if (!Float.isNaN(this.f3673LdHgwGPDjtfZsNJM)) {
                        f2 = this.f3673LdHgwGPDjtfZsNJM;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 12:
                    if (!Float.isNaN(this.f3665x6428a58a)) {
                        f2 = this.f3665x6428a58a;
                    }
                    viewSpline.mo2478ixm(i, f2);
                    break;
                case 13:
                    if (!Float.isNaN(this.f3680hKqkFVOX)) {
                        f = this.f3680hKqkFVOX;
                    }
                    viewSpline.mo2478ixm(i, f);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        if (this.f3659LdHgwGPDjtfZ.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3659LdHgwGPDjtfZ.get(str2);
                            if (viewSpline instanceof ViewSpline.CustomSet) {
                                ((ViewSpline.CustomSet) viewSpline).m2911lCixm(i, constraintAttribute);
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i + GTuSOo.SkelqbtlM + constraintAttribute.m3285oBRSAaY() + viewSpline);
                            }
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                    }
                    break;
            }
        }
    }
}
