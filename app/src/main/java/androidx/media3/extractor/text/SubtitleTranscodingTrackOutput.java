package androidx.media3.extractor.text;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.media3.extractor.TrackOutput;
import com.dev47apps.obsdroidcam.Um;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
final class SubtitleTranscodingTrackOutput implements TrackOutput {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SubtitleParser.Factory f12676EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Format f12678lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public SubtitleParser f12680puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TrackOutput f12681zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final CueEncoder f12679ixm = new CueEncoder();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f12684oBRSAaY = 0;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f12682jtfZsNJMlC = 0;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public byte[] f12683qkFVOXoBRSAaY = Util.f8242jtfZsNJMlC;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ParsableByteArray f12677RSAaYb = new ParsableByteArray();

    public SubtitleTranscodingTrackOutput(TrackOutput trackOutput, SubtitleParser.Factory factory) {
        this.f12681zyhKqkFVOX = trackOutput;
        this.f12676EcrQTnpuWeUzy = factory;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ int mo11067EcrQTnpuWeUzy(DataReader dataReader, int i, boolean z) {
        return Um.m19084zyhKqkFVOX(this, dataReader, i, z);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public /* synthetic */ void mo11070RSAaYb(ParsableByteArray parsableByteArray, int i) {
        Um.m19083EcrQTnpuWeUzy(this, parsableByteArray, i);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m12800fZsNJMl() {
        SubtitleParser subtitleParser = this.f12680puWeUzyhK;
        if (subtitleParser != null) {
            subtitleParser.reset();
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m12801lCixm(CuesWithTiming cuesWithTiming, long j, int i) {
        Assertions.m8060lCixm(this.f12678lCixm);
        byte[] bArrM12762zyhKqkFVOX = this.f12679ixm.m12762zyhKqkFVOX(cuesWithTiming.f12644zyhKqkFVOX, cuesWithTiming.f12643ixm);
        this.f12677RSAaYb.m8235zyhKq(bArrM12762zyhKqkFVOX);
        this.f12681zyhKqkFVOX.mo11070RSAaYb(this.f12677RSAaYb, bArrM12762zyhKqkFVOX.length);
        long j2 = cuesWithTiming.f12641EcrQTnpuWeUzy;
        if (j2 == -9223372036854775807L) {
            Assertions.m8065qkFVOXoBRSAaY(this.f12678lCixm.f7261DjtfZsNJMl == Long.MAX_VALUE);
        } else {
            long j3 = this.f12678lCixm.f7261DjtfZsNJMl;
            j = j3 == Long.MAX_VALUE ? j + j2 : j2 + j3;
        }
        this.f12681zyhKqkFVOX.mo9274jtfZsNJMlC(j, i, bArrM12762zyhKqkFVOX.length, 0, null);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo11095ixm(DataReader dataReader, int i, boolean z, int i2) throws EOFException {
        if (this.f12680puWeUzyhK == null) {
            return this.f12681zyhKqkFVOX.mo11095ixm(dataReader, i, z, i2);
        }
        m12802puWeUzyhK(i);
        int i3 = dataReader.read(this.f12683qkFVOXoBRSAaY, this.f12682jtfZsNJMlC, i);
        if (i3 != -1) {
            this.f12682jtfZsNJMlC += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m12802puWeUzyhK(int i) {
        int length = this.f12683qkFVOXoBRSAaY.length;
        int i2 = this.f12682jtfZsNJMlC;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.f12684oBRSAaY;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.f12683qkFVOXoBRSAaY;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f12684oBRSAaY, bArr2, 0, i3);
        this.f12684oBRSAaY = 0;
        this.f12682jtfZsNJMlC = i3;
        this.f12683qkFVOXoBRSAaY = bArr2;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo11100zyhKqkFVOX(ParsableByteArray parsableByteArray, int i, int i2) {
        if (this.f12680puWeUzyhK == null) {
            this.f12681zyhKqkFVOX.mo11100zyhKqkFVOX(parsableByteArray, i, i2);
            return;
        }
        m12802puWeUzyhK(i);
        parsableByteArray.m8227DjtfZs(this.f12683qkFVOXoBRSAaY, this.f12682jtfZsNJMlC, i);
        this.f12682jtfZsNJMlC += i;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo11108oBRSAaY(Format format) {
        Assertions.m8066oBRSAaY(format.f7273zyhKq);
        Assertions.m8063zyhKqkFVOX(MimeTypes.m7652puWeUzyhK(format.f7273zyhKq) == 3);
        if (!format.equals(this.f12678lCixm)) {
            this.f12678lCixm = format;
            this.f12680puWeUzyhK = this.f12676EcrQTnpuWeUzy.mo12772zyhKqkFVOX(format) ? this.f12676EcrQTnpuWeUzy.mo12771ixm(format) : null;
        }
        if (this.f12680puWeUzyhK == null) {
            this.f12681zyhKqkFVOX.mo11108oBRSAaY(format);
        } else {
            this.f12681zyhKqkFVOX.mo11108oBRSAaY(format.m7402zyhKqkFVOX().m7450AaYbLdH("application/x-media3-cues").m7447xb13f1487(format.f7273zyhKq).m7443fZsNJMlCixm(Long.MAX_VALUE).m7458YbLdHgwGPDjtfZsN(this.f12676EcrQTnpuWeUzy.mo12770EcrQTnpuWeUzy(format)).m7454eUzyhK());
        }
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo9274jtfZsNJMlC(final long j, final int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
        if (this.f12680puWeUzyhK == null) {
            this.f12681zyhKqkFVOX.mo9274jtfZsNJMlC(j, i, i2, i3, cryptoData);
            return;
        }
        Assertions.m8057EcrQTnpuWeUzy(cryptoData == null, xcsxTCsNzokgj.NFSsPNk);
        int i4 = (this.f12682jtfZsNJMlC - i3) - i2;
        this.f12680puWeUzyhK.mo12794zyhKqkFVOX(this.f12683qkFVOXoBRSAaY, i4, i2, SubtitleParser.OutputOptions.m12795EcrQTnpuWeUzy(), new Consumer() { // from class: androidx.media3.extractor.text.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                this.f13029zyhKqkFVOX.m12801lCixm((CuesWithTiming) obj, j, i);
            }
        });
        int i5 = i4 + i2;
        this.f12684oBRSAaY = i5;
        if (i5 == this.f12682jtfZsNJMlC) {
            this.f12684oBRSAaY = 0;
            this.f12682jtfZsNJMlC = 0;
        }
    }
}
