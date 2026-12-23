package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC2974o3 extends Handler {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2974o3(Looper looper) {
        super(looper);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(looper, "looper");
    }

    public final void a(Z2 z2) {
        E3 e3 = E3.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
        String str = z2.b;
        b(z2);
        E3.a(z2, "RETRY_EXHAUSTED");
        AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2922m3(z2, null), 1, null);
        E3.f.remove(z2);
        if (E3.f.isEmpty()) {
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2948n3(this, null), 1, null);
        }
    }

    public final void b(Z2 z2) {
        int iM25165sNJMlCixm = AbstractC2183aYbLdHgw.m25165sNJMlCixm(E3.f, z2);
        if (-1 != iM25165sNJMlCixm) {
            Z2 z3 = (Z2) E3.f.get(iM25165sNJMlCixm == E3.f.size() + (-1) ? 0 : iM25165sNJMlCixm + 1);
            Message messageObtain = Message.obtain();
            messageObtain.what = z3.e ? 3 : 2;
            messageObtain.obj = z3;
            long pingInterval = E3.c().getPingInterval() * 1000;
            if (System.currentTimeMillis() - z3.g < pingInterval) {
                sendMessageDelayed(messageObtain, pingInterval);
            } else {
                sendMessage(messageObtain);
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(message, "msg");
        if (E3.h.get()) {
            try {
                int i = message.what;
                int i2 = 3;
                if (i == 1) {
                    if (E3.e()) {
                        AdConfig.ImaiConfig imaiConfigC = E3.c();
                        C2690d3 c2690d3 = (C2690d3) E3.b.getValue();
                        List list = (List) AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2793h3(c2690d3, imaiConfigC, null), 1, null);
                        E3.f = list;
                        if (list.isEmpty()) {
                            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2819i3(c2690d3, this, imaiConfigC, null), 1, null);
                            return;
                        }
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                        for (Z2 z2 : E3.f) {
                            E3 e3 = E3.a;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                            String str = z2.b;
                        }
                        Z2 z3 = (Z2) E3.f.get(0);
                        Message messageObtain = Message.obtain();
                        if (!z3.e) {
                            i2 = 2;
                        }
                        messageObtain.what = i2;
                        messageObtain.obj = z3;
                        long jCurrentTimeMillis = System.currentTimeMillis() - z3.g;
                        if (jCurrentTimeMillis < imaiConfigC.getPingInterval() * 1000) {
                            sendMessageDelayed(messageObtain, ((long) (imaiConfigC.getPingInterval() * 1000)) - jCurrentTimeMillis);
                            return;
                        } else {
                            sendMessage(messageObtain);
                            return;
                        }
                    }
                    return;
                }
                if (i == 2) {
                    if (AbstractC2753ff.a() != null) {
                        E3.g.set(false);
                        E3.g();
                        return;
                    }
                    Object obj = message.obj;
                    AdConfig.ImaiConfig imaiConfigC2 = E3.c();
                    if (!(obj instanceof Z2)) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                        return;
                    }
                    if (((Z2) obj).f != 0) {
                        if (System.currentTimeMillis() - ((Z2) obj).h <= imaiConfigC2.getPingCacheExpiry() * ((long) 1000)) {
                            if ((imaiConfigC2.getMaxRetries() - ((Z2) obj).f) + 1 == 0) {
                                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                            } else {
                                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                            }
                            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2844j3((Z2) obj, this, null), 1, null);
                            return;
                        }
                    }
                    a((Z2) obj);
                    return;
                }
                if (i != 3) {
                    if (i != 4) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                        com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        return;
                    }
                    Object obj2 = message.obj;
                    com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj2, "null cannot be cast to non-null type com.inmobi.ads.core.Click");
                    Z2 z4 = (Z2) obj2;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                    String str2 = z4.b;
                    LinkedHashMap linkedHashMap = E3.j;
                    C2609a0 c2609a0 = (C2609a0) linkedHashMap.get(Integer.valueOf(z4.a));
                    if (c2609a0 != null) {
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z4, "click");
                        c2609a0.a.a(c2609a0.b);
                    }
                    linkedHashMap.remove(Integer.valueOf(z4.a));
                    AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2896l3(z4, this, null), 1, null);
                    return;
                }
                if (AbstractC2753ff.a() != null) {
                    E3.g.set(false);
                    E3.g();
                    return;
                }
                Object obj3 = message.obj;
                AdConfig.ImaiConfig imaiConfigC3 = E3.c();
                if (!(obj3 instanceof Z2)) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                    return;
                }
                if (((Z2) obj3).f != 0) {
                    if (System.currentTimeMillis() - ((Z2) obj3).h <= imaiConfigC3.getPingCacheExpiry() * ((long) 1000)) {
                        if ((imaiConfigC3.getMaxRetries() - ((Z2) obj3).f) + 1 == 0) {
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                        } else {
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                        }
                        new C3026q3(new C2870k3(this)).a((Z2) obj3);
                        com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        return;
                    }
                }
                a((Z2) obj3);
            } catch (Exception e) {
                E3 e4 = E3.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
                e.getMessage();
            }
        }
    }
}
