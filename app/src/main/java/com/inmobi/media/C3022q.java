package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.C3022q;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.inmobi.media.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3022q {
    public static AudioManager b;
    public static C2866k c;
    public static InterfaceC0912m0 f;
    public static InterfaceC1907DjtfZs i;
    public static final C3022q a = new C3022q();
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final AtomicReference e = new AtomicReference(null);
    public static final InterfaceC2206gwGPDjtfZsNJM g = L9.d;
    public static final CopyOnWriteArraySet h = new CopyOnWriteArraySet();

    public static final com.dev47apps.obsdroidcam.Ho a(long j, N2 n2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n2, "it");
        int i2 = n2.a;
        if (i2 != 101) {
            if (i2 == 102) {
                InterfaceC0912m0 interfaceC0912m0 = f;
                if (interfaceC0912m0 != null) {
                    InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m0, null, 1, null);
                }
                f = null;
            }
        } else if (f == null && d.get()) {
            f = N3.a(g, 0L, j, new C2970o(null));
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:2:0x0000, B:4:0x000d, B:6:0x0011, B:14:0x0023, B:9:0x0018, B:11:0x001c), top: B:21:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[RETURN] */
    public static boolean b() {
        try {
            F5.a.getClass();
            if (F5.y()) {
                AudioManager audioManager = b;
                if (audioManager == null || !audioManager.isStreamMute(3)) {
                    if (AbstractC2757fj.f) {
                        return false;
                    }
                }
            } else {
                AudioManager audioManager2 = b;
                if (audioManager2 == null || audioManager2.getStreamVolume(3) != 0) {
                    if (AbstractC2757fj.f) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return AbstractC2757fj.f;
        }
    }

    public static void a(final long j) {
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.YA
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C3022q.a(j, (com.inmobi.media.N2) obj);
            }
        };
        i = interfaceC1907DjtfZs;
        ((Kc) AbstractC2757fj.e.getValue()).a(new int[]{102, 101}, interfaceC1907DjtfZs);
    }

    public static void a(final InterfaceC3213x9 interfaceC3213x9) {
        final Context context = AbstractC2757fj.a;
        if (context == null) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("AdAudioTracker", "Context is null. Cannot start audio volume tracking");
            }
            a((Float) null);
            return;
        }
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        final long muteChangeInterval = ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getMraid3().getMuteChangeInterval();
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(P3.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.cB
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C3022q.a(interfaceC3213x9, context, muteChangeInterval);
            }
        }));
        if (thM17583oBRSAaY != null) {
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("AdAudioTracker", "Error starting audio volume tracking - " + thM17583oBRSAaY.getMessage());
            }
            a((Float) null);
        }
    }

    public static final Object a(InterfaceC3213x9 interfaceC3213x9, Context context, long j) {
        if (d.compareAndSet(false, true)) {
            return AbstractC1972bLdHgwGPDjt.m24308RSAaYb(g, null, null, new C2996p(interfaceC3213x9, context, j, null), 3, null);
        }
        if (interfaceC3213x9 == null) {
            return null;
        }
        ((C3239y9) interfaceC3213x9).c("AdAudioTracker", "Audio volume tracking is already started");
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static void a(final Context context, InterfaceC3213x9 interfaceC3213x9) {
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(P3.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.eB
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C3022q.a(context);
            }
        }));
        if (thM17583oBRSAaY == null || interfaceC3213x9 == null) {
            return;
        }
        ((C3239y9) interfaceC3213x9).b("AdAudioTracker", "Error cleaning up audio volume tracker - " + thM17583oBRSAaY.getMessage());
    }

    public static final com.dev47apps.obsdroidcam.Ho a(final Context context) {
        final C2866k c2866k = c;
        if (c2866k != null) {
            P3.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.aB
                @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                public final Object invoke() {
                    return C3022q.a(context, c2866k);
                }
            });
            c = null;
        }
        InterfaceC0912m0 interfaceC0912m0 = f;
        if (interfaceC0912m0 != null) {
            InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m0, null, 1, null);
        }
        InterfaceC1907DjtfZs interfaceC1907DjtfZs = i;
        if (interfaceC1907DjtfZs != null) {
            ((Kc) AbstractC2757fj.e.getValue()).a(interfaceC1907DjtfZs);
        }
        i = null;
        f = null;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Context context, C2866k c2866k) {
        context.unregisterReceiver(c2866k);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final synchronized float a() {
        try {
            boolean zB = b();
            AudioManager audioManager = b;
            int streamVolume = audioManager != null ? audioManager.getStreamVolume(3) : 0;
            AudioManager audioManager2 = b;
            int streamMaxVolume = audioManager2 != null ? audioManager2.getStreamMaxVolume(3) : 0;
            if (zB) {
                return 0.0f;
            }
            if (streamVolume < 0) {
                return 0.0f;
            }
            if (streamVolume > streamMaxVolume) {
                return 1.0f;
            }
            if (streamMaxVolume == 0) {
                return 0.0f;
            }
            return streamVolume / streamMaxVolume;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static void a(Float f2) {
        if (com.dev47apps.obsdroidcam.N.m18275zyhKqkFVOX((Float) e.getAndSet(f2), f2)) {
            return;
        }
        Iterator it = h.iterator();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC2840j interfaceC2840j = (InterfaceC2840j) ((WeakReference) it.next()).get();
            if (interfaceC2840j != null) {
                ((C2782gi) interfaceC2840j).a(f2 != null ? Float.valueOf(N3.a(f2.floatValue() * 100.0f)) : null);
            }
        }
    }
}
