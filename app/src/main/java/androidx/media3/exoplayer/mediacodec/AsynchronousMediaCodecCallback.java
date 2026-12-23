package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.collection.CircularIntArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
final class AsynchronousMediaCodecCallback extends MediaCodec.Callback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final HandlerThread f9888EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f9889DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public MediaCodec.CodecException f9891fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public MediaFormat f9892lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public MediaCodecAdapter.OnBufferAvailableListener f9893RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f9894qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Handler f9895ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public MediaFormat f9896puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public MediaCodec.CryptoException f9898YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public IllegalStateException f9899zyhKq;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f9897zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CircularIntArray f9890RSAaYb = new CircularIntArray();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final CircularIntArray f9902oBRSAaY = new CircularIntArray();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ArrayDeque f9900jtfZsNJMlC = new ArrayDeque();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ArrayDeque f9901qkFVOXoBRSAaY = new ArrayDeque();

    public AsynchronousMediaCodecCallback(HandlerThread handlerThread) {
        this.f9888EcrQTnpuWeUzy = handlerThread;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f9897zyhKqkFVOX) {
            this.f9898YbLdHgwGPDjtfZsN = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f9897zyhKqkFVOX) {
            this.f9891fZsNJMl = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.f9897zyhKqkFVOX) {
            try {
                this.f9890RSAaYb.m1912zyhKqkFVOX(i);
                MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener = this.f9893RSAaYbLdHgwGP;
                if (onBufferAvailableListener != null) {
                    onBufferAvailableListener.mo10375EcrQTnpuWeUzy();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f9897zyhKqkFVOX) {
            try {
                MediaFormat mediaFormat = this.f9892lCixm;
                if (mediaFormat != null) {
                    m10349EcrQTnpuWeUzy(mediaFormat);
                    this.f9892lCixm = null;
                }
                this.f9902oBRSAaY.m1912zyhKqkFVOX(i);
                this.f9900jtfZsNJMlC.add(bufferInfo);
                MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener = this.f9893RSAaYbLdHgwGP;
                if (onBufferAvailableListener != null) {
                    onBufferAvailableListener.mo10376zyhKqkFVOX();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f9897zyhKqkFVOX) {
            m10349EcrQTnpuWeUzy(mediaFormat);
            this.f9892lCixm = null;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m10349EcrQTnpuWeUzy(MediaFormat mediaFormat) {
        this.f9902oBRSAaY.m1912zyhKqkFVOX(-2);
        this.f9901qkFVOXoBRSAaY.add(mediaFormat);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m10350DjtfZs() {
        MediaCodec.CryptoException cryptoException = this.f9898YbLdHgwGPDjtfZsN;
        if (cryptoException == null) {
            return;
        }
        this.f9898YbLdHgwGPDjtfZsN = null;
        throw cryptoException;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m10351RSAaYb(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f9897zyhKqkFVOX) {
            try {
                m10352fZsNJMl();
                if (m10354lCixm()) {
                    return -1;
                }
                if (this.f9902oBRSAaY.m1910RSAaYb()) {
                    return -1;
                }
                int iM1913oBRSAaY = this.f9902oBRSAaY.m1913oBRSAaY();
                if (iM1913oBRSAaY >= 0) {
                    Assertions.m8060lCixm(this.f9896puWeUzyhK);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f9900jtfZsNJMlC.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iM1913oBRSAaY == -2) {
                    this.f9896puWeUzyhK = (MediaFormat) this.f9901qkFVOXoBRSAaY.remove();
                }
                return iM1913oBRSAaY;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m10352fZsNJMl() {
        m10359YbLdHgwGPDjtfZsN();
        m10356qkFVOXoB();
        m10350DjtfZs();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m10353EcrQTnpuWeU(MediaCodecAdapter.OnBufferAvailableListener onBufferAvailableListener) {
        synchronized (this.f9897zyhKqkFVOX) {
            this.f9893RSAaYbLdHgwGP = onBufferAvailableListener;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m10354lCixm() {
        return this.f9889DjtfZs > 0 || this.f9894qkFVOXoB;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m10355RSAaYbLdHgwGP(IllegalStateException illegalStateException) {
        synchronized (this.f9897zyhKqkFVOX) {
            this.f9899zyhKq = illegalStateException;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m10356qkFVOXoB() {
        MediaCodec.CodecException codecException = this.f9891fZsNJMl;
        if (codecException == null) {
            return;
        }
        this.f9891fZsNJMl = null;
        throw codecException;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m10357ixm() {
        synchronized (this.f9897zyhKqkFVOX) {
            try {
                m10352fZsNJMl();
                int iM1913oBRSAaY = -1;
                if (m10354lCixm()) {
                    return -1;
                }
                if (!this.f9890RSAaYb.m1910RSAaYb()) {
                    iM1913oBRSAaY = this.f9890RSAaYb.m1913oBRSAaY();
                }
                return iM1913oBRSAaY;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m10358puWeUzyhK(MediaCodec mediaCodec) {
        Assertions.m8065qkFVOXoBRSAaY(this.f9895ixm == null);
        this.f9888EcrQTnpuWeUzy.start();
        Handler handler = new Handler(this.f9888EcrQTnpuWeUzy.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f9895ixm = handler;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m10359YbLdHgwGPDjtfZsN() {
        IllegalStateException illegalStateException = this.f9899zyhKq;
        if (illegalStateException == null) {
            return;
        }
        this.f9899zyhKq = null;
        throw illegalStateException;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m10360zyhKq() {
        synchronized (this.f9897zyhKqkFVOX) {
            try {
                if (this.f9894qkFVOXoB) {
                    return;
                }
                long j = this.f9889DjtfZs - 1;
                this.f9889DjtfZs = j;
                if (j > 0) {
                    return;
                }
                if (j < 0) {
                    m10355RSAaYbLdHgwGP(new IllegalStateException());
                } else {
                    m10361jtfZsNJMlC();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m10361jtfZsNJMlC() {
        if (!this.f9901qkFVOXoBRSAaY.isEmpty()) {
            this.f9892lCixm = (MediaFormat) this.f9901qkFVOXoBRSAaY.getLast();
        }
        this.f9890RSAaYb.m1909EcrQTnpuWeUzy();
        this.f9902oBRSAaY.m1909EcrQTnpuWeUzy();
        this.f9900jtfZsNJMlC.clear();
        this.f9901qkFVOXoBRSAaY.clear();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public MediaFormat m10362qkFVOXoBRSAaY() {
        MediaFormat mediaFormat;
        synchronized (this.f9897zyhKqkFVOX) {
            try {
                mediaFormat = this.f9896puWeUzyhK;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m10363zyhKqkFVOX() {
        synchronized (this.f9897zyhKqkFVOX) {
            this.f9894qkFVOXoB = true;
            this.f9888EcrQTnpuWeUzy.quit();
            m10361jtfZsNJMlC();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m10364oBRSAaY() {
        synchronized (this.f9897zyhKqkFVOX) {
            this.f9889DjtfZs++;
            ((Handler) Util.m8338lCixm(this.f9895ixm)).post(new Runnable() { // from class: androidx.media3.exoplayer.mediacodec.ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý
                @Override // java.lang.Runnable
                public final void run() {
                    this.f10022hKqkFVOX.m10360zyhKq();
                }
            });
        }
    }
}
