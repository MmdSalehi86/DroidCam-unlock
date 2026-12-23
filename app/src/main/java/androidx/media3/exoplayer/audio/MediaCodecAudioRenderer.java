package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.MediaFormatUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.MediaClock;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.extractor.VorbisUtil;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public int f9645GPDjtfZsNJ;

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public int f9646xb6ca75cb;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public boolean f9647xa7fb02d5;

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final AudioRendererEventListener.EventDispatcher f9648vIEcrQTnpuWeUz;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public boolean f9649npuWeUzy;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public boolean f9650fZsNJMlCixm;

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public final Context f9651xb182ba07;

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final AudioSink f9652hKqkFVOXoB;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public Format f9653ZsNJMlCixm;

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public long f9654fZsNJMlCixm;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public boolean f9655oBRSAaYbLdHgwGPDj;

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public boolean f9656bLdHgwGPDjt;

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public boolean f9657hKqkFVOX;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public Format f9658VOXoBRSAa;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public long f9659ixm;

    public static final class Api23 {
        private Api23() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m10064zyhKqkFVOX(AudioSink audioSink, Object obj) {
            audioSink.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    public final class AudioSinkListener implements AudioSink.Listener {
        public AudioSinkListener() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public void onSkipSilenceEnabledChanged(boolean z) {
            MediaCodecAudioRenderer.this.f9648vIEcrQTnpuWeUz.m9820sNJMlCixm(z);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo9857EcrQTnpuWeUzy(AudioSink.AudioTrackConfig audioTrackConfig) {
            MediaCodecAudioRenderer.this.f9648vIEcrQTnpuWeUz.m9818EcrQTnpuWeU(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo9858RSAaYb(Exception exc) {
            Log.m8163RSAaYb("MediaCodecAudioRenderer", "Audio sink error", exc);
            MediaCodecAudioRenderer.this.f9648vIEcrQTnpuWeUz.m9825zyhKq(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo9859fZsNJMl() {
            Renderer.WakeupListener wakeupListenerM10448TnpuWeUzyhK = MediaCodecAudioRenderer.this.m10448TnpuWeUzyhK();
            if (wakeupListenerM10448TnpuWeUzyhK != null) {
                wakeupListenerM10448TnpuWeUzyhK.mo9237EcrQTnpuWeUzy();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo9860lCixm() {
            MediaCodecAudioRenderer.this.m10043YbLdHgwGPDjtfZ();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo9861ixm(long j) {
            MediaCodecAudioRenderer.this.f9648vIEcrQTnpuWeUz.m9827xm(j);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo9862puWeUzyhK() {
            MediaCodecAudioRenderer.this.m8898Cixm();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo9863zyhKqkFVOX(AudioSink.AudioTrackConfig audioTrackConfig) {
            MediaCodecAudioRenderer.this.f9648vIEcrQTnpuWeUz.m9822RSAaYbLdHgwGP(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo9864jtfZsNJMlC() {
            Renderer.WakeupListener wakeupListenerM10448TnpuWeUzyhK = MediaCodecAudioRenderer.this.m10448TnpuWeUzyhK();
            if (wakeupListenerM10448TnpuWeUzyhK != null) {
                wakeupListenerM10448TnpuWeUzyhK.mo9238zyhKqkFVOX();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo9865qkFVOXoBRSAaY(int i, long j, long j2) {
            MediaCodecAudioRenderer.this.f9648vIEcrQTnpuWeUz.m9826AaYbLdHgwGPDjtfZ(i, j, j2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo9866oBRSAaY() {
            MediaCodecAudioRenderer.this.f9650fZsNJMlCixm = true;
        }
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, boolean z, Handler handler, AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(1, factory, mediaCodecSelector, z, 44100.0f);
        this.f9651xb182ba07 = context.getApplicationContext();
        this.f9652hKqkFVOXoB = audioSink;
        this.f9645GPDjtfZsNJ = -1000;
        this.f9648vIEcrQTnpuWeUz = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        this.f9654fZsNJMlCixm = -9223372036854775807L;
        audioSink.mo9840RSAaYbLdHgwGP(new AudioSinkListener());
    }

    /* JADX INFO: renamed from: ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: contains not printable characters */
    public static boolean m10032npuWeUzy(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ, reason: contains not printable characters */
    public static boolean m10035Cixm() {
        if (Util.f8239zyhKqkFVOX != 23) {
            return false;
        }
        String str = Util.f8231RSAaYb;
        return "ZTE B2017G".equals(str) || "AXON 7 mini".equals(str);
    }

    /* JADX INFO: renamed from: ⷀÔↅýጃR㮨S㣯AⲤÑᚒaᬑê㽅ãⲡæ㞮YᏴÐ㞟bၿÓ㽫LⲴdねHቩìἆg㓕w㬷á㪄G㬴P, reason: contains not printable characters */
    public static List m10036RSAaYbLdHgwGP(MediaCodecSelector mediaCodecSelector, Format format, boolean z, AudioSink audioSink) {
        MediaCodecInfo mediaCodecInfoM10524AaYbLdHgwGPDjtfZ;
        if (format.f7273zyhKq == null) {
            return TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
        }
        return (!audioSink.mo9846zyhKqkFVOX(format) || (mediaCodecInfoM10524AaYbLdHgwGPDjtfZ = MediaCodecUtil.m10524AaYbLdHgwGPDjtfZ()) == null) ? MediaCodecUtil.m10526xm(mediaCodecSelector, format, z, false) : TnpuWeUzyhK.m22172hKqkFVOX(mediaCodecInfoM10524AaYbLdHgwGPDjtfZ);
    }

    /* JADX INFO: renamed from: もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO, reason: contains not printable characters */
    private void m10037puWeUzyhKqkFVO() {
        long jMo9854zyhKqkFVOX = this.f9652hKqkFVOXoB.mo9854zyhKqkFVOX(mo9418EcrQTnpuWeUzy());
        if (jMo9854zyhKqkFVOX != Long.MIN_VALUE) {
            if (!this.f9655oBRSAaYbLdHgwGPDj) {
                jMo9854zyhKqkFVOX = Math.max(this.f9659ixm, jMo9854zyhKqkFVOX);
            }
            this.f9659ixm = jMo9854zyhKqkFVOX;
            this.f9655oBRSAaYbLdHgwGPDj = false;
        }
    }

    /* JADX INFO: renamed from: 㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô, reason: contains not printable characters */
    private int m10038zyh(MediaCodecInfo mediaCodecInfo, Format format) {
        int i;
        if (!"OMX.google.raw.decoder".equals(mediaCodecInfo.f9924zyhKqkFVOX) || (i = Util.f8239zyhKqkFVOX) >= 24 || (i == 23 && Util.m8346puWeUzyh(this.f9651xb182ba07))) {
            return format.f7263RSAaYbLdHgwGP;
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    public static boolean m10039xd142c30e(String str) {
        if (Util.f8239zyhKqkFVOX >= 24 || !"OMX.SEC.aac.dec".equals(str) || !"samsung".equals(Util.f8237ixm)) {
            return false;
        }
        String str2 = Util.f8229EcrQTnpuWeUzy;
        return str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte");
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return this.f9652hKqkFVOXoB.mo9831DjtfZs() || super.isReady();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9418EcrQTnpuWeUzy() {
        return super.mo9418EcrQTnpuWeUzy() && this.f9652hKqkFVOXoB.mo9830EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public final int m10042oBRSAaYbL(Format format) {
        AudioOffloadSupport audioOffloadSupportMo9833fZsNJMl = this.f9652hKqkFVOXoB.mo9833fZsNJMl(format);
        if (!audioOffloadSupportMo9833fZsNJMl.f9422zyhKqkFVOX) {
            return 0;
        }
        int i = audioOffloadSupportMo9833fZsNJMl.f9420EcrQTnpuWeUzy ? 1536 : 512;
        return audioOffloadSupportMo9833fZsNJMl.f9421ixm ? i | 2048 : i;
    }

    /* JADX INFO: renamed from: ይãẤæḾYㆮÐ㦴bṗÓᩀLᔩdⵢHㄇìなg㺕wኆá㢱G㑫P㼳D㼕j㷺Ç㦞tဘâ㯙Û㟠fᦒÁ㽎àᩅZ, reason: contains not printable characters */
    public void m10043YbLdHgwGPDjtfZ() {
        this.f9655oBRSAaYbLdHgwGPDj = true;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public PlaybackParameters mo8931RSAaYb() {
        return this.f9652hKqkFVOXoB.mo9832RSAaYb();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public MediaCodecAdapter.Configuration mo10044lCixm(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f) {
        this.f9646xb6ca75cb = m10045xe272e21e(mediaCodecInfo, format, m8896VOXoBRSAaYb());
        this.f9656bLdHgwGPDjt = m10039xd142c30e(mediaCodecInfo.f9924zyhKqkFVOX);
        this.f9649npuWeUzy = m10032npuWeUzy(mediaCodecInfo.f9924zyhKqkFVOX);
        MediaFormat mediaFormatM10053gwGPDjtfZsNJM = m10053gwGPDjtfZsNJM(format, mediaCodecInfo.f9922ixm, this.f9646xb6ca75cb, f);
        this.f9658VOXoBRSAa = (!"audio/raw".equals(mediaCodecInfo.f9918EcrQTnpuWeUzy) || "audio/raw".equals(format.f7273zyhKq)) ? null : format;
        return MediaCodecAdapter.Configuration.m10374zyhKqkFVOX(mediaCodecInfo, mediaFormatM10053gwGPDjtfZsNJM, format, mediaCrypto);
    }

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public int m10045xe272e21e(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int iM10038zyh = m10038zyh(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            return iM10038zyh;
        }
        for (Format format2 : formatArr) {
            if (mediaCodecInfo.m10408oBRSAaY(format, format2).f8734RSAaYb != 0) {
                iM10038zyh = Math.max(iM10038zyh, m10038zyh(mediaCodecInfo, format2));
            }
        }
        return iM10038zyh;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public DecoderReuseEvaluation mo10046xb6ca75cb(FormatHolder formatHolder) throws ExoPlaybackException {
        Format format = (Format) Assertions.m8066oBRSAaY(formatHolder.f9013EcrQTnpuWeUzy);
        this.f9653ZsNJMlCixm = format;
        DecoderReuseEvaluation decoderReuseEvaluationMo10046xb6ca75cb = super.mo10046xb6ca75cb(formatHolder);
        this.f9648vIEcrQTnpuWeUz.m9819lCixm(format, decoderReuseEvaluationMo10046xb6ca75cb);
        return decoderReuseEvaluationMo10046xb6ca75cb;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo8862zyhKq() {
        this.f9647xa7fb02d5 = true;
        this.f9653ZsNJMlCixm = null;
        try {
            this.f9652hKqkFVOXoB.flush();
            try {
                super.mo8862zyhKq();
            } finally {
                this.f9648vIEcrQTnpuWeUz.m9821DjtfZsNJMl(this.f9986DjtfZsNJ);
            }
        } catch (Throwable th) {
            try {
                super.mo8862zyhKq();
                throw th;
            } finally {
                this.f9648vIEcrQTnpuWeUz.m9821DjtfZsNJMl(this.f9986DjtfZsNJ);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public List mo10047JMlC(MediaCodecSelector mediaCodecSelector, Format format, boolean z) {
        return MediaCodecUtil.m10509sNJMlCixm(m10036RSAaYbLdHgwGP(mediaCodecSelector, format, z, this.f9652hKqkFVOXoB), format);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
    public void mo8865LdHgwGPDjtfZ() {
        this.f9650fZsNJMlCixm = false;
        try {
            super.mo8865LdHgwGPDjtfZ();
        } finally {
            if (this.f9647xa7fb02d5) {
                this.f9647xa7fb02d5 = false;
                this.f9652hKqkFVOXoB.reset();
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public DecoderReuseEvaluation mo10048kFVOXoBRSAaY(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationM10408oBRSAaY = mediaCodecInfo.m10408oBRSAaY(format, format2);
        int i = decoderReuseEvaluationM10408oBRSAaY.f8737oBRSAaY;
        if (m10446NJMlC(format2)) {
            i |= 32768;
        }
        if (m10038zyh(mediaCodecInfo, format2) > this.f9646xb6ca75cb) {
            i |= 64;
        }
        int i2 = i;
        return new DecoderReuseEvaluation(mediaCodecInfo.f9924zyhKqkFVOX, format, format2, i2 != 0 ? 0 : decoderReuseEvaluationM10408oBRSAaY.f8734RSAaYb, i2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public void mo10049vIEcrQTnpuWeUz(String str, MediaCodecAdapter.Configuration configuration, long j, long j2) {
        this.f9648vIEcrQTnpuWeUz.m9829zyhKqkFVOX(str, j, j2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public void mo10050npuWeUzy(long j) {
        this.f9652hKqkFVOXoB.mo9842ixm(j);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public boolean mo10051fZsNJMlCixm(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException {
        Assertions.m8066oBRSAaY(byteBuffer);
        this.f9654fZsNJMlCixm = -9223372036854775807L;
        if (this.f9658VOXoBRSAa != null && (i2 & 2) != 0) {
            ((MediaCodecAdapter) Assertions.m8066oBRSAaY(mediaCodecAdapter)).mo10309DjtfZs(i, false);
            return true;
        }
        if (z) {
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.mo10309DjtfZs(i, false);
            }
            this.f9986DjtfZsNJ.f8730jtfZsNJMlC += i3;
            this.f9652hKqkFVOXoB.mo9837lCixm();
            return true;
        }
        try {
            if (!this.f9652hKqkFVOXoB.mo9849AaYbLdHgwGPDjtfZ(byteBuffer, j3, i3)) {
                this.f9654fZsNJMlCixm = j3;
                return false;
            }
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.mo10309DjtfZs(i, false);
            }
            this.f9986DjtfZsNJ.f8732oBRSAaY += i3;
            return true;
        } catch (AudioSink.InitializationException e) {
            throw m8881Cixm(e, this.f9653ZsNJMlCixm, e.f9436EcrQTnpuWeUz, (!m10433sNJMl() || m8870eUzyhK().f9170zyhKqkFVOX == 0) ? 5001 : 5004);
        } catch (AudioSink.WriteException e2) {
            throw m8881Cixm(e2, format, e2.f9441EcrQTnpuWeUz, (!m10433sNJMl() || m8870eUzyhK().f9170zyhKqkFVOX == 0) ? 5002 : 5003);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public MediaClock mo8872ZsNJMlCixm() {
        return this;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public boolean mo8934sNJMlCixm() {
        boolean z = this.f9650fZsNJMlCixm;
        this.f9650fZsNJMlCixm = false;
        return z;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo8874x6428a58a(long j, boolean z) throws ExoPlaybackException {
        super.mo8874x6428a58a(j, z);
        this.f9652hKqkFVOXoB.flush();
        this.f9659ixm = j;
        this.f9650fZsNJMlCixm = false;
        this.f9655oBRSAaYbLdHgwGPDj = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public void mo10052xb182ba07(Exception exc) {
        Log.m8163RSAaYb("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f9648vIEcrQTnpuWeUz.m9823qkFVOXoB(exc);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public void mo8876YbLdHgwGPDjtfZsN(boolean z, boolean z2) {
        super.mo8876YbLdHgwGPDjtfZsN(z, z2);
        this.f9648vIEcrQTnpuWeUz.m9824ixm(this.f9986DjtfZsNJ);
        if (m8870eUzyhK().f9169EcrQTnpuWeUzy) {
            this.f9652hKqkFVOXoB.mo9851xm();
        } else {
            this.f9652hKqkFVOXoB.mo9853OXoBRSAaYbL();
        }
        this.f9652hKqkFVOXoB.mo9839DjtfZsNJMl(m8858xb13f1487());
        this.f9652hKqkFVOXoB.mo9836VOXoBRSAa(m8867XoBRSAaYbLdHgw());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public void mo10054sNJMlCixm() throws ExoPlaybackException {
        try {
            this.f9652hKqkFVOXoB.mo9847YbLdHgwGPDjtfZsN();
            if (m10447tfZsNJ() != -9223372036854775807L) {
                this.f9654fZsNJMlCixm = m10447tfZsNJ();
            }
        } catch (AudioSink.WriteException e) {
            throw m8881Cixm(e, e.f9440VOXoBRSAa, e.f9441EcrQTnpuWeUz, m10433sNJMl() ? 5003 : 5002);
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public long mo8935ixm() {
        if (getState() == 2) {
            m10037puWeUzyhKqkFVO();
        }
        return this.f9659ixm;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public void mo10055hKqkFVOXoB(String str) {
        this.f9648vIEcrQTnpuWeUz.m9828OXoBRSAaYbL(str);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public void mo8884YbLdHgwG() {
        m10037puWeUzyhKqkFVO();
        this.f9657hKqkFVOX = false;
        this.f9652hKqkFVOXoB.pause();
        super.mo8884YbLdHgwG();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public void mo10056npuWeUzy(DecoderInputBuffer decoderInputBuffer) {
        Format format;
        if (Util.f8239zyhKqkFVOX < 29 || (format = decoderInputBuffer.f8652EcrQTnpuWeUz) == null || !Objects.equals(format.f7273zyhKq, "audio/opus") || !m10433sNJMl()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m8066oBRSAaY(decoderInputBuffer.f8650zyhKqkFVO);
        int i = ((Format) Assertions.m8066oBRSAaY(decoderInputBuffer.f8652EcrQTnpuWeUz)).f7256zyhKqkFVO;
        if (byteBuffer.remaining() == 8) {
            this.f9652hKqkFVOXoB.mo9848zyhKq(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public long mo10057qkFVOXoBRSAaY(boolean z, long j, long j2) {
        long j3 = this.f9654fZsNJMlCixm;
        if (j3 == -9223372036854775807L) {
            return super.mo10057qkFVOXoBRSAaY(z, j, j2);
        }
        long jM8364zyhKq = (long) (((j3 - j) / (mo8931RSAaYb() != null ? mo8931RSAaYb().f7627zyhKqkFVOX : 1.0f)) / 2.0f);
        if (this.f9657hKqkFVOX) {
            jM8364zyhKq -= Util.m8364zyhKq(m8867XoBRSAaYbLdHgw().mo8075EcrQTnpuWeUzy()) - j2;
        }
        return Math.max(10000L, jM8364zyhKq);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public boolean mo10058bLdHgwGPD(Format format) {
        if (m8870eUzyhK().f9170zyhKqkFVOX != 0) {
            int iM10042oBRSAaYbL = m10042oBRSAaYbL(format);
            if ((iM10042oBRSAaYbL & 512) != 0) {
                if (m8870eUzyhK().f9170zyhKqkFVOX == 2 || (iM10042oBRSAaYbL & Segment.SHARE_MINIMUM) != 0) {
                    return true;
                }
                if (format.f7256zyhKqkFVO == 0 && format.f7247lCixm == 0) {
                    return true;
                }
            }
        }
        return this.f9652hKqkFVOXoB.mo9846zyhKqkFVOX(format);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public void mo8890ixm() {
        this.f9652hKqkFVOXoB.mo9843ixm();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo8941oBRSAaY(PlaybackParameters playbackParameters) {
        this.f9652hKqkFVOXoB.mo9855oBRSAaY(playbackParameters);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public void mo10059bLdHgwGPDjt(Format format, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iM8356SAaYbLdH;
        int i;
        Format format2 = this.f9658VOXoBRSAa;
        int[] iArrM12213zyhKqkFVOX = null;
        if (format2 != null) {
            format = format2;
        } else if (m10444puWeUzyh() != null) {
            Assertions.m8066oBRSAaY(mediaFormat);
            if ("audio/raw".equals(format.f7273zyhKq)) {
                iM8356SAaYbLdH = format.f7281jtfZsNJMlC;
            } else if (Util.f8239zyhKqkFVOX < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iM8356SAaYbLdH = mediaFormat.containsKey("v-bits-per-sample") ? Util.m8356SAaYbLdH(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iM8356SAaYbLdH = mediaFormat.getInteger("pcm-encoding");
            }
            Format formatM7454eUzyhK = new Format.Builder().m7450AaYbLdH("audio/raw").m7453kFVOXoBRSAaY(iM8356SAaYbLdH).m7469ixm(format.f7256zyhKqkFVO).m7473Cixm(format.f7247lCixm).m7441RSAaYbLdHg(format.f7271YbLdHgwGPDjtfZsN).m7472Cixm(format.f7246DjtfZs).m7440vIEcrQTnpuWeU(format.f7270zyhKqkFVOX).m7459Cixm(format.f7245EcrQTnpuWeUzy).m7468MlCixm(format.f7267ixm).m7455SAaYbLdH(format.f7248RSAaYb).m7462xm(format.f7280oBRSAaY).m7477jtfZsNJMl(format.f7275jtfZsNJMlC).m7449OXoBRS(mediaFormat.getInteger("channel-count")).m7476oBRSAaYb(mediaFormat.getInteger("sample-rate")).m7454eUzyhK();
            if (this.f9656bLdHgwGPDjt && formatM7454eUzyhK.f7254RSAaY == 6 && (i = format.f7254RSAaY) < 6) {
                iArrM12213zyhKqkFVOX = new int[i];
                for (int i2 = 0; i2 < format.f7254RSAaY; i2++) {
                    iArrM12213zyhKqkFVOX[i2] = i2;
                }
            } else if (this.f9649npuWeUzy) {
                iArrM12213zyhKqkFVOX = VorbisUtil.m12213zyhKqkFVOX(formatM7454eUzyhK.f7254RSAaY);
            }
            format = formatM7454eUzyhK;
        }
        try {
            if (Util.f8239zyhKqkFVOX >= 29) {
                if (!m10433sNJMl() || m8870eUzyhK().f9170zyhKqkFVOX == 0) {
                    this.f9652hKqkFVOXoB.mo9834EcrQTnpuWeU(0);
                } else {
                    this.f9652hKqkFVOXoB.mo9834EcrQTnpuWeU(m8870eUzyhK().f9170zyhKqkFVOX);
                }
            }
            this.f9652hKqkFVOXoB.mo9845puWeUzyhK(format, 0, iArrM12213zyhKqkFVOX);
        } catch (AudioSink.ConfigurationException e) {
            throw m8863EcrQTnpuWeU(e, e.f9434hKqkFVOX, 5001);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo8899tfZsNJMlCixm() {
        super.mo8899tfZsNJMlCixm();
        this.f9652hKqkFVOXoB.mo9852qkFVOXoBRSAaY();
        this.f9657hKqkFVOX = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public void mo10060VOXoBRSAa() {
        super.mo10060VOXoBRSAa();
        this.f9652hKqkFVOXoB.mo9837lCixm();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
    public int mo10061hKqkFVOXo(MediaCodecSelector mediaCodecSelector, Format format) {
        int i;
        boolean z;
        if (!MimeTypes.m7654YbLdHgwGPDjtfZsN(format.f7273zyhKq)) {
            return AbstractC0845kf.m20635ixm(0);
        }
        int i2 = Util.f8239zyhKqkFVOX >= 21 ? 32 : 0;
        boolean z2 = true;
        boolean z3 = format.f7258eUzyhK != 0;
        boolean zM10426oBRSAaYbLdHgw = MediaCodecRenderer.m10426oBRSAaYbLdHgw(format);
        int i3 = 8;
        if (!zM10426oBRSAaYbLdHgw || (z3 && MediaCodecUtil.m10524AaYbLdHgwGPDjtfZ() == null)) {
            i = 0;
        } else {
            int iM10042oBRSAaYbL = m10042oBRSAaYbL(format);
            if (this.f9652hKqkFVOXoB.mo9846zyhKqkFVOX(format)) {
                return AbstractC0845kf.m20642oBRSAaY(4, 8, i2, iM10042oBRSAaYbL);
            }
            i = iM10042oBRSAaYbL;
        }
        if ("audio/raw".equals(format.f7273zyhKq) && !this.f9652hKqkFVOXoB.mo9846zyhKqkFVOX(format)) {
            return AbstractC0845kf.m20635ixm(1);
        }
        if (!this.f9652hKqkFVOXoB.mo9846zyhKqkFVOX(Util.m8390zyhK(2, format.f7254RSAaY, format.f7272LdHgwGPDjtfZsNJM))) {
            return AbstractC0845kf.m20635ixm(1);
        }
        List listM10036RSAaYbLdHgwGP = m10036RSAaYbLdHgwGP(mediaCodecSelector, format, false, this.f9652hKqkFVOXoB);
        if (listM10036RSAaYbLdHgwGP.isEmpty()) {
            return AbstractC0845kf.m20635ixm(1);
        }
        if (!zM10426oBRSAaYbLdHgw) {
            return AbstractC0845kf.m20635ixm(2);
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) listM10036RSAaYbLdHgwGP.get(0);
        boolean zM10403qkFVOXoB = mediaCodecInfo.m10403qkFVOXoB(format);
        if (!zM10403qkFVOXoB) {
            int i4 = 1;
            while (true) {
                if (i4 >= listM10036RSAaYbLdHgwGP.size()) {
                    z = true;
                    z2 = zM10403qkFVOXoB;
                    break;
                }
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) listM10036RSAaYbLdHgwGP.get(i4);
                if (mediaCodecInfo2.m10403qkFVOXoB(format)) {
                    z = false;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
                i4++;
            }
        } else {
            z = true;
            z2 = zM10403qkFVOXoB;
            break;
        }
        int i5 = z2 ? 4 : 3;
        if (z2 && mediaCodecInfo.m10398EcrQTnpuWeU(format)) {
            i3 = 16;
        }
        return AbstractC0845kf.m20641qkFVOXoBRSAaY(i5, i3, i2, mediaCodecInfo.f9923puWeUzyhK ? 64 : 0, z ? 128 : 0, i);
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public final void m10062XoB() {
        MediaCodecAdapter mediaCodecAdapterM10444puWeUzyh = m10444puWeUzyh();
        if (mediaCodecAdapterM10444puWeUzyh != null && Util.f8239zyhKqkFVOX >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f9645GPDjtfZsNJ));
            mediaCodecAdapterM10444puWeUzyh.mo10318zyhKqkFVOX(bundle);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public float mo10063x9b5a29ab(float f, Format format, Format[] formatArr) {
        int iMax = -1;
        for (Format format2 : formatArr) {
            int i = format2.f7272LdHgwGPDjtfZsNJM;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo8900hKqkFVOX(int i, Object obj) {
        if (i == 2) {
            this.f9652hKqkFVOXoB.mo9850jtfZsNJMlC(((Float) Assertions.m8066oBRSAaY(obj)).floatValue());
            return;
        }
        if (i == 3) {
            this.f9652hKqkFVOXoB.mo9835lCixm((AudioAttributes) Assertions.m8066oBRSAaY((AudioAttributes) obj));
            return;
        }
        if (i == 6) {
            this.f9652hKqkFVOXoB.mo9844EcrQTnpuWeUz((AuxEffectInfo) Assertions.m8066oBRSAaY((AuxEffectInfo) obj));
            return;
        }
        if (i == 12) {
            if (Util.f8239zyhKqkFVOX >= 23) {
                Api23.m10064zyhKqkFVOX(this.f9652hKqkFVOXoB, obj);
            }
        } else if (i == 16) {
            this.f9645GPDjtfZsNJ = ((Integer) Assertions.m8066oBRSAaY(obj)).intValue();
            m10062XoB();
        } else if (i == 9) {
            this.f9652hKqkFVOXoB.mo9856hKqkFVOX(((Boolean) Assertions.m8066oBRSAaY(obj)).booleanValue());
        } else if (i != 10) {
            super.mo8900hKqkFVOX(i, obj);
        } else {
            this.f9652hKqkFVOXoB.mo9841qkFVOXoB(((Integer) Assertions.m8066oBRSAaY(obj)).intValue());
        }
    }

    /* JADX INFO: renamed from: ợì㚲g㥝wをá㖂G㻂PኹDᆋjᇄÇᏏtᙊâ㥇Û㲲fㄯÁ㮢à㞫ZᆗèᴹÙᆑs㸶NዺJᒨÀ㶠ðᵦMᵎé, reason: contains not printable characters */
    public MediaFormat m10053gwGPDjtfZsNJM(Format format, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(JmghxPSwNM.UssYpPrThQFQai, str);
        mediaFormat.setInteger("channel-count", format.f7254RSAaY);
        mediaFormat.setInteger("sample-rate", format.f7272LdHgwGPDjtfZsNJM);
        MediaFormatUtil.m8183DjtfZs(mediaFormat, format.f7279zyhKqkFVOX);
        MediaFormatUtil.m8190YbLdHgwGPDjtfZsN(mediaFormat, "max-input-size", i);
        int i2 = Util.f8239zyhKqkFVOX;
        if (i2 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f && !m10035Cixm()) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(format.f7273zyhKq)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i2 >= 24 && this.f9652hKqkFVOXoB.mo9838sNJMlCixm(Util.m8390zyhK(4, format.f7254RSAaY, format.f7272LdHgwGPDjtfZsNJM)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i2 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f9645GPDjtfZsNJ));
        }
        return mediaFormat;
    }
}
