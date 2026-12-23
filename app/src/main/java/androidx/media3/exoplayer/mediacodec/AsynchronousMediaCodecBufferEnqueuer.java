package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import com.dev47apps.obsdroidcam.AbstractC2027zyhKqkFV;
import com.dev47apps.obsdroidcam.AbstractC2302bLdHgwGPDjtf;
import com.dev47apps.obsdroidcam.PDjtfZ;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
class AsynchronousMediaCodecBufferEnqueuer implements MediaCodecBufferEnqueuer {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final HandlerThread f9875EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AtomicReference f9876RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Handler f9877ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MediaCodec f9878zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f9879jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ConditionVariable f9880oBRSAaY;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final ArrayDeque f9874qkFVOXoBRSAaY = new ArrayDeque();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Object f9873puWeUzyhK = new Object();

    public static class MessageParams {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f9882EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final MediaCodec.CryptoInfo f9883RSAaYb = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f9884ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f9885zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f9886jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public long f9887oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m10347zyhKqkFVOX(int i, int i2, int i3, long j, int i4) {
            this.f9885zyhKqkFVOX = i;
            this.f9882EcrQTnpuWeUzy = i2;
            this.f9884ixm = i3;
            this.f9887oBRSAaY = j;
            this.f9886jtfZsNJMlC = i4;
        }
    }

    public AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new ConditionVariable());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m10331EcrQTnpuWeU(MessageParams messageParams) {
        ArrayDeque arrayDeque = f9874qkFVOXoBRSAaY;
        synchronized (arrayDeque) {
            arrayDeque.add(messageParams);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int[] m10332lCixm(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static MessageParams m10333RSAaYbLdHgwGP() {
        ArrayDeque arrayDeque = f9874qkFVOXoBRSAaY;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new MessageParams();
                }
                return (MessageParams) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static byte[] m10334puWeUzyhK(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m10335qkFVOXoBRSAaY(CryptoInfo cryptoInfo, MediaCodec.CryptoInfo cryptoInfo2) {
        cryptoInfo2.numSubSamples = cryptoInfo.f8642jtfZsNJMlC;
        cryptoInfo2.numBytesOfClearData = m10332lCixm(cryptoInfo.f8636RSAaYb, cryptoInfo2.numBytesOfClearData);
        cryptoInfo2.numBytesOfEncryptedData = m10332lCixm(cryptoInfo.f8644oBRSAaY, cryptoInfo2.numBytesOfEncryptedData);
        cryptoInfo2.key = (byte[]) Assertions.m8066oBRSAaY(m10334puWeUzyhK(cryptoInfo.f8635EcrQTnpuWeUzy, cryptoInfo2.key));
        cryptoInfo2.iv = (byte[]) Assertions.m8066oBRSAaY(m10334puWeUzyhK(cryptoInfo.f8641zyhKqkFVOX, cryptoInfo2.iv));
        cryptoInfo2.mode = cryptoInfo.f8639ixm;
        if (Util.f8239zyhKqkFVOX >= 24) {
            PDjtfZ.m25411zyhKqkFVOX();
            cryptoInfo2.setPattern(AbstractC2027zyhKqkFV.m24476zyhKqkFVOX(cryptoInfo.f8643qkFVOXoBRSAaY, cryptoInfo.f8640puWeUzyhK));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public void flush() {
        if (this.f9879jtfZsNJMlC) {
            try {
                m10345zyhKq();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public void shutdown() {
        if (this.f9879jtfZsNJMlC) {
            flush();
            this.f9875EcrQTnpuWeUzy.quit();
        }
        this.f9879jtfZsNJMlC = false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    public void start() {
        if (this.f9879jtfZsNJMlC) {
            return;
        }
        this.f9875EcrQTnpuWeUzy.start();
        this.f9877ixm = new Handler(this.f9875EcrQTnpuWeUzy.getLooper()) { // from class: androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                AsynchronousMediaCodecBufferEnqueuer.this.m10340fZsNJMl(message);
            }
        };
        this.f9879jtfZsNJMlC = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo10337EcrQTnpuWeUzy(int i, int i2, int i3, long j, int i4) {
        mo10342ixm();
        MessageParams messageParamsM10333RSAaYbLdHgwGP = m10333RSAaYbLdHgwGP();
        messageParamsM10333RSAaYbLdHgwGP.m10347zyhKqkFVOX(i, i2, i3, j, i4);
        ((Handler) Util.m8338lCixm(this.f9877ixm)).obtainMessage(1, messageParamsM10333RSAaYbLdHgwGP).sendToTarget();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m10338DjtfZs(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        try {
            synchronized (f9873puWeUzyhK) {
                this.f9878zyhKqkFVOX.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(this.f9876RSAaYb, null, e);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo10339RSAaYb(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        mo10342ixm();
        MessageParams messageParamsM10333RSAaYbLdHgwGP = m10333RSAaYbLdHgwGP();
        messageParamsM10333RSAaYbLdHgwGP.m10347zyhKqkFVOX(i, i2, 0, j, i3);
        m10335qkFVOXoBRSAaY(cryptoInfo, messageParamsM10333RSAaYbLdHgwGP.f9883RSAaYb);
        ((Handler) Util.m8338lCixm(this.f9877ixm)).obtainMessage(2, messageParamsM10333RSAaYbLdHgwGP).sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m10340fZsNJMl(Message message) {
        MessageParams messageParams;
        MessageParams messageParams2;
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                messageParams2 = null;
                if (i == 3) {
                    this.f9880oBRSAaY.m8093jtfZsNJMlC();
                } else if (i != 4) {
                    AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(this.f9876RSAaYb, null, new IllegalStateException(String.valueOf(message.what)));
                } else {
                    m10341qkFVOXoB((Bundle) message.obj);
                }
            } else {
                messageParams = (MessageParams) message.obj;
                m10338DjtfZs(messageParams.f9885zyhKqkFVOX, messageParams.f9882EcrQTnpuWeUzy, messageParams.f9883RSAaYb, messageParams.f9887oBRSAaY, messageParams.f9886jtfZsNJMlC);
            }
            if (messageParams2 != null) {
                m10331EcrQTnpuWeU(messageParams2);
            }
        }
        messageParams = (MessageParams) message.obj;
        m10344YbLdHgwGPDjtfZsN(messageParams.f9885zyhKqkFVOX, messageParams.f9882EcrQTnpuWeUzy, messageParams.f9884ixm, messageParams.f9887oBRSAaY, messageParams.f9886jtfZsNJMlC);
        messageParams2 = messageParams;
        if (messageParams2 != null) {
            m10331EcrQTnpuWeU(messageParams2);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m10341qkFVOXoB(Bundle bundle) {
        try {
            this.f9878zyhKqkFVOX.setParameters(bundle);
        } catch (RuntimeException e) {
            AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(this.f9876RSAaYb, null, e);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo10342ixm() {
        RuntimeException runtimeException = (RuntimeException) this.f9876RSAaYb.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecBufferEnqueuer
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo10343zyhKqkFVOX(Bundle bundle) {
        mo10342ixm();
        ((Handler) Util.m8338lCixm(this.f9877ixm)).obtainMessage(4, bundle).sendToTarget();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m10344YbLdHgwGPDjtfZsN(int i, int i2, int i3, long j, int i4) {
        try {
            this.f9878zyhKqkFVOX.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(this.f9876RSAaYb, null, e);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m10345zyhKq() {
        ((Handler) Assertions.m8066oBRSAaY(this.f9877ixm)).removeCallbacksAndMessages(null);
        m10346jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m10346jtfZsNJMlC() {
        this.f9880oBRSAaY.m8090RSAaYb();
        ((Handler) Assertions.m8066oBRSAaY(this.f9877ixm)).obtainMessage(3).sendToTarget();
        this.f9880oBRSAaY.m8092zyhKqkFVOX();
    }

    public AsynchronousMediaCodecBufferEnqueuer(MediaCodec mediaCodec, HandlerThread handlerThread, ConditionVariable conditionVariable) {
        this.f9878zyhKqkFVOX = mediaCodec;
        this.f9875EcrQTnpuWeUzy = handlerThread;
        this.f9880oBRSAaY = conditionVariable;
        this.f9876RSAaYb = new AtomicReference();
    }
}
