package com.inmobi.media;

import android.media.MediaPlayer;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;
import com.dev47apps.obsdroidcam.AbstractC1987vIEcrQTnp;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.C2502rQTnpuWeU;
import com.inmobi.media.AbstractC2916ln;
import java.io.IOException;

/* JADX INFO: renamed from: com.inmobi.media.ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2916ln {
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:15:0x0043->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0084 -> B:25:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(android.media.MediaPlayer r7, java.util.ArrayList r8, com.inmobi.media.C3239y9 r9, com.dev47apps.obsdroidcam.AbstractC1771ixm r10) {
        /*
            boolean r0 = r10 instanceof com.inmobi.media.C2735en
            if (r0 == 0) goto L13
            r0 = r10
            com.inmobi.media.en r0 = (com.inmobi.media.C2735en) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            com.inmobi.media.en r0 = new com.inmobi.media.en
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.e
            java.lang.Object r1 = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()
            int r2 = r0.f
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.String r7 = r0.d
            java.util.Iterator r8 = r0.c
            com.inmobi.media.x9 r9 = r0.b
            android.media.MediaPlayer r2 = r0.a
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r10)
            goto L88
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            com.dev47apps.obsdroidcam.AbstractC0235Hf.m17632EcrQTnpuWeUzy(r10)
            a(r7, r9)
            java.util.Iterator r8 = r8.iterator()
        L43:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L98
            java.lang.Object r10 = r8.next()
            java.lang.String r10 = (java.lang.String) r10
            boolean r2 = android.webkit.URLUtil.isNetworkUrl(r10)
            if (r2 == 0) goto L43
            if (r9 == 0) goto L70
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Video Loading for URL: "
            r2.append(r4)
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            r4 = r9
            com.inmobi.media.y9 r4 = (com.inmobi.media.C3239y9) r4
            java.lang.String r5 = "VideoLoaderHelper"
            r4.a(r5, r2)
        L70:
            r7.reset()
            r0.a = r7
            r0.b = r9
            r0.c = r8
            r0.d = r10
            r0.f = r3
            java.lang.Object r2 = a(r7, r10, r9, r0)
            if (r2 != r1) goto L84
            return r1
        L84:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L88:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L96
            com.inmobi.media.cn r8 = new com.inmobi.media.cn
            r8.<init>(r7)
            return r8
        L96:
            r7 = r2
            goto L43
        L98:
            com.inmobi.media.Ym r7 = com.inmobi.media.Ym.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC2916ln.a(android.media.MediaPlayer, java.util.ArrayList, com.inmobi.media.y9, com.dev47apps.obsdroidcam.ᨻi㦝xᴥmᑫËⴍëὪㅈᵲㅕᖡⶆᑍ㰃㘼㷛ᵾᤒ㭣ᢏ㴸ሐ㐮㙪ᓇ㪼㩠ᛊᐚ㡆ṯῇ):java.lang.Object");
    }

    public static final void a(MediaPlayer mediaPlayer, final C3239y9 c3239y9) {
        mediaPlayer.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: com.dev47apps.obsdroidcam.By
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer2, int i) {
                AbstractC2916ln.a(c3239y9, mediaPlayer2, i);
            }
        });
    }

    public static final void a(InterfaceC3213x9 interfaceC3213x9, MediaPlayer mediaPlayer, int i) {
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("VideoLoaderHelper", "Buffering Percentage: " + i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:56:0x0140 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:63:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0167  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0141 -> B:58:0x0146). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(androidx.media3.exoplayer.ExoPlayer r14, java.util.ArrayList r15, com.inmobi.media.InterfaceC3213x9 r16, com.inmobi.media.P2 r17, boolean r18, com.dev47apps.obsdroidcam.AbstractC1771ixm r19) {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC2916ln.a(androidx.media3.exoplayer.ExoPlayer, java.util.ArrayList, com.inmobi.media.x9, com.inmobi.media.P2, boolean, com.dev47apps.obsdroidcam.ᨻi㦝xᴥmᑫËⴍëὪㅈᵲㅕᖡⶆᑍ㰃㘼㷛ᵾᤒ㭣ᢏ㴸ሐ㐮㙪ᓇ㪼㩠ᛊᐚ㡆ṯῇ):java.lang.Object");
    }

    public static final Object a(MediaPlayer mediaPlayer, String str, InterfaceC3213x9 interfaceC3213x9, C2735en c2735en) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(com.dev47apps.obsdroidcam.O.m18337ixm(c2735en), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        c2502rQTnpuWeU.mo19477lCixm(new C2787gn(mediaPlayer));
        try {
            mediaPlayer.setOnPreparedListener(new C2813hn(interfaceC3213x9, str, c2502rQTnpuWeU));
            mediaPlayer.setOnErrorListener(new C2838in(interfaceC3213x9, str, c2502rQTnpuWeU));
            mediaPlayer.setDataSource(str);
            mediaPlayer.prepareAsync();
        } catch (IOException e) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("VideoLoaderHelper", "Video Load Exception: " + e.getMessage());
            }
            X4.a(c2502rQTnpuWeU, AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(false));
        } catch (IllegalStateException e2) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("VideoLoaderHelper", "Video Load Exception: " + e2.getMessage());
            }
            X4.a(c2502rQTnpuWeU, AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(false));
        }
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(c2735en);
        }
        return objM25889VOXoBRSAa;
    }

    public static final Object a(ExoPlayer exoPlayer, String str, InterfaceC3213x9 interfaceC3213x9, P2 p2, boolean z, C2761fn c2761fn) {
        C2502rQTnpuWeU c2502rQTnpuWeU = new C2502rQTnpuWeU(com.dev47apps.obsdroidcam.O.m18337ixm(c2761fn), 1);
        c2502rQTnpuWeU.m25895ZsNJMlCixm();
        C2890kn c2890kn = new C2890kn(c2502rQTnpuWeU, p2, str, interfaceC3213x9, exoPlayer);
        c2502rQTnpuWeU.mo19477lCixm(new C2864jn(exoPlayer, c2890kn));
        if (interfaceC3213x9 != null) {
            try {
                ((C3239y9) interfaceC3213x9).a("VideoLoaderHelper", "Trying URL with cache " + z + ": " + str);
            } catch (Exception e) {
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).b("VideoLoaderHelper", "Exception during media source preparation for URL (" + str + "): " + e.getMessage());
                }
                exoPlayer.mo7667zyhKqkFVO(c2890kn);
                if (c2502rQTnpuWeU.m25894eUzyhK()) {
                    X4.a(c2502rQTnpuWeU, new C2875k8(Zm.UNKNOWN));
                }
                exoPlayer.stop();
                exoPlayer.mo7331DjtfZs();
            }
        }
        MediaSource mediaSourceA = p2.a(str, z);
        exoPlayer.mo7670Cixm(c2890kn);
        exoPlayer.mo8981EcrQTnpuWeUz(mediaSourceA);
        exoPlayer.mo7674oBRSAaY();
        Object objM25889VOXoBRSAa = c2502rQTnpuWeU.m25889VOXoBRSAa();
        if (objM25889VOXoBRSAa == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
            AbstractC1987vIEcrQTnp.m24393ixm(c2761fn);
        }
        return objM25889VOXoBRSAa;
    }
}
