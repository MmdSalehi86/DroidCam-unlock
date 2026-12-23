package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Po {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static final String a(C3203x c3203x, double d) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        LinkedHashMap linkedHashMap = a;
        Integer numValueOf = Integer.valueOf(System.identityHashCode(c3203x));
        Object atomicBoolean = linkedHashMap.get(numValueOf);
        if (atomicBoolean == null) {
            atomicBoolean = new AtomicBoolean(false);
            linkedHashMap.put(numValueOf, atomicBoolean);
        }
        if (!((AtomicBoolean) atomicBoolean).compareAndSet(false, true)) {
            C3239y9 c3239y9 = c3203x.a.c;
            if (c3239y9 == null) {
                return "win/loss notification already triggered";
            }
            c3239y9.b("NativeWinLossBeacon", "Win/Loss notification already triggered");
            return "win/loss notification already triggered";
        }
        try {
            ArrayList arrayListA = H4.a(c3203x.b, "win_beacon");
            if (arrayListA.isEmpty()) {
                C3239y9 c3239y10 = c3203x.a.c;
                if (c3239y10 == null) {
                    return "no win/loss notification url";
                }
                c3239y10.b("NativeWinLossBeacon", "Win beacon URLs not found or empty");
                return "no win/loss notification url";
            }
            int size = arrayListA.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListA.get(i);
                i++;
                String strA = P3.a((String) obj, com.dev47apps.obsdroidcam.V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("${AUCTION_MIN_TO_WIN}", String.valueOf(d)), AbstractC1393wn.m21734zyhKqkFVOX(MQgzfL.kIIqWuwumnWrru, String.valueOf(d))));
                E3 e3 = E3.a;
                C3239y9 c3239y11 = c3203x.a.c;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "url");
                E3.a(strA, true, c3239y11);
            }
            if (d > 0.0d) {
                return null;
            }
            C3239y9 c3239y12 = c3203x.a.c;
            if (c3239y12 == null) {
                return "notification triggering with invalid params";
            }
            c3239y12.b("NativeWinLossBeacon", "Win notification triggered with invalid minBidToWin: " + d);
            return "notification triggering with invalid params";
        } catch (Exception e) {
            C3239y9 c3239y13 = c3203x.a.c;
            if (c3239y13 == null) {
                return "win notification failed internally";
            }
            c3239y13.a("NativeWinLossBeacon", "Exception in notifyWin", e);
            return "win notification failed internally";
        }
    }

    public static final String a(C3203x c3203x, int i, double d) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        LinkedHashMap linkedHashMap = a;
        Integer numValueOf = Integer.valueOf(System.identityHashCode(c3203x));
        Object atomicBoolean = linkedHashMap.get(numValueOf);
        if (atomicBoolean == null) {
            atomicBoolean = new AtomicBoolean(false);
            linkedHashMap.put(numValueOf, atomicBoolean);
        }
        if (((AtomicBoolean) atomicBoolean).compareAndSet(false, true)) {
            try {
                ArrayList arrayListA = H4.a(c3203x.b, "loss_beacon");
                if (arrayListA.isEmpty()) {
                    C3239y9 c3239y9 = c3203x.a.c;
                    if (c3239y9 != null) {
                        c3239y9.b("NativeWinLossBeacon", "Loss beacon URLs not found or empty");
                        return "no win/loss notification url";
                    }
                    return "no win/loss notification url";
                }
                int size = arrayListA.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListA.get(i2);
                    i2++;
                    String strA = P3.a((String) obj, com.dev47apps.obsdroidcam.V4.m19181puWeUzyhK(AbstractC1393wn.m21734zyhKqkFVOX("${AUCTION_LOSS}", String.valueOf(i)), AbstractC1393wn.m21734zyhKqkFVOX("${AUCTION_PRICE}", String.valueOf(d))));
                    E3 e3 = E3.a;
                    C3239y9 c3239y10 = c3203x.a.c;
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "url");
                    E3.a(strA, true, c3239y10);
                }
                if (i > 0 && d > 0.0d) {
                    return null;
                }
                C3239y9 c3239y11 = c3203x.a.c;
                if (c3239y11 != null) {
                    c3239y11.b("NativeWinLossBeacon", "Loss notification triggered with invalid params - lossReason: " + i + ", auctionPrice: " + d);
                    return "notification triggering with invalid params";
                }
                return "notification triggering with invalid params";
            } catch (Exception e) {
                C3239y9 c3239y12 = c3203x.a.c;
                if (c3239y12 != null) {
                    c3239y12.a("NativeWinLossBeacon", "Exception in notifyLoss", e);
                    return "loss notification failed internally";
                }
                return "loss notification failed internally";
            }
        }
        C3239y9 c3239y13 = c3203x.a.c;
        if (c3239y13 != null) {
            c3239y13.b("NativeWinLossBeacon", "Win/Loss notification already triggered");
            return "win/loss notification already triggered";
        }
        return "win/loss notification already triggered";
    }
}
