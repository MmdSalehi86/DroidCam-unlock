package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.inmobi.media.g4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2768g4 {
    public static final C3027q4 a = new C3027q4(new C3078s4(), new C3052r4(L9.c));

    public static void a(String str, A4 a4) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(a4, "listener");
        C3027q4 c3027q4 = a;
        c3027q4.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(a4, "listener");
        LinkedHashMap linkedHashMap = c3027q4.a.c;
        Object concurrentLinkedQueue = linkedHashMap.get(str);
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            linkedHashMap.put(str, concurrentLinkedQueue);
        }
        ((ConcurrentLinkedQueue) concurrentLinkedQueue).add(new WeakReference(a4));
    }
}
