package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.dev47apps.obsdroidcam.AbstractC2027zyhKqkFV;
import com.dev47apps.obsdroidcam.AbstractC2302bLdHgwGPDjtf;
import com.dev47apps.obsdroidcam.PDjtfZ;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzux implements zzvk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final HandlerThread f44809EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AtomicReference f44810RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Handler f44811ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MediaCodec f44812zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f44813jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzds f44814oBRSAaY;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final ArrayDeque f44808qkFVOXoBRSAaY = new ArrayDeque();

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Object f44807puWeUzyhK = new Object();

    public zzux(MediaCodec mediaCodec, HandlerThread handlerThread) {
        zzds zzdsVar = new zzds(zzdo.f35818zyhKqkFVOX);
        this.f44812zyhKqkFVOX = mediaCodec;
        this.f44809EcrQTnpuWeUzy = handlerThread;
        this.f44814oBRSAaY = zzdsVar;
        this.f44810RSAaYb = new AtomicReference();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int[] m41050fZsNJMl(int[] iArr, int[] iArr2) {
        int length;
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < (length = iArr.length)) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, length);
        return iArr2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static zzuw m41051lCixm() {
        ArrayDeque arrayDeque = f44808qkFVOXoBRSAaY;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new zzuw();
                }
                return (zzuw) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static byte[] m41052YbLdHgwGPDjtfZsN(byte[] bArr, byte[] bArr2) {
        int length;
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < (length = bArr.length)) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzvk
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo41053EcrQTnpuWeUzy(int i, int i2, int i3, long j, int i4) {
        mo41060oBRSAaY();
        zzuw zzuwVarM41051lCixm = m41051lCixm();
        zzuwVarM41051lCixm.m41049zyhKqkFVOX(i, 0, i3, j, i4);
        Handler handler = this.f44811ixm;
        String str = zzfl.f39469zyhKqkFVOX;
        handler.obtainMessage(1, zzuwVarM41051lCixm).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zzvk
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo41054RSAaYb() {
        if (this.f44813jtfZsNJMlC) {
            mo41055ixm();
            this.f44809EcrQTnpuWeUzy.quit();
        }
        this.f44813jtfZsNJMlC = false;
    }

    @Override // com.google.android.gms.internal.ads.zzvk
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo41055ixm() {
        if (this.f44813jtfZsNJMlC) {
            try {
                Handler handler = this.f44811ixm;
                if (handler == null) {
                    throw null;
                }
                handler.removeCallbacksAndMessages(null);
                zzds zzdsVar = this.f44814oBRSAaY;
                zzdsVar.m34171EcrQTnpuWeUzy();
                Handler handler2 = this.f44811ixm;
                if (handler2 == null) {
                    throw null;
                }
                handler2.obtainMessage(3).sendToTarget();
                zzdsVar.m34173ixm();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ void m41056puWeUzyhK(Message message) {
        zzuw zzuwVar;
        ArrayDeque arrayDeque;
        int i = message.what;
        zzuw zzuwVar2 = null;
        if (i != 1) {
            if (i == 2) {
                zzuwVar = (zzuw) message.obj;
                int i2 = zzuwVar.f44804zyhKqkFVOX;
                MediaCodec.CryptoInfo cryptoInfo = zzuwVar.f44802RSAaYb;
                long j = zzuwVar.f44806oBRSAaY;
                int i3 = zzuwVar.f44805jtfZsNJMlC;
                try {
                    synchronized (f44807puWeUzyhK) {
                        this.f44812zyhKqkFVOX.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                    }
                } catch (RuntimeException e) {
                    AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(this.f44810RSAaYb, null, e);
                }
            } else if (i == 3) {
                this.f44814oBRSAaY.m34174zyhKqkFVOX();
            } else if (i != 4) {
                AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(this.f44810RSAaYb, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                try {
                    this.f44812zyhKqkFVOX.setParameters((Bundle) message.obj);
                } catch (RuntimeException e2) {
                    AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(this.f44810RSAaYb, null, e2);
                }
            }
            if (zzuwVar2 != null) {
                arrayDeque = f44808qkFVOXoBRSAaY;
                synchronized (arrayDeque) {
                    arrayDeque.add(zzuwVar2);
                }
            }
        }
        zzuwVar = (zzuw) message.obj;
        try {
            this.f44812zyhKqkFVOX.queueInputBuffer(zzuwVar.f44804zyhKqkFVOX, 0, zzuwVar.f44803ixm, zzuwVar.f44806oBRSAaY, zzuwVar.f44805jtfZsNJMlC);
        } catch (RuntimeException e3) {
            AbstractC2302bLdHgwGPDjtf.m25476zyhKqkFVOX(this.f44810RSAaYb, null, e3);
        }
        zzuwVar2 = zzuwVar;
        if (zzuwVar2 != null) {
            arrayDeque = f44808qkFVOXoBRSAaY;
            synchronized (arrayDeque) {
                arrayDeque.add(zzuwVar2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvk
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo41057zyhKqkFVOX() {
        if (this.f44813jtfZsNJMlC) {
            return;
        }
        HandlerThread handlerThread = this.f44809EcrQTnpuWeUzy;
        handlerThread.start();
        this.f44811ixm = new zzuv(this, handlerThread.getLooper());
        this.f44813jtfZsNJMlC = true;
    }

    @Override // com.google.android.gms.internal.ads.zzvk
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo41058jtfZsNJMlC(Bundle bundle) {
        mo41060oBRSAaY();
        Handler handler = this.f44811ixm;
        String str = zzfl.f39469zyhKqkFVOX;
        handler.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zzvk
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo41059qkFVOXoBRSAaY(int i, int i2, zzis zzisVar, long j, int i3) {
        mo41060oBRSAaY();
        zzuw zzuwVarM41051lCixm = m41051lCixm();
        zzuwVarM41051lCixm.m41049zyhKqkFVOX(i, 0, 0, j, i3);
        MediaCodec.CryptoInfo cryptoInfo = zzuwVarM41051lCixm.f44802RSAaYb;
        cryptoInfo.numSubSamples = zzisVar.f43739jtfZsNJMlC;
        cryptoInfo.numBytesOfClearData = m41050fZsNJMl(zzisVar.f43733RSAaYb, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m41050fZsNJMl(zzisVar.f43741oBRSAaY, cryptoInfo.numBytesOfEncryptedData);
        byte[] bArrM41052YbLdHgwGPDjtfZsN = m41052YbLdHgwGPDjtfZsN(zzisVar.f43732EcrQTnpuWeUzy, cryptoInfo.key);
        bArrM41052YbLdHgwGPDjtfZsN.getClass();
        cryptoInfo.key = bArrM41052YbLdHgwGPDjtfZsN;
        byte[] bArrM41052YbLdHgwGPDjtfZsN2 = m41052YbLdHgwGPDjtfZsN(zzisVar.f43738zyhKqkFVOX, cryptoInfo.iv);
        bArrM41052YbLdHgwGPDjtfZsN2.getClass();
        cryptoInfo.iv = bArrM41052YbLdHgwGPDjtfZsN2;
        cryptoInfo.mode = zzisVar.f43736ixm;
        if (Build.VERSION.SDK_INT >= 24) {
            PDjtfZ.m25411zyhKqkFVOX();
            cryptoInfo.setPattern(AbstractC2027zyhKqkFV.m24476zyhKqkFVOX(zzisVar.f43740qkFVOXoBRSAaY, zzisVar.f43737puWeUzyhK));
        }
        Handler handler = this.f44811ixm;
        String str = zzfl.f39469zyhKqkFVOX;
        handler.obtainMessage(2, zzuwVarM41051lCixm).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.zzvk
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo41060oBRSAaY() {
        RuntimeException runtimeException = (RuntimeException) this.f44810RSAaYb.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }
}
