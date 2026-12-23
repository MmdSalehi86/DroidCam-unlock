package androidx.media3.extractor.mp4;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import com.dev47apps.obsdroidcam.Uj;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class SefReader {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Uj f12520RSAaYb = Uj.m19069RSAaYb(':');

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Uj f12521oBRSAaY = Uj.m19069RSAaYb('*');

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f12523ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f12524zyhKqkFVOX = new ArrayList();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f12522EcrQTnpuWeUzy = 0;

    public static final class DataReference {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f12525EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12526ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12527zyhKqkFVOX;

        public DataReference(int i, long j, int i2) {
            this.f12527zyhKqkFVOX = i;
            this.f12525EcrQTnpuWeUzy = j;
            this.f12526ixm = i2;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m12689EcrQTnpuWeUzy(String str) throws ParserException {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ParserException.m7662zyhKqkFVOX("Invalid SEF name", null);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static SlowMotionData m12690jtfZsNJMlC(ParsableByteArray parsableByteArray, int i) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List listM19073jtfZsNJMlC = f12521oBRSAaY.m19073jtfZsNJMlC(parsableByteArray.m8240zyhKqkFVO(i));
        for (int i2 = 0; i2 < listM19073jtfZsNJMlC.size(); i2++) {
            List listM19073jtfZsNJMlC2 = f12520RSAaYb.m19073jtfZsNJMlC((CharSequence) listM19073jtfZsNJMlC.get(i2));
            if (listM19073jtfZsNJMlC2.size() != 3) {
                throw ParserException.m7662zyhKqkFVOX(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) listM19073jtfZsNJMlC2.get(0)), Long.parseLong((String) listM19073jtfZsNJMlC2.get(1)), 1 << (Integer.parseInt((String) listM19073jtfZsNJMlC2.get(2)) - 1)));
            } catch (NumberFormatException e) {
                throw ParserException.m7662zyhKqkFVOX(null, e);
            }
        }
        return new SlowMotionData(arrayList);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m12691RSAaYb(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long length = extractorInput.getLength();
        int i = this.f12523ixm - 20;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 0, i);
        for (int i2 = 0; i2 < i / 12; i2++) {
            parsableByteArray.m8261ixm(2);
            short sM8244sNJMlCixm = parsableByteArray.m8244sNJMlCixm();
            if (sM8244sNJMlCixm == 2192 || sM8244sNJMlCixm == 2816 || sM8244sNJMlCixm == 2817 || sM8244sNJMlCixm == 2819 || sM8244sNJMlCixm == 2820) {
                this.f12524zyhKqkFVOX.add(new DataReference(sM8244sNJMlCixm, (length - ((long) this.f12523ixm)) - ((long) parsableByteArray.m8241lCixm()), parsableByteArray.m8241lCixm()));
            } else {
                parsableByteArray.m8261ixm(8);
            }
        }
        if (this.f12524zyhKqkFVOX.isEmpty()) {
            positionHolder.f11871zyhKqkFVOX = 0L;
        } else {
            this.f12522EcrQTnpuWeUzy = 3;
            positionHolder.f11871zyhKqkFVOX = ((DataReference) this.f12524zyhKqkFVOX.get(0)).f12525EcrQTnpuWeUzy;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m12692ixm(ExtractorInput extractorInput, PositionHolder positionHolder, List list) throws ParserException {
        int i = this.f12522EcrQTnpuWeUzy;
        long j = 0;
        if (i == 0) {
            long length = extractorInput.getLength();
            if (length != -1 && length >= 8) {
                j = length - 8;
            }
            positionHolder.f11871zyhKqkFVOX = j;
            this.f12522EcrQTnpuWeUzy = 1;
        } else if (i == 1) {
            m12693zyhKqkFVOX(extractorInput, positionHolder);
        } else if (i == 2) {
            m12691RSAaYb(extractorInput, positionHolder);
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            m12695oBRSAaY(extractorInput, list);
            positionHolder.f11871zyhKqkFVOX = 0L;
        }
        return 1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m12693zyhKqkFVOX(ExtractorInput extractorInput, PositionHolder positionHolder) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 0, 8);
        this.f12523ixm = parsableByteArray.m8241lCixm() + 8;
        if (parsableByteArray.m8268zyhKqkFVOX() != 1397048916) {
            positionHolder.f11871zyhKqkFVOX = 0L;
        } else {
            positionHolder.f11871zyhKqkFVOX = extractorInput.getPosition() - ((long) (this.f12523ixm - 12));
            this.f12522EcrQTnpuWeUzy = 2;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m12694qkFVOXoBRSAaY() {
        this.f12524zyhKqkFVOX.clear();
        this.f12522EcrQTnpuWeUzy = 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m12695oBRSAaY(ExtractorInput extractorInput, List list) throws ParserException {
        long position = extractorInput.getPosition();
        int length = (int) ((extractorInput.getLength() - extractorInput.getPosition()) - ((long) this.f12523ixm));
        ParsableByteArray parsableByteArray = new ParsableByteArray(length);
        extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 0, length);
        for (int i = 0; i < this.f12524zyhKqkFVOX.size(); i++) {
            DataReference dataReference = (DataReference) this.f12524zyhKqkFVOX.get(i);
            parsableByteArray.m8246x6428a58a((int) (dataReference.f12525EcrQTnpuWeUzy - position));
            parsableByteArray.m8261ixm(4);
            int iM8241lCixm = parsableByteArray.m8241lCixm();
            int iM12689EcrQTnpuWeUzy = m12689EcrQTnpuWeUzy(parsableByteArray.m8240zyhKqkFVO(iM8241lCixm));
            int i2 = dataReference.f12526ixm - (iM8241lCixm + 8);
            if (iM12689EcrQTnpuWeUzy == 2192) {
                list.add(m12690jtfZsNJMlC(parsableByteArray, i2));
            } else if (iM12689EcrQTnpuWeUzy != 2816 && iM12689EcrQTnpuWeUzy != 2817 && iM12689EcrQTnpuWeUzy != 2819 && iM12689EcrQTnpuWeUzy != 2820) {
                throw new IllegalStateException();
            }
        }
    }
}
