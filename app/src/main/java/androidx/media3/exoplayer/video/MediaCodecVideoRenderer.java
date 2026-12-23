package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.MediaFormatUtil;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.applovin.shadow.okio.Utf8;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import com.dev47apps.obsdroidcam.B8;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.google.firebase.analytics.connector.internal.fGs.bSkeQy;
import com.inmobi.media.core.config.models.CrashConfig;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer implements VideoFrameReleaseControl.FrameTimingEvaluator {

    /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ, reason: contains not printable characters */
    public static final int[] f11397YbLdHgwGPDjtf = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: 㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi, reason: contains not printable characters */
    public static boolean f11398ZsNJMlCi;

    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ, reason: contains not printable characters */
    public static boolean f11399hKqkFVOX;

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public int f11400RSAaYbLdHg;

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public boolean f11401GPDjtfZsNJ;

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public VideoSize f11402x6321fc81;

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final VideoRendererEventListener.EventDispatcher f11403xb6ca75cb;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public boolean f11404xa7fb02d5;

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    public long f11405EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public int f11406gwGPDjtfZsNJ;

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final VideoSinkProvider f11407vIEcrQTnpuWeUz;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public final boolean f11408npuWeUzy;

    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public VideoSize f11409Cixm;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public VideoSink f11410fZsNJMlCixm;

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public final Context f11411xb182ba07;

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public Size f11412sNJMlCixm;

    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public VideoFrameMetadataListener f11413EcrQTnpuWeU;

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public boolean f11414MlCixm;

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final boolean f11415hKqkFVOXoB;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public final VideoFrameReleaseControl f11416ZsNJMlCixm;

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public boolean f11417bLdHgwGPD;

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public PlaceholderSurface f11418Cixm;

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public Surface f11419fZsNJMlCixm;

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public int f11420vIEcr;

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public int f11421Cixm;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public boolean f11422oBRSAaYbLdHgwGPDj;

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final int f11423bLdHgwGPDjt;

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public int f11424bLdHgwGPDj;

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
    public OnFrameRenderedListenerV23 f11425oBRSAaYbLdHgw;

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public List f11426hKqkFVOX;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public final VideoFrameReleaseControl.FrameReleaseInfo f11427VOXoBRSAa;

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
    public int f11428hKqkFVOXo;

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public long f11429qkFVOXoBRS;

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public int f11430gwGPDjtfZ;

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public long f11431ZsNJMlCi;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public CodecMaxValues f11432ixm;

    public static final class Api26 {
        private Api26() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static boolean m11865zyhKqkFVOX(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null && display.isHdr()) {
                for (int i : display.getHdrCapabilities().getSupportedHdrTypes()) {
                    if (i == 1) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static final class CodecMaxValues {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f11434EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f11435ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f11436zyhKqkFVOX;

        public CodecMaxValues(int i, int i2, int i3) {
            this.f11436zyhKqkFVOX = i;
            this.f11434EcrQTnpuWeUzy = i2;
            this.f11435ixm = i3;
        }
    }

    public final class OnFrameRenderedListenerV23 implements MediaCodecAdapter.OnFrameRenderedListener, Handler.Callback {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Handler f11438hKqkFVOX;

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            Handler handlerM8347RSAaY = Util.m8347RSAaY(this);
            this.f11438hKqkFVOX = handlerM8347RSAaY;
            mediaCodecAdapter.mo10323qkFVOXoBRSAaY(this, handlerM8347RSAaY);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m11866EcrQTnpuWeUzy(Util.m8382hKqkFVOXoB(message.arg1, message.arg2));
            return true;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m11866EcrQTnpuWeUzy(long j) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this != mediaCodecVideoRenderer.f11425oBRSAaYbLdHgw || mediaCodecVideoRenderer.m10444puWeUzyh() == null) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                MediaCodecVideoRenderer.this.m11858NJMlCixm();
                return;
            }
            try {
                MediaCodecVideoRenderer.this.m11854Cixm(j);
            } catch (ExoPlaybackException e) {
                MediaCodecVideoRenderer.this.m10482gwGPDjtfZ(e);
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.OnFrameRenderedListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo10377zyhKqkFVOX(MediaCodecAdapter mediaCodecAdapter, long j, long j2) {
            if (Util.f8239zyhKqkFVOX >= 30) {
                m11866EcrQTnpuWeUzy(j);
            } else {
                this.f11438hKqkFVOX.sendMessageAtFrontOfQueue(Message.obtain(this.f11438hKqkFVOX, 0, (int) (j >> 32), (int) j));
            }
        }
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, Handler handler, VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, factory, mediaCodecSelector, j, z, handler, videoRendererEventListener, i, 30.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.media3.exoplayer.video.VideoFrameReleaseControl] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.video.MediaCodecVideoRenderer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r6v8, types: [androidx.media3.exoplayer.video.PlaceholderSurface] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ჷÄⷁïᙶÝ㡺hᖩôὄK㠵ÏᐜÂ㔸qᎧÍ㿇k㦒FᛛVᓒçᣜOᑴÕ㮜Ø㨁XᢓÞእöᲣÒᤑäញo㞋Bⰸíⵖü㻤ÎㅌÔዞýᕳR㸟S㯹A㑵Ñ, reason: contains not printable characters */
    private void m11809x2c73e2ee(Object obj) throws ExoPlaybackException {
        ?? M11868ixm = obj instanceof Surface ? (Surface) obj : 0;
        if (M11868ixm == 0) {
            PlaceholderSurface placeholderSurface = this.f11418Cixm;
            if (placeholderSurface != null) {
                M11868ixm = placeholderSurface;
            } else {
                MediaCodecInfo mediaCodecInfoM10450hKqkFVO = m10450hKqkFVO();
                if (mediaCodecInfoM10450hKqkFVO != null && m11836zyhKqkFV(mediaCodecInfoM10450hKqkFVO)) {
                    M11868ixm = PlaceholderSurface.m11868ixm(this.f11411xb182ba07, mediaCodecInfoM10450hKqkFVO.f9927qkFVOXoBRSAaY);
                    this.f11418Cixm = M11868ixm;
                }
            }
        }
        if (this.f11419fZsNJMlCixm == M11868ixm) {
            if (M11868ixm == 0 || M11868ixm == this.f11418Cixm) {
                return;
            }
            m11835QTnpuWeUzyhK();
            m11838HgwGPDjtfZsNJM();
            return;
        }
        this.f11419fZsNJMlCixm = M11868ixm;
        if (this.f11410fZsNJMlCixm == null) {
            this.f11416ZsNJMlCixm.m11893zyhKqkFVOX(M11868ixm);
        }
        this.f11414MlCixm = false;
        int state = getState();
        MediaCodecAdapter mediaCodecAdapterM10444puWeUzyh = m10444puWeUzyh();
        if (mediaCodecAdapterM10444puWeUzyh != null && this.f11410fZsNJMlCixm == null) {
            if (Util.f8239zyhKqkFVOX < 23 || M11868ixm == 0 || this.f11422oBRSAaYbLdHgwGPDj) {
                m10464Cixm();
                m10436lCixm();
            } else {
                m11846m(mediaCodecAdapterM10444puWeUzyh, M11868ixm);
            }
        }
        if (M11868ixm == 0 || M11868ixm == this.f11418Cixm) {
            this.f11402x6321fc81 = null;
            VideoSink videoSink = this.f11410fZsNJMlCixm;
            if (videoSink != null) {
                videoSink.mo11741qkFVOXoB();
            }
        } else {
            m11835QTnpuWeUzyhK();
            if (state == 2) {
                this.f11416ZsNJMlCixm.m11894oBRSAaY(true);
            }
        }
        m11831ZsNJMl();
    }

    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public static boolean m11810oBRSAaYbL() {
        return "NVIDIA".equals(Util.f8237ixm);
    }

    /* JADX INFO: renamed from: ይãẤæḾYㆮÐ㦴bṗÓᩀLᔩdⵢHㄇìなg㺕wኆá㢱G㑫P㼳D㼕j㷺Ç㦞tဘâ㯙Û㟠fᦒÁ㽎àᩅZ, reason: contains not printable characters */
    public static Point m11811YbLdHgwGPDjtfZ(MediaCodecInfo mediaCodecInfo, Format format) {
        int i = format.f7257lCixm;
        int i2 = format.f7266ixm;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f = i / i3;
        for (int i4 : f11397YbLdHgwGPDjtf) {
            int i5 = (int) (i4 * f);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            if (Util.f8239zyhKqkFVOX >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point pointM10395EcrQTnpuWeUzy = mediaCodecInfo.m10395EcrQTnpuWeUzy(i6, i4);
                float f2 = format.f7276xm;
                if (pointM10395EcrQTnpuWeUzy != null && mediaCodecInfo.m10400lCixm(pointM10395EcrQTnpuWeUzy.x, pointM10395EcrQTnpuWeUzy.y, f2)) {
                    return pointM10395EcrQTnpuWeUzy;
                }
            } else {
                try {
                    int iM8393YbLdHgwGPDjtfZsN = Util.m8393YbLdHgwGPDjtfZsN(i4, 16) * 16;
                    int iM8393YbLdHgwGPDjtfZsN2 = Util.m8393YbLdHgwGPDjtfZsN(i5, 16) * 16;
                    if (iM8393YbLdHgwGPDjtfZsN * iM8393YbLdHgwGPDjtfZsN2 <= MediaCodecUtil.m10511OXoBRSAa()) {
                        int i7 = z ? iM8393YbLdHgwGPDjtfZsN2 : iM8393YbLdHgwGPDjtfZsN;
                        if (!z) {
                            iM8393YbLdHgwGPDjtfZsN = iM8393YbLdHgwGPDjtfZsN2;
                        }
                        return new Point(i7, iM8393YbLdHgwGPDjtfZsN);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᗛtἢâヤÛ㛌f㩴Á㠫àṫZ㟓è㛡ÙᚡsίNᎁJ㷝ÀဩðḂM㶟é, reason: contains not printable characters */
    public static int m11813tfZsNJM(int i, int i2) {
        return (i * 3) / (i2 * 2);
    }

    /* JADX INFO: renamed from: ᠮSႀA㒛Ñύa㘩ê㩼ãሊæფY㶈Ð㙵b㮀Ó㱬L㚠d㪫H㯚ìὔg㷣wᛤá㮍GⅬPヰDᔘjጆÇ㴚t㱽â㷎Û㗤fⰫÁ㶭à㥸ZᛳèᮜÙ㱶s㯄N, reason: contains not printable characters */
    public static int m11814x28790d1(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.f7263RSAaYbLdHgwGP == -1) {
            return m11818gwGPDjtfZsNJM(mediaCodecInfo, format);
        }
        int size = format.f7279zyhKqkFVOX.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += ((byte[]) format.f7279zyhKqkFVOX.get(i)).length;
        }
        return format.f7263RSAaYbLdHgwGP + length;
    }

    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ, reason: contains not printable characters */
    public static void m11817Cixm(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    /* JADX INFO: renamed from: ợì㚲g㥝wをá㖂G㻂PኹDᆋjᇄÇᏏtᙊâ㥇Û㲲fㄯÁ㮢à㞫ZᆗèᴹÙᆑs㸶NዺJᒨÀ㶠ðᵦMᵎé, reason: contains not printable characters */
    public static int m11818gwGPDjtfZsNJM(MediaCodecInfo mediaCodecInfo, Format format) {
        int iIntValue;
        int i = format.f7266ixm;
        int i2 = format.f7257lCixm;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        String str = (String) Assertions.m8066oBRSAaY(format.f7273zyhKq);
        if ("video/dolby-vision".equals(str)) {
            Pair pairM10528OXoBRSAaYbL = MediaCodecUtil.m10528OXoBRSAaYbL(format);
            str = (pairM10528OXoBRSAaYbL == null || !((iIntValue = ((Integer) pairM10528OXoBRSAaYbL.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.getClass();
        switch (str) {
            case "video/3gpp":
            case "video/av01":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                return m11813tfZsNJM(i * i2, 2);
            case "video/hevc":
                return Math.max(2097152, m11813tfZsNJM(i * i2, 2));
            case "video/avc":
                String str2 = Util.f8231RSAaYb;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Util.f8237ixm) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && mediaCodecInfo.f9927qkFVOXoBRSAaY)))) {
                    return -1;
                }
                return m11813tfZsNJM(Util.m8393YbLdHgwGPDjtfZsN(i, 16) * Util.m8393YbLdHgwGPDjtfZsN(i2, 16) * 256, 2);
            case "video/x-vnd.on2.vp9":
                return m11813tfZsNJM(i * i2, 4);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: ⳃñᾼå㼦iᡞx㙍mᶯËᬛë㦥㜘Ễ㔪ᡜ㟅ኜᗐᰄῪ㖆㜨ដ㷰, reason: contains not printable characters */
    private void m11819ixm() {
        MediaCodecAdapter mediaCodecAdapterM10444puWeUzyh = m10444puWeUzyh();
        if (mediaCodecAdapterM10444puWeUzyh != null && Util.f8239zyhKqkFVOX >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f11424bLdHgwGPDj));
            mediaCodecAdapterM10444puWeUzyh.mo10318zyhKqkFVOX(bundle);
        }
    }

    /* JADX INFO: renamed from: もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO, reason: contains not printable characters */
    public static List m11820puWeUzyhKqkFVO(Context context, MediaCodecSelector mediaCodecSelector, Format format, boolean z, boolean z2) {
        String str = format.f7273zyhKq;
        if (str == null) {
            return TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
        }
        if (Util.f8239zyhKqkFVOX >= 26 && "video/dolby-vision".equals(str) && !Api26.m11865zyhKqkFVOX(context)) {
            List listM10523zyhKq = MediaCodecUtil.m10523zyhKq(mediaCodecSelector, format, z, z2);
            if (!listM10523zyhKq.isEmpty()) {
                return listM10523zyhKq;
            }
        }
        return MediaCodecUtil.m10526xm(mediaCodecSelector, format, z, z2);
    }

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    public static boolean m11821xd142c30e() {
        return Util.f8239zyhKqkFVOX >= 21;
    }

    /* JADX INFO: renamed from: 㚒pⶴuᇙWᮌõἁeⰅU㫯È㘳ÉⴕÚᚘzᓘû㙆y㨪Å㖫Ã㳳ÄᣚïᓧÝ㖥h㸕ôᐺK㶜Ï㒂Âᔢq㱝Í㯟kᚋFㆆV, reason: contains not printable characters */
    public static void m11822puWeUzyhKqkFV(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodecAdapter.mo10318zyhKqkFVOX(bundle);
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        PlaceholderSurface placeholderSurface;
        VideoSink videoSink;
        boolean z = super.isReady() && ((videoSink = this.f11410fZsNJMlCixm) == null || videoSink.isReady());
        if (z && (((placeholderSurface = this.f11418Cixm) != null && this.f11419fZsNJMlCixm == placeholderSurface) || m10444puWeUzyh() == null || this.f11417bLdHgwGPD)) {
            return true;
        }
        return this.f11416ZsNJMlCixm.m11878RSAaYb(z);
    }

    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh, reason: contains not printable characters */
    public final void m11825TnpuWeUzyh() {
        if (this.f11420vIEcr > 0) {
            long jMo8075EcrQTnpuWeUzy = m8867XoBRSAaYbLdHgw().mo8075EcrQTnpuWeUzy();
            this.f11403xb6ca75cb.m11959zyhKq(this.f11420vIEcr, jMo8075EcrQTnpuWeUzy - this.f11431ZsNJMlCi);
            this.f11420vIEcr = 0;
            this.f11431ZsNJMlCi = jMo8075EcrQTnpuWeUzy;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo9418EcrQTnpuWeUzy() {
        if (!super.mo9418EcrQTnpuWeUzy()) {
            return false;
        }
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        return videoSink == null || videoSink.mo11732EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ႽÿᝌCᰒµⳲñ㤗åヴiቇxᅗmငË㤢ë㭠ᗷዶတ㩭ᇹᓶ㫵㚝㦭㶵ỏ㛬ㆫ㸫ᰀᨾ㶩ᒮ, reason: contains not printable characters */
    public void m11826Cixm(List list) {
        this.f11426hKqkFVOX = list;
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            videoSink.mo11753OXoBRSAaYbL(list);
        }
    }

    /* JADX INFO: renamed from: ሥxṼmᄉËᶭëⵊᏣ㩊Ⱜ㽄㵌Ẃ㬞㾪ᧅ㑌㣋㷿㸭Ἴዕᄌ㛨㸝ℼ㚢㐎㝻ᱽ㞑ᴈし㙌㘠ᡍ, reason: contains not printable characters */
    public final void m11827xm(long j, long j2, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.f11413EcrQTnpuWeU;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.mo9106oBRSAaY(j, j2, format, m10453zyhKq());
        }
    }

    /* JADX INFO: renamed from: ቫQ㖪ø㗽TᅽnⳇÌၜpᰙu㭥Wᡠõ㤥eᬘUㄻÈ㗠ÉዣÚᲯzいûᑹy㞃ÅẈÃ㯆ÄⴁïᦚÝᐣh㱗ôḱK㠡ÏᱤÂᑢq㛱Íㆋk㑁F, reason: contains not printable characters */
    public void m11828QTnpuWeUzyhKqkF(long j) {
        this.f9986DjtfZsNJ.m8903zyhKqkFVOX(j);
        this.f11429qkFVOXoBRS += j;
        this.f11430gwGPDjtfZ++;
    }

    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê, reason: contains not printable characters */
    public void m11829VOXoBRSAa(MediaCodecAdapter mediaCodecAdapter, int i, long j, long j2) {
        TraceUtil.m8312zyhKqkFVOX("releaseOutputBuffer");
        mediaCodecAdapter.mo10313lCixm(i, j2);
        TraceUtil.m8311EcrQTnpuWeUzy();
        this.f9986DjtfZsNJ.f8732oBRSAaY++;
        this.f11406gwGPDjtfZsNJ = 0;
        if (this.f11410fZsNJMlCixm == null) {
            m11848npuWeUzy(this.f11409Cixm);
            m11840oBRS();
        }
    }

    /* JADX INFO: renamed from: ᏽï㒌ÝዳhᐬôᆦK㶌Ï㞚ÂᢼqᏧÍ㴋k㤔F㺤V㤍ç, reason: contains not printable characters */
    public boolean m11830hKqkFV() {
        return true;
    }

    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù, reason: contains not printable characters */
    public final void m11831ZsNJMl() {
        int i;
        MediaCodecAdapter mediaCodecAdapterM10444puWeUzyh;
        if (!this.f11417bLdHgwGPD || (i = Util.f8239zyhKqkFVOX) < 23 || (mediaCodecAdapterM10444puWeUzyh = m10444puWeUzyh()) == null) {
            return;
        }
        this.f11425oBRSAaYbLdHgw = new OnFrameRenderedListenerV23(mediaCodecAdapterM10444puWeUzyh);
        if (i >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            mediaCodecAdapterM10444puWeUzyh.mo10318zyhKqkFVOX(bundle);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public MediaCodecAdapter.Configuration mo10044lCixm(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f) {
        PlaceholderSurface placeholderSurface = this.f11418Cixm;
        if (placeholderSurface != null && placeholderSurface.f11443hKqkFVOX != mediaCodecInfo.f9927qkFVOXoBRSAaY) {
            m11845xd714511d();
        }
        String str = mediaCodecInfo.f9922ixm;
        CodecMaxValues codecMaxValuesM11859XoB = m11859XoB(mediaCodecInfo, format, m8896VOXoBRSAaYb());
        this.f11432ixm = codecMaxValuesM11859XoB;
        MediaFormat mediaFormatM11837Cixm = m11837Cixm(format, str, codecMaxValuesM11859XoB, f, this.f11408npuWeUzy, this.f11417bLdHgwGPD ? this.f11428hKqkFVOXo : 0);
        if (this.f11419fZsNJMlCixm == null) {
            if (!m11836zyhKqkFV(mediaCodecInfo)) {
                throw new IllegalStateException();
            }
            if (this.f11418Cixm == null) {
                this.f11418Cixm = PlaceholderSurface.m11868ixm(this.f11411xb182ba07, mediaCodecInfo.f9927qkFVOXoBRSAaY);
            }
            this.f11419fZsNJMlCixm = this.f11418Cixm;
        }
        m11844ixm(mediaFormatM11837Cixm);
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        return MediaCodecAdapter.Configuration.m10373EcrQTnpuWeUzy(mediaCodecInfo, mediaFormatM11837Cixm, format, videoSink != null ? videoSink.mo11745zyhKqkFVOX() : this.f11419fZsNJMlCixm, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.video.VideoFrameReleaseControl.FrameTimingEvaluator
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean mo11832fZsNJMl(long j, long j2, long j3, boolean z, boolean z2) {
        return m11857YbLdHgwGPDjtfZsN(j, j3, z) && m11833oBRSAaYb(j2, z2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ */
    public boolean mo10438x6321fc81(MediaCodecInfo mediaCodecInfo) {
        return this.f11419fZsNJMlCixm != null || m11836zyhKqkFV(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: ᔧÒẜäᇊo㰟B㮡íჁüⷘÎℬÔ㩒ýᕩR㧭S㴐AざÑ㛰aሓêḩãᎶæ㗲YῗÐᦙb㡤Ó, reason: contains not printable characters */
    public boolean m11833oBRSAaYb(long j, boolean z) throws ExoPlaybackException {
        int iM8871SAaYbLdH = m8871SAaYbLdH(j);
        if (iM8871SAaYbLdH == 0) {
            return false;
        }
        if (z) {
            DecoderCounters decoderCounters = this.f9986DjtfZsNJ;
            decoderCounters.f8723RSAaYb += iM8871SAaYbLdH;
            decoderCounters.f8730jtfZsNJMlC += this.f11421Cixm;
        } else {
            this.f9986DjtfZsNJ.f8724fZsNJMl++;
            m11847wGPDjtf(iM8871SAaYbLdH, this.f11421Cixm);
        }
        m10439LdHgwGPDj();
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            videoSink.mo11736EcrQTnpuWeU(false);
        }
        return true;
    }

    /* JADX INFO: renamed from: ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: contains not printable characters */
    public boolean m11834npuWeUzy(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            try {
                if (!f11399hKqkFVOX) {
                    f11398ZsNJMlCi = m11812xe272e21e();
                    f11399hKqkFVOX = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f11398ZsNJMlCi;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj */
    public DecoderReuseEvaluation mo10046xb6ca75cb(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation decoderReuseEvaluationMo10046xb6ca75cb = super.mo10046xb6ca75cb(formatHolder);
        this.f11403xb6ca75cb.m11953EcrQTnpuWeU((Format) Assertions.m8066oBRSAaY(formatHolder.f9013EcrQTnpuWeUzy), decoderReuseEvaluationMo10046xb6ca75cb);
        return decoderReuseEvaluationMo10046xb6ca75cb;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public void mo8862zyhKq() {
        this.f11402x6321fc81 = null;
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            videoSink.mo11746YbLdHgwGPDjtfZsN();
        } else {
            this.f11416ZsNJMlCixm.m11891qkFVOXoBRSAaY();
        }
        m11831ZsNJMl();
        this.f11414MlCixm = false;
        this.f11425oBRSAaYbLdHgw = null;
        try {
            super.mo8862zyhKq();
        } finally {
            this.f11403xb6ca75cb.m11956qkFVOXoB(this.f9986DjtfZsNJ);
            this.f11403xb6ca75cb.m11957ixm(VideoSize.f7964oBRSAaY);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx */
    public int mo10442fZsNJMlCix(DecoderInputBuffer decoderInputBuffer) {
        return (Util.f8239zyhKqkFVOX < 34 || !this.f11417bLdHgwGPD || decoderInputBuffer.f8654jtfZsNJMlC >= m8860OXoBRS()) ? 0 : 32;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public List mo10047JMlC(MediaCodecSelector mediaCodecSelector, Format format, boolean z) {
        return MediaCodecUtil.m10509sNJMlCixm(m11820puWeUzyhKqkFVO(this.f11411xb182ba07, mediaCodecSelector, format, z, this.f11417bLdHgwGPD), format);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù */
    public void mo8865LdHgwGPDjtfZ() {
        try {
            super.mo8865LdHgwGPDjtfZ();
        } finally {
            this.f11401GPDjtfZsNJ = false;
            if (this.f11418Cixm != null) {
                m11845xd714511d();
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY */
    public DecoderReuseEvaluation mo10048kFVOXoBRSAaY(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationM10408oBRSAaY = mediaCodecInfo.m10408oBRSAaY(format, format2);
        int i = decoderReuseEvaluationM10408oBRSAaY.f8737oBRSAaY;
        CodecMaxValues codecMaxValues = (CodecMaxValues) Assertions.m8066oBRSAaY(this.f11432ixm);
        if (format2.f7266ixm > codecMaxValues.f11436zyhKqkFVOX || format2.f7257lCixm > codecMaxValues.f11434EcrQTnpuWeUzy) {
            i |= 256;
        }
        if (m11814x28790d1(mediaCodecInfo, format2) > codecMaxValues.f11435ixm) {
            i |= 64;
        }
        int i2 = i;
        return new DecoderReuseEvaluation(mediaCodecInfo.f9924zyhKqkFVOX, format, format2, i2 != 0 ? 0 : decoderReuseEvaluationM10408oBRSAaY.f8734RSAaYb, i2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z */
    public void mo10049vIEcrQTnpuWeUz(String str, MediaCodecAdapter.Configuration configuration, long j, long j2) {
        this.f11403xb6ca75cb.m11958YbLdHgwGPDjtfZsN(str, j, j2);
        this.f11422oBRSAaYbLdHgwGPDj = m11834npuWeUzy(str);
        this.f11404xa7fb02d5 = ((MediaCodecInfo) Assertions.m8066oBRSAaY(m10450hKqkFVO())).m10405zyhKq();
        m11831ZsNJMl();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo8869lCixm(float f, float f2) throws ExoPlaybackException {
        super.mo8869lCixm(f, f2);
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            videoSink.mo11733DjtfZs(f);
        } else {
            this.f11416ZsNJMlCixm.m11892OXoBRSAaYbL(f);
        }
    }

    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ, reason: contains not printable characters */
    public final void m11835QTnpuWeUzyhK() {
        VideoSize videoSize = this.f11402x6321fc81;
        if (videoSize != null) {
            this.f11403xb6ca75cb.m11957ixm(videoSize);
        }
    }

    /* JADX INFO: renamed from: ᵱÉ㿢Úᶲz㳆û㾕y㝭ÅᠯÃክÄặïဤÝᑋhᓹôềK㢼ÏㅗÂⶠqṉÍ㖘kびFἵV, reason: contains not printable characters */
    public final boolean m11836zyhKqkFV(MediaCodecInfo mediaCodecInfo) {
        if (Util.f8239zyhKqkFVOX < 23 || this.f11417bLdHgwGPD || m11834npuWeUzy(mediaCodecInfo.f9924zyhKqkFVOX)) {
            return false;
        }
        return !mediaCodecInfo.f9927qkFVOXoBRSAaY || PlaceholderSurface.m11867EcrQTnpuWeUzy(this.f11411xb182ba07);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë */
    public boolean mo10051fZsNJMlCixm(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException {
        Assertions.m8066oBRSAaY(mediaCodecAdapter);
        long jM10478fZsNJMl = j3 - m10478fZsNJMl();
        int iM11885ixm = this.f11416ZsNJMlCixm.m11885ixm(j3, j, j2, m10462EcrQTnpuWeUzy(), z2, this.f11427VOXoBRSAa);
        if (iM11885ixm == 4) {
            return false;
        }
        if (z && !z2) {
            m11856oBR(mediaCodecAdapter, i, jM10478fZsNJMl);
            return true;
        }
        if (this.f11419fZsNJMlCixm == this.f11418Cixm && this.f11410fZsNJMlCixm == null) {
            if (this.f11427VOXoBRSAa.m11901jtfZsNJMlC() >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
                return false;
            }
            m11856oBR(mediaCodecAdapter, i, jM10478fZsNJMl);
            m11828QTnpuWeUzyhKqkF(this.f11427VOXoBRSAa.m11901jtfZsNJMlC());
            return true;
        }
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            try {
                videoSink.mo11752qkFVOXoBRSAaY(j, j2);
                long jMo11748zyhKq = this.f11410fZsNJMlCixm.mo11748zyhKq(j3 + m11839RSAaYbLdHgwGP(), z2);
                if (jMo11748zyhKq == -9223372036854775807L) {
                    return false;
                }
                m11852(mediaCodecAdapter, i, jM10478fZsNJMl, jMo11748zyhKq);
                return true;
            } catch (VideoSink.VideoSinkException e) {
                throw m8863EcrQTnpuWeU(e, e.f11517hKqkFVOX, 7001);
            }
        }
        if (iM11885ixm == 0) {
            long jNanoTime = m8867XoBRSAaYbLdHgw().nanoTime();
            m11827xm(jM10478fZsNJMl, jNanoTime, format);
            m11852(mediaCodecAdapter, i, jM10478fZsNJMl, jNanoTime);
            m11828QTnpuWeUzyhKqkF(this.f11427VOXoBRSAa.m11901jtfZsNJMlC());
            return true;
        }
        if (iM11885ixm == 1) {
            return m11851RSAaYbLdHgw((MediaCodecAdapter) Assertions.m8060lCixm(mediaCodecAdapter), i, jM10478fZsNJMl, format);
        }
        if (iM11885ixm == 2) {
            m11843zyh(mediaCodecAdapter, i, jM10478fZsNJMl);
            m11828QTnpuWeUzyhKqkF(this.f11427VOXoBRSAa.m11901jtfZsNJMlC());
            return true;
        }
        if (iM11885ixm != 3) {
            if (iM11885ixm == 5) {
                return false;
            }
            throw new IllegalStateException(String.valueOf(iM11885ixm));
        }
        m11856oBR(mediaCodecAdapter, i, jM10478fZsNJMl);
        m11828QTnpuWeUzyhKqkF(this.f11427VOXoBRSAa.m11901jtfZsNJMlC());
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V */
    public void mo8874x6428a58a(long j, boolean z) throws ExoPlaybackException {
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            videoSink.mo11736EcrQTnpuWeU(true);
            this.f11410fZsNJMlCixm.mo11742ixm(m10478fZsNJMl(), m11839RSAaYbLdHgwGP());
        }
        super.mo8874x6428a58a(j, z);
        if (this.f11410fZsNJMlCixm == null) {
            this.f11416ZsNJMlCixm.m11884qkFVOXoB();
        }
        if (z) {
            this.f11416ZsNJMlCixm.m11894oBRSAaY(false);
        }
        m11831ZsNJMl();
        this.f11406gwGPDjtfZsNJ = 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J */
    public void mo10052xb182ba07(Exception exc) {
        Log.m8163RSAaYb("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f11403xb6ca75cb.m11954DjtfZsNJMl(exc);
    }

    /* JADX INFO: renamed from: ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é, reason: contains not printable characters */
    public final void m11838HgwGPDjtfZsNJM() {
        Surface surface = this.f11419fZsNJMlCixm;
        if (surface == null || !this.f11414MlCixm) {
            return;
        }
        this.f11403xb6ca75cb.m11961zyhKqkFVOX(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N */
    public void mo8876YbLdHgwGPDjtfZsN(boolean z, boolean z2) {
        super.mo8876YbLdHgwGPDjtfZsN(z, z2);
        boolean z3 = m8870eUzyhK().f9169EcrQTnpuWeUzy;
        Assertions.m8065qkFVOXoBRSAaY((z3 && this.f11428hKqkFVOXo == 0) ? false : true);
        if (this.f11417bLdHgwGPD != z3) {
            this.f11417bLdHgwGPD = z3;
            m10464Cixm();
        }
        this.f11403xb6ca75cb.m11955RSAaYbLdHgwGP(this.f9986DjtfZsNJ);
        if (!this.f11401GPDjtfZsNJ) {
            if ((this.f11426hKqkFVOX != null || !this.f11415hKqkFVOXoB) && this.f11410fZsNJMlCixm == null) {
                VideoSinkProvider videoSinkProviderM11720oBRSAaY = this.f11407vIEcrQTnpuWeUz;
                if (videoSinkProviderM11720oBRSAaY == null) {
                    videoSinkProviderM11720oBRSAaY = new CompositingVideoSinkProvider.Builder(this.f11411xb182ba07, this.f11416ZsNJMlCixm).m11719jtfZsNJMlC(m8867XoBRSAaYbLdHgw()).m11720oBRSAaY();
                }
                this.f11410fZsNJMlCixm = videoSinkProviderM11720oBRSAaY.mo11698EcrQTnpuWeUzy();
            }
            this.f11401GPDjtfZsNJ = true;
        }
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink == null) {
            this.f11416ZsNJMlCixm.m11883RSAaYbLdHgwGP(m8867XoBRSAaYbLdHgw());
            this.f11416ZsNJMlCixm.m11886puWeUzyhK(z2);
            return;
        }
        videoSink.mo11751xm(new VideoSink.Listener() { // from class: androidx.media3.exoplayer.video.MediaCodecVideoRenderer.1
            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public void mo11862EcrQTnpuWeUzy(VideoSink videoSink2, VideoSize videoSize) {
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public void mo11863ixm(VideoSink videoSink2) {
                MediaCodecVideoRenderer.this.m11847wGPDjtf(0, 1);
            }

            @Override // androidx.media3.exoplayer.video.VideoSink.Listener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public void mo11864zyhKqkFVOX(VideoSink videoSink2) {
                Assertions.m8060lCixm(MediaCodecVideoRenderer.this.f11419fZsNJMlCixm);
                MediaCodecVideoRenderer.this.m11841GPDjtfZsNJ();
            }
        }, B8.m16988zyhKqkFVOX());
        VideoFrameMetadataListener videoFrameMetadataListener = this.f11413EcrQTnpuWeU;
        if (videoFrameMetadataListener != null) {
            this.f11410fZsNJMlCixm.mo11735fZsNJMl(videoFrameMetadataListener);
        }
        if (this.f11419fZsNJMlCixm != null && !this.f11412sNJMlCixm.equals(Size.f8214ixm)) {
            this.f11410fZsNJMlCixm.mo11744puWeUzyhK(this.f11419fZsNJMlCixm, this.f11412sNJMlCixm);
        }
        this.f11410fZsNJMlCixm.mo11733DjtfZs(m10441kFVOXoB());
        List list = this.f11426hKqkFVOX;
        if (list != null) {
            this.f11410fZsNJMlCixm.mo11753OXoBRSAaYbL(list);
        }
        this.f11410fZsNJMlCixm.mo11749AaYbLdHgwGPDjtfZ(z2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ */
    public void mo10457MlCixm() {
        super.mo10457MlCixm();
        this.f11421Cixm = 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í */
    public void mo10055hKqkFVOXoB(String str) {
        this.f11403xb6ca75cb.m11952DjtfZs(str);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥 */
    public void mo10459ZsNJMlCixm(long j) {
        super.mo10459ZsNJMlCixm(j);
        if (this.f11417bLdHgwGPD) {
            return;
        }
        this.f11421Cixm--;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public void mo8884YbLdHgwG() {
        m11825TnpuWeUzyh();
        m11860Cixm();
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            videoSink.mo11754zyhKqkFVOX();
        } else {
            this.f11416ZsNJMlCixm.m11877DjtfZs();
        }
        super.mo8884YbLdHgwG();
    }

    /* JADX INFO: renamed from: ⷀÔↅýጃR㮨S㣯AⲤÑᚒaᬑê㽅ãⲡæ㞮YᏴÐ㞟bၿÓ㽫LⲴdねHቩìἆg㓕w㬷á㪄G㬴P, reason: contains not printable characters */
    public long m11839RSAaYbLdHgwGP() {
        return 0L;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public MediaCodecDecoderException mo10460qkFVOXoB(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th, mediaCodecInfo, this.f11419fZsNJMlCixm);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK */
    public boolean mo10461EcrQTnpuWeUzyhK() {
        return this.f11417bLdHgwGPD && Util.f8239zyhKqkFVOX < 23;
    }

    /* JADX INFO: renamed from: ㄒö㩄Ò㱯ä㠁oᠶBᘠíᒕüጋÎ㵾ÔቦýᗅRㆼS, reason: contains not printable characters */
    public final void m11840oBRS() {
        if (!this.f11416ZsNJMlCixm.m11881lCixm() || this.f11419fZsNJMlCixm == null) {
            return;
        }
        m11841GPDjtfZsNJ();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ */
    public void mo10056npuWeUzy(DecoderInputBuffer decoderInputBuffer) {
        if (this.f11404xa7fb02d5) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.m8066oBRSAaY(decoderInputBuffer.f8650zyhKqkFVO);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        m11822puWeUzyhKqkFV((MediaCodecAdapter) Assertions.m8066oBRSAaY(m10444puWeUzyh()), bArr);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð, reason: contains not printable characters */
    public final void m11841GPDjtfZsNJ() {
        this.f11403xb6ca75cb.m11961zyhKqkFVOX(this.f11419fZsNJMlCixm);
        this.f11414MlCixm = true;
    }

    /* JADX INFO: renamed from: 㗉Õ㡷ØᲸX㓟Þ㣰ö㾷Òㅛä㦄o㑊B㼰íᴼüᓀÎၷÔ㣨ý, reason: contains not printable characters */
    public void m11842XoB(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.m8312zyhKqkFVOX("releaseOutputBuffer");
        mediaCodecAdapter.mo10309DjtfZs(i, true);
        TraceUtil.m8311EcrQTnpuWeUzy();
        this.f9986DjtfZsNJ.f8732oBRSAaY++;
        this.f11406gwGPDjtfZsNJ = 0;
        if (this.f11410fZsNJMlCixm == null) {
            m11848npuWeUzy(this.f11409Cixm);
            m11840oBRS();
        }
    }

    /* JADX INFO: renamed from: 㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô, reason: contains not printable characters */
    public void m11843zyh(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.m8312zyhKqkFVOX("dropVideoBuffer");
        mediaCodecAdapter.mo10309DjtfZs(i, false);
        TraceUtil.m8311EcrQTnpuWeUzy();
        m11847wGPDjtf(0, 1);
    }

    /* JADX INFO: renamed from: 㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ, reason: contains not printable characters */
    public final void m11844ixm(MediaFormat mediaFormat) {
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink == null || videoSink.mo11738lCixm()) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    /* JADX INFO: renamed from: 㟪îឈQᣟøጠTᵙnヶÌ㨫p㧈u㞅W㦸õ㮳eထU㵏ÈⶲÉᾃÚᛄz㲃û㒼yᭈÅ㚿Ã㺦Ä㡱ïㆬÝ㬳h㑐ôὋK㷭ÏⱰÂ㨟qᶬÍⰶk㨙FᥡVዽç, reason: contains not printable characters */
    public final void m11845xd714511d() {
        Surface surface = this.f11419fZsNJMlCixm;
        PlaceholderSurface placeholderSurface = this.f11418Cixm;
        if (surface == placeholderSurface) {
            this.f11419fZsNJMlCixm = null;
        }
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.f11418Cixm = null;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅 */
    public void mo8890ixm() {
        super.mo8890ixm();
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink == null || !this.f11415hKqkFVOXoB) {
            return;
        }
        videoSink.mo11743ixm();
    }

    /* JADX INFO: renamed from: 㠧mᶑË㓄ëᐩ㦦㐏㱸ᄽ㛻ᨡỞ㑿㴟ᄦ㰗ᅝ㡴ᄙ㘝ⳝ㼷㿂㱖ヺᙧ㫞㽤ⁱ㠮ⴝᩔ㔃, reason: contains not printable characters */
    public void m11846m(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.mo10314RSAaYbLdHgwGP(surface);
    }

    /* JADX INFO: renamed from: 㡞wᛕá㔣G㸢PṒD㚀jჲÇ㸁t㸥â㳉Ûᢂf㝮ÁᏠà, reason: contains not printable characters */
    public void m11847wGPDjtf(int i, int i2) {
        DecoderCounters decoderCounters = this.f9986DjtfZsNJ;
        decoderCounters.f8727puWeUzyhK += i;
        int i3 = i + i2;
        decoderCounters.f8731qkFVOXoBRSAaY += i3;
        this.f11420vIEcr += i3;
        int i4 = this.f11406gwGPDjtfZsNJ + i3;
        this.f11406gwGPDjtfZsNJ = i4;
        decoderCounters.f8725lCixm = Math.max(i4, decoderCounters.f8725lCixm);
        int i5 = this.f11423bLdHgwGPDjt;
        if (i5 <= 0 || this.f11420vIEcr < i5) {
            return;
        }
        m11825TnpuWeUzyh();
    }

    /* JADX INFO: renamed from: 㢅nᵴÌ㽱p㥀uⳘW㥕õᴣe㹕UᾮÈḷÉℍÚ㭰z㨔û㝅yℹÅ, reason: contains not printable characters */
    public final void m11848npuWeUzy(VideoSize videoSize) {
        if (videoSize.equals(VideoSize.f7964oBRSAaY) || videoSize.equals(this.f11402x6321fc81)) {
            return;
        }
        this.f11402x6321fc81 = videoSize;
        this.f11403xb6ca75cb.m11957ixm(videoSize);
    }

    /* JADX INFO: renamed from: 㤐âㇵÛ㽏fᅎÁ㛼à㫳Zᰣè㐊Ù㗴sᎏNᗥJ㙷ÀỪðⰣM㥹é㑻úᑗl㣿þ, reason: contains not printable characters */
    public boolean m11849fZsNJMl(long j, long j2, boolean z) {
        return j < -30000 && !z;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo8893jtfZsNJMlC() {
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            videoSink.mo11750jtfZsNJMlC();
        } else {
            this.f11416ZsNJMlCixm.m11887zyhKqkFVOX();
        }
    }

    @Override // androidx.media3.exoplayer.video.VideoFrameReleaseControl.FrameTimingEvaluator
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean mo11850xm(long j, long j2, boolean z) {
        return m11849fZsNJMl(j, j2, z);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo9460qkFVOXoBRSAaY(long j, long j2) throws ExoPlaybackException {
        super.mo9460qkFVOXoBRSAaY(j, j2);
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            try {
                videoSink.mo11752qkFVOXoBRSAaY(j, j2);
            } catch (VideoSink.VideoSinkException e) {
                throw m8863EcrQTnpuWeU(e, e.f11517hKqkFVOX, 7001);
            }
        }
    }

    /* JADX INFO: renamed from: 㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw, reason: contains not printable characters */
    public final boolean m11851RSAaYbLdHgw(MediaCodecAdapter mediaCodecAdapter, int i, long j, Format format) {
        long jM11902qkFVOXoBRSAaY = this.f11427VOXoBRSAa.m11902qkFVOXoBRSAaY();
        long jM11901jtfZsNJMlC = this.f11427VOXoBRSAa.m11901jtfZsNJMlC();
        if (Util.f8239zyhKqkFVOX >= 21) {
            if (m11830hKqkFV() && jM11902qkFVOXoBRSAaY == this.f11405EcrQTnpuWeUzy) {
                m11856oBR(mediaCodecAdapter, i, j);
            } else {
                m11827xm(j, jM11902qkFVOXoBRSAaY, format);
                m11829VOXoBRSAa(mediaCodecAdapter, i, j, jM11902qkFVOXoBRSAaY);
                jM11902qkFVOXoBRSAaY = jM11902qkFVOXoBRSAaY;
            }
            m11828QTnpuWeUzyhKqkF(jM11901jtfZsNJMlC);
            this.f11405EcrQTnpuWeUzy = jM11902qkFVOXoBRSAaY;
            return true;
        }
        if (jM11901jtfZsNJMlC >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
            return false;
        }
        if (jM11901jtfZsNJMlC > 11000) {
            try {
                Thread.sleep((jM11901jtfZsNJMlC - 10000) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        m11827xm(j, jM11902qkFVOXoBRSAaY, format);
        m11842XoB(mediaCodecAdapter, i, j);
        m11828QTnpuWeUzyhKqkF(jM11901jtfZsNJMlC);
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ */
    public void mo10473oBRSAaYbLdHgwGPDj(Format format) throws ExoPlaybackException {
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink == null || videoSink.isInitialized()) {
            return;
        }
        try {
            this.f11410fZsNJMlCixm.mo11739sNJMlCixm(format);
        } catch (VideoSink.VideoSinkException e) {
            throw m8863EcrQTnpuWeU(e, format, 7000);
        }
    }

    /* JADX INFO: renamed from: 㰖ë㚒ⶴᇙᮌἁⰅ㫯㘳ⴕᚘᓘ㙆㨪㖫㳳ᣚᓧ㖥㸕ᐺ㶜㒂ᔢ㱝㯟ᚋ, reason: contains not printable characters */
    public final void m11852(MediaCodecAdapter mediaCodecAdapter, int i, long j, long j2) {
        if (Util.f8239zyhKqkFVOX >= 21) {
            m11829VOXoBRSAa(mediaCodecAdapter, i, j, j2);
        } else {
            m11842XoB(mediaCodecAdapter, i, j);
        }
    }

    /* JADX INFO: renamed from: 㲡Ø㹱XᝫÞ㨒öᴏÒᝈä㣎oⰛB㬭íᕈüၮÎᡋÔ㗈ýሼR㺭S, reason: contains not printable characters */
    public boolean m11853XoBRS(long j, long j2) {
        return j < -30000 && j2 > 100000;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â */
    public void mo10059bLdHgwGPDjt(Format format, MediaFormat mediaFormat) {
        int integer;
        int i;
        MediaCodecAdapter mediaCodecAdapterM10444puWeUzyh = m10444puWeUzyh();
        if (mediaCodecAdapterM10444puWeUzyh != null) {
            mediaCodecAdapterM10444puWeUzyh.mo10315qkFVOXoB(this.f11400RSAaYbLdHg);
        }
        int i2 = 0;
        if (this.f11417bLdHgwGPD) {
            i = format.f7266ixm;
            integer = format.f7257lCixm;
        } else {
            Assertions.m8066oBRSAaY(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i = integer2;
        }
        float f = format.f7274AaYbLdHgwGPDjtfZ;
        if (m11821xd142c30e()) {
            int i3 = format.f7260sNJMlCixm;
            if (i3 == 90 || i3 == 270) {
                f = 1.0f / f;
                int i4 = integer;
                integer = i;
                i = i4;
            }
        } else if (this.f11410fZsNJMlCixm == null) {
            i2 = format.f7260sNJMlCixm;
        }
        this.f11409Cixm = new VideoSize(i, integer, i2, f);
        if (this.f11410fZsNJMlCixm == null) {
            this.f11416ZsNJMlCixm.m11880EcrQTnpuWeU(format.f7276xm);
        } else {
            m11861x6fab2f24();
            this.f11410fZsNJMlCixm.mo11740DjtfZsNJMl(1, format.m7402zyhKqkFVOX().m7475oBRSAaYbLdHgwGPD(i).m7474tfZsNJMlCixm(integer).m7446x30d4d93a(i2).m7444EcrQTnpuW(f).m7454eUzyhK());
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public void mo8897Cixm() {
        super.mo8897Cixm();
    }

    /* JADX INFO: renamed from: 㳿òたÿᔏCⳭµᅹñᕇåሱiᕠxፍm㗳Ë㕡ëᇿựῷᱟၝ㭫ဝ㠝㭹㝊ሑᨹ, reason: contains not printable characters */
    public void m11854Cixm(long j) {
        m10479hKqkFVOX(j);
        m11848npuWeUzy(this.f11409Cixm);
        this.f9986DjtfZsNJ.f8732oBRSAaY++;
        m11840oBRS();
        mo10459ZsNJMlCixm(j);
    }

    @Override // androidx.media3.exoplayer.video.VideoFrameReleaseControl.FrameTimingEvaluator
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean mo11855jtfZsNJMlC(long j, long j2) {
        return m11853XoBRS(j, j2);
    }

    /* JADX INFO: renamed from: 㴑Þ㦌öᖘÒᬖäᧂoᰂB㿔íᔊüᘓÎᒎÔ㒥ýἜR, reason: contains not printable characters */
    public void m11856oBR(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.m8312zyhKqkFVOX("skipVideoBuffer");
        mediaCodecAdapter.mo10309DjtfZs(i, false);
        TraceUtil.m8311EcrQTnpuWeUzy();
        this.f9986DjtfZsNJ.f8730jtfZsNJMlC++;
    }

    /* JADX INFO: renamed from: 㵬YㅤÐㄳb㭭Ó㝬Lᰐd㿲H㦱ì㳝g㨉w㓾áⵞGㅾPẰDモj㿓ÇⲜt㶅âᅴÛᶻfℊÁᣔà㔝Z㔏èⲰÙノs㣊N, reason: contains not printable characters */
    public boolean m11857YbLdHgwGPDjtfZsN(long j, long j2, boolean z) {
        return j < -500000 && !z;
    }

    /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅, reason: contains not printable characters */
    public final void m11858NJMlCixm() {
        m10480qkFVOXoBRS();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰 */
    public void mo8899tfZsNJMlCixm() {
        super.mo8899tfZsNJMlCixm();
        this.f11420vIEcr = 0;
        this.f11431ZsNJMlCi = m8867XoBRSAaYbLdHgw().mo8075EcrQTnpuWeUzy();
        this.f11429qkFVOXoBRS = 0L;
        this.f11430gwGPDjtfZ = 0;
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            videoSink.mo11734RSAaYb();
        } else {
            this.f11416ZsNJMlCixm.m11888YbLdHgwGPDjtfZsN();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ */
    public void mo10060VOXoBRSAa() {
        super.mo10060VOXoBRSAa();
        VideoSink videoSink = this.f11410fZsNJMlCixm;
        if (videoSink != null) {
            videoSink.mo11742ixm(m10478fZsNJMl(), m11839RSAaYbLdHgwGP());
        } else {
            this.f11416ZsNJMlCixm.m11879fZsNJMl();
        }
        m11831ZsNJMl();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo */
    public int mo10061hKqkFVOXo(MediaCodecSelector mediaCodecSelector, Format format) {
        boolean z;
        int i = 0;
        if (!MimeTypes.m7655zyhKq(format.f7273zyhKq)) {
            return AbstractC0845kf.m20635ixm(0);
        }
        boolean z2 = format.f7278OXoBRSAaYbL != null;
        List listM11820puWeUzyhKqkFVO = m11820puWeUzyhKqkFVO(this.f11411xb182ba07, mediaCodecSelector, format, z2, false);
        if (z2 && listM11820puWeUzyhKqkFVO.isEmpty()) {
            listM11820puWeUzyhKqkFVO = m11820puWeUzyhKqkFVO(this.f11411xb182ba07, mediaCodecSelector, format, false, false);
        }
        if (listM11820puWeUzyhKqkFVO.isEmpty()) {
            return AbstractC0845kf.m20635ixm(1);
        }
        if (!MediaCodecRenderer.m10426oBRSAaYbLdHgw(format)) {
            return AbstractC0845kf.m20635ixm(2);
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) listM11820puWeUzyhKqkFVO.get(0);
        boolean zM10403qkFVOXoB = mediaCodecInfo.m10403qkFVOXoB(format);
        if (!zM10403qkFVOXoB) {
            int i2 = 1;
            while (true) {
                if (i2 >= listM11820puWeUzyhKqkFVO.size()) {
                    z = true;
                    break;
                }
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) listM11820puWeUzyhKqkFVO.get(i2);
                if (mediaCodecInfo2.m10403qkFVOXoB(format)) {
                    z = false;
                    zM10403qkFVOXoB = true;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
                i2++;
            }
        } else {
            z = true;
            break;
        }
        int i3 = zM10403qkFVOXoB ? 4 : 3;
        int i4 = mediaCodecInfo.m10398EcrQTnpuWeU(format) ? 16 : 8;
        int i5 = mediaCodecInfo.f9923puWeUzyhK ? 64 : 0;
        int i6 = z ? 128 : 0;
        if (Util.f8239zyhKqkFVOX >= 26 && "video/dolby-vision".equals(format.f7273zyhKq) && !Api26.m11865zyhKqkFVOX(this.f11411xb182ba07)) {
            i6 = 256;
        }
        if (zM10403qkFVOXoB) {
            List listM11820puWeUzyhKqkFVO2 = m11820puWeUzyhKqkFVO(this.f11411xb182ba07, mediaCodecSelector, format, z2, true);
            if (!listM11820puWeUzyhKqkFVO2.isEmpty()) {
                MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) MediaCodecUtil.m10509sNJMlCixm(listM11820puWeUzyhKqkFVO2, format).get(0);
                if (mediaCodecInfo3.m10403qkFVOXoB(format) && mediaCodecInfo3.m10398EcrQTnpuWeU(format)) {
                    i = 32;
                }
            }
        }
        return AbstractC0845kf.m20640jtfZsNJMlC(i3, i4, i, i5, i6);
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public CodecMaxValues m11859XoB(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int iM11818gwGPDjtfZsNJM;
        int iMax = format.f7266ixm;
        int iMax2 = format.f7257lCixm;
        int iM11814x28790d1 = m11814x28790d1(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (iM11814x28790d1 != -1 && (iM11818gwGPDjtfZsNJM = m11818gwGPDjtfZsNJM(mediaCodecInfo, format)) != -1) {
                iM11814x28790d1 = Math.min((int) (iM11814x28790d1 * 1.5f), iM11818gwGPDjtfZsNJM);
            }
            return new CodecMaxValues(iMax, iMax2, iM11814x28790d1);
        }
        int length = formatArr.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            Format formatM7454eUzyhK = formatArr[i];
            if (format.f7253VOXoBRSAa != null && formatM7454eUzyhK.f7253VOXoBRSAa == null) {
                formatM7454eUzyhK = formatM7454eUzyhK.m7402zyhKqkFVOX().m7471VOXoBRSAaYb(format.f7253VOXoBRSAa).m7454eUzyhK();
            }
            if (mediaCodecInfo.m10408oBRSAaY(format, formatM7454eUzyhK).f8734RSAaYb != 0) {
                int i2 = formatM7454eUzyhK.f7266ixm;
                z |= i2 == -1 || formatM7454eUzyhK.f7257lCixm == -1;
                iMax = Math.max(iMax, i2);
                iMax2 = Math.max(iMax2, formatM7454eUzyhK.f7257lCixm);
                iM11814x28790d1 = Math.max(iM11814x28790d1, m11814x28790d1(mediaCodecInfo, formatM7454eUzyhK));
            }
        }
        if (z) {
            Log.m8166puWeUzyhK("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointM11811YbLdHgwGPDjtfZ = m11811YbLdHgwGPDjtfZ(mediaCodecInfo, format);
            if (pointM11811YbLdHgwGPDjtfZ != null) {
                iMax = Math.max(iMax, pointM11811YbLdHgwGPDjtfZ.x);
                iMax2 = Math.max(iMax2, pointM11811YbLdHgwGPDjtfZ.y);
                iM11814x28790d1 = Math.max(iM11814x28790d1, m11818gwGPDjtfZsNJM(mediaCodecInfo, format.m7402zyhKqkFVOX().m7475oBRSAaYbLdHgwGPD(iMax).m7474tfZsNJMlCixm(iMax2).m7454eUzyhK()));
                Log.m8166puWeUzyhK("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new CodecMaxValues(iMax, iMax2, iM11814x28790d1);
    }

    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: contains not printable characters */
    public final void m11860Cixm() {
        int i = this.f11430gwGPDjtfZ;
        if (i != 0) {
            this.f11403xb6ca75cb.m11960OXoBRSAaYbL(this.f11429qkFVOXoBRS, i);
            this.f11429qkFVOXoBRS = 0L;
            this.f11430gwGPDjtfZ = 0;
        }
    }

    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ, reason: contains not printable characters */
    public void m11861x6fab2f24() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ */
    public float mo10063x9b5a29ab(float f, Format format, Format[] formatArr) {
        float fMax = -1.0f;
        for (Format format2 : formatArr) {
            float f2 = format2.f7276xm;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚 */
    public void mo10484ixm(DecoderInputBuffer decoderInputBuffer) {
        boolean z = this.f11417bLdHgwGPD;
        if (!z) {
            this.f11421Cixm++;
        }
        if (Util.f8239zyhKqkFVOX >= 23 || !z) {
            return;
        }
        m11854Cixm(decoderInputBuffer.f8654jtfZsNJMlC);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public void mo8900hKqkFVOX(int i, Object obj) throws ExoPlaybackException {
        if (i == 1) {
            m11809x2c73e2ee(obj);
            return;
        }
        if (i == 7) {
            VideoFrameMetadataListener videoFrameMetadataListener = (VideoFrameMetadataListener) Assertions.m8066oBRSAaY(obj);
            this.f11413EcrQTnpuWeU = videoFrameMetadataListener;
            VideoSink videoSink = this.f11410fZsNJMlCixm;
            if (videoSink != null) {
                videoSink.mo11735fZsNJMl(videoFrameMetadataListener);
                return;
            }
            return;
        }
        if (i == 10) {
            int iIntValue = ((Integer) Assertions.m8066oBRSAaY(obj)).intValue();
            if (this.f11428hKqkFVOXo != iIntValue) {
                this.f11428hKqkFVOXo = iIntValue;
                if (this.f11417bLdHgwGPD) {
                    m10464Cixm();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 16) {
            this.f11424bLdHgwGPDj = ((Integer) Assertions.m8066oBRSAaY(obj)).intValue();
            m11819ixm();
            return;
        }
        if (i == 4) {
            this.f11400RSAaYbLdHg = ((Integer) Assertions.m8066oBRSAaY(obj)).intValue();
            MediaCodecAdapter mediaCodecAdapterM10444puWeUzyh = m10444puWeUzyh();
            if (mediaCodecAdapterM10444puWeUzyh != null) {
                mediaCodecAdapterM10444puWeUzyh.mo10315qkFVOXoB(this.f11400RSAaYbLdHg);
                return;
            }
            return;
        }
        if (i == 5) {
            this.f11416ZsNJMlCixm.m11889zyhKq(((Integer) Assertions.m8066oBRSAaY(obj)).intValue());
            return;
        }
        if (i == 13) {
            m11826Cixm((List) Assertions.m8066oBRSAaY(obj));
            return;
        }
        if (i != 14) {
            super.mo8900hKqkFVOX(i, obj);
            return;
        }
        Size size = (Size) Assertions.m8066oBRSAaY(obj);
        if (size.m8280EcrQTnpuWeUzy() == 0 || size.m8281zyhKqkFVOX() == 0) {
            return;
        }
        this.f11412sNJMlCixm = size;
        VideoSink videoSink2 = this.f11410fZsNJMlCixm;
        if (videoSink2 != null) {
            videoSink2.mo11744puWeUzyhK((Surface) Assertions.m8060lCixm(this.f11419fZsNJMlCixm), size);
        }
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, Handler handler, VideoRendererEventListener videoRendererEventListener, int i, float f) {
        this(context, factory, mediaCodecSelector, j, z, handler, videoRendererEventListener, i, f, null);
    }

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public static boolean m11812xe272e21e() {
        int i = Util.f8239zyhKqkFVOX;
        byte b = 7;
        if (i <= 28) {
            String str = Util.f8229EcrQTnpuWeUzy;
            str.getClass();
            switch (str) {
                case "dangal":
                case "dangalFHD":
                case "dangalUHD":
                case "oneday":
                case "aquaman":
                case "magnolia":
                case "once":
                case "machuca":
                    return true;
            }
        }
        if (i <= 27 && "HWEML".equals(Util.f8229EcrQTnpuWeUzy)) {
            return true;
        }
        String str2 = Util.f8231RSAaYb;
        str2.getClass();
        switch (str2) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                if (i <= 26) {
                    String str3 = Util.f8229EcrQTnpuWeUzy;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b = !str3.equals(Rmgpdv.IMWjMucxcI) ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            if (!str3.equals("PGN528")) {
                                b = -1;
                            }
                            break;
                        case -1936688066:
                            b = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b = !str3.equals("RAIJIN") ? (byte) -1 : (byte) 11;
                            break;
                        case -1696512866:
                            b = !str3.equals("XT1663") ? (byte) -1 : (byte) 12;
                            break;
                        case -1680025915:
                            b = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b = !str3.equals("Phantom6") ? (byte) -1 : (byte) 14;
                            break;
                        case -1600724499:
                            b = !str3.equals("pacificrim") ? (byte) -1 : (byte) 15;
                            break;
                        case -1554255044:
                            b = !str3.equals("vernee_M5") ? (byte) -1 : (byte) 16;
                            break;
                        case -1481772737:
                            b = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b = !str3.equals("panell_ds") ? (byte) -1 : (byte) 18;
                            break;
                        case -1481772729:
                            b = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 20;
                            break;
                        case -1217592143:
                            b = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : (byte) 21;
                            break;
                        case -1180384755:
                            b = !str3.equals("iris60") ? (byte) -1 : (byte) 22;
                            break;
                        case -1139198265:
                            b = !str3.equals("Slate_Pro") ? (byte) -1 : (byte) 23;
                            break;
                        case -1052835013:
                            b = !str3.equals("namath") ? (byte) -1 : (byte) 24;
                            break;
                        case -993250464:
                            b = !str3.equals("A10-70F") ? (byte) -1 : (byte) 25;
                            break;
                        case -993250458:
                            b = !str3.equals("A10-70L") ? (byte) -1 : (byte) 26;
                            break;
                        case -965403638:
                            b = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b = !str3.equals("tcl_eu") ? (byte) -1 : (byte) 29;
                            break;
                        case -842500323:
                            b = !str3.equals("nicklaus_f") ? (byte) -1 : (byte) 30;
                            break;
                        case -821392978:
                            b = !str3.equals("A7000-a") ? (byte) -1 : (byte) 31;
                            break;
                        case -797483286:
                            b = !str3.equals("SVP-DTV15") ? (byte) -1 : (byte) 32;
                            break;
                        case -794946968:
                            b = !str3.equals("watson") ? (byte) -1 : (byte) 33;
                            break;
                        case -788334647:
                            b = !str3.equals("whyred") ? (byte) -1 : (byte) 34;
                            break;
                        case -782144577:
                            b = !str3.equals("OnePlus5T") ? (byte) -1 : (byte) 35;
                            break;
                        case -575125681:
                            b = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 36;
                            break;
                        case -521118391:
                            b = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 37;
                            break;
                        case -430914369:
                            b = !str3.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 38;
                            break;
                        case -290434366:
                            b = !str3.equals("taido_row") ? (byte) -1 : (byte) 39;
                            break;
                        case -282781963:
                            b = !str3.equals("BLACK-1X") ? (byte) -1 : (byte) 40;
                            break;
                        case -277133239:
                            b = !str3.equals("Z12_PRO") ? (byte) -1 : (byte) 41;
                            break;
                        case -173639913:
                            b = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : (byte) 42;
                            break;
                        case -56598463:
                            b = !str3.equals("woods_fn") ? (byte) -1 : (byte) 43;
                            break;
                        case 2126:
                            b = !str3.equals("C1") ? (byte) -1 : (byte) 44;
                            break;
                        case 2564:
                            b = !str3.equals("Q5") ? (byte) -1 : (byte) 45;
                            break;
                        case 2715:
                            b = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b = !str3.equals("M04") ? (byte) -1 : (byte) 51;
                            break;
                        case 75739:
                            b = !str3.equals("M5c") ? (byte) -1 : (byte) 52;
                            break;
                        case 76779:
                            b = !str3.equals("MX6") ? (byte) -1 : (byte) 53;
                            break;
                        case 78669:
                            b = !str3.equals("P85") ? (byte) -1 : (byte) 54;
                            break;
                        case 79305:
                            b = !str3.equals("PLE") ? (byte) -1 : (byte) 55;
                            break;
                        case 80618:
                            b = !str3.equals("QX1") ? (byte) -1 : (byte) 56;
                            break;
                        case 88274:
                            b = !str3.equals("Z80") ? (byte) -1 : (byte) 57;
                            break;
                        case 98846:
                            b = !str3.equals(xcsxTCsNzokgj.cIFhZ) ? (byte) -1 : (byte) 58;
                            break;
                        case 98848:
                            b = !str3.equals("cv3") ? (byte) -1 : (byte) 59;
                            break;
                        case 99329:
                            b = !str3.equals("deb") ? (byte) -1 : (byte) 60;
                            break;
                        case 101481:
                            b = !str3.equals("flo") ? (byte) -1 : (byte) 61;
                            break;
                        case 1513190:
                            b = !str3.equals("1601") ? (byte) -1 : (byte) 62;
                            break;
                        case 1514184:
                            b = !str3.equals("1713") ? (byte) -1 : Utf8.REPLACEMENT_BYTE;
                            break;
                        case 1514185:
                            b = !str3.equals("1714") ? (byte) -1 : (byte) 64;
                            break;
                        case 2133089:
                            b = !str3.equals("F01H") ? (byte) -1 : (byte) 65;
                            break;
                        case 2133091:
                            b = !str3.equals("F01J") ? (byte) -1 : (byte) 66;
                            break;
                        case 2133120:
                            b = !str3.equals("F02H") ? (byte) -1 : (byte) 67;
                            break;
                        case 2133151:
                            b = !str3.equals("F03H") ? (byte) -1 : (byte) 68;
                            break;
                        case 2133182:
                            b = !str3.equals("F04H") ? (byte) -1 : (byte) 69;
                            break;
                        case 2133184:
                            b = !str3.equals("F04J") ? (byte) -1 : (byte) 70;
                            break;
                        case 2436959:
                            b = !str3.equals("P681") ? (byte) -1 : (byte) 71;
                            break;
                        case 2463773:
                            b = !str3.equals("Q350") ? (byte) -1 : (byte) 72;
                            break;
                        case 2464648:
                            b = !str3.equals("Q427") ? (byte) -1 : (byte) 73;
                            break;
                        case 2689555:
                            b = !str3.equals("XE2X") ? (byte) -1 : (byte) 74;
                            break;
                        case 3154429:
                            b = !str3.equals("fugu") ? (byte) -1 : (byte) 75;
                            break;
                        case 3284551:
                            b = !str3.equals("kate") ? (byte) -1 : (byte) 76;
                            break;
                        case 3351335:
                            b = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b = !str3.equals("p212") ? (byte) -1 : (byte) 78;
                            break;
                        case 41325051:
                            b = !str3.equals(SqRlGGiSd.EZKgYQoE) ? (byte) -1 : (byte) 79;
                            break;
                        case 51349633:
                            b = !str3.equals("601LV") ? (byte) -1 : (byte) 80;
                            break;
                        case 51350594:
                            b = !str3.equals("602LV") ? (byte) -1 : (byte) 81;
                            break;
                        case 55178625:
                            b = !str3.equals("Aura_Note_2") ? (byte) -1 : (byte) 82;
                            break;
                        case 61542055:
                            b = !str3.equals("A1601") ? (byte) -1 : (byte) 83;
                            break;
                        case 65355429:
                            b = !str3.equals("E5643") ? (byte) -1 : (byte) 84;
                            break;
                        case 66214468:
                            b = !str3.equals(bSkeQy.DYZILnU) ? (byte) -1 : (byte) 85;
                            break;
                        case 66214470:
                            b = !str3.equals("F3113") ? (byte) -1 : (byte) 86;
                            break;
                        case 66214473:
                            b = !str3.equals("F3116") ? (byte) -1 : (byte) 87;
                            break;
                        case 66215429:
                            b = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b = !str3.equals("F3213") ? (byte) -1 : (byte) 89;
                            break;
                        case 66215433:
                            b = !str3.equals("F3215") ? (byte) -1 : (byte) 90;
                            break;
                        case 66216390:
                            b = !str3.equals("F3311") ? (byte) -1 : (byte) 91;
                            break;
                        case 76402249:
                            b = !str3.equals("PRO7S") ? (byte) -1 : (byte) 92;
                            break;
                        case 76404105:
                            b = !str3.equals("Q4260") ? (byte) -1 : (byte) 93;
                            break;
                        case 76404911:
                            b = !str3.equals("Q4310") ? (byte) -1 : (byte) 94;
                            break;
                        case 80963634:
                            b = !str3.equals("V23GB") ? (byte) -1 : (byte) 95;
                            break;
                        case 82882791:
                            b = !str3.equals("X3_HK") ? (byte) -1 : (byte) 96;
                            break;
                        case 98715550:
                            b = !str3.equals("i9031") ? (byte) -1 : (byte) 97;
                            break;
                        case 101370885:
                            b = !str3.equals(bSkeQy.TeQ) ? (byte) -1 : (byte) 98;
                            break;
                        case 102844228:
                            b = !str3.equals("le_x6") ? (byte) -1 : (byte) 99;
                            break;
                        case 165221241:
                            b = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b = !str3.equals("CPY83_I00") ? (byte) -1 : (byte) 101;
                            break;
                        case 245388979:
                            b = !str3.equals("marino_f") ? (byte) -1 : (byte) 102;
                            break;
                        case 287431619:
                            b = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b = !str3.equals("A7010a48") ? (byte) -1 : (byte) 104;
                            break;
                        case 308517133:
                            b = !str3.equals("A7020a48") ? (byte) -1 : (byte) 105;
                            break;
                        case 316215098:
                            b = !str3.equals("TB3-730F") ? (byte) -1 : (byte) 106;
                            break;
                        case 316215116:
                            b = !str3.equals("TB3-730X") ? (byte) -1 : (byte) 107;
                            break;
                        case 316246811:
                            b = !str3.equals("TB3-850F") ? (byte) -1 : (byte) 108;
                            break;
                        case 316246818:
                            b = !str3.equals("TB3-850M") ? (byte) -1 : (byte) 109;
                            break;
                        case 407160593:
                            b = !str3.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 110;
                            break;
                        case 507412548:
                            b = !str3.equals("QM16XE_U") ? (byte) -1 : (byte) 111;
                            break;
                        case 793982701:
                            b = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : (byte) 112;
                            break;
                        case 794038622:
                            b = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 113;
                            break;
                        case 794040393:
                            b = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : (byte) 114;
                            break;
                        case 835649806:
                            b = !str3.equals("manning") ? (byte) -1 : (byte) 115;
                            break;
                        case 917340916:
                            b = !str3.equals("A7000plus") ? (byte) -1 : (byte) 116;
                            break;
                        case 958008161:
                            b = !str3.equals("j2xlteins") ? (byte) -1 : (byte) 117;
                            break;
                        case 1060579533:
                            b = !str3.equals(DkmxfR.OOpmuPPcjRdJAH) ? (byte) -1 : (byte) 118;
                            break;
                        case 1150207623:
                            b = !str3.equals("LS-5017") ? (byte) -1 : (byte) 119;
                            break;
                        case 1176899427:
                            b = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b = !str3.equals("hwALE-H") ? (byte) -1 : (byte) 121;
                            break;
                        case 1306947716:
                            b = !str3.equals("EverStar_S") ? (byte) -1 : (byte) 122;
                            break;
                        case 1349174697:
                            b = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : (byte) 123;
                            break;
                        case 1522194893:
                            b = !str3.equals("woods_f") ? (byte) -1 : (byte) 124;
                            break;
                        case 1691543273:
                            b = !str3.equals("CPH1609") ? (byte) -1 : (byte) 125;
                            break;
                        case 1691544261:
                            b = !str3.equals("CPH1715") ? (byte) -1 : (byte) 126;
                            break;
                        case 1709443163:
                            b = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b = !str3.equals("Infinix-X572") ? (byte) -1 : (byte) 130;
                            break;
                        case 2006372676:
                            b = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 131;
                            break;
                        case 2019281702:
                            b = !str3.equals("DM-01K") ? (byte) -1 : (byte) 132;
                            break;
                        case 2029784656:
                            b = !str3.equals("HWBLN-H") ? (byte) -1 : (byte) 133;
                            break;
                        case 2030379515:
                            b = !str3.equals("HWCAM-H") ? (byte) -1 : (byte) 134;
                            break;
                        case 2033393791:
                            b = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : (byte) 135;
                            break;
                        case 2047190025:
                            b = !str3.equals("ELUGA_Note") ? (byte) -1 : (byte) 136;
                            break;
                        case 2047252157:
                            b = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b = !str3.equals("HWVNS-H") ? (byte) -1 : (byte) 138;
                            break;
                        case 2048855701:
                            b = !str3.equals("HWWAS-H") ? (byte) -1 : (byte) 139;
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    switch (b) {
                        default:
                            str2.getClass();
                            if (!str2.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case 120:
                        case 121:
                        case 122:
                        case 123:
                        case 124:
                        case 125:
                        case 126:
                        case 127:
                        case 128:
                        case EMPTY_TPAT_ERROR_VALUE:
                        case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                        case MRAID_JS_WRITE_FAILED_VALUE:
                        case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                        case OMSDK_JS_WRITE_FAILED_VALUE:
                        case STORE_REGION_CODE_ERROR_VALUE:
                        case INVALID_CONFIG_RESPONSE_VALUE:
                        case PRIVACY_URL_ERROR_VALUE:
                        case TPAT_RETRY_FAILED_VALUE:
                        case CONFIG_REFRESH_FAILED_VALUE:
                        case 139:
                            return true;
                    }
                }
                return false;
        }
    }

    /* JADX INFO: renamed from: ᵻþᦢùⴂòᘏÿ〣C㥾µᨤñ㙰åṌi㒖xㆇm㲁Ëㄼëὐ, reason: contains not printable characters */
    public MediaFormat m11837Cixm(Format format, String str, CodecMaxValues codecMaxValues, float f, boolean z, int i) {
        Pair pairM10528OXoBRSAaYbL;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.f7266ixm);
        mediaFormat.setInteger("height", format.f7257lCixm);
        MediaFormatUtil.m8183DjtfZs(mediaFormat, format.f7279zyhKqkFVOX);
        MediaFormatUtil.m8185fZsNJMl(mediaFormat, "frame-rate", format.f7276xm);
        MediaFormatUtil.m8190YbLdHgwGPDjtfZsN(mediaFormat, "rotation-degrees", format.f7260sNJMlCixm);
        MediaFormatUtil.m8186lCixm(mediaFormat, format.f7253VOXoBRSAa);
        if ("video/dolby-vision".equals(format.f7273zyhKq) && (pairM10528OXoBRSAaYbL = MediaCodecUtil.m10528OXoBRSAaYbL(format)) != null) {
            MediaFormatUtil.m8190YbLdHgwGPDjtfZsN(mediaFormat, "profile", ((Integer) pairM10528OXoBRSAaYbL.first).intValue());
        }
        mediaFormat.setInteger("max-width", codecMaxValues.f11436zyhKqkFVOX);
        mediaFormat.setInteger("max-height", codecMaxValues.f11434EcrQTnpuWeUzy);
        MediaFormatUtil.m8190YbLdHgwGPDjtfZsN(mediaFormat, "max-input-size", codecMaxValues.f11435ixm);
        int i2 = Util.f8239zyhKqkFVOX;
        if (i2 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z) {
            mediaFormat.setInteger(OinyKsWeRKQE.rgGKdz, 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            m11817Cixm(mediaFormat, i);
        }
        if (i2 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f11424bLdHgwGPDj));
        }
        return mediaFormat;
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, Handler handler, VideoRendererEventListener videoRendererEventListener, int i, float f, VideoSinkProvider videoSinkProvider) {
        super(2, factory, mediaCodecSelector, z, f);
        Context applicationContext = context.getApplicationContext();
        this.f11411xb182ba07 = applicationContext;
        this.f11423bLdHgwGPDjt = i;
        this.f11407vIEcrQTnpuWeUz = videoSinkProvider;
        this.f11403xb6ca75cb = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        this.f11415hKqkFVOXoB = videoSinkProvider == null;
        if (videoSinkProvider == null) {
            this.f11416ZsNJMlCixm = new VideoFrameReleaseControl(applicationContext, this, j);
        } else {
            this.f11416ZsNJMlCixm = videoSinkProvider.mo11709zyhKqkFVOX();
        }
        this.f11427VOXoBRSAa = new VideoFrameReleaseControl.FrameReleaseInfo();
        this.f11408npuWeUzy = m11810oBRSAaYbL();
        this.f11412sNJMlCixm = Size.f8214ixm;
        this.f11400RSAaYbLdHg = 1;
        this.f11409Cixm = VideoSize.f7964oBRSAaY;
        this.f11428hKqkFVOXo = 0;
        this.f11402x6321fc81 = null;
        this.f11424bLdHgwGPDj = -1000;
    }
}
