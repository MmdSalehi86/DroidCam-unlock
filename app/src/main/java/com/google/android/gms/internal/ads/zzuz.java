package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes2.dex */
final class zzuz extends MediaCodec.Callback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final HandlerThread f44816EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f44817DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public MediaCodec.CodecException f44819fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public MediaFormat f44820lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public zzvi f44821RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f44822qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Handler f44823ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public MediaFormat f44824puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public MediaCodec.CryptoException f44826YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public IllegalStateException f44827zyhKq;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f44825zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzdn f44818RSAaYb = new zzdn();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzdn f44830oBRSAaY = new zzdn();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ArrayDeque f44828jtfZsNJMlC = new ArrayDeque();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ArrayDeque f44829qkFVOXoBRSAaY = new ArrayDeque();

    public zzuz(HandlerThread handlerThread) {
        this.f44816EcrQTnpuWeUzy = handlerThread;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f44825zyhKqkFVOX) {
            this.f44826YbLdHgwGPDjtfZsN = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f44825zyhKqkFVOX) {
            this.f44819fZsNJMl = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.f44825zyhKqkFVOX) {
            try {
                this.f44818RSAaYb.m33843zyhKqkFVOX(i);
                zzvi zzviVar = this.f44821RSAaYbLdHgwGP;
                if (zzviVar != null) {
                    zzvt zzvtVar = ((zzvr) zzviVar).f44908zyhKqkFVOX;
                    if (zzvtVar.m41128fZsNJMlCixm() != null) {
                        zzvtVar.m41128fZsNJMlCixm().mo40250zyhKqkFVOX();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f44825zyhKqkFVOX) {
            try {
                MediaFormat mediaFormat = this.f44820lCixm;
                if (mediaFormat != null) {
                    m41062DjtfZs(mediaFormat);
                    this.f44820lCixm = null;
                }
                this.f44830oBRSAaY.m33843zyhKqkFVOX(i);
                this.f44828jtfZsNJMlC.add(bufferInfo);
                zzvi zzviVar = this.f44821RSAaYbLdHgwGP;
                if (zzviVar != null) {
                    zzvt zzvtVar = ((zzvr) zzviVar).f44908zyhKqkFVOX;
                    if (zzvtVar.m41128fZsNJMlCixm() != null) {
                        zzvtVar.m41128fZsNJMlCixm().mo40250zyhKqkFVOX();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f44825zyhKqkFVOX) {
            m41062DjtfZs(mediaFormat);
            this.f44820lCixm = null;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m41061EcrQTnpuWeUzy() {
        synchronized (this.f44825zyhKqkFVOX) {
            this.f44822qkFVOXoB = true;
            this.f44816EcrQTnpuWeUzy.quit();
            m41064fZsNJMl();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m41062DjtfZs(MediaFormat mediaFormat) {
        this.f44830oBRSAaY.m33843zyhKqkFVOX(-2);
        this.f44829qkFVOXoBRSAaY.add(mediaFormat);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m41063RSAaYb() {
        synchronized (this.f44825zyhKqkFVOX) {
            try {
                m41066qkFVOXoB();
                int iM33840EcrQTnpuWeUzy = -1;
                if (m41070YbLdHgwGPDjtfZsN()) {
                    return -1;
                }
                zzdn zzdnVar = this.f44818RSAaYb;
                if (!zzdnVar.m33841RSAaYb()) {
                    iM33840EcrQTnpuWeUzy = zzdnVar.m33840EcrQTnpuWeUzy();
                }
                return iM33840EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m41064fZsNJMl() {
        ArrayDeque arrayDeque = this.f44829qkFVOXoBRSAaY;
        if (!arrayDeque.isEmpty()) {
            this.f44820lCixm = (MediaFormat) arrayDeque.getLast();
        }
        this.f44818RSAaYb.m33842ixm();
        this.f44830oBRSAaY.m33842ixm();
        this.f44828jtfZsNJMlC.clear();
        arrayDeque.clear();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ void m41065lCixm() {
        Object obj = this.f44825zyhKqkFVOX;
        synchronized (obj) {
            try {
                if (this.f44822qkFVOXoB) {
                    return;
                }
                long j = this.f44817DjtfZs - 1;
                this.f44817DjtfZs = j;
                if (j > 0) {
                    return;
                }
                if (j >= 0) {
                    m41064fZsNJMl();
                    return;
                }
                IllegalStateException illegalStateException = new IllegalStateException();
                synchronized (obj) {
                    this.f44827zyhKq = illegalStateException;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m41066qkFVOXoB() {
        IllegalStateException illegalStateException = this.f44827zyhKq;
        if (illegalStateException != null) {
            this.f44827zyhKq = null;
            throw illegalStateException;
        }
        MediaCodec.CodecException codecException = this.f44819fZsNJMl;
        if (codecException != null) {
            this.f44819fZsNJMl = null;
            throw codecException;
        }
        MediaCodec.CryptoException cryptoException = this.f44826YbLdHgwGPDjtfZsN;
        if (cryptoException == null) {
            return;
        }
        this.f44826YbLdHgwGPDjtfZsN = null;
        throw cryptoException;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m41067ixm(Runnable runnable) {
        synchronized (this.f44825zyhKqkFVOX) {
            m41066qkFVOXoB();
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m41068puWeUzyhK(zzvi zzviVar) {
        synchronized (this.f44825zyhKqkFVOX) {
            this.f44821RSAaYbLdHgwGP = zzviVar;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m41069zyhKqkFVOX(MediaCodec mediaCodec) {
        zzgtj.m37382lCixm(this.f44823ixm == null);
        HandlerThread handlerThread = this.f44816EcrQTnpuWeUzy;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f44823ixm = handler;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m41070YbLdHgwGPDjtfZsN() {
        return this.f44817DjtfZs > 0 || this.f44822qkFVOXoB;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final MediaFormat m41071jtfZsNJMlC() {
        MediaFormat mediaFormat;
        synchronized (this.f44825zyhKqkFVOX) {
            try {
                mediaFormat = this.f44824puWeUzyhK;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m41072qkFVOXoBRSAaY() {
        synchronized (this.f44825zyhKqkFVOX) {
            this.f44817DjtfZs++;
            Handler handler = this.f44823ixm;
            String str = zzfl.f39469zyhKqkFVOX;
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzuy
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44815hKqkFVOX.m41065lCixm();
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m41073oBRSAaY(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f44825zyhKqkFVOX) {
            try {
                m41066qkFVOXoB();
                if (m41070YbLdHgwGPDjtfZsN()) {
                    return -1;
                }
                zzdn zzdnVar = this.f44830oBRSAaY;
                if (zzdnVar.m33841RSAaYb()) {
                    return -1;
                }
                int iM33840EcrQTnpuWeUzy = zzdnVar.m33840EcrQTnpuWeUzy();
                if (iM33840EcrQTnpuWeUzy >= 0) {
                    if (this.f44824puWeUzyhK == null) {
                        throw null;
                    }
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f44828jtfZsNJMlC.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iM33840EcrQTnpuWeUzy == -2) {
                    this.f44824puWeUzyhK = (MediaFormat) this.f44829qkFVOXoBRSAaY.remove();
                    iM33840EcrQTnpuWeUzy = -2;
                }
                return iM33840EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
