package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import androidx.constraintlayout.core.widgets.analyzer.WidgetGroup;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintAnchor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f3140EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ConstraintWidget f3141RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public SolverVariable f3142lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f3143ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ConstraintAnchor f3146jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Type f3148oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public HashSet f3145zyhKqkFVOX = null;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f3147qkFVOXoBRSAaY = 0;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f3144puWeUzyhK = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.ConstraintAnchor$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3149zyhKqkFVOX;

        static {
            int[] iArr = new int[Type.values().length];
            f3149zyhKqkFVOX = iArr;
            try {
                iArr[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3149zyhKqkFVOX[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3149zyhKqkFVOX[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3149zyhKqkFVOX[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3149zyhKqkFVOX[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3149zyhKqkFVOX[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3149zyhKqkFVOX[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3149zyhKqkFVOX[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3149zyhKqkFVOX[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f3141RSAaYb = constraintWidget;
        this.f3148oBRSAaY = type;
    }

    public String toString() {
        return this.f3141RSAaYb.m2594lCixm() + ":" + this.f3148oBRSAaY.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m2534EcrQTnpuWeUzy(ConstraintAnchor constraintAnchor, int i, int i2, boolean z) {
        if (constraintAnchor == null) {
            m2553zyhKqkFVOX();
            return true;
        }
        if (!z && !m2538EcrQTnpuWeU(constraintAnchor)) {
            return false;
        }
        this.f3146jtfZsNJMlC = constraintAnchor;
        if (constraintAnchor.f3145zyhKqkFVOX == null) {
            constraintAnchor.f3145zyhKqkFVOX = new HashSet();
        }
        HashSet hashSet = this.f3146jtfZsNJMlC.f3145zyhKqkFVOX;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f3147qkFVOXoBRSAaY = i;
        this.f3144puWeUzyhK = i2;
        return true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m2535DjtfZs() {
        HashSet hashSet = this.f3145zyhKqkFVOX;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((ConstraintAnchor) it.next()).m2551qkFVOXoBRSAaY().m2542RSAaYbLdHgwGP()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public HashSet m2536RSAaYb() {
        return this.f3145zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ConstraintAnchor m2537fZsNJMl() {
        return this.f3146jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m2538EcrQTnpuWeU(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type typeM2548YbLdHgwGPDjtfZsN = constraintAnchor.m2548YbLdHgwGPDjtfZsN();
        Type type = this.f3148oBRSAaY;
        if (typeM2548YbLdHgwGPDjtfZsN == type) {
            return type != Type.BASELINE || (constraintAnchor.m2546puWeUzyhK().m2585LdHgwGPDjtfZ() && m2546puWeUzyhK().m2585LdHgwGPDjtfZ());
        }
        switch (AnonymousClass1.f3149zyhKqkFVOX[type.ordinal()]) {
            case 1:
                return (typeM2548YbLdHgwGPDjtfZsN == Type.BASELINE || typeM2548YbLdHgwGPDjtfZsN == Type.CENTER_X || typeM2548YbLdHgwGPDjtfZsN == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = typeM2548YbLdHgwGPDjtfZsN == Type.LEFT || typeM2548YbLdHgwGPDjtfZsN == Type.RIGHT;
                if (constraintAnchor.m2546puWeUzyhK() instanceof Guideline) {
                    return z || typeM2548YbLdHgwGPDjtfZsN == Type.CENTER_X;
                }
                return z;
            case 4:
            case 5:
                boolean z2 = typeM2548YbLdHgwGPDjtfZsN == Type.TOP || typeM2548YbLdHgwGPDjtfZsN == Type.BOTTOM;
                if (constraintAnchor.m2546puWeUzyhK() instanceof Guideline) {
                    return z2 || typeM2548YbLdHgwGPDjtfZsN == Type.CENTER_Y;
                }
                return z2;
            case 6:
                return (typeM2548YbLdHgwGPDjtfZsN == Type.LEFT || typeM2548YbLdHgwGPDjtfZsN == Type.RIGHT) ? false : true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f3148oBRSAaY.name());
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public SolverVariable m2539lCixm() {
        return this.f3142lCixm;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m2540lCixm(int i) {
        if (m2542RSAaYbLdHgwGP()) {
            this.f3144puWeUzyhK = i;
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m2541DjtfZsNJMl(Cache cache) {
        SolverVariable solverVariable = this.f3142lCixm;
        if (solverVariable == null) {
            this.f3142lCixm = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        } else {
            solverVariable.m2362fZsNJMl();
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m2542RSAaYbLdHgwGP() {
        return this.f3146jtfZsNJMlC != null;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m2543qkFVOXoB() {
        HashSet hashSet = this.f3145zyhKqkFVOX;
        return hashSet != null && hashSet.size() > 0;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m2544ixm(int i) {
        this.f3140EcrQTnpuWeUzy = i;
        this.f3143ixm = true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m2545ixm(int i, ArrayList arrayList, WidgetGroup widgetGroup) {
        HashSet hashSet = this.f3145zyhKqkFVOX;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Grouping.m2839zyhKqkFVOX(((ConstraintAnchor) it.next()).f3141RSAaYb, i, arrayList, widgetGroup);
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ConstraintWidget m2546puWeUzyhK() {
        return this.f3141RSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m2547zyhKqkFVOX(ConstraintAnchor constraintAnchor, int i) {
        return m2534EcrQTnpuWeUzy(constraintAnchor, i, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, false);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Type m2548YbLdHgwGPDjtfZsN() {
        return this.f3148oBRSAaY;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m2549zyhKq() {
        return this.f3143ixm;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int m2550jtfZsNJMlC() {
        ConstraintAnchor constraintAnchor;
        if (this.f3141RSAaYb.m2653Cixm() == 8) {
            return 0;
        }
        return (this.f3144puWeUzyhK == Integer.MIN_VALUE || (constraintAnchor = this.f3146jtfZsNJMlC) == null || constraintAnchor.f3141RSAaYb.m2653Cixm() != 8) ? this.f3147qkFVOXoBRSAaY : this.f3144puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ConstraintAnchor m2551qkFVOXoBRSAaY() {
        switch (AnonymousClass1.f3149zyhKqkFVOX[this.f3148oBRSAaY.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f3141RSAaYb.f3184zyhKq;
            case 3:
                return this.f3141RSAaYb.f3246VOXoBRSAaYb;
            case 4:
                return this.f3141RSAaYb.f3207YbLdHgwGPDjtfZsN;
            case 5:
                return this.f3141RSAaYb.f3212sNJMlCixm;
            default:
                throw new AssertionError(this.f3148oBRSAaY.name());
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m2552OXoBRSAaYbL() {
        this.f3143ixm = false;
        this.f3140EcrQTnpuWeUzy = 0;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m2553zyhKqkFVOX() {
        HashSet hashSet;
        ConstraintAnchor constraintAnchor = this.f3146jtfZsNJMlC;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f3145zyhKqkFVOX) != null) {
            hashSet.remove(this);
            if (this.f3146jtfZsNJMlC.f3145zyhKqkFVOX.size() == 0) {
                this.f3146jtfZsNJMlC.f3145zyhKqkFVOX = null;
            }
        }
        this.f3145zyhKqkFVOX = null;
        this.f3146jtfZsNJMlC = null;
        this.f3147qkFVOXoBRSAaY = 0;
        this.f3144puWeUzyhK = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        this.f3143ixm = false;
        this.f3140EcrQTnpuWeUzy = 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m2554oBRSAaY() {
        if (this.f3143ixm) {
            return this.f3140EcrQTnpuWeUzy;
        }
        return 0;
    }
}
