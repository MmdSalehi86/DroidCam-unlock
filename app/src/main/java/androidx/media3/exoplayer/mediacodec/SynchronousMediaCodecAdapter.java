package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter;
import com.dev47apps.obsdroidcam.AbstractC0963n6;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class SynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ByteBuffer[] f10018EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ByteBuffer[] f10019ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MediaCodec f10020zyhKqkFVOX;

    public static class Factory implements MediaCodecAdapter.Factory {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public MediaCodec m10542EcrQTnpuWeUzy(MediaCodecAdapter.Configuration configuration) throws IOException {
            Assertions.m8066oBRSAaY(configuration.f9912zyhKqkFVOX);
            String str = configuration.f9912zyhKqkFVOX.f9924zyhKqkFVOX;
            TraceUtil.m8312zyhKqkFVOX("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            TraceUtil.m8311EcrQTnpuWeUzy();
            return mediaCodecCreateByCodecName;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter$1] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public MediaCodecAdapter mo10329zyhKqkFVOX(MediaCodecAdapter.Configuration configuration) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecM10542EcrQTnpuWeUzy = m10542EcrQTnpuWeUzy(configuration);
                try {
                    TraceUtil.m8312zyhKqkFVOX("configureCodec");
                    mediaCodecM10542EcrQTnpuWeUzy.configure(configuration.f9909EcrQTnpuWeUzy, configuration.f9910RSAaYb, configuration.f9914oBRSAaY, configuration.f9913jtfZsNJMlC);
                    TraceUtil.m8311EcrQTnpuWeUzy();
                    TraceUtil.m8312zyhKqkFVOX("startCodec");
                    mediaCodecM10542EcrQTnpuWeUzy.start();
                    TraceUtil.m8311EcrQTnpuWeUzy();
                    return new SynchronousMediaCodecAdapter(mediaCodecM10542EcrQTnpuWeUzy);
                } catch (IOException | RuntimeException e) {
                    e = e;
                    mediaCodec = mediaCodecM10542EcrQTnpuWeUzy;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (RuntimeException e3) {
                e = e3;
            }
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static /* synthetic */ void m10541zyhKqkFVOX(SynchronousMediaCodecAdapter synchronousMediaCodecAdapter, MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, MediaCodec mediaCodec, long j, long j2) {
        synchronousMediaCodecAdapter.getClass();
        onFrameRenderedListener.mo10377zyhKqkFVOX(synchronousMediaCodecAdapter, j, j2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f10020zyhKqkFVOX.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo10308EcrQTnpuWeUzy(int i, int i2, int i3, long j, int i4) {
        this.f10020zyhKqkFVOX.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo10309DjtfZs(int i, boolean z) {
        this.f10020zyhKqkFVOX.releaseOutputBuffer(i, z);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo10310RSAaYb(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        this.f10020zyhKqkFVOX.queueSecureInputBuffer(i, i2, cryptoInfo.m8785zyhKqkFVOX(), j, i3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10311fZsNJMl() {
        return this.f10020zyhKqkFVOX.dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public ByteBuffer mo10312EcrQTnpuWeU(int i) {
        return Util.f8239zyhKqkFVOX >= 21 ? this.f10020zyhKqkFVOX.getOutputBuffer(i) : ((ByteBuffer[]) Util.m8338lCixm(this.f10019ixm))[i];
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo10313lCixm(int i, long j) {
        this.f10020zyhKqkFVOX.releaseOutputBuffer(i, j);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo10314RSAaYbLdHgwGP(Surface surface) {
        this.f10020zyhKqkFVOX.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo10315qkFVOXoB(int i) {
        this.f10020zyhKqkFVOX.setVideoScalingMode(i);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10316ixm() {
        this.f10018EcrQTnpuWeUzy = null;
        this.f10019ixm = null;
        try {
            int i = Util.f8239zyhKqkFVOX;
            if (i >= 30 && i < 33) {
                this.f10020zyhKqkFVOX.stop();
            }
        } finally {
            this.f10020zyhKqkFVOX.release();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public MediaFormat mo10317puWeUzyhK() {
        return this.f10020zyhKqkFVOX.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10318zyhKqkFVOX(Bundle bundle) {
        this.f10020zyhKqkFVOX.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public int mo10319YbLdHgwGPDjtfZsN(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f10020zyhKqkFVOX.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && Util.f8239zyhKqkFVOX < 21) {
                this.f10019ixm = this.f10020zyhKqkFVOX.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public ByteBuffer mo10320zyhKq(int i) {
        return Util.f8239zyhKqkFVOX >= 21 ? this.f10020zyhKqkFVOX.getInputBuffer(i) : ((ByteBuffer[]) Util.m8338lCixm(this.f10018EcrQTnpuWeUzy))[i];
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public boolean mo10322jtfZsNJMlC() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo10323qkFVOXoBRSAaY(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        this.f10020zyhKqkFVOX.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.dev47apps.obsdroidcam.kl
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                SynchronousMediaCodecAdapter.m10541zyhKqkFVOX(this.f19353zyhKqkFVOX, onFrameRenderedListener, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public /* synthetic */ boolean mo10324oBRSAaY(MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener) {
        return AbstractC0963n6.m20828zyhKqkFVOX(this, onBufferAvailableListener);
    }

    public SynchronousMediaCodecAdapter(MediaCodec mediaCodec) {
        this.f10020zyhKqkFVOX = mediaCodec;
        if (Util.f8239zyhKqkFVOX < 21) {
            this.f10018EcrQTnpuWeUzy = mediaCodec.getInputBuffers();
            this.f10019ixm = mediaCodec.getOutputBuffers();
        }
    }
}
