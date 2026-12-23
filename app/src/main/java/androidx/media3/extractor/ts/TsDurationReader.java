package androidx.media3.extractor.ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.PositionHolder;

/* JADX INFO: loaded from: classes.dex */
final class TsDurationReader {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f13382RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f13386zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f13387jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f13389oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TimestampAdjuster f13381EcrQTnpuWeUzy = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f13388qkFVOXoBRSAaY = -9223372036854775807L;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f13385puWeUzyhK = -9223372036854775807L;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f13383lCixm = -9223372036854775807L;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f13384ixm = new ParsableByteArray();

    public TsDurationReader(int i) {
        this.f13386zyhKqkFVOX = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m13297EcrQTnpuWeUzy() {
        return this.f13383lCixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m13298RSAaYb() {
        return this.f13382RSAaYb;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long m13299lCixm(ParsableByteArray parsableByteArray, int i) {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        for (int i2 = iM8266qkFVOXoBRSAaY - 188; i2 >= iM8264jtfZsNJMlC; i2--) {
            if (TsUtil.m13333EcrQTnpuWeUzy(parsableByteArray.m8269oBRSAaY(), iM8264jtfZsNJMlC, iM8266qkFVOXoBRSAaY, i2)) {
                long jM13335ixm = TsUtil.m13335ixm(parsableByteArray, i2, i);
                if (jM13335ixm != -9223372036854775807L) {
                    return jM13335ixm;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TimestampAdjuster m13300ixm() {
        return this.f13381EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m13301puWeUzyhK(ExtractorInput extractorInput, PositionHolder positionHolder, int i) {
        long length = extractorInput.getLength();
        int iMin = (int) Math.min(this.f13386zyhKqkFVOX, length);
        long j = length - ((long) iMin);
        if (extractorInput.getPosition() != j) {
            positionHolder.f11871zyhKqkFVOX = j;
            return 1;
        }
        this.f13384ixm.m8251sNJMlCixm(iMin);
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12092zyhKq(this.f13384ixm.m8269oBRSAaY(), 0, iMin);
        this.f13385puWeUzyhK = m13299lCixm(this.f13384ixm, i);
        this.f13387jtfZsNJMlC = true;
        return 0;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m13302zyhKqkFVOX(ExtractorInput extractorInput) {
        this.f13384ixm.m8235zyhKq(Util.f8242jtfZsNJMlC);
        this.f13382RSAaYb = true;
        extractorInput.mo12082fZsNJMl();
        return 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m13303jtfZsNJMlC(ExtractorInput extractorInput, PositionHolder positionHolder, int i) {
        int iMin = (int) Math.min(this.f13386zyhKqkFVOX, extractorInput.getLength());
        long j = 0;
        if (extractorInput.getPosition() != j) {
            positionHolder.f11871zyhKqkFVOX = j;
            return 1;
        }
        this.f13384ixm.m8251sNJMlCixm(iMin);
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12092zyhKq(this.f13384ixm.m8269oBRSAaY(), 0, iMin);
        this.f13388qkFVOXoBRSAaY = m13304qkFVOXoBRSAaY(this.f13384ixm, i);
        this.f13389oBRSAaY = true;
        return 0;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long m13304qkFVOXoBRSAaY(ParsableByteArray parsableByteArray, int i) {
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        for (int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC(); iM8264jtfZsNJMlC < iM8266qkFVOXoBRSAaY; iM8264jtfZsNJMlC++) {
            if (parsableByteArray.m8269oBRSAaY()[iM8264jtfZsNJMlC] == 71) {
                long jM13335ixm = TsUtil.m13335ixm(parsableByteArray, iM8264jtfZsNJMlC, i);
                if (jM13335ixm != -9223372036854775807L) {
                    return jM13335ixm;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m13305oBRSAaY(ExtractorInput extractorInput, PositionHolder positionHolder, int i) {
        if (i <= 0) {
            return m13302zyhKqkFVOX(extractorInput);
        }
        if (!this.f13387jtfZsNJMlC) {
            return m13301puWeUzyhK(extractorInput, positionHolder, i);
        }
        if (this.f13385puWeUzyhK == -9223372036854775807L) {
            return m13302zyhKqkFVOX(extractorInput);
        }
        if (!this.f13389oBRSAaY) {
            return m13303jtfZsNJMlC(extractorInput, positionHolder, i);
        }
        long j = this.f13388qkFVOXoBRSAaY;
        if (j == -9223372036854775807L) {
            return m13302zyhKqkFVOX(extractorInput);
        }
        this.f13383lCixm = this.f13381EcrQTnpuWeUzy.m8305ixm(this.f13385puWeUzyhK) - this.f13381EcrQTnpuWeUzy.m8302EcrQTnpuWeUzy(j);
        return m13302zyhKqkFVOX(extractorInput);
    }
}
