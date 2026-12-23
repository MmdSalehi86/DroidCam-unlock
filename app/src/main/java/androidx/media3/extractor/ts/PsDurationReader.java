package androidx.media3.extractor.ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.PositionHolder;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes.dex */
final class PsDurationReader {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f13342RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f13343ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f13348oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TimestampAdjuster f13345zyhKqkFVOX = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f13346jtfZsNJMlC = -9223372036854775807L;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f13347qkFVOXoBRSAaY = -9223372036854775807L;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f13344puWeUzyhK = -9223372036854775807L;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableByteArray f13341EcrQTnpuWeUzy = new ParsableByteArray();

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static long m13275DjtfZs(ParsableByteArray parsableByteArray) {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        if (parsableByteArray.m8258zyhKqkFVOX() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        parsableByteArray.m8227DjtfZs(bArr, 0, 9);
        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        if (m13277zyhKqkFVOX(bArr)) {
            return m13276qkFVOXoB(bArr);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static long m13276qkFVOXoB(byte[] bArr) {
        byte b = bArr[0];
        long j = (((((long) b) & 56) >> 3) << 30) | ((((long) b) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b2 = bArr[2];
        return j | (((((long) b2) & 248) >> 3) << 15) | ((((long) b2) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m13277zyhKqkFVOX(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m13278EcrQTnpuWeUzy(ExtractorInput extractorInput) {
        this.f13341EcrQTnpuWeUzy.m8235zyhKq(Util.f8242jtfZsNJMlC);
        this.f13343ixm = true;
        extractorInput.mo12082fZsNJMl();
        return 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public TimestampAdjuster m13279RSAaYb() {
        return this.f13345zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m13280fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long length = extractorInput.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j = length - ((long) iMin);
        if (extractorInput.getPosition() != j) {
            positionHolder.f11871zyhKqkFVOX = j;
            return 1;
        }
        this.f13341EcrQTnpuWeUzy.m8251sNJMlCixm(iMin);
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12092zyhKq(this.f13341EcrQTnpuWeUzy.m8269oBRSAaY(), 0, iMin);
        this.f13347qkFVOXoBRSAaY = m13284YbLdHgwGPDjtfZsN(this.f13341EcrQTnpuWeUzy);
        this.f13348oBRSAaY = true;
        return 0;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long m13281lCixm(ParsableByteArray parsableByteArray) {
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        for (int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC(); iM8264jtfZsNJMlC < iM8266qkFVOXoBRSAaY - 3; iM8264jtfZsNJMlC++) {
            if (m13285jtfZsNJMlC(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC) == 442) {
                parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC + 4);
                long jM13275DjtfZs = m13275DjtfZs(parsableByteArray);
                if (jM13275DjtfZs != -9223372036854775807L) {
                    return jM13275DjtfZs;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long m13282ixm() {
        return this.f13344puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m13283puWeUzyhK(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int iMin = (int) Math.min(20000L, extractorInput.getLength());
        long j = 0;
        if (extractorInput.getPosition() != j) {
            positionHolder.f11871zyhKqkFVOX = j;
            return 1;
        }
        this.f13341EcrQTnpuWeUzy.m8251sNJMlCixm(iMin);
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12092zyhKq(this.f13341EcrQTnpuWeUzy.m8269oBRSAaY(), 0, iMin);
        this.f13346jtfZsNJMlC = m13281lCixm(this.f13341EcrQTnpuWeUzy);
        this.f13342RSAaYb = true;
        return 0;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final long m13284YbLdHgwGPDjtfZsN(ParsableByteArray parsableByteArray) {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        for (int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY() - 4; iM8266qkFVOXoBRSAaY >= iM8264jtfZsNJMlC; iM8266qkFVOXoBRSAaY--) {
            if (m13285jtfZsNJMlC(parsableByteArray.m8269oBRSAaY(), iM8266qkFVOXoBRSAaY) == 442) {
                parsableByteArray.m8246x6428a58a(iM8266qkFVOXoBRSAaY + 4);
                long jM13275DjtfZs = m13275DjtfZs(parsableByteArray);
                if (jM13275DjtfZs != -9223372036854775807L) {
                    return jM13275DjtfZs;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m13285jtfZsNJMlC(byte[] bArr, int i) {
        return (bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m13286qkFVOXoBRSAaY(ExtractorInput extractorInput, PositionHolder positionHolder) {
        if (!this.f13348oBRSAaY) {
            return m13280fZsNJMl(extractorInput, positionHolder);
        }
        if (this.f13347qkFVOXoBRSAaY == -9223372036854775807L) {
            return m13278EcrQTnpuWeUzy(extractorInput);
        }
        if (!this.f13342RSAaYb) {
            return m13283puWeUzyhK(extractorInput, positionHolder);
        }
        long j = this.f13346jtfZsNJMlC;
        if (j == -9223372036854775807L) {
            return m13278EcrQTnpuWeUzy(extractorInput);
        }
        this.f13344puWeUzyhK = this.f13345zyhKqkFVOX.m8305ixm(this.f13347qkFVOXoBRSAaY) - this.f13345zyhKqkFVOX.m8302EcrQTnpuWeUzy(j);
        return m13278EcrQTnpuWeUzy(extractorInput);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m13287oBRSAaY() {
        return this.f13343ixm;
    }
}
