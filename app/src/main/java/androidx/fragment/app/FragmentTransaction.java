package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.p002lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentTransaction {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ClassLoader f6664EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f6665DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f6666RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f6667fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public ArrayList f6668EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f6669lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public ArrayList f6670DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public CharSequence f6671RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public CharSequence f6672qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ArrayList f6673ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f6674puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FragmentFactory f6675zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public String f6676YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f6677zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f6678jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f6679qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f6680OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ArrayList f6681zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f6682oBRSAaY;

    public static final class Op {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Fragment f6683EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f6684RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Lifecycle.State f6685lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f6686ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Lifecycle.State f6687puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f6688zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f6689jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f6690qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f6691oBRSAaY;

        public Op() {
        }

        public Op(int i, Fragment fragment) {
            this.f6688zyhKqkFVOX = i;
            this.f6683EcrQTnpuWeUzy = fragment;
            this.f6686ixm = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f6687puWeUzyhK = state;
            this.f6685lCixm = state;
        }

        public Op(int i, Fragment fragment, boolean z) {
            this.f6688zyhKqkFVOX = i;
            this.f6683EcrQTnpuWeUzy = fragment;
            this.f6686ixm = z;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f6687puWeUzyhK = state;
            this.f6685lCixm = state;
        }

        public Op(int i, Fragment fragment, Lifecycle.State state) {
            this.f6688zyhKqkFVOX = i;
            this.f6683EcrQTnpuWeUzy = fragment;
            this.f6686ixm = false;
            this.f6687puWeUzyhK = fragment.f6453oBRSAaYb;
            this.f6685lCixm = state;
        }

        public Op(Op op) {
            this.f6688zyhKqkFVOX = op.f6688zyhKqkFVOX;
            this.f6683EcrQTnpuWeUzy = op.f6683EcrQTnpuWeUzy;
            this.f6686ixm = op.f6686ixm;
            this.f6684RSAaYb = op.f6684RSAaYb;
            this.f6691oBRSAaY = op.f6691oBRSAaY;
            this.f6689jtfZsNJMlC = op.f6689jtfZsNJMlC;
            this.f6690qkFVOXoBRSAaY = op.f6690qkFVOXoBRSAaY;
            this.f6687puWeUzyhK = op.f6687puWeUzyhK;
            this.f6685lCixm = op.f6685lCixm;
        }
    }

    @Deprecated
    public FragmentTransaction() {
        this.f6673ixm = new ArrayList();
        this.f6667fZsNJMl = true;
        this.f6680OXoBRSAaYbL = false;
        this.f6675zyhKqkFVOX = null;
        this.f6664EcrQTnpuWeUzy = null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public FragmentTransaction m6916EcrQTnpuWeUzy(int i, Fragment fragment) {
        mo6412zyhKq(i, fragment, null, 1);
        return this;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public FragmentTransaction mo6396DjtfZs(Fragment fragment) {
        m6921jtfZsNJMlC(new Op(6, fragment));
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public FragmentTransaction m6917RSAaYb(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.f6440zyhK = viewGroup;
        return m6920ixm(viewGroup.getId(), fragment, str);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public abstract void mo6397fZsNJMl();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public FragmentTransaction mo6398EcrQTnpuWeU(Fragment fragment) {
        m6921jtfZsNJMlC(new Op(3, fragment));
        return this;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public abstract int mo6399lCixm();

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public FragmentTransaction mo6405DjtfZsNJMl(Fragment fragment, Lifecycle.State state) {
        m6921jtfZsNJMlC(new Op(10, fragment, state));
        return this;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public boolean mo6406RSAaYbLdHgwGP() {
        return this.f6673ixm.isEmpty();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public FragmentTransaction m6918qkFVOXoB() {
        if (this.f6669lCixm) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f6667fZsNJMl = false;
        return this;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public FragmentTransaction m6919ixm(boolean z) {
        this.f6680OXoBRSAaYbL = z;
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public FragmentTransaction m6920ixm(int i, Fragment fragment, String str) {
        mo6412zyhKq(i, fragment, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public abstract int mo6408puWeUzyhK();

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public abstract void mo6410YbLdHgwGPDjtfZsN();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo6412zyhKq(int i, Fragment fragment, String str, int i2) {
        String str2 = fragment.f6416AaYbLdH;
        if (str2 != null) {
            FragmentStrictMode.m7005puWeUzyhK(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.f6420LdHgwGPDjtfZ;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f6420LdHgwGPDjtfZ + " now " + str);
            }
            fragment.f6420LdHgwGPDjtfZ = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.f6444ixm;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f6444ixm + " now " + i);
            }
            fragment.f6444ixm = i;
            fragment.f6450Cixm = i;
        }
        m6921jtfZsNJMlC(new Op(i2, fragment));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m6921jtfZsNJMlC(Op op) {
        this.f6673ixm.add(op);
        op.f6684RSAaYb = this.f6666RSAaYb;
        op.f6691oBRSAaY = this.f6682oBRSAaY;
        op.f6689jtfZsNJMlC = this.f6678jtfZsNJMlC;
        op.f6690qkFVOXoBRSAaY = this.f6679qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public FragmentTransaction m6922qkFVOXoBRSAaY(Fragment fragment) {
        m6921jtfZsNJMlC(new Op(7, fragment));
        return this;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public FragmentTransaction m6923OXoBRSAaYbL(int i, Fragment fragment, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo6412zyhKq(i, fragment, str, 2);
        return this;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public FragmentTransaction m6924zyhKqkFVOX(int i, Fragment fragment) {
        return m6923OXoBRSAaYbL(i, fragment, null);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public FragmentTransaction m6925oBRSAaY(Fragment fragment, String str) {
        mo6412zyhKq(0, fragment, str, 1);
        return this;
    }

    public FragmentTransaction(FragmentFactory fragmentFactory, ClassLoader classLoader) {
        this.f6673ixm = new ArrayList();
        this.f6667fZsNJMl = true;
        this.f6680OXoBRSAaYbL = false;
        this.f6675zyhKqkFVOX = fragmentFactory;
        this.f6664EcrQTnpuWeUzy = classLoader;
    }

    public FragmentTransaction(FragmentFactory fragmentFactory, ClassLoader classLoader, FragmentTransaction fragmentTransaction) {
        this(fragmentFactory, classLoader);
        ArrayList arrayList = fragmentTransaction.f6673ixm;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            this.f6673ixm.add(new Op((Op) obj));
        }
        this.f6666RSAaYb = fragmentTransaction.f6666RSAaYb;
        this.f6682oBRSAaY = fragmentTransaction.f6682oBRSAaY;
        this.f6678jtfZsNJMlC = fragmentTransaction.f6678jtfZsNJMlC;
        this.f6679qkFVOXoBRSAaY = fragmentTransaction.f6679qkFVOXoBRSAaY;
        this.f6674puWeUzyhK = fragmentTransaction.f6674puWeUzyhK;
        this.f6669lCixm = fragmentTransaction.f6669lCixm;
        this.f6667fZsNJMl = fragmentTransaction.f6667fZsNJMl;
        this.f6676YbLdHgwGPDjtfZsN = fragmentTransaction.f6676YbLdHgwGPDjtfZsN;
        this.f6677zyhKq = fragmentTransaction.f6677zyhKq;
        this.f6671RSAaYbLdHgwGP = fragmentTransaction.f6671RSAaYbLdHgwGP;
        this.f6665DjtfZs = fragmentTransaction.f6665DjtfZs;
        this.f6672qkFVOXoB = fragmentTransaction.f6672qkFVOXoB;
        if (fragmentTransaction.f6668EcrQTnpuWeU != null) {
            ArrayList arrayList2 = new ArrayList();
            this.f6668EcrQTnpuWeU = arrayList2;
            arrayList2.addAll(fragmentTransaction.f6668EcrQTnpuWeU);
        }
        if (fragmentTransaction.f6681zyhKqkFVOX != null) {
            ArrayList arrayList3 = new ArrayList();
            this.f6681zyhKqkFVOX = arrayList3;
            arrayList3.addAll(fragmentTransaction.f6681zyhKqkFVOX);
        }
        this.f6680OXoBRSAaYbL = fragmentTransaction.f6680OXoBRSAaYbL;
    }
}
