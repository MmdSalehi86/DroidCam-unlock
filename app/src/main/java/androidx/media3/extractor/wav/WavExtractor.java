package androidx.media3.extractor.wav;

import android.net.Uri;
import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.WavUtil;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.wav.WavExtractor;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class WavExtractor implements Extractor {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final ExtractorsFactory f13434puWeUzyhK = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.Oq
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return WavExtractor.m13339RSAaYb();
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public /* synthetic */ Extractor[] mo12104RSAaYb(Uri uri, Map map) {
            return HgwGPDjtfZsNJMlC.m26003zyhKqkFVOX(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public /* synthetic */ ExtractorsFactory mo12105ixm(boolean z) {
            return HgwGPDjtfZsNJMlC.m26000EcrQTnpuWeUzy(this, z);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public /* synthetic */ ExtractorsFactory mo12107zyhKqkFVOX(SubtitleParser.Factory factory) {
            return HgwGPDjtfZsNJMlC.m26002ixm(this, factory);
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public TrackOutput f13435EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ExtractorOutput f13438zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public OutputWriter f13441oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f13437ixm = 0;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f13436RSAaYb = -1;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f13439jtfZsNJMlC = -1;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f13440qkFVOXoBRSAaY = -1;

    public static final class ImaAdPcmOutputWriter implements OutputWriter {

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static final int[] f13442qkFVOXoB = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static final int[] f13443zyhKq = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE, 143, 157, 173, 190, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TrackOutput f13444EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public long f13445DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f13446RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public long f13447fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f13448lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final WavFormat f13449ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final Format f13450puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ExtractorOutput f13451zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f13452YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final ParsableByteArray f13453jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f13454qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final byte[] f13455oBRSAaY;

        public ImaAdPcmOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavFormat wavFormat) throws ParserException {
            this.f13451zyhKqkFVOX = extractorOutput;
            this.f13444EcrQTnpuWeUzy = trackOutput;
            this.f13449ixm = wavFormat;
            int iMax = Math.max(1, wavFormat.f13466ixm / 10);
            this.f13454qkFVOXoBRSAaY = iMax;
            ParsableByteArray parsableByteArray = new ParsableByteArray(wavFormat.f13469qkFVOXoBRSAaY);
            parsableByteArray.m8255EcrQTnpuWeUz();
            int iM8255EcrQTnpuWeUz = parsableByteArray.m8255EcrQTnpuWeUz();
            this.f13446RSAaYb = iM8255EcrQTnpuWeUz;
            int i = wavFormat.f13464EcrQTnpuWeUzy;
            int i2 = (((wavFormat.f13470oBRSAaY - (i * 4)) * 8) / (wavFormat.f13468jtfZsNJMlC * i)) + 1;
            if (iM8255EcrQTnpuWeUz == i2) {
                int iM8393YbLdHgwGPDjtfZsN = Util.m8393YbLdHgwGPDjtfZsN(iMax, iM8255EcrQTnpuWeUz);
                this.f13455oBRSAaY = new byte[wavFormat.f13470oBRSAaY * iM8393YbLdHgwGPDjtfZsN];
                this.f13453jtfZsNJMlC = new ParsableByteArray(iM8393YbLdHgwGPDjtfZsN * m13346puWeUzyhK(iM8255EcrQTnpuWeUz, i));
                int i3 = ((wavFormat.f13466ixm * wavFormat.f13470oBRSAaY) * 8) / iM8255EcrQTnpuWeUz;
                this.f13450puWeUzyhK = new Format.Builder().m7450AaYbLdH("audio/raw").m7465YbLdHgw(i3).m7470JMlC(i3).m7466zyhK(m13346puWeUzyhK(iMax, i)).m7449OXoBRS(wavFormat.f13464EcrQTnpuWeUzy).m7476oBRSAaYb(wavFormat.f13466ixm).m7453kFVOXoBRSAaY(2).m7454eUzyhK();
                return;
            }
            throw ParserException.m7662zyhKqkFVOX("Expected frames per block: " + i2 + "; got: " + iM8255EcrQTnpuWeUz, null);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static int m13346puWeUzyhK(int i, int i2) {
            return i * 2 * i2;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean mo13347EcrQTnpuWeUzy(androidx.media3.extractor.ExtractorInput r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.f13454qkFVOXoBRSAaY
                int r1 = r6.f13452YbLdHgwGPDjtfZsN
                int r1 = r6.m13352jtfZsNJMlC(r1)
                int r0 = r0 - r1
                int r1 = r6.f13446RSAaYb
                int r0 = androidx.media3.common.util.Util.m8393YbLdHgwGPDjtfZsN(r0, r1)
                androidx.media3.extractor.wav.WavFormat r1 = r6.f13449ixm
                int r1 = r1.f13470oBRSAaY
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f13448lCixm
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f13455oBRSAaY
                int r5 = r6.f13448lCixm
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f13448lCixm
                int r4 = r4 + r3
                r6.f13448lCixm = r4
                goto L1e
            L3e:
                int r7 = r6.f13448lCixm
                androidx.media3.extractor.wav.WavFormat r8 = r6.f13449ixm
                int r8 = r8.f13470oBRSAaY
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f13455oBRSAaY
                androidx.media3.common.util.ParsableByteArray r9 = r6.f13453jtfZsNJMlC
                r6.m13348RSAaYb(r8, r7, r9)
                int r8 = r6.f13448lCixm
                androidx.media3.extractor.wav.WavFormat r9 = r6.f13449ixm
                int r9 = r9.f13470oBRSAaY
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f13448lCixm = r8
                androidx.media3.common.util.ParsableByteArray r7 = r6.f13453jtfZsNJMlC
                int r7 = r7.m8266qkFVOXoBRSAaY()
                androidx.media3.extractor.TrackOutput r8 = r6.f13444EcrQTnpuWeUzy
                androidx.media3.common.util.ParsableByteArray r9 = r6.f13453jtfZsNJMlC
                r8.mo11070RSAaYb(r9, r7)
                int r8 = r6.f13452YbLdHgwGPDjtfZsN
                int r8 = r8 + r7
                r6.f13452YbLdHgwGPDjtfZsN = r8
                int r7 = r6.m13352jtfZsNJMlC(r8)
                int r8 = r6.f13454qkFVOXoBRSAaY
                if (r7 < r8) goto L75
                r6.m13349lCixm(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f13452YbLdHgwGPDjtfZsN
                int r7 = r6.m13352jtfZsNJMlC(r7)
                if (r7 <= 0) goto L82
                r6.m13349lCixm(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.mo13347EcrQTnpuWeUzy(androidx.media3.extractor.ExtractorInput, long):boolean");
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m13348RSAaYb(byte[] bArr, int i, ParsableByteArray parsableByteArray) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.f13449ixm.f13464EcrQTnpuWeUzy; i3++) {
                    m13354oBRSAaY(bArr, i2, i3, parsableByteArray.m8269oBRSAaY());
                }
            }
            int iM13353qkFVOXoBRSAaY = m13353qkFVOXoBRSAaY(this.f13446RSAaYb * i);
            parsableByteArray.m8246x6428a58a(0);
            parsableByteArray.m8271Cixm(iM13353qkFVOXoBRSAaY);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m13349lCixm(int i) {
            long jM8361XoBRSAaYbLdH = this.f13447fZsNJMl + Util.m8361XoBRSAaYbLdH(this.f13445DjtfZs, 1000000L, this.f13449ixm.f13466ixm);
            int iM13353qkFVOXoBRSAaY = m13353qkFVOXoBRSAaY(i);
            this.f13444EcrQTnpuWeUzy.mo9274jtfZsNJMlC(jM8361XoBRSAaYbLdH, 1, iM13353qkFVOXoBRSAaY, this.f13452YbLdHgwGPDjtfZsN - iM13353qkFVOXoBRSAaY, null);
            this.f13445DjtfZs += (long) i;
            this.f13452YbLdHgwGPDjtfZsN -= iM13353qkFVOXoBRSAaY;
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo13350ixm(int i, long j) {
            this.f13451zyhKqkFVOX.mo9269lCixm(new WavSeekMap(this.f13449ixm, this.f13446RSAaYb, i, j));
            this.f13444EcrQTnpuWeUzy.mo11108oBRSAaY(this.f13450puWeUzyhK);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo13351zyhKqkFVOX(long j) {
            this.f13448lCixm = 0;
            this.f13447fZsNJMl = j;
            this.f13452YbLdHgwGPDjtfZsN = 0;
            this.f13445DjtfZs = 0L;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int m13352jtfZsNJMlC(int i) {
            return i / (this.f13449ixm.f13464EcrQTnpuWeUzy * 2);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int m13353qkFVOXoBRSAaY(int i) {
            return m13346puWeUzyhK(i, this.f13449ixm.f13464EcrQTnpuWeUzy);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m13354oBRSAaY(byte[] bArr, int i, int i2, byte[] bArr2) {
            WavFormat wavFormat = this.f13449ixm;
            int i3 = wavFormat.f13470oBRSAaY;
            int i4 = wavFormat.f13464EcrQTnpuWeUzy;
            int i5 = (i * i3) + (i2 * 4);
            int i6 = (i4 * 4) + i5;
            int i7 = (i3 / i4) - 4;
            int iM8332EcrQTnpuWeU = (short) (((bArr[i5 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            int iMin = Math.min(bArr[i5 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, 88);
            int i8 = f13443zyhKq[iMin];
            int i9 = ((i * this.f13446RSAaYb * i4) + i2) * 2;
            bArr2[i9] = (byte) (iM8332EcrQTnpuWeU & 255);
            bArr2[i9 + 1] = (byte) (iM8332EcrQTnpuWeU >> 8);
            for (int i10 = 0; i10 < i7 * 2; i10++) {
                byte b = bArr[((i10 / 8) * i4 * 4) + i6 + ((i10 / 2) % 4)];
                int i11 = i10 % 2 == 0 ? b & 15 : (b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4;
                int i12 = ((((i11 & 7) * 2) + 1) * i8) >> 3;
                if ((i11 & 8) != 0) {
                    i12 = -i12;
                }
                iM8332EcrQTnpuWeU = Util.m8332EcrQTnpuWeU(iM8332EcrQTnpuWeU + i12, -32768, 32767);
                i9 += i4 * 2;
                bArr2[i9] = (byte) (iM8332EcrQTnpuWeU & 255);
                bArr2[i9 + 1] = (byte) (iM8332EcrQTnpuWeU >> 8);
                int i13 = iMin + f13442qkFVOXoB[i11];
                int[] iArr = f13443zyhKq;
                iMin = Util.m8332EcrQTnpuWeU(i13, 0, iArr.length - 1);
                i8 = iArr[iMin];
            }
        }
    }

    public interface OutputWriter {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        boolean mo13347EcrQTnpuWeUzy(ExtractorInput extractorInput, long j);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo13350ixm(int i, long j);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo13351zyhKqkFVOX(long j);
    }

    public static final class PassthroughOutputWriter implements OutputWriter {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TrackOutput f13456EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final Format f13457RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final WavFormat f13458ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public long f13459puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ExtractorOutput f13460zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public long f13461jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f13462qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f13463oBRSAaY;

        public PassthroughOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavFormat wavFormat, String str, int i) throws ParserException {
            this.f13460zyhKqkFVOX = extractorOutput;
            this.f13456EcrQTnpuWeUzy = trackOutput;
            this.f13458ixm = wavFormat;
            int i2 = (wavFormat.f13464EcrQTnpuWeUzy * wavFormat.f13468jtfZsNJMlC) / 8;
            if (wavFormat.f13470oBRSAaY == i2) {
                int i3 = wavFormat.f13466ixm;
                int i4 = i3 * i2 * 8;
                int iMax = Math.max(i2, (i3 * i2) / 10);
                this.f13463oBRSAaY = iMax;
                this.f13457RSAaYb = new Format.Builder().m7450AaYbLdH(str).m7465YbLdHgw(i4).m7470JMlC(i4).m7466zyhK(iMax).m7449OXoBRS(wavFormat.f13464EcrQTnpuWeUzy).m7476oBRSAaYb(wavFormat.f13466ixm).m7453kFVOXoBRSAaY(i).m7454eUzyhK();
                return;
            }
            throw ParserException.m7662zyhKqkFVOX("Expected block size: " + i2 + "; got: " + wavFormat.f13470oBRSAaY, null);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo13347EcrQTnpuWeUzy(ExtractorInput extractorInput, long j) {
            int i;
            int i2;
            long j2 = j;
            while (j2 > 0 && (i = this.f13462qkFVOXoBRSAaY) < (i2 = this.f13463oBRSAaY)) {
                int iMo11067EcrQTnpuWeUzy = this.f13456EcrQTnpuWeUzy.mo11067EcrQTnpuWeUzy(extractorInput, (int) Math.min(i2 - i, j2), true);
                if (iMo11067EcrQTnpuWeUzy == -1) {
                    j2 = 0;
                } else {
                    this.f13462qkFVOXoBRSAaY += iMo11067EcrQTnpuWeUzy;
                    j2 -= (long) iMo11067EcrQTnpuWeUzy;
                }
            }
            WavFormat wavFormat = this.f13458ixm;
            int i3 = wavFormat.f13470oBRSAaY;
            int i4 = this.f13462qkFVOXoBRSAaY / i3;
            if (i4 > 0) {
                long jM8361XoBRSAaYbLdH = this.f13461jtfZsNJMlC + Util.m8361XoBRSAaYbLdH(this.f13459puWeUzyhK, 1000000L, wavFormat.f13466ixm);
                int i5 = i4 * i3;
                int i6 = this.f13462qkFVOXoBRSAaY - i5;
                this.f13456EcrQTnpuWeUzy.mo9274jtfZsNJMlC(jM8361XoBRSAaYbLdH, 1, i5, i6, null);
                this.f13459puWeUzyhK += (long) i4;
                this.f13462qkFVOXoBRSAaY = i6;
            }
            return j2 <= 0;
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo13350ixm(int i, long j) {
            this.f13460zyhKqkFVOX.mo9269lCixm(new WavSeekMap(this.f13458ixm, 1, i, j));
            this.f13456EcrQTnpuWeUzy.mo11108oBRSAaY(this.f13457RSAaYb);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo13351zyhKqkFVOX(long j) {
            this.f13461jtfZsNJMlC = j;
            this.f13462qkFVOXoBRSAaY = 0;
            this.f13459puWeUzyhK = 0L;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m13339RSAaYb() {
        return new Extractor[]{new WavExtractor()};
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    private void m13340oBRSAaY() {
        Assertions.m8060lCixm(this.f13435EcrQTnpuWeUzy);
        Util.m8338lCixm(this.f13438zyhKqkFVOX);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m13341DjtfZs(ExtractorInput extractorInput) {
        this.f13436RSAaYb = WavHeaderReader.m13357ixm(extractorInput);
        this.f13437ixm = 2;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        m13340oBRSAaY();
        int i = this.f13437ixm;
        if (i == 0) {
            m13345jtfZsNJMlC(extractorInput);
            return 0;
        }
        if (i == 1) {
            m13341DjtfZs(extractorInput);
            return 0;
        }
        if (i == 2) {
            m13343YbLdHgwGPDjtfZsN(extractorInput);
            return 0;
        }
        if (i == 3) {
            m13344zyhKq(extractorInput);
            return 0;
        }
        if (i == 4) {
            return m13342qkFVOXoB(extractorInput);
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int m13342qkFVOXoB(ExtractorInput extractorInput) {
        Assertions.m8065qkFVOXoBRSAaY(this.f13440qkFVOXoBRSAaY != -1);
        return ((OutputWriter) Assertions.m8066oBRSAaY(this.f13441oBRSAaY)).mo13347EcrQTnpuWeUzy(extractorInput, this.f13440qkFVOXoBRSAaY - extractorInput.getPosition()) ? -1 : 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f13438zyhKqkFVOX = extractorOutput;
        this.f13435EcrQTnpuWeUzy = extractorOutput.mo9268RSAaYb(0, 1);
        extractorOutput.mo9270RSAaYbLdHgwGP();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        this.f13437ixm = j == 0 ? 0 : 4;
        OutputWriter outputWriter = this.f13441oBRSAaY;
        if (outputWriter != null) {
            outputWriter.mo13351zyhKqkFVOX(j2);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m13343YbLdHgwGPDjtfZsN(ExtractorInput extractorInput) throws ParserException {
        WavFormat wavFormatM13355EcrQTnpuWeUzy = WavHeaderReader.m13355EcrQTnpuWeUzy(extractorInput);
        int i = wavFormatM13355EcrQTnpuWeUzy.f13467zyhKqkFVOX;
        if (i == 17) {
            this.f13441oBRSAaY = new ImaAdPcmOutputWriter(this.f13438zyhKqkFVOX, this.f13435EcrQTnpuWeUzy, wavFormatM13355EcrQTnpuWeUzy);
        } else if (i == 6) {
            this.f13441oBRSAaY = new PassthroughOutputWriter(this.f13438zyhKqkFVOX, this.f13435EcrQTnpuWeUzy, wavFormatM13355EcrQTnpuWeUzy, "audio/g711-alaw", -1);
        } else if (i == 7) {
            this.f13441oBRSAaY = new PassthroughOutputWriter(this.f13438zyhKqkFVOX, this.f13435EcrQTnpuWeUzy, wavFormatM13355EcrQTnpuWeUzy, "audio/g711-mlaw", -1);
        } else {
            int iM12220zyhKqkFVOX = WavUtil.m12220zyhKqkFVOX(i, wavFormatM13355EcrQTnpuWeUzy.f13468jtfZsNJMlC);
            if (iM12220zyhKqkFVOX == 0) {
                throw ParserException.m7661ixm("Unsupported WAV format type: " + wavFormatM13355EcrQTnpuWeUzy.f13467zyhKqkFVOX);
            }
            this.f13441oBRSAaY = new PassthroughOutputWriter(this.f13438zyhKqkFVOX, this.f13435EcrQTnpuWeUzy, wavFormatM13355EcrQTnpuWeUzy, "audio/raw", iM12220zyhKqkFVOX);
        }
        this.f13437ixm = 3;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m13344zyhKq(ExtractorInput extractorInput) throws ParserException {
        Pair pairM13359oBRSAaY = WavHeaderReader.m13359oBRSAaY(extractorInput);
        this.f13439jtfZsNJMlC = ((Long) pairM13359oBRSAaY.first).intValue();
        long jLongValue = ((Long) pairM13359oBRSAaY.second).longValue();
        long j = this.f13436RSAaYb;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        this.f13440qkFVOXoBRSAaY = ((long) this.f13439jtfZsNJMlC) + jLongValue;
        long length = extractorInput.getLength();
        if (length != -1 && this.f13440qkFVOXoBRSAaY > length) {
            Log.m8166puWeUzyhK("WavExtractor", "Data exceeds input length: " + this.f13440qkFVOXoBRSAaY + ", " + length);
            this.f13440qkFVOXoBRSAaY = length;
        }
        ((OutputWriter) Assertions.m8066oBRSAaY(this.f13441oBRSAaY)).mo13350ixm(this.f13439jtfZsNJMlC, this.f13440qkFVOXoBRSAaY);
        this.f13437ixm = 4;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        return WavHeaderReader.m13358zyhKqkFVOX(extractorInput);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m13345jtfZsNJMlC(ExtractorInput extractorInput) throws ParserException {
        boolean z;
        if (extractorInput.getPosition() == 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.m8065qkFVOXoBRSAaY(z);
        int i = this.f13439jtfZsNJMlC;
        if (i != -1) {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(i);
            this.f13437ixm = 4;
        } else {
            if (WavHeaderReader.m13358zyhKqkFVOX(extractorInput)) {
                extractorInput.mo12091YbLdHgwGPDjtfZsN((int) (extractorInput.mo12093jtfZsNJMlC() - extractorInput.getPosition()));
                this.f13437ixm = 1;
                return;
            }
            throw ParserException.m7662zyhKqkFVOX(UnvuQm.hWkWvW, null);
        }
    }
}
