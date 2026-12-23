package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.container.ParsableNalUnitBitArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class H264Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f13173EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f13174DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public TrackOutput f13176fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public String f13177lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f13180ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SeiReader f13182zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public SampleReader f13183YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f13184zyhKq;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f13186qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean[] f13181puWeUzyhK = new boolean[3];

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13175RSAaYb = new NalUnitTargetBuffer(7, 128);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13187oBRSAaY = new NalUnitTargetBuffer(8, 128);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final NalUnitTargetBuffer f13185jtfZsNJMlC = new NalUnitTargetBuffer(6, 128);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f13179qkFVOXoB = -9223372036854775807L;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final ParsableByteArray f13178RSAaYbLdHgwGP = new ParsableByteArray();

    public static final class SampleReader {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f13188EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public long f13189DjtfZs;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public long f13191fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public long f13192EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f13193lCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public boolean f13194DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean f13195RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public SliceHeaderData f13196qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean f13197ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f13198puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TrackOutput f13199zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean f13200YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public SliceHeaderData f13201zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final ParsableNalUnitBitArray f13202jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public byte[] f13203qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public boolean f13204OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public long f13205zyhKqkFVOX;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final SparseArray f13190RSAaYb = new SparseArray();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final SparseArray f13206oBRSAaY = new SparseArray();

        public static final class SliceHeaderData {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public boolean f13207EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
            public int f13208DjtfZs;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public int f13209RSAaYb;

            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
            public boolean f13210fZsNJMl;

            /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
            public int f13211EcrQTnpuWeU;

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public boolean f13212lCixm;

            /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
            public int f13213RSAaYbLdHgwGP;

            /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
            public int f13214qkFVOXoB;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public NalUnitUtil.SpsData f13215ixm;

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public boolean f13216puWeUzyhK;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public boolean f13217zyhKqkFVOX;

            /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
            public boolean f13218YbLdHgwGPDjtfZsN;

            /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
            public int f13219zyhKq;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public int f13220jtfZsNJMlC;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public int f13221qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public int f13222oBRSAaY;

            private SliceHeaderData() {
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public void m13203EcrQTnpuWeUzy() {
                this.f13207EcrQTnpuWeUzy = false;
                this.f13217zyhKqkFVOX = false;
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public boolean m13204RSAaYb() {
                if (!this.f13207EcrQTnpuWeUzy) {
                    return false;
                }
                int i = this.f13222oBRSAaY;
                return i == 7 || i == 2;
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public final boolean m13205ixm(SliceHeaderData sliceHeaderData) {
                int i;
                int i2;
                int i3;
                boolean z;
                if (!this.f13217zyhKqkFVOX) {
                    return false;
                }
                if (!sliceHeaderData.f13217zyhKqkFVOX) {
                    return true;
                }
                NalUnitUtil.SpsData spsData = (NalUnitUtil.SpsData) Assertions.m8060lCixm(this.f13215ixm);
                NalUnitUtil.SpsData spsData2 = (NalUnitUtil.SpsData) Assertions.m8060lCixm(sliceHeaderData.f13215ixm);
                return (this.f13220jtfZsNJMlC == sliceHeaderData.f13220jtfZsNJMlC && this.f13221qkFVOXoBRSAaY == sliceHeaderData.f13221qkFVOXoBRSAaY && this.f13216puWeUzyhK == sliceHeaderData.f13216puWeUzyhK && (!this.f13212lCixm || !sliceHeaderData.f13212lCixm || this.f13210fZsNJMl == sliceHeaderData.f13210fZsNJMl) && (((i = this.f13209RSAaYb) == (i2 = sliceHeaderData.f13209RSAaYb) || (i != 0 && i2 != 0)) && (((i3 = spsData.f8294zyhKq) != 0 || spsData2.f8294zyhKq != 0 || (this.f13214qkFVOXoB == sliceHeaderData.f13214qkFVOXoB && this.f13219zyhKq == sliceHeaderData.f13219zyhKq)) && ((i3 != 1 || spsData2.f8294zyhKq != 1 || (this.f13213RSAaYbLdHgwGP == sliceHeaderData.f13213RSAaYbLdHgwGP && this.f13211EcrQTnpuWeU == sliceHeaderData.f13211EcrQTnpuWeU)) && (z = this.f13218YbLdHgwGPDjtfZsN) == sliceHeaderData.f13218YbLdHgwGPDjtfZsN && (!z || this.f13208DjtfZs == sliceHeaderData.f13208DjtfZs))))) ? false : true;
            }

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public void m13206jtfZsNJMlC(int i) {
                this.f13222oBRSAaY = i;
                this.f13207EcrQTnpuWeUzy = true;
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public void m13207oBRSAaY(NalUnitUtil.SpsData spsData, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f13215ixm = spsData;
                this.f13209RSAaYb = i;
                this.f13222oBRSAaY = i2;
                this.f13220jtfZsNJMlC = i3;
                this.f13221qkFVOXoBRSAaY = i4;
                this.f13216puWeUzyhK = z;
                this.f13212lCixm = z2;
                this.f13210fZsNJMl = z3;
                this.f13218YbLdHgwGPDjtfZsN = z4;
                this.f13208DjtfZs = i5;
                this.f13214qkFVOXoB = i6;
                this.f13219zyhKq = i7;
                this.f13213RSAaYbLdHgwGP = i8;
                this.f13211EcrQTnpuWeU = i9;
                this.f13217zyhKqkFVOX = true;
                this.f13207EcrQTnpuWeUzy = true;
            }
        }

        public SampleReader(TrackOutput trackOutput, boolean z, boolean z2) {
            this.f13199zyhKqkFVOX = trackOutput;
            this.f13188EcrQTnpuWeUzy = z;
            this.f13197ixm = z2;
            this.f13196qkFVOXoB = new SliceHeaderData();
            this.f13201zyhKq = new SliceHeaderData();
            byte[] bArr = new byte[128];
            this.f13203qkFVOXoBRSAaY = bArr;
            this.f13202jtfZsNJMlC = new ParsableNalUnitBitArray(bArr, 0, 0);
            m13197puWeUzyhK();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m13192EcrQTnpuWeUzy(long j) {
            m13195lCixm();
            this.f13191fZsNJMl = j;
            m13201oBRSAaY(0);
            this.f13195RSAaYbLdHgwGP = false;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m13193RSAaYb() {
            return this.f13197ixm;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m13194fZsNJMl(long j, int i, long j2, boolean z) {
            this.f13193lCixm = i;
            this.f13189DjtfZs = j2;
            this.f13191fZsNJMl = j;
            this.f13194DjtfZsNJMl = z;
            if (!this.f13188EcrQTnpuWeUzy || i != 1) {
                if (!this.f13197ixm) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            SliceHeaderData sliceHeaderData = this.f13196qkFVOXoB;
            this.f13196qkFVOXoB = this.f13201zyhKq;
            this.f13201zyhKq = sliceHeaderData;
            sliceHeaderData.m13203EcrQTnpuWeUzy();
            this.f13198puWeUzyhK = 0;
            this.f13200YbLdHgwGPDjtfZsN = true;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m13195lCixm() {
            boolean zM13204RSAaYb = this.f13188EcrQTnpuWeUzy ? this.f13201zyhKq.m13204RSAaYb() : this.f13194DjtfZsNJMl;
            boolean z = this.f13204OXoBRSAaYbL;
            int i = this.f13193lCixm;
            boolean z2 = true;
            if (i != 5 && (!zM13204RSAaYb || i != 1)) {
                z2 = false;
            }
            this.f13204OXoBRSAaYbL = z | z2;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m13196ixm(long j, int i, boolean z) {
            if (this.f13193lCixm == 9 || (this.f13197ixm && this.f13201zyhKq.m13205ixm(this.f13196qkFVOXoB))) {
                if (z && this.f13195RSAaYbLdHgwGP) {
                    m13201oBRSAaY(i + ((int) (j - this.f13191fZsNJMl)));
                }
                this.f13192EcrQTnpuWeU = this.f13191fZsNJMl;
                this.f13205zyhKqkFVOX = this.f13189DjtfZs;
                this.f13204OXoBRSAaYbL = false;
                this.f13195RSAaYbLdHgwGP = true;
            }
            m13195lCixm();
            return this.f13204OXoBRSAaYbL;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m13197puWeUzyhK() {
            this.f13200YbLdHgwGPDjtfZsN = false;
            this.f13195RSAaYbLdHgwGP = false;
            this.f13201zyhKq.m13203EcrQTnpuWeUzy();
        }

        /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x0109  */
        /* JADX WARN: Code duplicated, block: B:54:0x010c  */
        /* JADX WARN: Code duplicated, block: B:56:0x0110  */
        /* JADX WARN: Code duplicated, block: B:59:0x011a  */
        /* JADX WARN: Code duplicated, block: B:60:0x0123  */
        /* JADX WARN: Code duplicated, block: B:63:0x0129  */
        /* JADX WARN: Code duplicated, block: B:66:0x0134  */
        /* JADX WARN: Code duplicated, block: B:76:0x0161  */
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m13198zyhKqkFVOX(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean zM8464RSAaYb;
            boolean z3;
            int iM8468puWeUzyhK;
            int i3;
            int i4;
            int iM8472qkFVOXoBRSAaY;
            int i5;
            int iM8472qkFVOXoBRSAaY2;
            int iM8473oBRSAaY;
            if (this.f13200YbLdHgwGPDjtfZsN) {
                int i6 = i2 - i;
                byte[] bArr2 = this.f13203qkFVOXoBRSAaY;
                int length = bArr2.length;
                int i7 = this.f13198puWeUzyhK;
                if (length < i7 + i6) {
                    this.f13203qkFVOXoBRSAaY = Arrays.copyOf(bArr2, (i7 + i6) * 2);
                }
                System.arraycopy(bArr, i, this.f13203qkFVOXoBRSAaY, this.f13198puWeUzyhK, i6);
                int i8 = this.f13198puWeUzyhK + i6;
                this.f13198puWeUzyhK = i8;
                this.f13202jtfZsNJMlC.m8466lCixm(this.f13203qkFVOXoBRSAaY, 0, i8);
                if (this.f13202jtfZsNJMlC.m8462EcrQTnpuWeUzy(8)) {
                    this.f13202jtfZsNJMlC.m8470YbLdHgwGPDjtfZsN();
                    int iM8473oBRSAaY2 = this.f13202jtfZsNJMlC.m8473oBRSAaY(2);
                    this.f13202jtfZsNJMlC.m8463DjtfZs(5);
                    if (this.f13202jtfZsNJMlC.m8467ixm()) {
                        this.f13202jtfZsNJMlC.m8468puWeUzyhK();
                        if (this.f13202jtfZsNJMlC.m8467ixm()) {
                            int iM8468puWeUzyhK2 = this.f13202jtfZsNJMlC.m8468puWeUzyhK();
                            if (!this.f13197ixm) {
                                this.f13200YbLdHgwGPDjtfZsN = false;
                                this.f13201zyhKq.m13206jtfZsNJMlC(iM8468puWeUzyhK2);
                                return;
                            }
                            if (this.f13202jtfZsNJMlC.m8467ixm()) {
                                int iM8468puWeUzyhK3 = this.f13202jtfZsNJMlC.m8468puWeUzyhK();
                                if (this.f13206oBRSAaY.indexOfKey(iM8468puWeUzyhK3) < 0) {
                                    this.f13200YbLdHgwGPDjtfZsN = false;
                                    return;
                                }
                                NalUnitUtil.PpsData ppsData = (NalUnitUtil.PpsData) this.f13206oBRSAaY.get(iM8468puWeUzyhK3);
                                NalUnitUtil.SpsData spsData = (NalUnitUtil.SpsData) this.f13190RSAaYb.get(ppsData.f8277EcrQTnpuWeUzy);
                                if (spsData.f8293YbLdHgwGPDjtfZsN) {
                                    if (!this.f13202jtfZsNJMlC.m8462EcrQTnpuWeUzy(2)) {
                                        return;
                                    } else {
                                        this.f13202jtfZsNJMlC.m8463DjtfZs(2);
                                    }
                                }
                                if (this.f13202jtfZsNJMlC.m8462EcrQTnpuWeUzy(spsData.f8288qkFVOXoB)) {
                                    int iM8473oBRSAaY3 = this.f13202jtfZsNJMlC.m8473oBRSAaY(spsData.f8288qkFVOXoB);
                                    if (!spsData.f8281DjtfZs) {
                                        if (this.f13202jtfZsNJMlC.m8462EcrQTnpuWeUzy(1)) {
                                            boolean zM8464RSAaYb2 = this.f13202jtfZsNJMlC.m8464RSAaYb();
                                            if (!zM8464RSAaYb2) {
                                                z = zM8464RSAaYb2;
                                                z2 = false;
                                            } else {
                                                if (!this.f13202jtfZsNJMlC.m8462EcrQTnpuWeUzy(1)) {
                                                    return;
                                                }
                                                z = zM8464RSAaYb2;
                                                z2 = true;
                                                zM8464RSAaYb = this.f13202jtfZsNJMlC.m8464RSAaYb();
                                            }
                                            if (this.f13193lCixm == 5) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                iM8468puWeUzyhK = 0;
                                            } else if (!this.f13202jtfZsNJMlC.m8467ixm()) {
                                                return;
                                            } else {
                                                iM8468puWeUzyhK = this.f13202jtfZsNJMlC.m8468puWeUzyhK();
                                            }
                                            i3 = spsData.f8294zyhKq;
                                            if (i3 != 0) {
                                                if (this.f13202jtfZsNJMlC.m8462EcrQTnpuWeUzy(spsData.f8287RSAaYbLdHgwGP)) {
                                                    iM8473oBRSAaY = this.f13202jtfZsNJMlC.m8473oBRSAaY(spsData.f8287RSAaYbLdHgwGP);
                                                    if (ppsData.f8278ixm || z) {
                                                        i4 = iM8473oBRSAaY;
                                                        iM8472qkFVOXoBRSAaY = 0;
                                                    } else {
                                                        if (!this.f13202jtfZsNJMlC.m8467ixm()) {
                                                            return;
                                                        }
                                                        iM8472qkFVOXoBRSAaY = this.f13202jtfZsNJMlC.m8472qkFVOXoBRSAaY();
                                                        i4 = iM8473oBRSAaY;
                                                        i5 = 0;
                                                    }
                                                    iM8472qkFVOXoBRSAaY2 = i5;
                                                    this.f13201zyhKq.m13207oBRSAaY(spsData, iM8473oBRSAaY2, iM8468puWeUzyhK2, iM8473oBRSAaY3, iM8468puWeUzyhK3, z, z2, zM8464RSAaYb, z3, iM8468puWeUzyhK, i4, iM8472qkFVOXoBRSAaY, i5, iM8472qkFVOXoBRSAaY2);
                                                    this.f13200YbLdHgwGPDjtfZsN = false;
                                                }
                                                return;
                                            }
                                            if (i3 == 1 || spsData.f8284EcrQTnpuWeU) {
                                                i4 = 0;
                                                iM8472qkFVOXoBRSAaY = 0;
                                            } else {
                                                if (!this.f13202jtfZsNJMlC.m8467ixm()) {
                                                    return;
                                                }
                                                int iM8472qkFVOXoBRSAaY3 = this.f13202jtfZsNJMlC.m8472qkFVOXoBRSAaY();
                                                if (!ppsData.f8278ixm || z) {
                                                    i5 = iM8472qkFVOXoBRSAaY3;
                                                    i4 = 0;
                                                    iM8472qkFVOXoBRSAaY = 0;
                                                    iM8472qkFVOXoBRSAaY2 = 0;
                                                } else {
                                                    if (!this.f13202jtfZsNJMlC.m8467ixm()) {
                                                        return;
                                                    }
                                                    iM8472qkFVOXoBRSAaY2 = this.f13202jtfZsNJMlC.m8472qkFVOXoBRSAaY();
                                                    i5 = iM8472qkFVOXoBRSAaY3;
                                                    i4 = 0;
                                                    iM8472qkFVOXoBRSAaY = 0;
                                                }
                                            }
                                            this.f13201zyhKq.m13207oBRSAaY(spsData, iM8473oBRSAaY2, iM8468puWeUzyhK2, iM8473oBRSAaY3, iM8468puWeUzyhK3, z, z2, zM8464RSAaYb, z3, iM8468puWeUzyhK, i4, iM8472qkFVOXoBRSAaY, i5, iM8472qkFVOXoBRSAaY2);
                                            this.f13200YbLdHgwGPDjtfZsN = false;
                                            i5 = iM8472qkFVOXoBRSAaY;
                                            iM8472qkFVOXoBRSAaY2 = i5;
                                            this.f13201zyhKq.m13207oBRSAaY(spsData, iM8473oBRSAaY2, iM8468puWeUzyhK2, iM8473oBRSAaY3, iM8468puWeUzyhK3, z, z2, zM8464RSAaYb, z3, iM8468puWeUzyhK, i4, iM8472qkFVOXoBRSAaY, i5, iM8472qkFVOXoBRSAaY2);
                                            this.f13200YbLdHgwGPDjtfZsN = false;
                                        }
                                        return;
                                    }
                                    z = false;
                                    z2 = false;
                                    zM8464RSAaYb = z2;
                                    if (this.f13193lCixm == 5) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        iM8468puWeUzyhK = 0;
                                    } else if (!this.f13202jtfZsNJMlC.m8467ixm()) {
                                        return;
                                    } else {
                                        iM8468puWeUzyhK = this.f13202jtfZsNJMlC.m8468puWeUzyhK();
                                    }
                                    i3 = spsData.f8294zyhKq;
                                    if (i3 != 0) {
                                        if (i3 == 1) {
                                        }
                                        i4 = 0;
                                        iM8472qkFVOXoBRSAaY = 0;
                                    } else {
                                        if (this.f13202jtfZsNJMlC.m8462EcrQTnpuWeUzy(spsData.f8287RSAaYbLdHgwGP)) {
                                            return;
                                        }
                                        iM8473oBRSAaY = this.f13202jtfZsNJMlC.m8473oBRSAaY(spsData.f8287RSAaYbLdHgwGP);
                                        if (ppsData.f8278ixm) {
                                        }
                                        i4 = iM8473oBRSAaY;
                                        iM8472qkFVOXoBRSAaY = 0;
                                    }
                                    i5 = iM8472qkFVOXoBRSAaY;
                                    iM8472qkFVOXoBRSAaY2 = i5;
                                    this.f13201zyhKq.m13207oBRSAaY(spsData, iM8473oBRSAaY2, iM8468puWeUzyhK2, iM8473oBRSAaY3, iM8468puWeUzyhK3, z, z2, zM8464RSAaYb, z3, iM8468puWeUzyhK, i4, iM8472qkFVOXoBRSAaY, i5, iM8472qkFVOXoBRSAaY2);
                                    this.f13200YbLdHgwGPDjtfZsN = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m13199jtfZsNJMlC(NalUnitUtil.PpsData ppsData) {
            this.f13206oBRSAaY.append(ppsData.f8279zyhKqkFVOX, ppsData);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m13200qkFVOXoBRSAaY(NalUnitUtil.SpsData spsData) {
            this.f13190RSAaYb.append(spsData.f8282RSAaYb, spsData);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m13201oBRSAaY(int i) {
            long j = this.f13205zyhKqkFVOX;
            if (j == -9223372036854775807L) {
                return;
            }
            boolean z = this.f13204OXoBRSAaYbL;
            this.f13199zyhKqkFVOX.mo9274jtfZsNJMlC(j, z ? 1 : 0, (int) (this.f13191fZsNJMl - this.f13192EcrQTnpuWeU), i, null);
        }
    }

    public H264Reader(SeiReader seiReader, boolean z, boolean z2) {
        this.f13182zyhKqkFVOX = seiReader;
        this.f13173EcrQTnpuWeUzy = z;
        this.f13180ixm = z2;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private void m13188jtfZsNJMlC() {
        Assertions.m8060lCixm(this.f13176fZsNJMl);
        Util.m8338lCixm(this.f13183YbLdHgwGPDjtfZsN);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        m13188jtfZsNJMlC();
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        this.f13186qkFVOXoBRSAaY += (long) parsableByteArray.m8258zyhKqkFVOX();
        this.f13176fZsNJMl.mo11070RSAaYb(parsableByteArray, parsableByteArray.m8258zyhKqkFVOX());
        while (true) {
            int iM8452ixm = NalUnitUtil.m8452ixm(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY, this.f13181puWeUzyhK);
            if (iM8452ixm == iM8266qkFVOXoBRSAaY) {
                m13190puWeUzyhK(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY);
                return;
            }
            int iM8457jtfZsNJMlC = NalUnitUtil.m8457jtfZsNJMlC(bArrM8269oBRSAaY, iM8452ixm);
            int i = iM8452ixm - iM8264jtfZsNJMlC;
            if (i > 0) {
                m13190puWeUzyhK(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, iM8452ixm);
            }
            int i2 = iM8266qkFVOXoBRSAaY - iM8452ixm;
            long j = this.f13186qkFVOXoBRSAaY - ((long) i2);
            m13191qkFVOXoBRSAaY(j, i2, i < 0 ? -i : 0, this.f13179qkFVOXoB);
            m13189lCixm(j, iM8457jtfZsNJMlC, this.f13179qkFVOXoB);
            iM8264jtfZsNJMlC = iM8452ixm + 3;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13177lCixm = trackIdGenerator.m13329EcrQTnpuWeUzy();
        TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 2);
        this.f13176fZsNJMl = trackOutputMo9268RSAaYb;
        this.f13183YbLdHgwGPDjtfZsN = new SampleReader(trackOutputMo9268RSAaYb, this.f13173EcrQTnpuWeUzy, this.f13180ixm);
        this.f13182zyhKqkFVOX.m13294EcrQTnpuWeUzy(extractorOutput, trackIdGenerator);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m13189lCixm(long j, int i, long j2) {
        if (!this.f13174DjtfZs || this.f13183YbLdHgwGPDjtfZsN.m13193RSAaYb()) {
            this.f13175RSAaYb.m13259oBRSAaY(i);
            this.f13187oBRSAaY.m13259oBRSAaY(i);
        }
        this.f13185jtfZsNJMlC.m13259oBRSAaY(i);
        this.f13183YbLdHgwGPDjtfZsN.m13194fZsNJMl(j, i, j2, this.f13184zyhKq);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
        m13188jtfZsNJMlC();
        if (z) {
            this.f13183YbLdHgwGPDjtfZsN.m13192EcrQTnpuWeUzy(this.f13186qkFVOXoBRSAaY);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m13190puWeUzyhK(byte[] bArr, int i, int i2) {
        if (!this.f13174DjtfZs || this.f13183YbLdHgwGPDjtfZsN.m13193RSAaYb()) {
            this.f13175RSAaYb.m13258zyhKqkFVOX(bArr, i, i2);
            this.f13187oBRSAaY.m13258zyhKqkFVOX(bArr, i, i2);
        }
        this.f13185jtfZsNJMlC.m13258zyhKqkFVOX(bArr, i, i2);
        this.f13183YbLdHgwGPDjtfZsN.m13198zyhKqkFVOX(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13186qkFVOXoBRSAaY = 0L;
        this.f13184zyhKq = false;
        this.f13179qkFVOXoB = -9223372036854775807L;
        NalUnitUtil.m8454zyhKqkFVOX(this.f13181puWeUzyhK);
        this.f13175RSAaYb.m13256RSAaYb();
        this.f13187oBRSAaY.m13256RSAaYb();
        this.f13185jtfZsNJMlC.m13256RSAaYb();
        SampleReader sampleReader = this.f13183YbLdHgwGPDjtfZsN;
        if (sampleReader != null) {
            sampleReader.m13197puWeUzyhK();
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13191qkFVOXoBRSAaY(long j, int i, int i2, long j2) {
        if (!this.f13174DjtfZs || this.f13183YbLdHgwGPDjtfZsN.m13193RSAaYb()) {
            this.f13175RSAaYb.m13255EcrQTnpuWeUzy(i2);
            this.f13187oBRSAaY.m13255EcrQTnpuWeUzy(i2);
            if (this.f13174DjtfZs) {
                if (this.f13175RSAaYb.m13257ixm()) {
                    NalUnitTargetBuffer nalUnitTargetBuffer = this.f13175RSAaYb;
                    this.f13183YbLdHgwGPDjtfZsN.m13200qkFVOXoBRSAaY(NalUnitUtil.m8445DjtfZs(nalUnitTargetBuffer.f13320RSAaYb, 3, nalUnitTargetBuffer.f13323oBRSAaY));
                    this.f13175RSAaYb.m13256RSAaYb();
                } else if (this.f13187oBRSAaY.m13257ixm()) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f13187oBRSAaY;
                    this.f13183YbLdHgwGPDjtfZsN.m13199jtfZsNJMlC(NalUnitUtil.m8447fZsNJMl(nalUnitTargetBuffer2.f13320RSAaYb, 3, nalUnitTargetBuffer2.f13323oBRSAaY));
                    this.f13187oBRSAaY.m13256RSAaYb();
                }
            } else if (this.f13175RSAaYb.m13257ixm() && this.f13187oBRSAaY.m13257ixm()) {
                ArrayList arrayList = new ArrayList();
                NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f13175RSAaYb;
                arrayList.add(Arrays.copyOf(nalUnitTargetBuffer3.f13320RSAaYb, nalUnitTargetBuffer3.f13323oBRSAaY));
                NalUnitTargetBuffer nalUnitTargetBuffer4 = this.f13187oBRSAaY;
                arrayList.add(Arrays.copyOf(nalUnitTargetBuffer4.f13320RSAaYb, nalUnitTargetBuffer4.f13323oBRSAaY));
                NalUnitTargetBuffer nalUnitTargetBuffer5 = this.f13175RSAaYb;
                NalUnitUtil.SpsData spsDataM8445DjtfZs = NalUnitUtil.m8445DjtfZs(nalUnitTargetBuffer5.f13320RSAaYb, 3, nalUnitTargetBuffer5.f13323oBRSAaY);
                NalUnitTargetBuffer nalUnitTargetBuffer6 = this.f13187oBRSAaY;
                NalUnitUtil.PpsData ppsDataM8447fZsNJMl = NalUnitUtil.m8447fZsNJMl(nalUnitTargetBuffer6.f13320RSAaYb, 3, nalUnitTargetBuffer6.f13323oBRSAaY);
                this.f13176fZsNJMl.mo11108oBRSAaY(new Format.Builder().m7440vIEcrQTnpuWeU(this.f13177lCixm).m7450AaYbLdH("video/avc").m7447xb13f1487(CodecSpecificDataUtil.m8083zyhKqkFVOX(spsDataM8445DjtfZs.f8292zyhKqkFVOX, spsDataM8445DjtfZs.f8280EcrQTnpuWeUzy, spsDataM8445DjtfZs.f8290ixm)).m7475oBRSAaYbLdHgwGPD(spsDataM8445DjtfZs.f8295jtfZsNJMlC).m7474tfZsNJMlCixm(spsDataM8445DjtfZs.f8296qkFVOXoBRSAaY).m7471VOXoBRSAaYb(new ColorInfo.Builder().m7360RSAaYb(spsDataM8445DjtfZs.f8298zyhKqkFVOX).m7361ixm(spsDataM8445DjtfZs.f8297OXoBRSAaYbL).m7365oBRSAaY(spsDataM8445DjtfZs.f8286DjtfZsNJMl).m7364qkFVOXoBRSAaY(spsDataM8445DjtfZs.f8285lCixm + 8).m7359EcrQTnpuWeUzy(spsDataM8445DjtfZs.f8283fZsNJMl + 8).m7362zyhKqkFVOX()).m7444EcrQTnpuW(spsDataM8445DjtfZs.f8291puWeUzyhK).m7445(arrayList).m7448Cixm(spsDataM8445DjtfZs.f8289ixm).m7454eUzyhK());
                this.f13174DjtfZs = true;
                this.f13183YbLdHgwGPDjtfZsN.m13200qkFVOXoBRSAaY(spsDataM8445DjtfZs);
                this.f13183YbLdHgwGPDjtfZsN.m13199jtfZsNJMlC(ppsDataM8447fZsNJMl);
                this.f13175RSAaYb.m13256RSAaYb();
                this.f13187oBRSAaY.m13256RSAaYb();
            }
        }
        if (this.f13185jtfZsNJMlC.m13255EcrQTnpuWeUzy(i2)) {
            NalUnitTargetBuffer nalUnitTargetBuffer7 = this.f13185jtfZsNJMlC;
            this.f13178RSAaYbLdHgwGP.m8248YbLdHgwGPDjtfZsN(this.f13185jtfZsNJMlC.f13320RSAaYb, NalUnitUtil.m8459OXoBRSAaYbL(nalUnitTargetBuffer7.f13320RSAaYb, nalUnitTargetBuffer7.f13323oBRSAaY));
            this.f13178RSAaYbLdHgwGP.m8246x6428a58a(4);
            this.f13182zyhKqkFVOX.m13295zyhKqkFVOX(j2, this.f13178RSAaYbLdHgwGP);
        }
        if (this.f13183YbLdHgwGPDjtfZsN.m13196ixm(j, i, this.f13174DjtfZs)) {
            this.f13184zyhKq = false;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13179qkFVOXoB = j;
        this.f13184zyhKq |= (i & 2) != 0;
    }
}
