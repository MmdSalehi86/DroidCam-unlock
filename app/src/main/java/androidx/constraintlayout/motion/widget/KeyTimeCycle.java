package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.ViewTimeCycle;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import androidx.coordinatorlayout.vvWU.tyUi;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class KeyTimeCycle extends Key {

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public String f3625qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f3620puWeUzyhK = -1;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public float f3613lCixm = Float.NaN;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public float f3611fZsNJMl = Float.NaN;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public float f3621YbLdHgwGPDjtfZsN = Float.NaN;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public float f3610DjtfZs = Float.NaN;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float f3618qkFVOXoB = Float.NaN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public float f3622zyhKq = Float.NaN;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public float f3617RSAaYbLdHgwGP = Float.NaN;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public float f3612EcrQTnpuWeU = Float.NaN;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public float f3627zyhKqkFVOX = Float.NaN;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public float f3626OXoBRSAaYbL = Float.NaN;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public float f3616DjtfZsNJMl = Float.NaN;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public float f3619ixm = Float.NaN;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f3614lCixm = 0;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public String f3624xm = null;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public float f3615sNJMlCixm = Float.NaN;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public float f3623AaYbLdHgwGPDjtfZ = 0.0f;

    public static class Loader {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static SparseIntArray f3628zyhKqkFVOX;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f3628zyhKqkFVOX = sparseIntArray;
            sparseIntArray.append(R.styleable.KeyTimeCycle_android_alpha, 1);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_android_elevation, 2);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_android_rotation, 4);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_android_rotationX, 5);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_android_rotationY, 6);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_android_scaleX, 7);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_transitionPathRotate, 8);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_transitionEasing, 9);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_motionTarget, 10);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_framePosition, 12);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_curveFit, 13);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_android_scaleY, 14);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_android_translationX, 15);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_android_translationY, 16);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_android_translationZ, 17);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_motionProgress, 18);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_wavePeriod, 20);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_waveOffset, 21);
            f3628zyhKqkFVOX.append(R.styleable.KeyTimeCycle_waveShape, 19);
        }

        private Loader() {
        }
    }

    public KeyTimeCycle() {
        this.f3551RSAaYb = 3;
        this.f3554oBRSAaY = new HashMap();
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Key clone() {
        return new KeyTimeCycle().mo2933ixm(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m2949DjtfZs(HashMap map) {
        for (String str : map.keySet()) {
            ViewTimeCycle viewTimeCycle = (ViewTimeCycle) map.get(str);
            if (viewTimeCycle != null) {
                if (!str.startsWith("CUSTOM")) {
                    switch (str) {
                        case "rotationX":
                            if (Float.isNaN(this.f3610DjtfZs)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3610DjtfZs, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "rotationY":
                            if (Float.isNaN(this.f3618qkFVOXoB)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3618qkFVOXoB, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "translationX":
                            if (Float.isNaN(this.f3627zyhKqkFVOX)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3627zyhKqkFVOX, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "translationY":
                            if (Float.isNaN(this.f3626OXoBRSAaYbL)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3626OXoBRSAaYbL, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "translationZ":
                            if (Float.isNaN(this.f3616DjtfZsNJMl)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3616DjtfZsNJMl, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "progress":
                            if (Float.isNaN(this.f3619ixm)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3619ixm, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "scaleX":
                            if (Float.isNaN(this.f3617RSAaYbLdHgwGP)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3617RSAaYbLdHgwGP, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "scaleY":
                            if (Float.isNaN(this.f3612EcrQTnpuWeU)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3612EcrQTnpuWeU, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "rotation":
                            if (Float.isNaN(this.f3621YbLdHgwGPDjtfZsN)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3621YbLdHgwGPDjtfZsN, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "elevation":
                            if (Float.isNaN(this.f3611fZsNJMl)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3611fZsNJMl, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "transitionPathRotate":
                            if (Float.isNaN(this.f3622zyhKq)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3622zyhKq, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        case "alpha":
                            if (Float.isNaN(this.f3613lCixm)) {
                                break;
                            } else {
                                viewTimeCycle.mo2493EcrQTnpuWeUzy(this.f3553zyhKqkFVOX, this.f3613lCixm, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                                break;
                            }
                            break;
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3554oBRSAaY.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((ViewTimeCycle.CustomSet) viewTimeCycle).m2919fZsNJMl(this.f3553zyhKqkFVOX, constraintAttribute, this.f3615sNJMlCixm, this.f3614lCixm, this.f3623AaYbLdHgwGPDjtfZ);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Key mo2933ixm(Key key) {
        super.mo2933ixm(key);
        KeyTimeCycle keyTimeCycle = (KeyTimeCycle) key;
        this.f3625qkFVOXoBRSAaY = keyTimeCycle.f3625qkFVOXoBRSAaY;
        this.f3620puWeUzyhK = keyTimeCycle.f3620puWeUzyhK;
        this.f3614lCixm = keyTimeCycle.f3614lCixm;
        this.f3615sNJMlCixm = keyTimeCycle.f3615sNJMlCixm;
        this.f3623AaYbLdHgwGPDjtfZ = keyTimeCycle.f3623AaYbLdHgwGPDjtfZ;
        this.f3619ixm = keyTimeCycle.f3619ixm;
        this.f3613lCixm = keyTimeCycle.f3613lCixm;
        this.f3611fZsNJMl = keyTimeCycle.f3611fZsNJMl;
        this.f3621YbLdHgwGPDjtfZsN = keyTimeCycle.f3621YbLdHgwGPDjtfZsN;
        this.f3622zyhKq = keyTimeCycle.f3622zyhKq;
        this.f3610DjtfZs = keyTimeCycle.f3610DjtfZs;
        this.f3618qkFVOXoB = keyTimeCycle.f3618qkFVOXoB;
        this.f3617RSAaYbLdHgwGP = keyTimeCycle.f3617RSAaYbLdHgwGP;
        this.f3612EcrQTnpuWeU = keyTimeCycle.f3612EcrQTnpuWeU;
        this.f3627zyhKqkFVOX = keyTimeCycle.f3627zyhKqkFVOX;
        this.f3626OXoBRSAaYbL = keyTimeCycle.f3626OXoBRSAaYbL;
        this.f3616DjtfZsNJMl = keyTimeCycle.f3616DjtfZsNJMl;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo2935zyhKqkFVOX(HashMap map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo2938qkFVOXoBRSAaY(HashMap map) {
        if (this.f3620puWeUzyhK == -1) {
            return;
        }
        if (!Float.isNaN(this.f3613lCixm)) {
            map.put("alpha", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3611fZsNJMl)) {
            map.put("elevation", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3621YbLdHgwGPDjtfZsN)) {
            map.put("rotation", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3610DjtfZs)) {
            map.put("rotationX", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3618qkFVOXoB)) {
            map.put("rotationY", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3627zyhKqkFVOX)) {
            map.put("translationX", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3626OXoBRSAaYbL)) {
            map.put("translationY", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3616DjtfZsNJMl)) {
            map.put("translationZ", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3622zyhKq)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3617RSAaYbLdHgwGP)) {
            map.put("scaleX", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3617RSAaYbLdHgwGP)) {
            map.put("scaleY", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (!Float.isNaN(this.f3619ixm)) {
            map.put("progress", Integer.valueOf(this.f3620puWeUzyhK));
        }
        if (this.f3554oBRSAaY.size() > 0) {
            Iterator it = this.f3554oBRSAaY.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f3620puWeUzyhK));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo2930RSAaYb(HashSet hashSet) {
        if (!Float.isNaN(this.f3613lCixm)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f3611fZsNJMl)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f3621YbLdHgwGPDjtfZsN)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f3610DjtfZs)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f3618qkFVOXoB)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f3627zyhKqkFVOX)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f3626OXoBRSAaYbL)) {
            hashSet.add(tyUi.IzVSloYny);
        }
        if (!Float.isNaN(this.f3616DjtfZsNJMl)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f3622zyhKq)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f3617RSAaYbLdHgwGP)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f3612EcrQTnpuWeU)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f3619ixm)) {
            hashSet.add("progress");
        }
        if (this.f3554oBRSAaY.size() > 0) {
            Iterator it = this.f3554oBRSAaY.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }
}
