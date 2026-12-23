package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: loaded from: classes.dex */
public class TintTypedArray {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TypedArray f1690EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TypedValue f1691ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f1692zyhKqkFVOX;

    public static class Api21Impl {
        private Api21Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static int m1543EcrQTnpuWeUzy(TypedArray typedArray, int i) {
            return typedArray.getType(i);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m1544zyhKqkFVOX(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }
    }

    public TintTypedArray(Context context, TypedArray typedArray) {
        this.f1692zyhKqkFVOX = context;
        this.f1690EcrQTnpuWeUzy = typedArray;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static TintTypedArray m1519lCixm(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static TintTypedArray m1520ixm(Context context, int i, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(i, iArr));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static TintTypedArray m1521xm(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m1522EcrQTnpuWeUzy(int i, int i2) {
        return this.f1690EcrQTnpuWeUzy.getColor(i, i2);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m1523DjtfZs(int i, int i2) {
        return this.f1690EcrQTnpuWeUzy.getInteger(i, i2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float m1524RSAaYb(int i, float f) {
        return this.f1690EcrQTnpuWeUzy.getDimension(i, f);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public Typeface m1525fZsNJMl(int i, int i2, ResourcesCompat.FontCallback fontCallback) {
        int resourceId = this.f1690EcrQTnpuWeUzy.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1691ixm == null) {
            this.f1691ixm = new TypedValue();
        }
        return ResourcesCompat.m4173puWeUzyhK(this.f1692zyhKqkFVOX, resourceId, this.f1691ixm, i2, fontCallback);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public CharSequence m1526EcrQTnpuWeU(int i) {
        return this.f1690EcrQTnpuWeUzy.getText(i);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public float m1527lCixm(int i, float f) {
        return this.f1690EcrQTnpuWeUzy.getFloat(i, f);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public TypedValue m1528sNJMlCixm(int i) {
        return this.f1690EcrQTnpuWeUzy.peekValue(i);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m1529DjtfZsNJMl(int i) {
        return this.f1690EcrQTnpuWeUzy.hasValue(i);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public String m1530RSAaYbLdHgwGP(int i) {
        return this.f1690EcrQTnpuWeUzy.getString(i);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m1531qkFVOXoB(int i, int i2) {
        return this.f1690EcrQTnpuWeUzy.getLayoutDimension(i, i2);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ColorStateList m1532ixm(int i) {
        int resourceId;
        ColorStateList colorStateListM559zyhKqkFVOX;
        return (!this.f1690EcrQTnpuWeUzy.hasValue(i) || (resourceId = this.f1690EcrQTnpuWeUzy.getResourceId(i, 0)) == 0 || (colorStateListM559zyhKqkFVOX = AppCompatResources.m559zyhKqkFVOX(this.f1692zyhKqkFVOX, resourceId)) == null) ? this.f1690EcrQTnpuWeUzy.getColorStateList(i) : colorStateListM559zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Drawable m1533puWeUzyhK(int i) {
        int resourceId;
        if (!this.f1690EcrQTnpuWeUzy.hasValue(i) || (resourceId = this.f1690EcrQTnpuWeUzy.getResourceId(i, 0)) == 0) {
            return null;
        }
        return AppCompatDrawableManager.m1031EcrQTnpuWeUzy().m1036RSAaYb(this.f1692zyhKqkFVOX, resourceId, true);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m1534zyhKqkFVOX(int i, boolean z) {
        return this.f1690EcrQTnpuWeUzy.getBoolean(i, z);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int m1535YbLdHgwGPDjtfZsN(int i, int i2) {
        return this.f1690EcrQTnpuWeUzy.getInt(i, i2);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int m1536zyhKq(int i, int i2) {
        return this.f1690EcrQTnpuWeUzy.getResourceId(i, i2);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m1537AaYbLdHgwGPDjtfZ() {
        this.f1690EcrQTnpuWeUzy.recycle();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int m1538jtfZsNJMlC(int i, int i2) {
        return this.f1690EcrQTnpuWeUzy.getDimensionPixelSize(i, i2);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Drawable m1539qkFVOXoBRSAaY(int i) {
        int resourceId;
        return (!this.f1690EcrQTnpuWeUzy.hasValue(i) || (resourceId = this.f1690EcrQTnpuWeUzy.getResourceId(i, 0)) == 0) ? this.f1690EcrQTnpuWeUzy.getDrawable(i) : AppCompatResources.m558EcrQTnpuWeUzy(this.f1692zyhKqkFVOX, resourceId);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public TypedArray m1540OXoBRSAaYbL() {
        return this.f1690EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public CharSequence[] m1541zyhKqkFVOX(int i) {
        return this.f1690EcrQTnpuWeUzy.getTextArray(i);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m1542oBRSAaY(int i, int i2) {
        return this.f1690EcrQTnpuWeUzy.getDimensionPixelOffset(i, i2);
    }
}
