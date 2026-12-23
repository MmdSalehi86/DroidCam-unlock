package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.VelocityMatrix;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.motion.utils.ViewState;
import androidx.constraintlayout.motion.utils.ViewTimeCycle;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MotionController {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public View f3681EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f3683lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f3684RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public CurveFit[] f3685fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public float f3686EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int f3688EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public HashMap f3689VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public HashMap f3690RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public Interpolator f3691XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f3692zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int[] f3693lCixm;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f3694eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public View f3695ZsNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public double[] f3697DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public float f3698RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public float f3700Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public String[] f3701ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f3702ixm;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public CurveFit f3706YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public HashMap f3707LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public double[] f3713OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int[] f3714zyhKqkFVOX;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public KeyTrigger[] f3716jtfZsNJMlC;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Rect f3705zyhKqkFVOX = new Rect();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f3715oBRSAaY = -1;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public MotionPaths f3710jtfZsNJMlC = new MotionPaths();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public MotionPaths f3712qkFVOXoBRSAaY = new MotionPaths();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public MotionConstrainedPoint f3704puWeUzyhK = new MotionConstrainedPoint();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public MotionConstrainedPoint f3687lCixm = new MotionConstrainedPoint();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public float f3682DjtfZs = Float.NaN;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float f3699qkFVOXoB = 0.0f;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public float f3708zyhKq = 1.0f;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int f3711xm = 4;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public float[] f3696sNJMlCixm = new float[4];

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public ArrayList f3709AaYbLdHgwGPDjtfZ = new ArrayList();

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public float[] f3717hKqkFVOX = new float[1];

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public ArrayList f3703EcrQTnpuWeUz = new ArrayList();

    public MotionController(View view) {
        int i = Key.f3549jtfZsNJMlC;
        this.f3692zyhKqkFVO = i;
        this.f3683lCixm = i;
        this.f3695ZsNJMlCixm = null;
        this.f3688EcrQTnpuWeU = i;
        this.f3700Cixm = Float.NaN;
        this.f3691XoBRSAaYbLdHgw = null;
        this.f3694eUzyhK = false;
        m2976ZsNJMlCixm(view);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static Interpolator m2964EcrQTnpuWeU(Context context, int i, String str, int i2) {
        if (i == -2) {
            return AnimationUtils.loadInterpolator(context, i2);
        }
        if (i == -1) {
            final Easing easingM2434ixm = Easing.m2434ixm(str);
            return new Interpolator() { // from class: androidx.constraintlayout.motion.widget.MotionController.1
                @Override // android.animation.TimeInterpolator
                public float getInterpolation(float f) {
                    return (float) easingM2434ixm.mo2436zyhKqkFVOX(f);
                }
            };
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    public String toString() {
        return " start: x: " + this.f3710jtfZsNJMlC.f3871LdHgwGPDjtfZsNJM + " y: " + this.f3710jtfZsNJMlC.f3873jtfZsNJMlC + " end: x: " + this.f3712qkFVOXoBRSAaY.f3871LdHgwGPDjtfZsNJM + " y: " + this.f3712qkFVOXoBRSAaY.f3873jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m2965EcrQTnpuWeUzy(ArrayList arrayList) {
        this.f3703EcrQTnpuWeUz.addAll(arrayList);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m2966DjtfZs(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float fM2993qkFVOXoBRSAaY = m2993qkFVOXoBRSAaY(f, this.f3717hKqkFVOX);
        CurveFit[] curveFitArr = this.f3685fZsNJMl;
        int i = 0;
        if (curveFitArr == null) {
            MotionPaths motionPaths = this.f3712qkFVOXoBRSAaY;
            float f4 = motionPaths.f3871LdHgwGPDjtfZsNJM;
            MotionPaths motionPaths2 = this.f3710jtfZsNJMlC;
            float f5 = f4 - motionPaths2.f3871LdHgwGPDjtfZsNJM;
            float f6 = motionPaths.f3873jtfZsNJMlC - motionPaths2.f3873jtfZsNJMlC;
            float f7 = (motionPaths.f3863zyhKqkFVO - motionPaths2.f3863zyhKqkFVO) + f5;
            float f8 = (motionPaths.f3856lCixm - motionPaths2.f3856lCixm) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = fM2993qkFVOXoBRSAaY;
        curveFitArr[0].mo2419qkFVOXoBRSAaY(d, this.f3697DjtfZsNJMl);
        this.f3685fZsNJMl[0].mo2415RSAaYb(d, this.f3713OXoBRSAaYbL);
        float f9 = this.f3717hKqkFVOX[0];
        while (true) {
            dArr = this.f3697DjtfZsNJMl;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * ((double) f9);
            i++;
        }
        CurveFit curveFit = this.f3706YbLdHgwGPDjtfZsN;
        if (curveFit == null) {
            this.f3710jtfZsNJMlC.m3123AaYbLdHgwGPDjtfZ(f2, f3, fArr, this.f3714zyhKqkFVOX, dArr, this.f3713OXoBRSAaYbL);
            return;
        }
        double[] dArr2 = this.f3713OXoBRSAaYbL;
        if (dArr2.length > 0) {
            curveFit.mo2415RSAaYb(d, dArr2);
            this.f3706YbLdHgwGPDjtfZsN.mo2419qkFVOXoBRSAaY(d, this.f3697DjtfZsNJMl);
            this.f3710jtfZsNJMlC.m3123AaYbLdHgwGPDjtfZ(f2, f3, fArr, this.f3714zyhKqkFVOX, this.f3697DjtfZsNJMl, this.f3713OXoBRSAaYbL);
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public void m2967lCixm(ViewState viewState, View view, int i, int i2, int i3) {
        MotionPaths motionPaths = this.f3710jtfZsNJMlC;
        motionPaths.f3860VOXoBRSAa = 0.0f;
        motionPaths.f3861RSAaY = 0.0f;
        Rect rect = new Rect();
        if (i == 1) {
            int i4 = viewState.f3531EcrQTnpuWeUzy + viewState.f3532RSAaYb;
            rect.left = ((viewState.f3533ixm + viewState.f3535oBRSAaY) - viewState.m2913EcrQTnpuWeUzy()) / 2;
            rect.top = i2 - ((i4 + viewState.m2914zyhKqkFVOX()) / 2);
            rect.right = rect.left + viewState.m2913EcrQTnpuWeUzy();
            rect.bottom = rect.top + viewState.m2914zyhKqkFVOX();
        } else if (i == 2) {
            int i5 = viewState.f3531EcrQTnpuWeUzy + viewState.f3532RSAaYb;
            rect.left = i3 - (((viewState.f3533ixm + viewState.f3535oBRSAaY) + viewState.m2913EcrQTnpuWeUzy()) / 2);
            rect.top = (i5 - viewState.m2914zyhKqkFVOX()) / 2;
            rect.right = rect.left + viewState.m2913EcrQTnpuWeUzy();
            rect.bottom = rect.top + viewState.m2914zyhKqkFVOX();
        }
        this.f3710jtfZsNJMlC.m3116sNJMlCixm(rect.left, rect.top, rect.width(), rect.height());
        this.f3704puWeUzyhK.m2959qkFVOXoB(rect, view, i, viewState.f3534zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m2968RSAaYb(float[] fArr, int i) {
        int i2 = i;
        float f = 1.0f;
        float f2 = 1.0f / (i2 - 1);
        HashMap map = this.f3690RSAaY;
        SplineSet splineSet = map == null ? null : (SplineSet) map.get("translationX");
        HashMap map2 = this.f3690RSAaY;
        SplineSet splineSet2 = map2 == null ? null : (SplineSet) map2.get("translationY");
        HashMap map3 = this.f3707LdHgwGPDjtfZsNJM;
        ViewOscillator viewOscillator = map3 == null ? null : (ViewOscillator) map3.get("translationX");
        HashMap map4 = this.f3707LdHgwGPDjtfZsNJM;
        ViewOscillator viewOscillator2 = map4 != null ? (ViewOscillator) map4.get("translationY") : null;
        int i3 = 0;
        while (i3 < i2) {
            float fMin = i3 * f2;
            float f3 = this.f3708zyhKq;
            float f4 = 0.0f;
            if (f3 != f) {
                float f5 = this.f3699qkFVOXoB;
                if (fMin < f5) {
                    fMin = 0.0f;
                }
                if (fMin > f5 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f5) * f3, f);
                }
            }
            double dMo2436zyhKqkFVOX = fMin;
            Easing easing = this.f3710jtfZsNJMlC.f3874hKqkFVOX;
            ArrayList arrayList = this.f3709AaYbLdHgwGPDjtfZ;
            int size = arrayList.size();
            float f6 = Float.NaN;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                MotionPaths motionPaths = (MotionPaths) obj;
                float f7 = f2;
                Easing easing2 = motionPaths.f3874hKqkFVOX;
                if (easing2 != null) {
                    float f8 = motionPaths.f3860VOXoBRSAa;
                    if (f8 < fMin) {
                        f4 = f8;
                        easing = easing2;
                    } else if (Float.isNaN(f6)) {
                        f6 = motionPaths.f3860VOXoBRSAa;
                    }
                }
                f2 = f7;
            }
            float f9 = f2;
            if (easing != null) {
                if (Float.isNaN(f6)) {
                    f6 = 1.0f;
                }
                float f10 = f6 - f4;
                dMo2436zyhKqkFVOX = (((float) easing.mo2436zyhKqkFVOX((fMin - f4) / f10)) * f10) + f4;
            }
            this.f3685fZsNJMl[0].mo2415RSAaYb(dMo2436zyhKqkFVOX, this.f3713OXoBRSAaYbL);
            CurveFit curveFit = this.f3706YbLdHgwGPDjtfZsN;
            if (curveFit != null) {
                double[] dArr = this.f3713OXoBRSAaYbL;
                if (dArr.length > 0) {
                    curveFit.mo2415RSAaYb(dMo2436zyhKqkFVOX, dArr);
                }
            }
            int i5 = i3 * 2;
            this.f3710jtfZsNJMlC.m3122YbLdHgwGPDjtfZsN(dMo2436zyhKqkFVOX, this.f3714zyhKqkFVOX, this.f3713OXoBRSAaYbL, fArr, i5);
            if (viewOscillator != null) {
                fArr[i5] = fArr[i5] + viewOscillator.m2445zyhKqkFVOX(fMin);
            } else if (splineSet != null) {
                fArr[i5] = fArr[i5] + splineSet.m2479zyhKqkFVOX(fMin);
            }
            if (viewOscillator2 != null) {
                int i6 = i5 + 1;
                fArr[i6] = fArr[i6] + viewOscillator2.m2445zyhKqkFVOX(fMin);
            } else if (splineSet2 != null) {
                int i7 = i5 + 1;
                fArr[i7] = fArr[i7] + splineSet2.m2479zyhKqkFVOX(fMin);
            }
            i3++;
            i2 = i;
            f2 = f9;
            f = 1.0f;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public float m2969fZsNJMl() {
        return this.f3698RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m2970lCixm(double d, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f3685fZsNJMl[0].mo2415RSAaYb(d, dArr);
        this.f3685fZsNJMl[0].mo2419qkFVOXoBRSAaY(d, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f3710jtfZsNJMlC.m3110DjtfZs(d, this.f3714zyhKqkFVOX, dArr, fArr, dArr2, fArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m2971EcrQTnpuWeU(int i, int i2, float f, long j) {
        ArrayList arrayList;
        int i3;
        String[] strArr;
        int i4;
        ConstraintAttribute constraintAttribute;
        ViewTimeCycle viewTimeCycleM2915puWeUzyhK;
        ConstraintAttribute constraintAttribute2;
        Integer num;
        int i5;
        ViewSpline viewSplineM2909qkFVOXoBRSAaY;
        ConstraintAttribute constraintAttribute3;
        new HashSet();
        HashSet<String> hashSet = new HashSet();
        HashSet<String> hashSet2 = new HashSet();
        HashSet<String> hashSet3 = new HashSet();
        HashMap map = new HashMap();
        int i6 = this.f3692zyhKqkFVO;
        if (i6 != Key.f3549jtfZsNJMlC) {
            this.f3710jtfZsNJMlC.f3868Cixm = i6;
        }
        this.f3704puWeUzyhK.m2961YbLdHgwGPDjtfZsN(this.f3687lCixm, hashSet2);
        ArrayList arrayList2 = this.f3703EcrQTnpuWeUz;
        int i7 = 0;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i8 = 0;
            arrayList = null;
            while (i8 < size) {
                Object obj = arrayList2.get(i8);
                i8++;
                Key key = (Key) obj;
                if (key instanceof KeyPosition) {
                    KeyPosition keyPosition = (KeyPosition) key;
                    m2977sNJMlCixm(new MotionPaths(i, i2, keyPosition, this.f3710jtfZsNJMlC, this.f3712qkFVOXoBRSAaY));
                    int i9 = keyPosition.f3609qkFVOXoBRSAaY;
                    if (i9 != Key.f3549jtfZsNJMlC) {
                        this.f3715oBRSAaY = i9;
                    }
                } else if (key instanceof KeyCycle) {
                    key.mo2930RSAaYb(hashSet3);
                } else if (key instanceof KeyTimeCycle) {
                    key.mo2930RSAaYb(hashSet);
                } else if (key instanceof KeyTrigger) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((KeyTrigger) key);
                } else {
                    key.mo2938qkFVOXoBRSAaY(map);
                    key.mo2930RSAaYb(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.f3716jtfZsNJMlC = (KeyTrigger[]) arrayList.toArray(new KeyTrigger[0]);
        }
        int i10 = 1;
        if (hashSet2.isEmpty()) {
            i3 = 1;
        } else {
            this.f3690RSAaY = new HashMap();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[i10];
                    ArrayList arrayList3 = this.f3703EcrQTnpuWeUz;
                    int size2 = arrayList3.size();
                    int i11 = i7;
                    while (i11 < size2) {
                        Object obj2 = arrayList3.get(i11);
                        i11++;
                        int i12 = i10;
                        Key key2 = (Key) obj2;
                        HashMap map2 = key2.f3554oBRSAaY;
                        if (map2 != null && (constraintAttribute3 = (ConstraintAttribute) map2.get(str2)) != null) {
                            sparseArray.append(key2.f3553zyhKqkFVOX, constraintAttribute3);
                        }
                        i10 = i12;
                    }
                    i5 = i10;
                    viewSplineM2909qkFVOXoBRSAaY = ViewSpline.m2908jtfZsNJMlC(str, sparseArray);
                } else {
                    i5 = i10;
                    viewSplineM2909qkFVOXoBRSAaY = ViewSpline.m2909qkFVOXoBRSAaY(str);
                }
                if (viewSplineM2909qkFVOXoBRSAaY != null) {
                    viewSplineM2909qkFVOXoBRSAaY.m2477RSAaYb(str);
                    this.f3690RSAaY.put(str, viewSplineM2909qkFVOXoBRSAaY);
                }
                i10 = i5;
                i7 = 0;
            }
            i3 = i10;
            ArrayList arrayList4 = this.f3703EcrQTnpuWeUz;
            if (arrayList4 != null) {
                int size3 = arrayList4.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj3 = arrayList4.get(i13);
                    i13++;
                    Key key3 = (Key) obj3;
                    if (key3 instanceof KeyAttributes) {
                        key3.mo2935zyhKqkFVOX(this.f3690RSAaY);
                    }
                }
            }
            this.f3704puWeUzyhK.m2955RSAaYb(this.f3690RSAaY, 0);
            this.f3687lCixm.m2955RSAaYb(this.f3690RSAaY, 100);
            for (String str3 : this.f3690RSAaY.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = (Integer) map.get(str3)) == null) ? 0 : num.intValue();
                SplineSet splineSet = (SplineSet) this.f3690RSAaY.get(str3);
                if (splineSet != null) {
                    splineSet.mo2480oBRSAaY(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f3689VOXoBRSAa == null) {
                this.f3689VOXoBRSAa = new HashMap();
            }
            for (String str4 : hashSet) {
                if (!this.f3689VOXoBRSAa.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[i3];
                        ArrayList arrayList5 = this.f3703EcrQTnpuWeUz;
                        int size4 = arrayList5.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj4 = arrayList5.get(i14);
                            i14++;
                            Key key4 = (Key) obj4;
                            HashMap map3 = key4.f3554oBRSAaY;
                            if (map3 != null && (constraintAttribute2 = (ConstraintAttribute) map3.get(str5)) != null) {
                                sparseArray2.append(key4.f3553zyhKqkFVOX, constraintAttribute2);
                            }
                        }
                        viewTimeCycleM2915puWeUzyhK = ViewTimeCycle.m2916qkFVOXoBRSAaY(str4, sparseArray2);
                    } else {
                        viewTimeCycleM2915puWeUzyhK = ViewTimeCycle.m2915puWeUzyhK(str4, j);
                    }
                    if (viewTimeCycleM2915puWeUzyhK != null) {
                        viewTimeCycleM2915puWeUzyhK.m2494RSAaYb(str4);
                        this.f3689VOXoBRSAa.put(str4, viewTimeCycleM2915puWeUzyhK);
                    }
                }
            }
            ArrayList arrayList6 = this.f3703EcrQTnpuWeUz;
            if (arrayList6 != null) {
                int size5 = arrayList6.size();
                int i15 = 0;
                while (i15 < size5) {
                    Object obj5 = arrayList6.get(i15);
                    i15++;
                    Key key5 = (Key) obj5;
                    if (key5 instanceof KeyTimeCycle) {
                        ((KeyTimeCycle) key5).m2949DjtfZs(this.f3689VOXoBRSAa);
                    }
                }
            }
            for (String str6 : this.f3689VOXoBRSAa.keySet()) {
                ((ViewTimeCycle) this.f3689VOXoBRSAa.get(str6)).mo2497oBRSAaY(map.containsKey(str6) ? ((Integer) map.get(str6)).intValue() : 0);
            }
        }
        int size6 = this.f3709AaYbLdHgwGPDjtfZ.size();
        int i16 = size6 + 2;
        MotionPaths[] motionPathsArr = new MotionPaths[i16];
        motionPathsArr[0] = this.f3710jtfZsNJMlC;
        motionPathsArr[size6 + 1] = this.f3712qkFVOXoBRSAaY;
        if (this.f3709AaYbLdHgwGPDjtfZ.size() > 0 && this.f3715oBRSAaY == -1) {
            this.f3715oBRSAaY = 0;
        }
        ArrayList arrayList7 = this.f3709AaYbLdHgwGPDjtfZ;
        int size7 = arrayList7.size();
        int i17 = i3;
        int i18 = 0;
        while (i18 < size7) {
            Object obj6 = arrayList7.get(i18);
            i18++;
            motionPathsArr[i17] = (MotionPaths) obj6;
            i17++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f3712qkFVOXoBRSAaY.f3870YbLdHgw.keySet()) {
            if (this.f3710jtfZsNJMlC.f3870YbLdHgw.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f3701ixm = strArr2;
        this.f3693lCixm = new int[strArr2.length];
        int i19 = 0;
        while (true) {
            strArr = this.f3701ixm;
            if (i19 >= strArr.length) {
                break;
            }
            String str8 = strArr[i19];
            this.f3693lCixm[i19] = 0;
            for (int i20 = 0; i20 < i16; i20++) {
                if (motionPathsArr[i20].f3870YbLdHgw.containsKey(str8) && (constraintAttribute = (ConstraintAttribute) motionPathsArr[i20].f3870YbLdHgw.get(str8)) != null) {
                    int[] iArr = this.f3693lCixm;
                    iArr[i19] = iArr[i19] + constraintAttribute.m3280puWeUzyhK();
                    break;
                }
            }
            i19++;
        }
        boolean z = motionPathsArr[0].f3868Cixm != Key.f3549jtfZsNJMlC ? i3 : 0;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i21 = i3; i21 < i16; i21++) {
            motionPathsArr[i21].m3114lCixm(motionPathsArr[i21 - 1], zArr, this.f3701ixm, z);
        }
        int i22 = 0;
        for (int i23 = i3; i23 < length; i23++) {
            if (zArr[i23]) {
                i22++;
            }
        }
        this.f3714zyhKqkFVOX = new int[i22];
        int i24 = 2;
        int iMax = Math.max(2, i22);
        this.f3713OXoBRSAaYbL = new double[iMax];
        this.f3697DjtfZsNJMl = new double[iMax];
        int i25 = 0;
        for (int i26 = i3; i26 < length; i26++) {
            if (zArr[i26]) {
                this.f3714zyhKqkFVOX[i25] = i26;
                i25++;
            }
        }
        int[] iArr2 = new int[2];
        iArr2[i3] = this.f3714zyhKqkFVOX.length;
        iArr2[0] = i16;
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
        double[] dArr2 = new double[i16];
        for (int i27 = 0; i27 < i16; i27++) {
            motionPathsArr[i27].m3112fZsNJMl(dArr[i27], this.f3714zyhKqkFVOX);
            dArr2[i27] = motionPathsArr[i27].f3860VOXoBRSAa;
        }
        int i28 = 0;
        while (true) {
            int[] iArr3 = this.f3714zyhKqkFVOX;
            if (i28 >= iArr3.length) {
                break;
            }
            if (iArr3[i28] < MotionPaths.f3855zyhKq.length) {
                String str9 = MotionPaths.f3855zyhKq[this.f3714zyhKqkFVOX[i28]] + " [";
                for (int i29 = 0; i29 < i16; i29++) {
                    str9 = str9 + dArr[i29][i28];
                }
            }
            i28++;
        }
        this.f3685fZsNJMl = new CurveFit[this.f3701ixm.length + 1];
        int i30 = 0;
        while (true) {
            String[] strArr3 = this.f3701ixm;
            if (i30 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i30];
            int i31 = 0;
            int i32 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i31 < i16) {
                if (motionPathsArr[i31].m3125OXoBRSAaYbL(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i16];
                        int[] iArr4 = new int[i24];
                        iArr4[i3] = motionPathsArr[i31].m3113EcrQTnpuWeU(str10);
                        i4 = 0;
                        iArr4[0] = i16;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) cls, iArr4);
                    } else {
                        i4 = 0;
                    }
                    MotionPaths motionPaths = motionPathsArr[i31];
                    dArr3[i32] = motionPaths.f3860VOXoBRSAa;
                    motionPaths.m3118qkFVOXoB(str10, dArr4[i32], i4);
                    i32++;
                }
                i31++;
                i30 = i30;
                i24 = 2;
            }
            int i33 = i30 + 1;
            this.f3685fZsNJMl[i33] = CurveFit.m2433zyhKqkFVOX(this.f3715oBRSAaY, Arrays.copyOf(dArr3, i32), (double[][]) Arrays.copyOf(dArr4, i32));
            i30 = i33;
            i24 = 2;
        }
        int i34 = 0;
        this.f3685fZsNJMl[0] = CurveFit.m2433zyhKqkFVOX(this.f3715oBRSAaY, dArr2, dArr);
        if (motionPathsArr[0].f3868Cixm != Key.f3549jtfZsNJMlC) {
            int[] iArr5 = new int[i16];
            double[] dArr5 = new double[i16];
            int[] iArr6 = new int[2];
            iArr6[i3] = 2;
            iArr6[0] = i16;
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) cls, iArr6);
            for (int i35 = 0; i35 < i16; i35++) {
                MotionPaths motionPaths2 = motionPathsArr[i35];
                iArr5[i35] = motionPaths2.f3868Cixm;
                dArr5[i35] = motionPaths2.f3860VOXoBRSAa;
                double[] dArr7 = dArr6[i35];
                dArr7[0] = motionPaths2.f3871LdHgwGPDjtfZsNJM;
                dArr7[i3] = motionPaths2.f3873jtfZsNJMlC;
            }
            i34 = 0;
            this.f3706YbLdHgwGPDjtfZsN = CurveFit.m2432EcrQTnpuWeUzy(iArr5, dArr5, dArr6);
        }
        this.f3707LdHgwGPDjtfZsNJM = new HashMap();
        if (this.f3703EcrQTnpuWeUz != null) {
            float fM2978DjtfZsNJMl = Float.NaN;
            for (String str11 : hashSet3) {
                ViewOscillator viewOscillatorM2905lCixm = ViewOscillator.m2905lCixm(str11);
                if (viewOscillatorM2905lCixm != null) {
                    if (viewOscillatorM2905lCixm.m2444puWeUzyhK() && Float.isNaN(fM2978DjtfZsNJMl)) {
                        fM2978DjtfZsNJMl = m2978DjtfZsNJMl();
                    }
                    viewOscillatorM2905lCixm.m2446jtfZsNJMlC(str11);
                    this.f3707LdHgwGPDjtfZsNJM.put(str11, viewOscillatorM2905lCixm);
                }
            }
            ArrayList arrayList8 = this.f3703EcrQTnpuWeUz;
            int size8 = arrayList8.size();
            int i36 = i34;
            while (i36 < size8) {
                Object obj7 = arrayList8.get(i36);
                i36++;
                Key key6 = (Key) obj7;
                if (key6 instanceof KeyCycle) {
                    ((KeyCycle) key6).m2941DjtfZs(this.f3707LdHgwGPDjtfZsNJM);
                }
            }
            Iterator it = this.f3707LdHgwGPDjtfZsNJM.values().iterator();
            while (it.hasNext()) {
                ((ViewOscillator) it.next()).m2447qkFVOXoBRSAaY(fM2978DjtfZsNJMl);
            }
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m2972VOXoBRSAa(View view) {
        MotionPaths motionPaths = this.f3710jtfZsNJMlC;
        motionPaths.f3860VOXoBRSAa = 0.0f;
        motionPaths.f3861RSAaY = 0.0f;
        this.f3694eUzyhK = true;
        motionPaths.m3116sNJMlCixm(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f3712qkFVOXoBRSAaY.m3116sNJMlCixm(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f3704puWeUzyhK.m2962zyhKqkFVOX(view);
        this.f3687lCixm.m2962zyhKqkFVOX(view);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m2973RSAaY(Rect rect, ConstraintSet constraintSet, int i, int i2) {
        MotionController motionController;
        int i3 = constraintSet.f4285ixm;
        if (i3 != 0) {
            motionController = this;
            motionController.m2984EcrQTnpuWeUz(rect, this.f3705zyhKqkFVOX, i3, i, i2);
            rect = motionController.f3705zyhKqkFVOX;
        } else {
            motionController = this;
        }
        MotionPaths motionPaths = motionController.f3712qkFVOXoBRSAaY;
        motionPaths.f3860VOXoBRSAa = 1.0f;
        motionPaths.f3861RSAaY = 1.0f;
        m2998hKqkFVOX(motionPaths);
        motionController.f3712qkFVOXoBRSAaY.m3116sNJMlCixm(rect.left, rect.top, rect.width(), rect.height());
        motionController.f3712qkFVOXoBRSAaY.m3111RSAaYb(constraintSet.m3354sNJMlCixm(motionController.f3702ixm));
        motionController.f3687lCixm.m2957EcrQTnpuWeU(rect, constraintSet, i3, motionController.f3702ixm);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m2974zyhKqkFVO(Rect rect, ConstraintSet constraintSet, int i, int i2) {
        MotionController motionController;
        Rect rect2;
        int i3 = constraintSet.f4285ixm;
        if (i3 != 0) {
            motionController = this;
            rect2 = rect;
            motionController.m2984EcrQTnpuWeUz(rect2, this.f3705zyhKqkFVOX, i3, i, i2);
        } else {
            motionController = this;
            rect2 = rect;
        }
        MotionPaths motionPaths = motionController.f3710jtfZsNJMlC;
        motionPaths.f3860VOXoBRSAa = 0.0f;
        motionPaths.f3861RSAaY = 0.0f;
        m2998hKqkFVOX(motionPaths);
        motionController.f3710jtfZsNJMlC.m3116sNJMlCixm(rect2.left, rect2.top, rect2.width(), rect2.height());
        ConstraintSet.Constraint constraintM3354sNJMlCixm = constraintSet.m3354sNJMlCixm(motionController.f3702ixm);
        motionController.f3710jtfZsNJMlC.m3111RSAaYb(constraintM3354sNJMlCixm);
        motionController.f3682DjtfZs = constraintM3354sNJMlCixm.f4290RSAaYb.f4391qkFVOXoBRSAaY;
        motionController.f3704puWeUzyhK.m2957EcrQTnpuWeU(rect2, constraintSet, i3, motionController.f3702ixm);
        motionController.f3683lCixm = constraintM3354sNJMlCixm.f4294jtfZsNJMlC.f4403lCixm;
        ConstraintSet.Motion motion = constraintM3354sNJMlCixm.f4290RSAaYb;
        motionController.f3688EcrQTnpuWeU = motion.f4388YbLdHgwGPDjtfZsN;
        motionController.f3700Cixm = motion.f4382fZsNJMl;
        Context context = motionController.f3681EcrQTnpuWeUzy.getContext();
        ConstraintSet.Motion motion2 = constraintM3354sNJMlCixm.f4290RSAaYb;
        motionController.f3691XoBRSAaYbLdHgw = m2964EcrQTnpuWeU(context, motion2.f4384qkFVOXoB, motion2.f4380DjtfZs, motion2.f4389zyhKq);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public float m2975lCixm() {
        return this.f3710jtfZsNJMlC.f3873jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m2976ZsNJMlCixm(View view) {
        this.f3681EcrQTnpuWeUzy = view;
        this.f3702ixm = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f3684RSAaYb = ((ConstraintLayout.LayoutParams) layoutParams).m3320zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m2977sNJMlCixm(MotionPaths motionPaths) {
        int iBinarySearch = Collections.binarySearch(this.f3709AaYbLdHgwGPDjtfZ, motionPaths);
        if (iBinarySearch == 0) {
            Log.e("MotionController", " KeyPath position \"" + motionPaths.f3861RSAaY + "\" outside of range");
        }
        this.f3709AaYbLdHgwGPDjtfZ.add((-iBinarySearch) - 1, motionPaths);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final float m2978DjtfZsNJMl() {
        float[] fArr = new float[2];
        float f = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        int i = 0;
        float fHypot = 0.0f;
        while (i < 100) {
            float f2 = i * f;
            double dMo2436zyhKqkFVOX = f2;
            Easing easing = this.f3710jtfZsNJMlC.f3874hKqkFVOX;
            ArrayList arrayList = this.f3709AaYbLdHgwGPDjtfZ;
            int size = arrayList.size();
            float f3 = Float.NaN;
            int i2 = 0;
            float f4 = 0.0f;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                float f5 = f;
                MotionPaths motionPaths = (MotionPaths) obj;
                int i3 = i;
                Easing easing2 = motionPaths.f3874hKqkFVOX;
                if (easing2 != null) {
                    float f6 = motionPaths.f3860VOXoBRSAa;
                    if (f6 < f2) {
                        f4 = f6;
                        easing = easing2;
                    } else if (Float.isNaN(f3)) {
                        f3 = motionPaths.f3860VOXoBRSAa;
                    }
                }
                i = i3;
                f = f5;
            }
            float f7 = f;
            int i4 = i;
            if (easing != null) {
                if (Float.isNaN(f3)) {
                    f3 = 1.0f;
                }
                float f8 = f3 - f4;
                dMo2436zyhKqkFVOX = (((float) easing.mo2436zyhKqkFVOX((f2 - f4) / f8)) * f8) + f4;
            }
            this.f3685fZsNJMl[0].mo2415RSAaYb(dMo2436zyhKqkFVOX, this.f3713OXoBRSAaYbL);
            float f9 = fHypot;
            this.f3710jtfZsNJMlC.m3122YbLdHgwGPDjtfZsN(dMo2436zyhKqkFVOX, this.f3714zyhKqkFVOX, this.f3713OXoBRSAaYbL, fArr, 0);
            fHypot = i4 > 0 ? (float) (((double) f9) + Math.hypot(d2 - ((double) fArr[1]), d - ((double) fArr[0]))) : f9;
            d = fArr[0];
            d2 = fArr[1];
            i = i4 + 1;
            f = f7;
        }
        return fHypot;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public float m2979RSAaYbLdHgwGP() {
        return this.f3712qkFVOXoBRSAaY.f3873jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m2980qkFVOXoB() {
        int iMax = this.f3710jtfZsNJMlC.f3869EcrQTnpuWeUz;
        ArrayList arrayList = this.f3709AaYbLdHgwGPDjtfZ;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            iMax = Math.max(iMax, ((MotionPaths) obj).f3869EcrQTnpuWeUz);
        }
        return Math.max(iMax, this.f3712qkFVOXoBRSAaY.f3869EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m2981Cixm(MotionController motionController) {
        this.f3710jtfZsNJMlC.m3120EcrQTnpuWeUz(motionController, motionController.f3710jtfZsNJMlC);
        this.f3712qkFVOXoBRSAaY.m3120EcrQTnpuWeUz(motionController, motionController.f3712qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public float m2982ixm() {
        return this.f3710jtfZsNJMlC.f3871LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m2983ixm(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrMo2417puWeUzyhK = this.f3685fZsNJMl[0].mo2417puWeUzyhK();
        if (iArr != null) {
            ArrayList arrayList = this.f3709AaYbLdHgwGPDjtfZ;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                iArr[i] = ((MotionPaths) obj).f3858OXoBRS;
                i++;
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < dArrMo2417puWeUzyhK.length; i4++) {
            this.f3685fZsNJMl[0].mo2415RSAaYb(dArrMo2417puWeUzyhK[i4], this.f3713OXoBRSAaYbL);
            this.f3710jtfZsNJMlC.m3122YbLdHgwGPDjtfZsN(dArrMo2417puWeUzyhK[i4], this.f3714zyhKqkFVOX, this.f3713OXoBRSAaYbL, fArr, i3);
            i3 += 2;
        }
        return i3 / 2;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m2984EcrQTnpuWeUz(Rect rect, Rect rect2, int i, int i2, int i3) {
        if (i == 1) {
            int i4 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i3 - ((i4 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i == 2) {
            int i5 = rect.left + rect.right;
            rect2.left = i2 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i5 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i == 3) {
            int i6 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i6 / 2);
            rect2.top = i3 - ((i6 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i != 4) {
            return;
        }
        int i7 = rect.left + rect.right;
        rect2.left = i2 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i7 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int m2985puWeUzyhK() {
        return this.f3710jtfZsNJMlC.f3862XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m2986zyhKqkFVOX(Key key) {
        this.f3703EcrQTnpuWeUz.add(key);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public float m2987YbLdHgwGPDjtfZsN() {
        return this.f3686EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m2988LdHgwGPDjtfZsNJM(int i) {
        this.f3692zyhKqkFVO = i;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public float m2989zyhKq() {
        return this.f3712qkFVOXoBRSAaY.f3871LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean m2990AaYbLdHgwGPDjtfZ(View view, float f, long j, KeyCache keyCache) {
        ViewTimeCycle.PathRotate pathRotate;
        boolean zM2920fZsNJMl;
        View view2;
        View view3;
        float f2;
        View view4 = view;
        float fM2993qkFVOXoBRSAaY = m2993qkFVOXoBRSAaY(f, null);
        int i = this.f3688EcrQTnpuWeU;
        if (i != Key.f3549jtfZsNJMlC) {
            float f3 = 1.0f / i;
            float fFloor = ((float) Math.floor(fM2993qkFVOXoBRSAaY / f3)) * f3;
            float f4 = (fM2993qkFVOXoBRSAaY % f3) / f3;
            if (!Float.isNaN(this.f3700Cixm)) {
                f4 = (f4 + this.f3700Cixm) % 1.0f;
            }
            Interpolator interpolator = this.f3691XoBRSAaYbLdHgw;
            fM2993qkFVOXoBRSAaY = ((interpolator != null ? interpolator.getInterpolation(f4) : ((double) f4) > 0.5d ? 1.0f : 0.0f) * f3) + fFloor;
        }
        HashMap map = this.f3690RSAaY;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((ViewSpline) it.next()).mo2910puWeUzyhK(view4, fM2993qkFVOXoBRSAaY);
            }
        }
        HashMap map2 = this.f3689VOXoBRSAa;
        if (map2 != null) {
            pathRotate = null;
            boolean zMo2917lCixm = false;
            for (ViewTimeCycle viewTimeCycle : map2.values()) {
                if (viewTimeCycle instanceof ViewTimeCycle.PathRotate) {
                    pathRotate = (ViewTimeCycle.PathRotate) viewTimeCycle;
                } else {
                    zMo2917lCixm |= viewTimeCycle.mo2917lCixm(view4, fM2993qkFVOXoBRSAaY, j, keyCache);
                    view4 = view;
                }
            }
            zM2920fZsNJMl = zMo2917lCixm;
        } else {
            pathRotate = null;
            zM2920fZsNJMl = false;
        }
        CurveFit[] curveFitArr = this.f3685fZsNJMl;
        if (curveFitArr != null) {
            double d = fM2993qkFVOXoBRSAaY;
            curveFitArr[0].mo2415RSAaYb(d, this.f3713OXoBRSAaYbL);
            this.f3685fZsNJMl[0].mo2419qkFVOXoBRSAaY(d, this.f3697DjtfZsNJMl);
            CurveFit curveFit = this.f3706YbLdHgwGPDjtfZsN;
            if (curveFit != null) {
                double[] dArr = this.f3713OXoBRSAaYbL;
                if (dArr.length > 0) {
                    curveFit.mo2415RSAaYb(d, dArr);
                    this.f3706YbLdHgwGPDjtfZsN.mo2419qkFVOXoBRSAaY(d, this.f3697DjtfZsNJMl);
                }
            }
            if (this.f3694eUzyhK) {
                view3 = view;
            } else {
                float f5 = fM2993qkFVOXoBRSAaY;
                this.f3710jtfZsNJMlC.m3128hKqkFVOX(f5, view, this.f3714zyhKqkFVOX, this.f3713OXoBRSAaYbL, this.f3697DjtfZsNJMl, null);
                fM2993qkFVOXoBRSAaY = f5;
                view3 = view;
            }
            if (this.f3683lCixm != Key.f3549jtfZsNJMlC) {
                if (this.f3695ZsNJMlCixm == null) {
                    this.f3695ZsNJMlCixm = ((View) view3.getParent()).findViewById(this.f3683lCixm);
                }
                View view5 = this.f3695ZsNJMlCixm;
                if (view5 != null) {
                    float top = (view5.getTop() + this.f3695ZsNJMlCixm.getBottom()) / 2.0f;
                    float left = (this.f3695ZsNJMlCixm.getLeft() + this.f3695ZsNJMlCixm.getRight()) / 2.0f;
                    if (view3.getRight() - view3.getLeft() > 0 && view3.getBottom() - view3.getTop() > 0) {
                        float left2 = left - view3.getLeft();
                        float top2 = top - view3.getTop();
                        view3.setPivotX(left2);
                        view3.setPivotY(top2);
                    }
                }
            }
            HashMap map3 = this.f3690RSAaY;
            if (map3 != null) {
                for (SplineSet splineSet : map3.values()) {
                    if (splineSet instanceof ViewSpline.PathRotate) {
                        double[] dArr2 = this.f3697DjtfZsNJMl;
                        if (dArr2.length > 1) {
                            ((ViewSpline.PathRotate) splineSet).m2912lCixm(view3, fM2993qkFVOXoBRSAaY, dArr2[0], dArr2[1]);
                        }
                    }
                    view3 = view;
                }
            }
            if (pathRotate != null) {
                double[] dArr3 = this.f3697DjtfZsNJMl;
                view2 = view;
                f2 = 0.0f;
                float f6 = fM2993qkFVOXoBRSAaY;
                fM2993qkFVOXoBRSAaY = f6;
                zM2920fZsNJMl |= pathRotate.m2920fZsNJMl(view2, keyCache, f6, j, dArr3[0], dArr3[1]);
            } else {
                view2 = view;
                f2 = 0.0f;
            }
            int i2 = 1;
            while (true) {
                CurveFit[] curveFitArr2 = this.f3685fZsNJMl;
                if (i2 >= curveFitArr2.length) {
                    break;
                }
                curveFitArr2[i2].mo2420oBRSAaY(d, this.f3696sNJMlCixm);
                ((ConstraintAttribute) this.f3710jtfZsNJMlC.f3870YbLdHgw.get(this.f3701ixm[i2 - 1])).m3282YbLdHgwGPDjtfZsN(view2, this.f3696sNJMlCixm);
                i2++;
            }
            MotionConstrainedPoint motionConstrainedPoint = this.f3704puWeUzyhK;
            if (motionConstrainedPoint.f3670EcrQTnpuWeUz == 0) {
                if (fM2993qkFVOXoBRSAaY <= f2) {
                    view2.setVisibility(motionConstrainedPoint.f3658VOXoBRSAa);
                } else if (fM2993qkFVOXoBRSAaY >= 1065353216) {
                    view2.setVisibility(this.f3687lCixm.f3658VOXoBRSAa);
                } else if (this.f3687lCixm.f3658VOXoBRSAa != motionConstrainedPoint.f3658VOXoBRSAa) {
                    view2.setVisibility(0);
                }
            }
            if (this.f3716jtfZsNJMlC != null) {
                int i3 = 0;
                while (true) {
                    KeyTrigger[] keyTriggerArr = this.f3716jtfZsNJMlC;
                    if (i3 >= keyTriggerArr.length) {
                        break;
                    }
                    keyTriggerArr[i3].m2950DjtfZs(fM2993qkFVOXoBRSAaY, view2);
                    i3++;
                }
            }
        } else {
            view2 = view;
            MotionPaths motionPaths = this.f3710jtfZsNJMlC;
            float f7 = motionPaths.f3871LdHgwGPDjtfZsNJM;
            MotionPaths motionPaths2 = this.f3712qkFVOXoBRSAaY;
            float f8 = f7 + ((motionPaths2.f3871LdHgwGPDjtfZsNJM - f7) * fM2993qkFVOXoBRSAaY);
            float f9 = motionPaths.f3873jtfZsNJMlC;
            float f10 = f9 + ((motionPaths2.f3873jtfZsNJMlC - f9) * fM2993qkFVOXoBRSAaY);
            float f11 = motionPaths.f3863zyhKqkFVO;
            float f12 = motionPaths2.f3863zyhKqkFVO;
            float f13 = motionPaths.f3856lCixm;
            float f14 = motionPaths2.f3856lCixm;
            float f15 = f8 + 0.5f;
            int i4 = (int) f15;
            float f16 = f10 + 0.5f;
            int i5 = (int) f16;
            int i6 = (int) (f15 + ((f12 - f11) * fM2993qkFVOXoBRSAaY) + f11);
            int i7 = (int) (f16 + ((f14 - f13) * fM2993qkFVOXoBRSAaY) + f13);
            int i8 = i6 - i4;
            int i9 = i7 - i5;
            if (f12 != f11 || f14 != f13) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
            }
            view2.layout(i4, i5, i6, i7);
        }
        HashMap map4 = this.f3707LdHgwGPDjtfZsNJM;
        if (map4 != null) {
            for (ViewOscillator viewOscillator : map4.values()) {
                if (viewOscillator instanceof ViewOscillator.PathRotateSet) {
                    double[] dArr4 = this.f3697DjtfZsNJMl;
                    ((ViewOscillator.PathRotateSet) viewOscillator).m2907YbLdHgwGPDjtfZsN(view2, fM2993qkFVOXoBRSAaY, dArr4[0], dArr4[1]);
                } else {
                    viewOscillator.mo2906fZsNJMl(view2, fM2993qkFVOXoBRSAaY);
                }
            }
        }
        return zM2920fZsNJMl;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m2991jtfZsNJMlC(boolean z) {
        if (!"button".equals(Debug.m2922RSAaYb(this.f3681EcrQTnpuWeUzy)) || this.f3716jtfZsNJMlC == null) {
            return;
        }
        int i = 0;
        while (true) {
            KeyTrigger[] keyTriggerArr = this.f3716jtfZsNJMlC;
            if (i >= keyTriggerArr.length) {
                return;
            }
            keyTriggerArr[i].m2950DjtfZs(z ? -100.0f : 100.0f, this.f3681EcrQTnpuWeUzy);
            i++;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public View m2992xm() {
        return this.f3681EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final float m2993qkFVOXoBRSAaY(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.f3708zyhKq;
            if (f3 != 1.0d) {
                float f4 = this.f3699qkFVOXoB;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        Easing easing = this.f3710jtfZsNJMlC.f3874hKqkFVOX;
        ArrayList arrayList = this.f3709AaYbLdHgwGPDjtfZ;
        int size = arrayList.size();
        float f5 = Float.NaN;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            MotionPaths motionPaths = (MotionPaths) obj;
            Easing easing2 = motionPaths.f3874hKqkFVOX;
            if (easing2 != null) {
                float f6 = motionPaths.f3860VOXoBRSAa;
                if (f6 < f) {
                    easing = easing2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = motionPaths.f3860VOXoBRSAa;
                }
            }
        }
        if (easing != null) {
            float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
            double d = (f - f2) / f7;
            f = (((float) easing.mo2436zyhKqkFVOX(d)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) easing.mo2435EcrQTnpuWeUzy(d);
            }
        }
        return f;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m2994OXoBRSAaYbL(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float fM2993qkFVOXoBRSAaY = m2993qkFVOXoBRSAaY(f, this.f3717hKqkFVOX);
        HashMap map = this.f3690RSAaY;
        SplineSet splineSet = map == null ? null : (SplineSet) map.get("translationX");
        HashMap map2 = this.f3690RSAaY;
        SplineSet splineSet2 = map2 == null ? null : (SplineSet) map2.get("translationY");
        HashMap map3 = this.f3690RSAaY;
        SplineSet splineSet3 = map3 == null ? null : (SplineSet) map3.get("rotation");
        HashMap map4 = this.f3690RSAaY;
        SplineSet splineSet4 = map4 == null ? null : (SplineSet) map4.get("scaleX");
        HashMap map5 = this.f3690RSAaY;
        SplineSet splineSet5 = map5 == null ? null : (SplineSet) map5.get("scaleY");
        HashMap map6 = this.f3707LdHgwGPDjtfZsNJM;
        ViewOscillator viewOscillator = map6 == null ? null : (ViewOscillator) map6.get("translationX");
        HashMap map7 = this.f3707LdHgwGPDjtfZsNJM;
        ViewOscillator viewOscillator2 = map7 == null ? null : (ViewOscillator) map7.get("translationY");
        HashMap map8 = this.f3707LdHgwGPDjtfZsNJM;
        ViewOscillator viewOscillator3 = map8 == null ? null : (ViewOscillator) map8.get("rotation");
        HashMap map9 = this.f3707LdHgwGPDjtfZsNJM;
        ViewOscillator viewOscillator4 = map9 == null ? null : (ViewOscillator) map9.get("scaleX");
        HashMap map10 = this.f3707LdHgwGPDjtfZsNJM;
        ViewOscillator viewOscillator5 = map10 != null ? (ViewOscillator) map10.get("scaleY") : null;
        VelocityMatrix velocityMatrix = new VelocityMatrix();
        velocityMatrix.m2501EcrQTnpuWeUzy();
        velocityMatrix.m2502RSAaYb(splineSet3, fM2993qkFVOXoBRSAaY);
        velocityMatrix.m2504puWeUzyhK(splineSet, splineSet2, fM2993qkFVOXoBRSAaY);
        velocityMatrix.m2506jtfZsNJMlC(splineSet4, splineSet5, fM2993qkFVOXoBRSAaY);
        velocityMatrix.m2503ixm(viewOscillator3, fM2993qkFVOXoBRSAaY);
        velocityMatrix.m2507qkFVOXoBRSAaY(viewOscillator, viewOscillator2, fM2993qkFVOXoBRSAaY);
        velocityMatrix.m2508oBRSAaY(viewOscillator4, viewOscillator5, fM2993qkFVOXoBRSAaY);
        CurveFit curveFit = this.f3706YbLdHgwGPDjtfZsN;
        if (curveFit != null) {
            double[] dArr = this.f3713OXoBRSAaYbL;
            if (dArr.length > 0) {
                double d = fM2993qkFVOXoBRSAaY;
                curveFit.mo2415RSAaYb(d, dArr);
                this.f3706YbLdHgwGPDjtfZsN.mo2419qkFVOXoBRSAaY(d, this.f3697DjtfZsNJMl);
                this.f3710jtfZsNJMlC.m3123AaYbLdHgwGPDjtfZ(f2, f3, fArr, this.f3714zyhKqkFVOX, this.f3697DjtfZsNJMl, this.f3713OXoBRSAaYbL);
            }
            velocityMatrix.m2505zyhKqkFVOX(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.f3685fZsNJMl == null) {
            MotionPaths motionPaths = this.f3712qkFVOXoBRSAaY;
            float f4 = motionPaths.f3871LdHgwGPDjtfZsNJM;
            MotionPaths motionPaths2 = this.f3710jtfZsNJMlC;
            float f5 = f4 - motionPaths2.f3871LdHgwGPDjtfZsNJM;
            float f6 = motionPaths.f3873jtfZsNJMlC - motionPaths2.f3873jtfZsNJMlC;
            float f7 = (motionPaths.f3863zyhKqkFVO - motionPaths2.f3863zyhKqkFVO) + f5;
            float f8 = f6 + (motionPaths.f3856lCixm - motionPaths2.f3856lCixm);
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            velocityMatrix.m2501EcrQTnpuWeUzy();
            velocityMatrix.m2502RSAaYb(splineSet3, fM2993qkFVOXoBRSAaY);
            velocityMatrix.m2504puWeUzyhK(splineSet, splineSet2, fM2993qkFVOXoBRSAaY);
            velocityMatrix.m2506jtfZsNJMlC(splineSet4, splineSet5, fM2993qkFVOXoBRSAaY);
            velocityMatrix.m2503ixm(viewOscillator3, fM2993qkFVOXoBRSAaY);
            velocityMatrix.m2507qkFVOXoBRSAaY(viewOscillator, viewOscillator2, fM2993qkFVOXoBRSAaY);
            velocityMatrix.m2508oBRSAaY(viewOscillator4, viewOscillator5, fM2993qkFVOXoBRSAaY);
            velocityMatrix.m2505zyhKqkFVOX(f2, f3, i, i2, fArr);
            return;
        }
        double dM2993qkFVOXoBRSAaY = m2993qkFVOXoBRSAaY(fM2993qkFVOXoBRSAaY, this.f3717hKqkFVOX);
        this.f3685fZsNJMl[0].mo2419qkFVOXoBRSAaY(dM2993qkFVOXoBRSAaY, this.f3697DjtfZsNJMl);
        this.f3685fZsNJMl[0].mo2415RSAaYb(dM2993qkFVOXoBRSAaY, this.f3713OXoBRSAaYbL);
        float f9 = this.f3717hKqkFVOX[0];
        while (true) {
            double[] dArr2 = this.f3697DjtfZsNJMl;
            if (i3 >= dArr2.length) {
                this.f3710jtfZsNJMlC.m3123AaYbLdHgwGPDjtfZ(f2, f3, fArr, this.f3714zyhKqkFVOX, dArr2, this.f3713OXoBRSAaYbL);
                velocityMatrix.m2505zyhKqkFVOX(f2, f3, i, i2, fArr);
                return;
            } else {
                dArr2[i3] = dArr2[i3] * ((double) f9);
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public MotionPaths m2995zyhKqkFVOX(int i) {
        return (MotionPaths) this.f3709AaYbLdHgwGPDjtfZ.get(i);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m2996oBRSAaY(float f, float[] fArr, int i) {
        this.f3685fZsNJMl[0].mo2415RSAaYb(m2993qkFVOXoBRSAaY(f, null), this.f3713OXoBRSAaYbL);
        this.f3710jtfZsNJMlC.m3126zyhKqkFVOX(this.f3714zyhKqkFVOX, this.f3713OXoBRSAaYbL, fArr, i);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m2997jtfZsNJMlC(View view) {
        MotionPaths motionPaths = this.f3710jtfZsNJMlC;
        motionPaths.f3860VOXoBRSAa = 0.0f;
        motionPaths.f3861RSAaY = 0.0f;
        motionPaths.m3116sNJMlCixm(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f3704puWeUzyhK.m2962zyhKqkFVOX(view);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m2998hKqkFVOX(MotionPaths motionPaths) {
        motionPaths.m3116sNJMlCixm((int) this.f3681EcrQTnpuWeUzy.getX(), (int) this.f3681EcrQTnpuWeUzy.getY(), this.f3681EcrQTnpuWeUzy.getWidth(), this.f3681EcrQTnpuWeUzy.getHeight());
    }
}
