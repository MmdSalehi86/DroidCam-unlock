package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class ChannelMappingAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int[] f9492fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int[] f9493lCixm;

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo7968lCixm() {
        this.f9492fZsNJMl = this.f9493lCixm;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m9908qkFVOXoB(int[] iArr) {
        this.f9493lCixm = iArr;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public AudioProcessor.AudioFormat mo7969puWeUzyhK(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f9493lCixm;
        if (iArr == null) {
            return AudioProcessor.AudioFormat.f7976oBRSAaY;
        }
        if (audioFormat.f7979ixm != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        boolean z = audioFormat.f7977EcrQTnpuWeUzy != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= audioFormat.f7977EcrQTnpuWeUzy) {
                throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new AudioProcessor.AudioFormat(audioFormat.f7980zyhKqkFVOX, iArr.length, 2) : AudioProcessor.AudioFormat.f7976oBRSAaY;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo7971YbLdHgwGPDjtfZsN() {
        this.f9492fZsNJMl = null;
        this.f9493lCixm = null;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo7960oBRSAaY(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) Assertions.m8066oBRSAaY(this.f9492fZsNJMl);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM7966DjtfZs = m7966DjtfZs(((iLimit - iPosition) / this.f7982EcrQTnpuWeUzy.f7978RSAaYb) * this.f7984ixm.f7978RSAaYb);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferM7966DjtfZs.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.f7982EcrQTnpuWeUzy.f7978RSAaYb;
        }
        byteBuffer.position(iLimit);
        byteBufferM7966DjtfZs.flip();
    }
}
