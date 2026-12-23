package androidx.media3.extractor.text.pgs;

import android.graphics.Bitmap;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.Yk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class PgsParser implements SubtitleParser {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Inflater f12840RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f12842zyhKqkFVOX = new ParsableByteArray();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableByteArray f12839EcrQTnpuWeUzy = new ParsableByteArray();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final CueBuilder f12841ixm = new CueBuilder();

    public static final class CueBuilder {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f12844RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f12845lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f12846ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f12847puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f12849jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f12850qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f12851oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ParsableByteArray f12848zyhKqkFVOX = new ParsableByteArray();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int[] f12843EcrQTnpuWeUzy = new int[256];

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Cue m12920RSAaYb() {
            int iM8236EcrQTnpuWeU;
            if (this.f12844RSAaYb == 0 || this.f12851oBRSAaY == 0 || this.f12847puWeUzyhK == 0 || this.f12845lCixm == 0 || this.f12848zyhKqkFVOX.m8266qkFVOXoBRSAaY() == 0 || this.f12848zyhKqkFVOX.m8264jtfZsNJMlC() != this.f12848zyhKqkFVOX.m8266qkFVOXoBRSAaY() || !this.f12846ixm) {
                return null;
            }
            this.f12848zyhKqkFVOX.m8246x6428a58a(0);
            int i = this.f12847puWeUzyhK * this.f12845lCixm;
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int iM8236EcrQTnpuWeU2 = this.f12848zyhKqkFVOX.m8236EcrQTnpuWeU();
                if (iM8236EcrQTnpuWeU2 != 0) {
                    iM8236EcrQTnpuWeU = i2 + 1;
                    iArr[i2] = this.f12843EcrQTnpuWeUzy[iM8236EcrQTnpuWeU2];
                } else {
                    int iM8236EcrQTnpuWeU3 = this.f12848zyhKqkFVOX.m8236EcrQTnpuWeU();
                    if (iM8236EcrQTnpuWeU3 != 0) {
                        iM8236EcrQTnpuWeU = ((iM8236EcrQTnpuWeU3 & 64) == 0 ? iM8236EcrQTnpuWeU3 & 63 : ((iM8236EcrQTnpuWeU3 & 63) << 8) | this.f12848zyhKqkFVOX.m8236EcrQTnpuWeU()) + i2;
                        Arrays.fill(iArr, i2, iM8236EcrQTnpuWeU, (iM8236EcrQTnpuWeU3 & 128) == 0 ? this.f12843EcrQTnpuWeUzy[0] : this.f12843EcrQTnpuWeUzy[this.f12848zyhKqkFVOX.m8236EcrQTnpuWeU()]);
                    }
                }
                i2 = iM8236EcrQTnpuWeU;
            }
            return new Cue.Builder().m8042jtfZsNJMlC(Bitmap.createBitmap(iArr, this.f12847puWeUzyhK, this.f12845lCixm, Bitmap.Config.ARGB_8888)).m8040YbLdHgwGPDjtfZsN(this.f12849jtfZsNJMlC / this.f12844RSAaYb).m8029DjtfZs(0).m8038puWeUzyhK(this.f12850qkFVOXoBRSAaY / this.f12851oBRSAaY, 0).m8033lCixm(0).m8041zyhKq(this.f12847puWeUzyhK / this.f12844RSAaYb).m8043qkFVOXoBRSAaY(this.f12845lCixm / this.f12851oBRSAaY).m8039zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m12921puWeUzyhK() {
            this.f12844RSAaYb = 0;
            this.f12851oBRSAaY = 0;
            this.f12849jtfZsNJMlC = 0;
            this.f12850qkFVOXoBRSAaY = 0;
            this.f12847puWeUzyhK = 0;
            this.f12845lCixm = 0;
            this.f12848zyhKqkFVOX.m8251sNJMlCixm(0);
            this.f12846ixm = false;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m12922jtfZsNJMlC(ParsableByteArray parsableByteArray, int i) {
            if (i < 19) {
                return;
            }
            this.f12844RSAaYb = parsableByteArray.m8233OXoBRS();
            this.f12851oBRSAaY = parsableByteArray.m8233OXoBRS();
            parsableByteArray.m8261ixm(11);
            this.f12849jtfZsNJMlC = parsableByteArray.m8233OXoBRS();
            this.f12850qkFVOXoBRSAaY = parsableByteArray.m8233OXoBRS();
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m12923qkFVOXoBRSAaY(ParsableByteArray parsableByteArray, int i) {
            if (i % 5 != 2) {
                return;
            }
            parsableByteArray.m8261ixm(2);
            Arrays.fill(this.f12843EcrQTnpuWeUzy, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                int iM8236EcrQTnpuWeU3 = parsableByteArray.m8236EcrQTnpuWeU();
                int iM8236EcrQTnpuWeU4 = parsableByteArray.m8236EcrQTnpuWeU();
                double d = iM8236EcrQTnpuWeU2;
                double d2 = iM8236EcrQTnpuWeU3 - 128;
                double d3 = iM8236EcrQTnpuWeU4 - 128;
                this.f12843EcrQTnpuWeUzy[iM8236EcrQTnpuWeU] = (Util.m8332EcrQTnpuWeU((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (parsableByteArray.m8236EcrQTnpuWeU() << 24) | (Util.m8332EcrQTnpuWeU((int) ((1.402d * d2) + d), 0, 255) << 16) | Util.m8332EcrQTnpuWeU((int) (d + (d3 * 1.772d)), 0, 255);
            }
            this.f12846ixm = true;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m12924oBRSAaY(ParsableByteArray parsableByteArray, int i) {
            int iM8242eUzyhK;
            if (i < 4) {
                return;
            }
            parsableByteArray.m8261ixm(3);
            int i2 = i - 4;
            if ((parsableByteArray.m8236EcrQTnpuWeU() & 128) != 0) {
                if (i2 < 7 || (iM8242eUzyhK = parsableByteArray.m8242eUzyhK()) < 4) {
                    return;
                }
                this.f12847puWeUzyhK = parsableByteArray.m8233OXoBRS();
                this.f12845lCixm = parsableByteArray.m8233OXoBRS();
                this.f12848zyhKqkFVOX.m8251sNJMlCixm(iM8242eUzyhK - 4);
                i2 = i - 11;
            }
            int iM8264jtfZsNJMlC = this.f12848zyhKqkFVOX.m8264jtfZsNJMlC();
            int iM8266qkFVOXoBRSAaY = this.f12848zyhKqkFVOX.m8266qkFVOXoBRSAaY();
            if (iM8264jtfZsNJMlC >= iM8266qkFVOXoBRSAaY || i2 <= 0) {
                return;
            }
            int iMin = Math.min(i2, iM8266qkFVOXoBRSAaY - iM8264jtfZsNJMlC);
            parsableByteArray.m8227DjtfZs(this.f12848zyhKqkFVOX.m8269oBRSAaY(), iM8264jtfZsNJMlC, iMin);
            this.f12848zyhKqkFVOX.m8246x6428a58a(iM8264jtfZsNJMlC + iMin);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Cue m12915oBRSAaY(ParsableByteArray parsableByteArray, CueBuilder cueBuilder) {
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC() + iM8233OXoBRS;
        Cue cueM12920RSAaYb = null;
        if (iM8264jtfZsNJMlC > iM8266qkFVOXoBRSAaY) {
            parsableByteArray.m8246x6428a58a(iM8266qkFVOXoBRSAaY);
            return null;
        }
        if (iM8236EcrQTnpuWeU != 128) {
            switch (iM8236EcrQTnpuWeU) {
                case 20:
                    cueBuilder.m12923qkFVOXoBRSAaY(parsableByteArray, iM8233OXoBRS);
                    break;
                case 21:
                    cueBuilder.m12924oBRSAaY(parsableByteArray, iM8233OXoBRS);
                    break;
                case 22:
                    cueBuilder.m12922jtfZsNJMlC(parsableByteArray, iM8233OXoBRS);
                    break;
            }
        } else {
            cueM12920RSAaYb = cueBuilder.m12920RSAaYb();
            cueBuilder.m12921puWeUzyhK();
        }
        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        return cueM12920RSAaYb;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public /* synthetic */ void reset() {
        Yk.m19416EcrQTnpuWeUzy(this);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Subtitle mo12792EcrQTnpuWeUzy(byte[] bArr, int i, int i2) {
        return Yk.m19417zyhKqkFVOX(this, bArr, i, i2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m12916RSAaYb(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m8258zyhKqkFVOX() <= 0 || parsableByteArray.m8230fZsNJMl() != 120) {
            return;
        }
        if (this.f12840RSAaYb == null) {
            this.f12840RSAaYb = new Inflater();
        }
        if (Util.m8374HgwGPDjtf(parsableByteArray, this.f12839EcrQTnpuWeUzy, this.f12840RSAaYb)) {
            parsableByteArray.m8248YbLdHgwGPDjtfZsN(this.f12839EcrQTnpuWeUzy.m8269oBRSAaY(), this.f12839EcrQTnpuWeUzy.m8266qkFVOXoBRSAaY());
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo12793ixm() {
        return 2;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo12794zyhKqkFVOX(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        this.f12842zyhKqkFVOX.m8248YbLdHgwGPDjtfZsN(bArr, i2 + i);
        this.f12842zyhKqkFVOX.m8246x6428a58a(i);
        m12916RSAaYb(this.f12842zyhKqkFVOX);
        this.f12841ixm.m12921puWeUzyhK();
        ArrayList arrayList = new ArrayList();
        while (this.f12842zyhKqkFVOX.m8258zyhKqkFVOX() >= 3) {
            Cue cueM12915oBRSAaY = m12915oBRSAaY(this.f12842zyhKqkFVOX, this.f12841ixm);
            if (cueM12915oBRSAaY != null) {
                arrayList.add(cueM12915oBRSAaY);
            }
        }
        consumer.accept(new CuesWithTiming(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
