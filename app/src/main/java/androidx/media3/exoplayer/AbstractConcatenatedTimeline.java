package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.source.ShuffleOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractConcatenatedTimeline extends Timeline {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ShuffleOrder f8684jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f8685qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f8686oBRSAaY;

    public AbstractConcatenatedTimeline(boolean z, ShuffleOrder shuffleOrder) {
        this.f8685qkFVOXoBRSAaY = z;
        this.f8684jtfZsNJMlC = shuffleOrder;
        this.f8686oBRSAaY = shuffleOrder.getLength();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static Object m8819sNJMlCixm(Object obj) {
        return ((Pair) obj).first;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static Object m8820xm(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static Object m8821hKqkFVOX(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo7772EcrQTnpuWeUzy(Object obj) {
        int iMo7772EcrQTnpuWeUzy;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objM8819sNJMlCixm = m8819sNJMlCixm(obj);
        Object objM8820xm = m8820xm(obj);
        int iMo8825DjtfZsNJMl = mo8825DjtfZsNJMl(objM8819sNJMlCixm);
        if (iMo8825DjtfZsNJMl == -1 || (iMo7772EcrQTnpuWeUzy = mo8830jtfZsNJMlC(iMo8825DjtfZsNJMl).mo7772EcrQTnpuWeUzy(objM8820xm)) == -1) {
            return -1;
        }
        return mo8827EcrQTnpuWeUz(iMo8825DjtfZsNJMl) + iMo7772EcrQTnpuWeUzy;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public int mo7773DjtfZs(int i, int i2, boolean z) {
        if (this.f8685qkFVOXoBRSAaY) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iMo8824lCixm = mo8824lCixm(i);
        int iMo8822VOXoBRSAa = mo8822VOXoBRSAa(iMo8824lCixm);
        int iMo7773DjtfZs = mo8830jtfZsNJMlC(iMo8824lCixm).mo7773DjtfZs(i - iMo8822VOXoBRSAa, i2 != 2 ? i2 : 0, z);
        if (iMo7773DjtfZs != -1) {
            return iMo8822VOXoBRSAa + iMo7773DjtfZs;
        }
        int iM8828LdHgwGPDjtfZsNJM = m8828LdHgwGPDjtfZsNJM(iMo8824lCixm, z);
        while (iM8828LdHgwGPDjtfZsNJM != -1 && mo8830jtfZsNJMlC(iM8828LdHgwGPDjtfZsNJM).m7847zyhKqkFVOX()) {
            iM8828LdHgwGPDjtfZsNJM = m8828LdHgwGPDjtfZsNJM(iM8828LdHgwGPDjtfZsNJM, z);
        }
        if (iM8828LdHgwGPDjtfZsNJM != -1) {
            return mo8822VOXoBRSAa(iM8828LdHgwGPDjtfZsNJM) + mo8830jtfZsNJMlC(iM8828LdHgwGPDjtfZsNJM).mo7778ixm(z);
        }
        if (i2 == 2) {
            return mo7778ixm(z);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public abstract int mo8822VOXoBRSAa(int i);

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int m8823RSAaY(int i, boolean z) {
        if (z) {
            return this.f8684jtfZsNJMlC.mo11116RSAaYb(i);
        }
        if (i < this.f8686oBRSAaY - 1) {
            return i + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public abstract int mo8824lCixm(int i);

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public abstract int mo8825DjtfZsNJMl(Object obj);

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
        int iMo8824lCixm = mo8824lCixm(i);
        int iMo8822VOXoBRSAa = mo8822VOXoBRSAa(iMo8824lCixm);
        int iMo8827EcrQTnpuWeUz = mo8827EcrQTnpuWeUz(iMo8824lCixm);
        mo8830jtfZsNJMlC(iMo8824lCixm).mo7776RSAaYbLdHgwGP(i - iMo8822VOXoBRSAa, window, j);
        Object objMo8829AaYbLdHgwGPDjtfZ = mo8829AaYbLdHgwGPDjtfZ(iMo8824lCixm);
        if (!Timeline.Window.f7818zyhKqkFVOX.equals(window.f7831zyhKqkFVOX)) {
            objMo8829AaYbLdHgwGPDjtfZ = m8821hKqkFVOX(objMo8829AaYbLdHgwGPDjtfZ, window.f7831zyhKqkFVOX);
        }
        window.f7831zyhKqkFVOX = objMo8829AaYbLdHgwGPDjtfZ;
        window.f7833zyhKq += iMo8827EcrQTnpuWeUz;
        window.f7827RSAaYbLdHgwGP += iMo8827EcrQTnpuWeUz;
        return window;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final Object mo7777qkFVOXoB(int i) {
        int iMo8826ixm = mo8826ixm(i);
        return m8821hKqkFVOX(mo8829AaYbLdHgwGPDjtfZ(iMo8826ixm), mo8830jtfZsNJMlC(iMo8826ixm).mo7777qkFVOXoB(i - mo8827EcrQTnpuWeUz(iMo8826ixm)));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public abstract int mo8826ixm(int i);

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo7778ixm(boolean z) {
        int i = this.f8686oBRSAaY;
        if (i == 0) {
            return -1;
        }
        if (this.f8685qkFVOXoBRSAaY) {
            z = false;
        }
        int iMo11119jtfZsNJMlC = z ? this.f8684jtfZsNJMlC.mo11119jtfZsNJMlC() : i - 1;
        while (mo8830jtfZsNJMlC(iMo11119jtfZsNJMlC).m7847zyhKqkFVOX()) {
            iMo11119jtfZsNJMlC = m8828LdHgwGPDjtfZsNJM(iMo11119jtfZsNJMlC, z);
            if (iMo11119jtfZsNJMlC == -1) {
                return -1;
            }
        }
        return mo8822VOXoBRSAa(iMo11119jtfZsNJMlC) + mo8830jtfZsNJMlC(iMo11119jtfZsNJMlC).mo7778ixm(z);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public abstract int mo8827EcrQTnpuWeUz(int i);

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final Timeline.Period mo7779puWeUzyhK(Object obj, Timeline.Period period) {
        Object objM8819sNJMlCixm = m8819sNJMlCixm(obj);
        Object objM8820xm = m8820xm(obj);
        int iMo8825DjtfZsNJMl = mo8825DjtfZsNJMl(objM8819sNJMlCixm);
        int iMo8822VOXoBRSAa = mo8822VOXoBRSAa(iMo8825DjtfZsNJMl);
        mo8830jtfZsNJMlC(iMo8825DjtfZsNJMl).mo7779puWeUzyhK(objM8820xm, period);
        period.f7796ixm += iMo8822VOXoBRSAa;
        period.f7794EcrQTnpuWeUzy = obj;
        return period;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo7780zyhKqkFVOX(boolean z) {
        if (this.f8686oBRSAaY == 0) {
            return -1;
        }
        if (this.f8685qkFVOXoBRSAaY) {
            z = false;
        }
        int iMo11115EcrQTnpuWeUzy = z ? this.f8684jtfZsNJMlC.mo11115EcrQTnpuWeUzy() : 0;
        while (mo8830jtfZsNJMlC(iMo11115EcrQTnpuWeUzy).m7847zyhKqkFVOX()) {
            iMo11115EcrQTnpuWeUzy = m8823RSAaY(iMo11115EcrQTnpuWeUzy, z);
            if (iMo11115EcrQTnpuWeUzy == -1) {
                return -1;
            }
        }
        return mo8822VOXoBRSAa(iMo11115EcrQTnpuWeUzy) + mo8830jtfZsNJMlC(iMo11115EcrQTnpuWeUzy).mo7780zyhKqkFVOX(z);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int m8828LdHgwGPDjtfZsNJM(int i, boolean z) {
        if (z) {
            return this.f8684jtfZsNJMlC.mo11117ixm(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public abstract Object mo8829AaYbLdHgwGPDjtfZ(int i);

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
        int iMo8826ixm = mo8826ixm(i);
        int iMo8822VOXoBRSAa = mo8822VOXoBRSAa(iMo8826ixm);
        mo8830jtfZsNJMlC(iMo8826ixm).mo7781qkFVOXoBRSAaY(i - mo8827EcrQTnpuWeUz(iMo8826ixm), period, z);
        period.f7796ixm += iMo8822VOXoBRSAa;
        if (z) {
            period.f7794EcrQTnpuWeUzy = m8821hKqkFVOX(mo8829AaYbLdHgwGPDjtfZ(iMo8826ixm), Assertions.m8066oBRSAaY(period.f7794EcrQTnpuWeUzy));
        }
        return period;
    }

    @Override // androidx.media3.common.Timeline
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public int mo7782oBRSAaY(int i, int i2, boolean z) {
        if (this.f8685qkFVOXoBRSAaY) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iMo8824lCixm = mo8824lCixm(i);
        int iMo8822VOXoBRSAa = mo8822VOXoBRSAa(iMo8824lCixm);
        int iMo7782oBRSAaY = mo8830jtfZsNJMlC(iMo8824lCixm).mo7782oBRSAaY(i - iMo8822VOXoBRSAa, i2 != 2 ? i2 : 0, z);
        if (iMo7782oBRSAaY != -1) {
            return iMo8822VOXoBRSAa + iMo7782oBRSAaY;
        }
        int iM8823RSAaY = m8823RSAaY(iMo8824lCixm, z);
        while (iM8823RSAaY != -1 && mo8830jtfZsNJMlC(iM8823RSAaY).m7847zyhKqkFVOX()) {
            iM8823RSAaY = m8823RSAaY(iM8823RSAaY, z);
        }
        if (iM8823RSAaY != -1) {
            return mo8822VOXoBRSAa(iM8823RSAaY) + mo8830jtfZsNJMlC(iM8823RSAaY).mo7780zyhKqkFVOX(z);
        }
        if (i2 == 2) {
            return mo7780zyhKqkFVOX(z);
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public abstract Timeline mo8830jtfZsNJMlC(int i);
}
