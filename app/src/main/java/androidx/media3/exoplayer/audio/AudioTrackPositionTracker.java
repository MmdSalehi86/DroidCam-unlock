package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import com.inmobi.media.core.config.models.CrashConfig;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
final class AudioTrackPositionTracker {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long[] f9456EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f9457DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public long f9458lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f9459RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public float f9460fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f9461EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f9462lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f9463EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f9464VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f9465RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public Clock f9466XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f9467zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public long f9468lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public long f9469ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int f9470sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public long f9471DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f9472RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f9473qkFVOXoB;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public long f9474Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f9475ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AudioTrack f9476ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f9477EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f9478puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Listener f9479zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f9480YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f9481LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public Method f9482zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int f9483AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public AudioTimestampPoller f9484jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public long f9485xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f9486qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public long f9487OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f9488zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f9489oBRSAaY;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f9490jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public long f9491hKqkFVOX;

    public interface Listener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo9903EcrQTnpuWeUzy(long j);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        void mo9904RSAaYb(long j, long j2, long j3, long j4);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        void mo9905ixm(long j);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo9906zyhKqkFVOX(int i, long j);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        void mo9907oBRSAaY(long j, long j2, long j3, long j4);
    }

    public AudioTrackPositionTracker(Listener listener) {
        this.f9479zyhKqkFVOX = (Listener) Assertions.m8066oBRSAaY(listener);
        try {
            this.f9482zyhKq = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f9456EcrQTnpuWeUzy = new long[10];
        this.f9466XoBRSAaYbLdHgw = Clock.f8126zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static boolean m9880RSAaYbLdHgwGP(int i) {
        if (Util.f8239zyhKqkFVOX < 23) {
            return i == 5 || i == 6;
        }
        return false;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m9881EcrQTnpuWeUzy() {
        return this.f9478puWeUzyhK && ((AudioTrack) Assertions.m8066oBRSAaY(this.f9476ixm)).getPlayState() == 2 && m9902oBRSAaY() == 0;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m9882DjtfZs(long j) {
        AudioTimestampPoller audioTimestampPoller = (AudioTimestampPoller) Assertions.m8066oBRSAaY(this.f9484jtfZsNJMlC);
        if (audioTimestampPoller.m9873jtfZsNJMlC(j)) {
            long jM9868RSAaYb = audioTimestampPoller.m9868RSAaYb();
            long jM9870ixm = audioTimestampPoller.m9870ixm();
            long jM9897jtfZsNJMlC = m9897jtfZsNJMlC();
            if (Math.abs(jM9868RSAaYb - j) > 5000000) {
                this.f9479zyhKqkFVOX.mo9907oBRSAaY(jM9870ixm, jM9868RSAaYb, j, jM9897jtfZsNJMlC);
                audioTimestampPoller.m9874qkFVOXoBRSAaY();
            } else if (Math.abs(Util.m8392npuWeUzy(jM9870ixm, this.f9486qkFVOXoBRSAaY) - jM9897jtfZsNJMlC) <= 5000000) {
                audioTimestampPoller.m9872zyhKqkFVOX();
            } else {
                this.f9479zyhKqkFVOX.mo9904RSAaYb(jM9870ixm, jM9868RSAaYb, j, jM9897jtfZsNJMlC);
                audioTimestampPoller.m9874qkFVOXoBRSAaY();
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long m9883RSAaYb(boolean z) {
        long jM9897jtfZsNJMlC;
        if (((AudioTrack) Assertions.m8066oBRSAaY(this.f9476ixm)).getPlayState() == 3) {
            m9890qkFVOXoB();
        }
        long jNanoTime = this.f9466XoBRSAaYbLdHgw.nanoTime() / 1000;
        AudioTimestampPoller audioTimestampPoller = (AudioTimestampPoller) Assertions.m8066oBRSAaY(this.f9484jtfZsNJMlC);
        boolean zM9875oBRSAaY = audioTimestampPoller.m9875oBRSAaY();
        if (zM9875oBRSAaY) {
            jM9897jtfZsNJMlC = Util.m8392npuWeUzy(audioTimestampPoller.m9870ixm(), this.f9486qkFVOXoBRSAaY) + Util.m8372Cixm(jNanoTime - audioTimestampPoller.m9868RSAaYb(), this.f9460fZsNJMl);
        } else {
            jM9897jtfZsNJMlC = this.f9483AaYbLdHgwGPDjtfZ == 0 ? m9897jtfZsNJMlC() : Util.m8372Cixm(this.f9457DjtfZs + jNanoTime, this.f9460fZsNJMl);
            if (!z) {
                jM9897jtfZsNJMlC = Math.max(0L, jM9897jtfZsNJMlC - this.f9472RSAaYbLdHgwGP);
            }
        }
        if (this.f9467zyhKqkFVO != zM9875oBRSAaY) {
            this.f9469ZsNJMlCixm = this.f9490jtfZsNJMlC;
            this.f9458lCixm = this.f9481LdHgwGPDjtfZsNJM;
        }
        long j = jNanoTime - this.f9469ZsNJMlCixm;
        if (j < 1000000) {
            long jM8372Cixm = this.f9458lCixm + Util.m8372Cixm(j, this.f9460fZsNJMl);
            long j2 = (j * 1000) / 1000000;
            jM9897jtfZsNJMlC = ((jM9897jtfZsNJMlC * j2) + ((1000 - j2) * jM8372Cixm)) / 1000;
        }
        if (!this.f9480YbLdHgwGPDjtfZsN) {
            long j3 = this.f9481LdHgwGPDjtfZsNJM;
            if (jM9897jtfZsNJMlC > j3) {
                this.f9480YbLdHgwGPDjtfZsN = true;
                this.f9479zyhKqkFVOX.mo9905ixm(this.f9466XoBRSAaYbLdHgw.mo8078zyhKqkFVOX() - Util.m8357npuWeUzy(Util.m8317RSAaYbLdHg(Util.m8357npuWeUzy(jM9897jtfZsNJMlC - j3), this.f9460fZsNJMl)));
            }
        }
        this.f9490jtfZsNJMlC = jNanoTime;
        this.f9481LdHgwGPDjtfZsNJM = jM9897jtfZsNJMlC;
        this.f9467zyhKqkFVO = zM9875oBRSAaY;
        return jM9897jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m9884fZsNJMl(long j) {
        return this.f9477EcrQTnpuWeUz != -9223372036854775807L && j > 0 && this.f9466XoBRSAaYbLdHgw.mo8075EcrQTnpuWeUzy() - this.f9477EcrQTnpuWeUz >= 200;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m9885EcrQTnpuWeU() {
        m9900OXoBRSAaYbL();
        if (this.f9491hKqkFVOX == -9223372036854775807L) {
            ((AudioTimestampPoller) Assertions.m8066oBRSAaY(this.f9484jtfZsNJMlC)).m9871puWeUzyhK();
            return true;
        }
        this.f9464VOXoBRSAa = m9902oBRSAaY();
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m9886lCixm() {
        return ((AudioTrack) Assertions.m8066oBRSAaY(this.f9476ixm)).getPlayState() == 3;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m9887lCixm(Clock clock) {
        this.f9466XoBRSAaYbLdHgw = clock;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m9888sNJMlCixm(long j) {
        AudioTrack audioTrack = (AudioTrack) Assertions.m8066oBRSAaY(this.f9476ixm);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f9478puWeUzyhK) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f9485xm = this.f9475ixm;
            }
            playbackHeadPosition += this.f9485xm;
        }
        if (Util.f8239zyhKqkFVOX <= 29) {
            if (playbackHeadPosition == 0 && this.f9475ixm > 0 && playState == 3) {
                if (this.f9477EcrQTnpuWeUz == -9223372036854775807L) {
                    this.f9477EcrQTnpuWeUz = j;
                    return;
                }
                return;
            }
            this.f9477EcrQTnpuWeUz = -9223372036854775807L;
        }
        long j2 = this.f9475ixm;
        if (j2 > playbackHeadPosition) {
            if (this.f9463EcrQTnpuWeU) {
                this.f9474Cixm += j2;
                this.f9463EcrQTnpuWeU = false;
            } else {
                this.f9468lCixm++;
            }
        }
        this.f9475ixm = playbackHeadPosition;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m9889DjtfZsNJMl(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.f9476ixm = audioTrack;
        this.f9459RSAaYb = i2;
        this.f9489oBRSAaY = i3;
        this.f9484jtfZsNJMlC = new AudioTimestampPoller(audioTrack);
        this.f9486qkFVOXoBRSAaY = audioTrack.getSampleRate();
        this.f9478puWeUzyhK = z && m9880RSAaYbLdHgwGP(i);
        boolean zM8413bLdHgwGPDjtfZs = Util.m8413bLdHgwGPDjtfZs(i);
        this.f9488zyhKqkFVOX = zM8413bLdHgwGPDjtfZs;
        this.f9462lCixm = zM8413bLdHgwGPDjtfZs ? Util.m8392npuWeUzy(i3 / i2, this.f9486qkFVOXoBRSAaY) : -9223372036854775807L;
        this.f9475ixm = 0L;
        this.f9468lCixm = 0L;
        this.f9463EcrQTnpuWeU = false;
        this.f9474Cixm = 0L;
        this.f9485xm = 0L;
        this.f9461EcrQTnpuWeU = false;
        this.f9491hKqkFVOX = -9223372036854775807L;
        this.f9477EcrQTnpuWeUz = -9223372036854775807L;
        this.f9487OXoBRSAaYbL = 0L;
        this.f9472RSAaYbLdHgwGP = 0L;
        this.f9460fZsNJMl = 1.0f;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m9890qkFVOXoB() {
        long jNanoTime = this.f9466XoBRSAaYbLdHgw.nanoTime() / 1000;
        if (jNanoTime - this.f9473qkFVOXoB >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
            long jM9897jtfZsNJMlC = m9897jtfZsNJMlC();
            if (jM9897jtfZsNJMlC != 0) {
                this.f9456EcrQTnpuWeUzy[this.f9470sNJMlCixm] = Util.m8317RSAaYbLdHg(jM9897jtfZsNJMlC, this.f9460fZsNJMl) - jNanoTime;
                this.f9470sNJMlCixm = (this.f9470sNJMlCixm + 1) % 10;
                int i = this.f9483AaYbLdHgwGPDjtfZ;
                if (i < 10) {
                    this.f9483AaYbLdHgwGPDjtfZ = i + 1;
                }
                this.f9473qkFVOXoB = jNanoTime;
                this.f9457DjtfZs = 0L;
                int i2 = 0;
                while (true) {
                    int i3 = this.f9483AaYbLdHgwGPDjtfZ;
                    if (i2 >= i3) {
                        break;
                    }
                    this.f9457DjtfZs += this.f9456EcrQTnpuWeUzy[i2] / ((long) i3);
                    i2++;
                }
            } else {
                return;
            }
        }
        if (this.f9478puWeUzyhK) {
            return;
        }
        m9882DjtfZs(jNanoTime);
        m9896zyhKq(jNanoTime);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m9891ixm(float f) {
        this.f9460fZsNJMl = f;
        AudioTimestampPoller audioTimestampPoller = this.f9484jtfZsNJMlC;
        if (audioTimestampPoller != null) {
            audioTimestampPoller.m9871puWeUzyhK();
        }
        m9900OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m9892ixm(long j) {
        return this.f9489oBRSAaY - ((int) (j - (m9902oBRSAaY() * ((long) this.f9459RSAaYb))));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m9893puWeUzyhK(long j) {
        return j > Util.m8359ZsNJMlCixm(m9883RSAaYb(false), this.f9486qkFVOXoBRSAaY) || m9881EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m9894zyhKqkFVOX() {
        this.f9463EcrQTnpuWeU = true;
        AudioTimestampPoller audioTimestampPoller = this.f9484jtfZsNJMlC;
        if (audioTimestampPoller != null) {
            audioTimestampPoller.m9867EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m9895YbLdHgwGPDjtfZsN(long j) {
        int playState = ((AudioTrack) Assertions.m8066oBRSAaY(this.f9476ixm)).getPlayState();
        if (this.f9478puWeUzyhK) {
            if (playState == 2) {
                this.f9461EcrQTnpuWeU = false;
                return false;
            }
            if (playState == 1 && m9902oBRSAaY() == 0) {
                return false;
            }
        }
        boolean z = this.f9461EcrQTnpuWeU;
        boolean zM9893puWeUzyhK = m9893puWeUzyhK(j);
        this.f9461EcrQTnpuWeU = zM9893puWeUzyhK;
        if (z && !zM9893puWeUzyhK && playState != 1) {
            this.f9479zyhKqkFVOX.mo9906zyhKqkFVOX(this.f9489oBRSAaY, Util.m8357npuWeUzy(this.f9462lCixm));
        }
        return true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m9896zyhKq(long j) {
        Method method;
        if (!this.f9488zyhKqkFVOX || (method = this.f9482zyhKq) == null || j - this.f9487OXoBRSAaYbL < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) Util.m8338lCixm((Integer) method.invoke(Assertions.m8066oBRSAaY(this.f9476ixm), null))).intValue()) * 1000) - this.f9462lCixm;
            this.f9472RSAaYbLdHgwGP = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f9472RSAaYbLdHgwGP = jMax;
            if (jMax > 5000000) {
                this.f9479zyhKqkFVOX.mo9903EcrQTnpuWeUzy(jMax);
                this.f9472RSAaYbLdHgwGP = 0L;
            }
        } catch (Exception unused) {
            this.f9482zyhKq = null;
        }
        this.f9487OXoBRSAaYbL = j;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long m9897jtfZsNJMlC() {
        return Util.m8392npuWeUzy(m9902oBRSAaY(), this.f9486qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m9898xm() {
        if (this.f9491hKqkFVOX != -9223372036854775807L) {
            this.f9491hKqkFVOX = Util.m8364zyhKq(this.f9466XoBRSAaYbLdHgw.mo8075EcrQTnpuWeUzy());
        }
        ((AudioTimestampPoller) Assertions.m8066oBRSAaY(this.f9484jtfZsNJMlC)).m9871puWeUzyhK();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m9899qkFVOXoBRSAaY(long j) {
        this.f9464VOXoBRSAa = m9902oBRSAaY();
        this.f9491hKqkFVOX = Util.m8364zyhKq(this.f9466XoBRSAaYbLdHgw.mo8075EcrQTnpuWeUzy());
        this.f9465RSAaY = j;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m9900OXoBRSAaYbL() {
        this.f9457DjtfZs = 0L;
        this.f9483AaYbLdHgwGPDjtfZ = 0;
        this.f9470sNJMlCixm = 0;
        this.f9473qkFVOXoB = 0L;
        this.f9490jtfZsNJMlC = 0L;
        this.f9469ZsNJMlCixm = 0L;
        this.f9480YbLdHgwGPDjtfZsN = false;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m9901zyhKqkFVOX() {
        m9900OXoBRSAaYbL();
        this.f9476ixm = null;
        this.f9484jtfZsNJMlC = null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long m9902oBRSAaY() {
        long jMo8075EcrQTnpuWeUzy = this.f9466XoBRSAaYbLdHgw.mo8075EcrQTnpuWeUzy();
        if (this.f9491hKqkFVOX != -9223372036854775807L) {
            if (((AudioTrack) Assertions.m8066oBRSAaY(this.f9476ixm)).getPlayState() == 2) {
                return this.f9464VOXoBRSAa;
            }
            return Math.min(this.f9465RSAaY, this.f9464VOXoBRSAa + Util.m8359ZsNJMlCixm(Util.m8372Cixm(Util.m8364zyhKq(jMo8075EcrQTnpuWeUzy) - this.f9491hKqkFVOX, this.f9460fZsNJMl), this.f9486qkFVOXoBRSAaY));
        }
        if (jMo8075EcrQTnpuWeUzy - this.f9471DjtfZsNJMl >= 5) {
            m9888sNJMlCixm(jMo8075EcrQTnpuWeUzy);
            this.f9471DjtfZsNJMl = jMo8075EcrQTnpuWeUzy;
        }
        return this.f9475ixm + this.f9474Cixm + (this.f9468lCixm << 32);
    }
}
