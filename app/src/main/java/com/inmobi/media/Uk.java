package com.inmobi.media;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes3.dex */
public final class Uk {
    public final GestureDetectorOnGestureListenerC3222xi a;

    public Uk(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "mListener");
        this.a = gestureDetectorOnGestureListenerC3222xi;
    }

    public final void a(MotionEvent motionEvent) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "event");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a.a(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.a.b(motionEvent.getX(), motionEvent.getY());
        }
    }
}
