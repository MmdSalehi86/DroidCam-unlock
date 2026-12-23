package androidx.media3.common.audio;

import android.util.SparseArray;
import androidx.media3.common.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ChannelMixingAudioProcessor extends BaseAudioProcessor {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final SparseArray f7989lCixm = new SparseArray();

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public AudioProcessor.AudioFormat mo7969puWeUzyhK(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        if (audioFormat.f7979ixm != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        ChannelMixingMatrix channelMixingMatrix = (ChannelMixingMatrix) this.f7989lCixm.get(audioFormat.f7977EcrQTnpuWeUzy);
        if (channelMixingMatrix != null) {
            return channelMixingMatrix.m7978puWeUzyhK() ? AudioProcessor.AudioFormat.f7976oBRSAaY : new AudioProcessor.AudioFormat(audioFormat.f7980zyhKqkFVOX, channelMixingMatrix.m7979jtfZsNJMlC(), 2);
        }
        throw new AudioProcessor.UnhandledAudioFormatException("No mixing matrix for input channel count", audioFormat);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo7960oBRSAaY(ByteBuffer byteBuffer) {
        ChannelMixingMatrix channelMixingMatrix = (ChannelMixingMatrix) Assertions.m8060lCixm((ChannelMixingMatrix) this.f7989lCixm.get(this.f7982EcrQTnpuWeUzy.f7977EcrQTnpuWeUzy));
        int iRemaining = byteBuffer.remaining() / this.f7982EcrQTnpuWeUzy.f7978RSAaYb;
        ByteBuffer byteBufferM7966DjtfZs = m7966DjtfZs(this.f7984ixm.f7978RSAaYb * iRemaining);
        AudioMixingUtil.m7942RSAaYb(byteBuffer, this.f7982EcrQTnpuWeUzy, byteBufferM7966DjtfZs, this.f7984ixm, channelMixingMatrix, iRemaining, false, true);
        byteBufferM7966DjtfZs.flip();
    }
}
