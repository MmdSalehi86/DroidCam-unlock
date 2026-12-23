package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.WavUtil;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class TeeAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final AudioBufferSink f9680lCixm;

    public interface AudioBufferSink {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo10092EcrQTnpuWeUzy(int i, int i2, int i3);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo10093zyhKqkFVOX(ByteBuffer byteBuffer);
    }

    public static final class WavFileAudioBufferSink implements AudioBufferSink {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final byte[] f9681EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f9682RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f9683lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ByteBuffer f9684ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f9685puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f9686zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f9687jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public RandomAccessFile f9688qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f9689oBRSAaY;

        @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo10092EcrQTnpuWeUzy(int i, int i2, int i3) {
            try {
                m10098oBRSAaY();
            } catch (IOException e) {
                Log.m8163RSAaYb("WaveFileAudioBufferSink", "Error resetting", e);
            }
            this.f9682RSAaYb = i;
            this.f9689oBRSAaY = i2;
            this.f9687jtfZsNJMlC = i3;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m10094RSAaYb() throws IOException {
            if (this.f9688qkFVOXoBRSAaY != null) {
                return;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(m10095ixm(), "rw");
            m10097qkFVOXoBRSAaY(randomAccessFile);
            this.f9688qkFVOXoBRSAaY = randomAccessFile;
            this.f9683lCixm = 44;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String m10095ixm() {
            String str = this.f9686zyhKqkFVOX;
            int i = this.f9685puWeUzyhK;
            this.f9685puWeUzyhK = i + 1;
            return Util.m8341EcrQTnpuWeU("%s-%04d.wav", str, Integer.valueOf(i));
        }

        @Override // androidx.media3.exoplayer.audio.TeeAudioProcessor.AudioBufferSink
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo10093zyhKqkFVOX(ByteBuffer byteBuffer) {
            try {
                m10094RSAaYb();
                m10096jtfZsNJMlC(byteBuffer);
            } catch (IOException e) {
                Log.m8163RSAaYb("WaveFileAudioBufferSink", "Error writing data", e);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m10096jtfZsNJMlC(ByteBuffer byteBuffer) throws IOException {
            RandomAccessFile randomAccessFile = (RandomAccessFile) Assertions.m8066oBRSAaY(this.f9688qkFVOXoBRSAaY);
            while (byteBuffer.hasRemaining()) {
                int iMin = Math.min(byteBuffer.remaining(), this.f9681EcrQTnpuWeUzy.length);
                byteBuffer.get(this.f9681EcrQTnpuWeUzy, 0, iMin);
                randomAccessFile.write(this.f9681EcrQTnpuWeUzy, 0, iMin);
                this.f9683lCixm += iMin;
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m10097qkFVOXoBRSAaY(RandomAccessFile randomAccessFile) throws IOException {
            randomAccessFile.writeInt(1380533830);
            randomAccessFile.writeInt(-1);
            randomAccessFile.writeInt(1463899717);
            randomAccessFile.writeInt(1718449184);
            this.f9684ixm.clear();
            this.f9684ixm.putInt(16);
            this.f9684ixm.putShort((short) WavUtil.m12219EcrQTnpuWeUzy(this.f9687jtfZsNJMlC));
            this.f9684ixm.putShort((short) this.f9689oBRSAaY);
            this.f9684ixm.putInt(this.f9682RSAaYb);
            int iM8334Cixm = Util.m8334Cixm(this.f9687jtfZsNJMlC, this.f9689oBRSAaY);
            this.f9684ixm.putInt(this.f9682RSAaYb * iM8334Cixm);
            this.f9684ixm.putShort((short) iM8334Cixm);
            this.f9684ixm.putShort((short) ((iM8334Cixm * 8) / this.f9689oBRSAaY));
            randomAccessFile.write(this.f9681EcrQTnpuWeUzy, 0, this.f9684ixm.position());
            randomAccessFile.writeInt(1684108385);
            randomAccessFile.writeInt(-1);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m10098oBRSAaY() {
            RandomAccessFile randomAccessFile = this.f9688qkFVOXoBRSAaY;
            if (randomAccessFile == null) {
                return;
            }
            try {
                this.f9684ixm.clear();
                this.f9684ixm.putInt(this.f9683lCixm - 8);
                randomAccessFile.seek(4L);
                randomAccessFile.write(this.f9681EcrQTnpuWeUzy, 0, 4);
                this.f9684ixm.clear();
                this.f9684ixm.putInt(this.f9683lCixm - 44);
                randomAccessFile.seek(40L);
                randomAccessFile.write(this.f9681EcrQTnpuWeUzy, 0, 4);
            } catch (IOException e) {
                Log.m8164lCixm("WaveFileAudioBufferSink", "Error updating file size", e);
            }
            try {
                randomAccessFile.close();
            } finally {
                this.f9688qkFVOXoBRSAaY = null;
            }
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo7967fZsNJMl() {
        m10091qkFVOXoB();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo7968lCixm() {
        m10091qkFVOXoB();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m10091qkFVOXoB() {
        if (mo7957ixm()) {
            AudioBufferSink audioBufferSink = this.f9680lCixm;
            AudioProcessor.AudioFormat audioFormat = this.f7982EcrQTnpuWeUzy;
            audioBufferSink.mo10092EcrQTnpuWeUzy(audioFormat.f7980zyhKqkFVOX, audioFormat.f7977EcrQTnpuWeUzy, audioFormat.f7979ixm);
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public AudioProcessor.AudioFormat mo7969puWeUzyhK(AudioProcessor.AudioFormat audioFormat) {
        return audioFormat;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo7971YbLdHgwGPDjtfZsN() {
        m10091qkFVOXoB();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo7960oBRSAaY(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        this.f9680lCixm.mo10093zyhKqkFVOX(Util.m8324lCixm(byteBuffer));
        m7966DjtfZs(iRemaining).put(byteBuffer).flip();
    }
}
