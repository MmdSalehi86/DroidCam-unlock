package com.inmobi.media;

import android.media.MediaPlayer;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class En {
    public final MediaPlayer a;
    public final InterfaceC2206gwGPDjtfZsNJM b;
    public final long c;
    public final com.dev47apps.obsdroidcam.S8 d;
    public final AtomicBoolean e;
    public InterfaceC0912m0 f;
    public int g;

    public En(MediaPlayer mediaPlayer, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, long j, com.dev47apps.obsdroidcam.S8 s8) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "mediaPlayer");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(s8, "progressEvents");
        this.a = mediaPlayer;
        this.b = interfaceC2206gwGPDjtfZsNJM;
        this.c = j;
        this.d = s8;
        this.e = new AtomicBoolean(false);
        this.g = -1;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:60:0x0105  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX WARN: Code duplicated, block: B:64:0x010d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0114 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:68:0x0117  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final Object a(En en, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Cn cn;
        boolean zIsPlaying;
        int currentPosition;
        Object objEmit;
        int i;
        Object objEmit2;
        int i2;
        Object objEmit3;
        en.getClass();
        if (abstractC1771ixm instanceof Cn) {
            cn = (Cn) abstractC1771ixm;
            int i3 = cn.e;
            if ((i3 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                cn.e = i3 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                cn = new Cn(en, abstractC1771ixm);
            }
        } else {
            cn = new Cn(en, abstractC1771ixm);
        }
        Object obj = cn.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i4 = cn.e;
        if (i4 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            MediaPlayer mediaPlayer = en.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mediaPlayer, "<this>");
            try {
                zIsPlaying = mediaPlayer.isPlaying();
            } catch (IllegalStateException unused) {
                zIsPlaying = false;
            }
            if (zIsPlaying) {
                currentPosition = en.a.getCurrentPosition();
                int duration = en.a.getDuration();
                if (duration == -1) {
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                int i5 = duration > 0 ? (currentPosition * 100) / duration : 0;
                if (en.g == 4 && i5 < 25) {
                    en.g = -1;
                }
                cn.a = currentPosition;
                cn.b = i5;
                cn.e = 1;
                if (en.g >= 0) {
                    objEmit = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                } else {
                    en.g = 0;
                    objEmit = en.d.emit(new Jn("VideoProgressTracker", duration), cn);
                    if (objEmit != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                        objEmit = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                }
                if (objEmit == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
                i = i5;
                cn.a = currentPosition;
                cn.b = i;
                cn.e = 2;
                if (en.a(i, 25, 1)) {
                    en.g = 1;
                    objEmit2 = en.d.emit(Wm.a, cn);
                    if (objEmit2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                        objEmit2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                } else if (en.a(i, 50, 2)) {
                    en.g = 2;
                    objEmit2 = en.d.emit(Hn.a, cn);
                    if (objEmit2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                        objEmit2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                } else if (en.a(i, 75, 3)) {
                    en.g = 3;
                    objEmit2 = en.d.emit(Qn.a, cn);
                    if (objEmit2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                        objEmit2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                } else {
                    objEmit2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objEmit2 == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
                i2 = currentPosition;
                cn.e = 3;
                if (en.g != 4) {
                    objEmit3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                } else {
                    objEmit3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objEmit3 == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
        } else if (i4 == 1) {
            i = cn.b;
            int i6 = cn.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            currentPosition = i6;
            cn.a = currentPosition;
            cn.b = i;
            cn.e = 2;
            if (en.a(i, 25, 1)) {
                en.g = 1;
                objEmit2 = en.d.emit(Wm.a, cn);
                if (objEmit2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objEmit2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            } else if (en.a(i, 50, 2)) {
                en.g = 2;
                objEmit2 = en.d.emit(Hn.a, cn);
                if (objEmit2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objEmit2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            } else if (en.a(i, 75, 3)) {
                en.g = 3;
                objEmit2 = en.d.emit(Qn.a, cn);
                if (objEmit2 != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objEmit2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            } else {
                objEmit2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objEmit2 == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            i2 = currentPosition;
            cn.e = 3;
            if (en.g != 4) {
                objEmit3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            } else {
                objEmit3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objEmit3 == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else if (i4 == 2) {
            i = cn.b;
            i2 = cn.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            cn.e = 3;
            if (en.g != 4 || (objEmit3 = en.d.emit(new C3201wn(i2, i), cn)) != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objEmit3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objEmit3 == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void b() {
        if (this.e.getAndSet(true)) {
            return;
        }
        this.f = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.b, null, null, new Dn(this, null), 3, null);
        a();
    }

    public final void c() {
        if (this.e.getAndSet(false)) {
            this.a.setOnCompletionListener(null);
            P6.a(this.f);
            this.f = null;
        }
    }

    public final void a() {
        this.a.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.dev47apps.obsdroidcam.㰚Ñᅁa㭍ê㝸ãⳣæẳY㥍ÐㇾbᶏÓဦLᚭd㶝H㹶ì㚤g㺡w㰥áᝃG㶔P㓆D
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                com.inmobi.media.En.a(this.f23298hKqkFVOX, mediaPlayer);
            }
        });
    }

    public static final void a(En en, MediaPlayer mediaPlayer) {
        en.g = 4;
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(en.b, null, null, new Bn(en, null), 3, null);
    }

    public final boolean a(int i, int i2, int i3) {
        return i3 >= -1 && i3 <= 4 && i >= i2 && this.g == i3 - 1;
    }
}
