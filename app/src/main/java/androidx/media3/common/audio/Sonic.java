package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class Sonic {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f7996EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public short[] f7997DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float f7998RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public short[] f7999fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f8000EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final short[] f8001lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f8002lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f8003DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f8004RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f8005qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f8006ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final float f8007ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f8008puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f8009zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f8010YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public short[] f8011zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f8012jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int f8013xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f8014qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f8015OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f8016zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final float f8017oBRSAaY;

    public Sonic(int i, int i2, float f, float f2, int i3) {
        this.f8009zyhKqkFVOX = i;
        this.f7996EcrQTnpuWeUzy = i2;
        this.f8007ixm = f;
        this.f7998RSAaYb = f2;
        this.f8017oBRSAaY = i / i3;
        this.f8012jtfZsNJMlC = i / Sdk.SDKError.Reason.CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE;
        int i4 = i / 65;
        this.f8014qkFVOXoBRSAaY = i4;
        int i5 = i4 * 2;
        this.f8008puWeUzyhK = i5;
        this.f8001lCixm = new short[i5];
        this.f7999fZsNJMl = new short[i5 * i2];
        this.f7997DjtfZs = new short[i5 * i2];
        this.f8011zyhKq = new short[i5 * i2];
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m7981EcrQTnpuWeU(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m7982EcrQTnpuWeUzy(float f) {
        int iM7988sNJMlCixm;
        int i = this.f8010YbLdHgwGPDjtfZsN;
        if (i < this.f8008puWeUzyhK) {
            return;
        }
        int i2 = 0;
        do {
            if (this.f8015OXoBRSAaYbL > 0) {
                iM7988sNJMlCixm = m7993ixm(i2);
            } else {
                int iM8000qkFVOXoBRSAaY = m8000qkFVOXoBRSAaY(this.f7999fZsNJMl, i2);
                iM7988sNJMlCixm = ((double) f) > 1.0d ? iM8000qkFVOXoBRSAaY + m7988sNJMlCixm(this.f7999fZsNJMl, i2, f, iM8000qkFVOXoBRSAaY) : m7991qkFVOXoB(this.f7999fZsNJMl, i2, f, iM8000qkFVOXoBRSAaY);
            }
            i2 += iM7988sNJMlCixm;
        } while (this.f8008puWeUzyhK + i2 <= i);
        m7999xm(i2);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m7983DjtfZs() {
        return this.f8010YbLdHgwGPDjtfZsN * this.f7996EcrQTnpuWeUzy * 2;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m7984RSAaYb(short[] sArr, int i, int i2) {
        short[] sArrM7998jtfZsNJMlC = m7998jtfZsNJMlC(this.f7997DjtfZs, this.f8005qkFVOXoB, i2);
        this.f7997DjtfZs = sArrM7998jtfZsNJMlC;
        int i3 = this.f7996EcrQTnpuWeUzy;
        System.arraycopy(sArr, i * i3, sArrM7998jtfZsNJMlC, this.f8005qkFVOXoB * i3, i3 * i2);
        this.f8005qkFVOXoB += i2;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m7985fZsNJMl(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f7996EcrQTnpuWeUzy, this.f8005qkFVOXoB);
        shortBuffer.put(this.f7997DjtfZs, 0, this.f7996EcrQTnpuWeUzy * iMin);
        int i = this.f8005qkFVOXoB - iMin;
        this.f8005qkFVOXoB = i;
        short[] sArr = this.f7997DjtfZs;
        int i2 = this.f7996EcrQTnpuWeUzy;
        System.arraycopy(sArr, iMin * i2, sArr, 0, i * i2);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m7986lCixm() {
        this.f8010YbLdHgwGPDjtfZsN = 0;
        this.f8005qkFVOXoB = 0;
        this.f8004RSAaYbLdHgwGP = 0;
        this.f8000EcrQTnpuWeU = 0;
        this.f8016zyhKqkFVOX = 0;
        this.f8015OXoBRSAaYbL = 0;
        this.f8003DjtfZsNJMl = 0;
        this.f8006ixm = 0;
        this.f8002lCixm = 0;
        this.f8013xm = 0;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m7987lCixm(int i) {
        if (i == 0) {
            return;
        }
        short[] sArr = this.f8011zyhKq;
        int i2 = this.f7996EcrQTnpuWeUzy;
        System.arraycopy(sArr, i * i2, sArr, 0, (this.f8004RSAaYbLdHgwGP - i) * i2);
        this.f8004RSAaYbLdHgwGP -= i;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final int m7988sNJMlCixm(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f >= 2.0f) {
            i3 = (int) (i2 / (f - 1.0f));
        } else {
            this.f8015OXoBRSAaYbL = (int) ((i2 * (2.0f - f)) / (f - 1.0f));
            i3 = i2;
        }
        short[] sArrM7998jtfZsNJMlC = m7998jtfZsNJMlC(this.f7997DjtfZs, this.f8005qkFVOXoB, i3);
        this.f7997DjtfZs = sArrM7998jtfZsNJMlC;
        m7981EcrQTnpuWeU(i3, this.f7996EcrQTnpuWeUzy, sArrM7998jtfZsNJMlC, this.f8005qkFVOXoB, sArr, i, sArr, i + i2);
        this.f8005qkFVOXoB += i3;
        return i3;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m7989DjtfZsNJMl() {
        int i;
        int i2 = this.f8010YbLdHgwGPDjtfZsN;
        float f = this.f8007ixm;
        float f2 = this.f7998RSAaYb;
        int i3 = this.f8005qkFVOXoB + ((int) ((((i2 / (f / f2)) + this.f8004RSAaYbLdHgwGP) / (this.f8017oBRSAaY * f2)) + 0.5f));
        this.f7999fZsNJMl = m7998jtfZsNJMlC(this.f7999fZsNJMl, i2, (this.f8008puWeUzyhK * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.f8008puWeUzyhK;
            int i5 = this.f7996EcrQTnpuWeUzy;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.f7999fZsNJMl[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.f8010YbLdHgwGPDjtfZsN += i * 2;
        m8001OXoBRSAaYbL();
        if (this.f8005qkFVOXoB > i3) {
            this.f8005qkFVOXoB = i3;
        }
        this.f8010YbLdHgwGPDjtfZsN = 0;
        this.f8015OXoBRSAaYbL = 0;
        this.f8004RSAaYbLdHgwGP = 0;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m7990RSAaYbLdHgwGP(int i) {
        int i2 = this.f8005qkFVOXoB - i;
        short[] sArrM7998jtfZsNJMlC = m7998jtfZsNJMlC(this.f8011zyhKq, this.f8004RSAaYbLdHgwGP, i2);
        this.f8011zyhKq = sArrM7998jtfZsNJMlC;
        short[] sArr = this.f7997DjtfZs;
        int i3 = this.f7996EcrQTnpuWeUzy;
        System.arraycopy(sArr, i * i3, sArrM7998jtfZsNJMlC, this.f8004RSAaYbLdHgwGP * i3, i3 * i2);
        this.f8005qkFVOXoB = i;
        this.f8004RSAaYbLdHgwGP += i2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m7991qkFVOXoB(short[] sArr, int i, float f, int i2) {
        int i3;
        if (f < 0.5f) {
            i3 = (int) ((i2 * f) / (1.0f - f));
        } else {
            this.f8015OXoBRSAaYbL = (int) ((i2 * ((2.0f * f) - 1.0f)) / (1.0f - f));
            i3 = i2;
        }
        int i4 = i2 + i3;
        short[] sArrM7998jtfZsNJMlC = m7998jtfZsNJMlC(this.f7997DjtfZs, this.f8005qkFVOXoB, i4);
        this.f7997DjtfZs = sArrM7998jtfZsNJMlC;
        int i5 = this.f7996EcrQTnpuWeUzy;
        System.arraycopy(sArr, i * i5, sArrM7998jtfZsNJMlC, this.f8005qkFVOXoB * i5, i5 * i2);
        m7981EcrQTnpuWeU(i3, this.f7996EcrQTnpuWeUzy, this.f7997DjtfZs, this.f8005qkFVOXoB + i2, sArr, i + i2, sArr, i);
        this.f8005qkFVOXoB += i4;
        return i3;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m7992ixm(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i = this.f7996EcrQTnpuWeUzy;
        int i2 = iRemaining / i;
        short[] sArrM7998jtfZsNJMlC = m7998jtfZsNJMlC(this.f7999fZsNJMl, this.f8010YbLdHgwGPDjtfZsN, i2);
        this.f7999fZsNJMl = sArrM7998jtfZsNJMlC;
        shortBuffer.get(sArrM7998jtfZsNJMlC, this.f8010YbLdHgwGPDjtfZsN * this.f7996EcrQTnpuWeUzy, ((i * i2) * 2) / 2);
        this.f8010YbLdHgwGPDjtfZsN += i2;
        m8001OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m7993ixm(int i) {
        int iMin = Math.min(this.f8008puWeUzyhK, this.f8015OXoBRSAaYbL);
        m7984RSAaYb(this.f7999fZsNJMl, i, iMin);
        this.f8015OXoBRSAaYbL -= iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m7994puWeUzyhK(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.f7996EcrQTnpuWeUzy;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i6 * i2) {
                i7 = i2;
                i6 = iAbs;
            }
            if (iAbs * i5 > i8 * i2) {
                i5 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.f8002lCixm = i6 / i7;
        this.f8013xm = i8 / i5;
        return i7;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m7995zyhKqkFVOX(float f, int i) {
        int i2;
        int i3;
        if (this.f8005qkFVOXoB == i) {
            return;
        }
        int i4 = this.f8009zyhKqkFVOX;
        int i5 = (int) (i4 / f);
        while (true) {
            if (i5 <= 16384 && i4 <= 16384) {
                break;
            }
            i5 /= 2;
            i4 /= 2;
        }
        m7990RSAaYbLdHgwGP(i);
        int i6 = 0;
        while (true) {
            int i7 = this.f8004RSAaYbLdHgwGP;
            if (i6 >= i7 - 1) {
                m7987lCixm(i7 - 1);
                return;
            }
            while (true) {
                i2 = this.f8000EcrQTnpuWeU;
                int i8 = (i2 + 1) * i5;
                i3 = this.f8016zyhKqkFVOX;
                if (i8 <= i3 * i4) {
                    break;
                }
                this.f7997DjtfZs = m7998jtfZsNJMlC(this.f7997DjtfZs, this.f8005qkFVOXoB, 1);
                int i9 = 0;
                while (true) {
                    int i10 = this.f7996EcrQTnpuWeUzy;
                    if (i9 < i10) {
                        this.f7997DjtfZs[(this.f8005qkFVOXoB * i10) + i9] = m7997zyhKq(this.f8011zyhKq, (i10 * i6) + i9, i4, i5);
                        i9++;
                    }
                }
                this.f8016zyhKqkFVOX++;
                this.f8005qkFVOXoB++;
            }
            int i11 = i2 + 1;
            this.f8000EcrQTnpuWeU = i11;
            if (i11 == i4) {
                this.f8000EcrQTnpuWeU = 0;
                Assertions.m8065qkFVOXoBRSAaY(i3 == i5);
                this.f8016zyhKqkFVOX = 0;
            }
            i6++;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int m7996YbLdHgwGPDjtfZsN() {
        return this.f8005qkFVOXoB * this.f7996EcrQTnpuWeUzy * 2;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final short m7997zyhKq(short[] sArr, int i, int i2, int i3) {
        short s = sArr[i];
        short s2 = sArr[i + this.f7996EcrQTnpuWeUzy];
        int i4 = this.f8016zyhKqkFVOX * i2;
        int i5 = this.f8000EcrQTnpuWeU;
        int i6 = i5 * i3;
        int i7 = (i5 + 1) * i3;
        int i8 = i7 - i4;
        int i9 = i7 - i6;
        return (short) (((s * i8) + ((i9 - i8) * s2)) / i9);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final short[] m7998jtfZsNJMlC(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.f7996EcrQTnpuWeUzy;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m7999xm(int i) {
        int i2 = this.f8010YbLdHgwGPDjtfZsN - i;
        short[] sArr = this.f7999fZsNJMl;
        int i3 = this.f7996EcrQTnpuWeUzy;
        System.arraycopy(sArr, i * i3, sArr, 0, i3 * i2);
        this.f8010YbLdHgwGPDjtfZsN = i2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m8000qkFVOXoBRSAaY(short[] sArr, int i) {
        int iM7994puWeUzyhK;
        int i2 = this.f8009zyhKqkFVOX;
        int i3 = i2 > 4000 ? i2 / Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE : 1;
        if (this.f7996EcrQTnpuWeUzy == 1 && i3 == 1) {
            iM7994puWeUzyhK = m7994puWeUzyhK(sArr, i, this.f8012jtfZsNJMlC, this.f8014qkFVOXoBRSAaY);
        } else {
            m8003oBRSAaY(sArr, i, i3);
            int iM7994puWeUzyhK2 = m7994puWeUzyhK(this.f8001lCixm, 0, this.f8012jtfZsNJMlC / i3, this.f8014qkFVOXoBRSAaY / i3);
            if (i3 != 1) {
                int i4 = iM7994puWeUzyhK2 * i3;
                int i5 = i3 * 4;
                int i6 = i4 - i5;
                int i7 = i4 + i5;
                int i8 = this.f8012jtfZsNJMlC;
                if (i6 < i8) {
                    i6 = i8;
                }
                int i9 = this.f8014qkFVOXoBRSAaY;
                if (i7 > i9) {
                    i7 = i9;
                }
                if (this.f7996EcrQTnpuWeUzy == 1) {
                    iM7994puWeUzyhK = m7994puWeUzyhK(sArr, i, i6, i7);
                } else {
                    m8003oBRSAaY(sArr, i, 1);
                    iM7994puWeUzyhK = m7994puWeUzyhK(this.f8001lCixm, 0, i6, i7);
                }
            } else {
                iM7994puWeUzyhK = iM7994puWeUzyhK2;
            }
        }
        int i10 = m8002zyhKqkFVOX(this.f8002lCixm, this.f8013xm) ? this.f8003DjtfZsNJMl : iM7994puWeUzyhK;
        this.f8006ixm = this.f8002lCixm;
        this.f8003DjtfZsNJMl = iM7994puWeUzyhK;
        return i10;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m8001OXoBRSAaYbL() {
        int i = this.f8005qkFVOXoB;
        float f = this.f8007ixm;
        float f2 = this.f7998RSAaYb;
        float f3 = f / f2;
        float f4 = this.f8017oBRSAaY * f2;
        double d = f3;
        if (d > 1.00001d || d < 0.99999d) {
            m7982EcrQTnpuWeUzy(f3);
        } else {
            m7984RSAaYb(this.f7999fZsNJMl, 0, this.f8010YbLdHgwGPDjtfZsN);
            this.f8010YbLdHgwGPDjtfZsN = 0;
        }
        if (f4 != 1.0f) {
            m7995zyhKqkFVOX(f4, i);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m8002zyhKqkFVOX(int i, int i2) {
        return i != 0 && this.f8003DjtfZsNJMl != 0 && i2 <= i * 3 && i * 2 > this.f8006ixm * 3;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m8003oBRSAaY(short[] sArr, int i, int i2) {
        int i3 = this.f8008puWeUzyhK / i2;
        int i4 = this.f7996EcrQTnpuWeUzy;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.f8001lCixm[i7] = (short) (i8 / i5);
        }
    }
}
