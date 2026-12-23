package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter;
import com.dev47apps.obsdroidcam.InterfaceC0494cl;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class AsynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AsynchronousMediaCodecCallback f9865EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f9866RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final MediaCodecBufferEnqueuer f9867ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MediaCodec f9868zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f9869oBRSAaY;

    public static final class Factory implements MediaCodecAdapter.Factory {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final InterfaceC0494cl f9870EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f9871ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final InterfaceC0494cl f9872zyhKqkFVOX;

        public Factory(final int i) {
            this(new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.ナÛቜfᜦÁ㖰àㅵZῑè㞤Ùήs㔐NᶷJ㗓À㥣ðሸM㾏éᤛúᛚlヲþḄùᝅòᖗÿ㲾Cㅪµᱡñ㪙åⰏiညx
                @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.m10326ixm(i);
                }
            }, new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.ᓦÃႻÄ㳖ï㘇Ýᝬhᄂô㠐KᵺÏ㑟Âᄛq㧗ÍᢔkⵆFらV㱄çႮOᔆÕᚬØ㴣XᝢÞ㱩ö㾭ÒᒦäᭌoᘴB㣐íⶵüቺÎႫÔᙷýⴙR〧S㱪A㷡Ñᧃa
                @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                public final Object get() {
                    return AsynchronousMediaCodecAdapter.Factory.m10325EcrQTnpuWeUzy(i);
                }
            });
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static /* synthetic */ HandlerThread m10325EcrQTnpuWeUzy(int i) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.m10305xm(i));
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static /* synthetic */ HandlerThread m10326ixm(int i) {
            return new HandlerThread(AsynchronousMediaCodecAdapter.m10301lCixm(i));
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static boolean m10327jtfZsNJMlC(Format format) {
            int i = Util.f8239zyhKqkFVOX;
            if (i < 34) {
                return false;
            }
            return i >= 35 || MimeTypes.m7655zyhKq(format.f7273zyhKq);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter$1] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v4 */
        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AsynchronousMediaCodecAdapter mo10329zyhKqkFVOX(MediaCodecAdapter.Configuration configuration) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            MediaCodecBufferEnqueuer asynchronousMediaCodecBufferEnqueuer;
            String str = configuration.f9912zyhKqkFVOX.f9924zyhKqkFVOX;
            ?? r1 = 0;
            r1 = 0;
            try {
                TraceUtil.m8312zyhKqkFVOX("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    int i = configuration.f9913jtfZsNJMlC;
                    if (this.f9871ixm && m10327jtfZsNJMlC(configuration.f9911ixm)) {
                        asynchronousMediaCodecBufferEnqueuer = new SynchronousMediaCodecBufferEnqueuer(mediaCodecCreateByCodecName);
                        i |= 4;
                    } else {
                        asynchronousMediaCodecBufferEnqueuer = new AsynchronousMediaCodecBufferEnqueuer(mediaCodecCreateByCodecName, (HandlerThread) this.f9870EcrQTnpuWeUzy.get());
                    }
                    AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter = new AsynchronousMediaCodecAdapter(mediaCodecCreateByCodecName, (HandlerThread) this.f9872zyhKqkFVOX.get(), asynchronousMediaCodecBufferEnqueuer);
                    try {
                        TraceUtil.m8311EcrQTnpuWeUzy();
                        asynchronousMediaCodecAdapter.m10321AaYbLdHgwGPDjtfZ(configuration.f9909EcrQTnpuWeUzy, configuration.f9910RSAaYb, configuration.f9914oBRSAaY, i);
                        return asynchronousMediaCodecAdapter;
                    } catch (Exception e) {
                        e = e;
                        r1 = asynchronousMediaCodecAdapter;
                        if (r1 != 0) {
                            r1.mo10316ixm();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                mediaCodecCreateByCodecName = null;
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m10330oBRSAaY(boolean z) {
            this.f9871ixm = z;
        }

        public Factory(InterfaceC0494cl interfaceC0494cl, InterfaceC0494cl interfaceC0494cl2) {
            this.f9872zyhKqkFVOX = interfaceC0494cl;
            this.f9870EcrQTnpuWeUzy = interfaceC0494cl2;
            this.f9871ixm = true;
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static String m10301lCixm(int i) {
        return m10302sNJMlCixm(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static String m10302sNJMlCixm(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static String m10305xm(int i) {
        return m10302sNJMlCixm(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static /* synthetic */ void m10307zyhKqkFVOX(AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter, MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, MediaCodec mediaCodec, long j, long j2) {
        asynchronousMediaCodecAdapter.getClass();
        onFrameRenderedListener.mo10377zyhKqkFVOX(asynchronousMediaCodecAdapter, j, j2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f9867ixm.flush();
        this.f9868zyhKqkFVOX.flush();
        this.f9865EcrQTnpuWeUzy.m10364oBRSAaY();
        this.f9868zyhKqkFVOX.start();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo10308EcrQTnpuWeUzy(int i, int i2, int i3, long j, int i4) {
        this.f9867ixm.mo10337EcrQTnpuWeUzy(i, i2, i3, j, i4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void mo10309DjtfZs(int i, boolean z) {
        this.f9868zyhKqkFVOX.releaseOutputBuffer(i, z);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo10310RSAaYb(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        this.f9867ixm.mo10339RSAaYb(i, i2, cryptoInfo, j, i3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int mo10311fZsNJMl() {
        this.f9867ixm.mo10342ixm();
        return this.f9865EcrQTnpuWeUzy.m10357ixm();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public ByteBuffer mo10312EcrQTnpuWeU(int i) {
        return this.f9868zyhKqkFVOX.getOutputBuffer(i);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void mo10313lCixm(int i, long j) {
        this.f9868zyhKqkFVOX.releaseOutputBuffer(i, j);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void mo10314RSAaYbLdHgwGP(Surface surface) {
        this.f9868zyhKqkFVOX.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo10315qkFVOXoB(int i) {
        this.f9868zyhKqkFVOX.setVideoScalingMode(i);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo10316ixm() {
        try {
            if (this.f9869oBRSAaY == 1) {
                this.f9867ixm.shutdown();
                this.f9865EcrQTnpuWeUzy.m10363zyhKqkFVOX();
            }
            this.f9869oBRSAaY = 2;
            if (this.f9866RSAaYb) {
                return;
            }
            try {
                int i = Util.f8239zyhKqkFVOX;
                if (i >= 30 && i < 33) {
                    this.f9868zyhKqkFVOX.stop();
                }
            } finally {
                this.f9868zyhKqkFVOX.release();
                this.f9866RSAaYb = true;
            }
        } catch (Throwable th) {
            if (!this.f9866RSAaYb) {
                try {
                    int i2 = Util.f8239zyhKqkFVOX;
                    if (i2 >= 30 && i2 < 33) {
                        this.f9868zyhKqkFVOX.stop();
                    }
                } finally {
                    this.f9868zyhKqkFVOX.release();
                    this.f9866RSAaYb = true;
                }
            }
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public MediaFormat mo10317puWeUzyhK() {
        return this.f9865EcrQTnpuWeUzy.m10362qkFVOXoBRSAaY();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo10318zyhKqkFVOX(Bundle bundle) {
        this.f9867ixm.mo10343zyhKqkFVOX(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int mo10319YbLdHgwGPDjtfZsN(MediaCodec.BufferInfo bufferInfo) {
        this.f9867ixm.mo10342ixm();
        return this.f9865EcrQTnpuWeUzy.m10351RSAaYb(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public ByteBuffer mo10320zyhKq(int i) {
        return this.f9868zyhKqkFVOX.getInputBuffer(i);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m10321AaYbLdHgwGPDjtfZ(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.f9865EcrQTnpuWeUzy.m10358puWeUzyhK(this.f9868zyhKqkFVOX);
        TraceUtil.m8312zyhKqkFVOX("configureCodec");
        this.f9868zyhKqkFVOX.configure(mediaFormat, surface, mediaCrypto, i);
        TraceUtil.m8311EcrQTnpuWeUzy();
        this.f9867ixm.start();
        TraceUtil.m8312zyhKqkFVOX("startCodec");
        this.f9868zyhKqkFVOX.start();
        TraceUtil.m8311EcrQTnpuWeUzy();
        this.f9869oBRSAaY = 1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean mo10322jtfZsNJMlC() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo10323qkFVOXoBRSAaY(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        this.f9868zyhKqkFVOX.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                AsynchronousMediaCodecAdapter.m10307zyhKqkFVOX(this.f10024zyhKqkFVOX, onFrameRenderedListener, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean mo10324oBRSAaY(MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener) {
        this.f9865EcrQTnpuWeUzy.m10353EcrQTnpuWeU(onBufferAvailableListener);
        return true;
    }

    public AsynchronousMediaCodecAdapter(MediaCodec mediaCodec, HandlerThread handlerThread, MediaCodecBufferEnqueuer mediaCodecBufferEnqueuer) {
        this.f9868zyhKqkFVOX = mediaCodec;
        this.f9865EcrQTnpuWeUzy = new AsynchronousMediaCodecCallback(handlerThread);
        this.f9867ixm = mediaCodecBufferEnqueuer;
        this.f9869oBRSAaY = 0;
    }
}
