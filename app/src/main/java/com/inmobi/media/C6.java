package com.inmobi.media;

import androidx.media3.exoplayer.ExoPlayer;
import com.dev47apps.obsdroidcam.AbstractC0218Fe;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.videoPlayer.model.TrackPercentage;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class C6 {
    public final ExoPlayer a;
    public final InterfaceC2206gwGPDjtfZsNJM b;
    public final com.dev47apps.obsdroidcam.S8 c;
    public final AtomicBoolean d;
    public InterfaceC0912m0 e;
    public InterfaceC0912m0 f;
    public int g;
    public boolean[] h;
    public final int[] i;
    public final AbstractC3045qm[] j;
    public final long k;
    public final long l;

    public C6(ExoPlayer exoPlayer, AdConfig.HybridNativeConfig hybridNativeConfig, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, long j, com.dev47apps.obsdroidcam.S8 s8, TrackPercentage trackPercentage) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(exoPlayer, "player");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(hybridNativeConfig, "hybridNativeConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(s8, "progressEvents");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(trackPercentage, "trackPercentage");
        this.a = exoPlayer;
        this.b = interfaceC2206gwGPDjtfZsNJM;
        this.c = s8;
        this.d = new AtomicBoolean(false);
        this.g = -1;
        boolean[] zArr = new boolean[4];
        for (int i = 0; i < 4; i++) {
            zArr[i] = false;
        }
        this.h = zArr;
        this.i = new int[]{trackPercentage.getQ1(), trackPercentage.getQ2(), trackPercentage.getQ3(), trackPercentage.getQ4()};
        this.j = new AbstractC3045qm[]{Wm.a, Hn.a, Qn.a, Xm.a};
        this.k = 200L;
        this.l = AbstractC0218Fe.m17455ixm(j, hybridNativeConfig.getMinProgressInterval());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00aa, code lost:
    
        if (r9.a(r2, r0) == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C6 c6, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3262z6 c3262z6;
        int currentPosition;
        Object objEmit;
        c6.getClass();
        if (abstractC1771ixm instanceof C3262z6) {
            c3262z6 = (C3262z6) abstractC1771ixm;
            int i = c3262z6.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3262z6.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3262z6 = new C3262z6(c6, abstractC1771ixm);
            }
        } else {
            c3262z6 = new C3262z6(c6, abstractC1771ixm);
        }
        Object obj = c3262z6.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3262z6.d;
        if (i2 != 0) {
            if (i2 == 1) {
                currentPosition = c3262z6.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        if (!c6.a.isPlaying()) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        int duration = (int) c6.a.getDuration();
        if (duration <= 0) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        currentPosition = (((int) c6.a.getCurrentPosition()) * 100) / duration;
        if (c6.g == 2 && currentPosition < c6.i[0]) {
            c6.g = -1;
            boolean[] zArr = new boolean[4];
            for (int i3 = 0; i3 < 4; i3++) {
                zArr[i3] = false;
            }
            c6.h = zArr;
        }
        c3262z6.a = currentPosition;
        c3262z6.d = 1;
        if (c6.g >= 0) {
            objEmit = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } else {
            c6.g = 0;
            objEmit = c6.c.emit(new Jn("ExoVideoProgressTracker", duration), c3262z6);
            if (objEmit != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objEmit = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        if (objEmit != objM18390jtfZsNJMlC) {
        }
        return objM18390jtfZsNJMlC;
        c3262z6.d = 2;
    }

    public final void a() {
        if (this.d.getAndSet(false)) {
            P6.a(this.e);
            P6.a(this.f);
            this.e = null;
            this.f = null;
        }
    }

    public static final Object a(C6 c6, B6 b6) {
        Object objEmit;
        if (!c6.a.isPlaying()) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        long duration = c6.a.getDuration();
        if (duration <= 0) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        return (c6.g != 2 && (objEmit = c6.c.emit(new C3108t8(c6.a.getCurrentPosition(), duration), b6)) == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) ? objEmit : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0048 -> B:23:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004e -> B:23:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0064 -> B:23:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x0044
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(int r8, com.dev47apps.obsdroidcam.AbstractC1771ixm r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.inmobi.media.C3210x6
            if (r0 == 0) goto L13
            r0 = r9
            com.inmobi.media.x6 r0 = (com.inmobi.media.C3210x6) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            com.inmobi.media.x6 r0 = new com.inmobi.media.x6
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.d
            java.lang.Object r1 = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()
            int r2 = r0.f
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r8 = r0.c
            int r2 = r0.b
            int r4 = r0.a
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r9)
            r9 = r4
            goto L67
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r9)
            int[] r9 = r7.i
            int r9 = r9.length
            r2 = 0
            r6 = r9
            r9 = r8
            r8 = r6
        L42:
            if (r2 >= r8) goto L69
            int[] r4 = r7.i
            r4 = r4[r2]
            if (r9 < r4) goto L67
            boolean[] r4 = r7.h
            boolean r5 = r4[r2]
            if (r5 != 0) goto L67
            r4[r2] = r3
            com.dev47apps.obsdroidcam.S8 r4 = r7.c
            com.inmobi.media.qm[] r5 = r7.j
            r5 = r5[r2]
            r0.a = r9
            r0.b = r2
            r0.c = r8
            r0.f = r3
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L67
            return r1
        L67:
            int r2 = r2 + r3
            goto L42
        L69:
            com.dev47apps.obsdroidcam.Ho r8 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6.a(int, com.dev47apps.obsdroidcam.ᨻi㦝xᴥmᑫËⴍëὪㅈᵲㅕᖡⶆᑍ㰃㘼㷛ᵾᤒ㭣ᢏ㴸ሐ㐮㙪ᓇ㪼㩠ᛊᐚ㡆ṯῇ):java.lang.Object");
    }
}
