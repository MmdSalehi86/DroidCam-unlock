package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class KeyCycle extends Key {

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public String f3589qkFVOXoBRSAaY = null;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f3584puWeUzyhK = 0;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f3576lCixm = -1;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public String f3574fZsNJMl = null;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public float f3585YbLdHgwGPDjtfZsN = Float.NaN;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public float f3573DjtfZs = 0.0f;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float f3581qkFVOXoB = 0.0f;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public float f3586zyhKq = Float.NaN;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f3580RSAaYbLdHgwGP = -1;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public float f3575EcrQTnpuWeU = Float.NaN;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public float f3591zyhKqkFVOX = Float.NaN;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public float f3590OXoBRSAaYbL = Float.NaN;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public float f3579DjtfZsNJMl = Float.NaN;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public float f3582ixm = Float.NaN;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public float f3577lCixm = Float.NaN;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public float f3588xm = Float.NaN;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public float f3578sNJMlCixm = Float.NaN;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public float f3587AaYbLdHgwGPDjtfZ = Float.NaN;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public float f3592hKqkFVOX = Float.NaN;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float f3583EcrQTnpuWeUz = Float.NaN;

    public static class Loader {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static SparseIntArray f3593zyhKqkFVOX;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3593zyhKqkFVOX = sparseIntArray;
            sparseIntArray.append(R.styleable.KeyCycle_motionTarget, 1);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_framePosition, 2);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_transitionEasing, 3);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_curveFit, 4);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_waveShape, 5);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_wavePeriod, 6);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_waveOffset, 7);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_waveVariesBy, 8);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_alpha, 9);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_elevation, 10);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_rotation, 11);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_rotationX, 12);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_rotationY, 13);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_transitionPathRotate, 14);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_scaleX, 15);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_scaleY, 16);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_translationX, 17);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_translationY, 18);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_android_translationZ, 19);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_motionProgress, 20);
            f3593zyhKqkFVOX.append(R.styleable.KeyCycle_wavePhase, 21);
        }

        private Loader() {
        }
    }

    public KeyCycle() {
        this.f3551RSAaYb = 4;
        this.f3554oBRSAaY = new HashMap();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Key clone() {
        return new KeyCycle().mo2933ixm(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m2941DjtfZs(HashMap map) {
        ViewOscillator viewOscillator;
        ViewOscillator viewOscillator2;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3554oBRSAaY.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.m3279RSAaYb() == ConstraintAttribute.AttributeType.FLOAT_TYPE && (viewOscillator = (ViewOscillator) map.get(str)) != null) {
                    viewOscillator.m2448oBRSAaY(this.f3553zyhKqkFVOX, this.f3576lCixm, this.f3574fZsNJMl, this.f3580RSAaYbLdHgwGP, this.f3585YbLdHgwGPDjtfZsN, this.f3573DjtfZs, this.f3581qkFVOXoB, constraintAttribute.m3285oBRSAaY(), constraintAttribute);
                }
            } else {
                float fM2942qkFVOXoB = m2942qkFVOXoB(str);
                if (!Float.isNaN(fM2942qkFVOXoB) && (viewOscillator2 = (ViewOscillator) map.get(str)) != null) {
                    viewOscillator2.m2442RSAaYb(this.f3553zyhKqkFVOX, this.f3576lCixm, this.f3574fZsNJMl, this.f3580RSAaYbLdHgwGP, this.f3585YbLdHgwGPDjtfZsN, this.f3573DjtfZs, this.f3581qkFVOXoB, fM2942qkFVOXoB);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float m2942qkFVOXoB(String str) {
        str.getClass();
        switch (str) {
            case "rotationX":
                return this.f3582ixm;
            case "rotationY":
                return this.f3577lCixm;
            case "translationX":
                return this.f3587AaYbLdHgwGPDjtfZ;
            case "translationY":
                return this.f3592hKqkFVOX;
            case "translationZ":
                return this.f3583EcrQTnpuWeUz;
            case "progress":
                return this.f3586zyhKq;
            case "scaleX":
                return this.f3588xm;
            case "scaleY":
                return this.f3578sNJMlCixm;
            case "rotation":
                return this.f3590OXoBRSAaYbL;
            case "elevation":
                return this.f3591zyhKqkFVOX;
            case "transitionPathRotate":
                return this.f3579DjtfZsNJMl;
            case "alpha":
                return this.f3575EcrQTnpuWeU;
            case "waveOffset":
                return this.f3573DjtfZs;
            case "wavePhase":
                return this.f3581qkFVOXoB;
            default:
                if (str.startsWith("CUSTOM")) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Key mo2933ixm(Key key) {
        super.mo2933ixm(key);
        KeyCycle keyCycle = (KeyCycle) key;
        this.f3589qkFVOXoBRSAaY = keyCycle.f3589qkFVOXoBRSAaY;
        this.f3584puWeUzyhK = keyCycle.f3584puWeUzyhK;
        this.f3576lCixm = keyCycle.f3576lCixm;
        this.f3574fZsNJMl = keyCycle.f3574fZsNJMl;
        this.f3585YbLdHgwGPDjtfZsN = keyCycle.f3585YbLdHgwGPDjtfZsN;
        this.f3573DjtfZs = keyCycle.f3573DjtfZs;
        this.f3581qkFVOXoB = keyCycle.f3581qkFVOXoB;
        this.f3586zyhKq = keyCycle.f3586zyhKq;
        this.f3580RSAaYbLdHgwGP = keyCycle.f3580RSAaYbLdHgwGP;
        this.f3575EcrQTnpuWeU = keyCycle.f3575EcrQTnpuWeU;
        this.f3591zyhKqkFVOX = keyCycle.f3591zyhKqkFVOX;
        this.f3590OXoBRSAaYbL = keyCycle.f3590OXoBRSAaYbL;
        this.f3579DjtfZsNJMl = keyCycle.f3579DjtfZsNJMl;
        this.f3582ixm = keyCycle.f3582ixm;
        this.f3577lCixm = keyCycle.f3577lCixm;
        this.f3588xm = keyCycle.f3588xm;
        this.f3578sNJMlCixm = keyCycle.f3578sNJMlCixm;
        this.f3587AaYbLdHgwGPDjtfZ = keyCycle.f3587AaYbLdHgwGPDjtfZ;
        this.f3592hKqkFVOX = keyCycle.f3592hKqkFVOX;
        this.f3583EcrQTnpuWeUz = keyCycle.f3583EcrQTnpuWeUz;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2935zyhKqkFVOX(HashMap map) {
        Debug.m2926qkFVOXoBRSAaY("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            SplineSet splineSet = (SplineSet) map.get(str);
            if (splineSet != null) {
                str.getClass();
                switch (str) {
                    case "rotationX":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3582ixm);
                        break;
                    case "rotationY":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3577lCixm);
                        break;
                    case "translationX":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3587AaYbLdHgwGPDjtfZ);
                        break;
                    case "translationY":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3592hKqkFVOX);
                        break;
                    case "translationZ":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3583EcrQTnpuWeUz);
                        break;
                    case "progress":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3586zyhKq);
                        break;
                    case "scaleX":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3588xm);
                        break;
                    case "scaleY":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3578sNJMlCixm);
                        break;
                    case "rotation":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3590OXoBRSAaYbL);
                        break;
                    case "elevation":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3591zyhKqkFVOX);
                        break;
                    case "transitionPathRotate":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3579DjtfZsNJMl);
                        break;
                    case "alpha":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3575EcrQTnpuWeU);
                        break;
                    case "waveOffset":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3573DjtfZs);
                        break;
                    case "wavePhase":
                        splineSet.mo2478ixm(this.f3553zyhKqkFVOX, this.f3581qkFVOXoB);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            break;
                        } else {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + str);
                            break;
                        }
                        break;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo2930RSAaYb(HashSet hashSet) {
        if (!Float.isNaN(this.f3575EcrQTnpuWeU)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f3591zyhKqkFVOX)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f3590OXoBRSAaYbL)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3582ixm)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f3577lCixm)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f3588xm)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f3578sNJMlCixm)) {
            hashSet.add(KLiisXuGtUW.dLMEV);
        }
        if (!Float.isNaN(this.f3579DjtfZsNJMl)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3587AaYbLdHgwGPDjtfZ)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f3592hKqkFVOX)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f3583EcrQTnpuWeUz)) {
            hashSet.add("translationZ");
        }
        if (this.f3554oBRSAaY.size() > 0) {
            Iterator it = this.f3554oBRSAaY.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }
}
