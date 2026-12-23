package com.inmobi.media;

import android.view.MotionEvent;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class Bc {
    public final GestureDetectorOnGestureListenerC3222xi a;
    public final String b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public int h;
    public float i;
    public JSONArray j;
    public MotionEvent k;
    public int l;

    public Bc(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "mListener");
        this.a = gestureDetectorOnGestureListenerC3222xi;
        this.b = Bc.class.getSimpleName();
        this.l = Integer.MAX_VALUE;
        this.g = -1;
        this.h = -1;
    }

    public final void a(MotionEvent motionEvent) {
        float y;
        float x;
        float f;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(motionEvent, "event");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.b, "TAG");
            motionEvent.toString();
            this.g = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.j = new JSONArray();
            JSONArray jSONArray = new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(N3.c(motionEvent.getX())), Integer.valueOf(N3.c(motionEvent.getY()))));
            JSONArray jSONArray2 = this.j;
            if (jSONArray2 != null) {
                jSONArray2.put(jSONArray);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.b, "TAG");
            motionEvent.toString();
            this.g = -1;
            JSONArray jSONArray3 = this.j;
            if (jSONArray3 == null || jSONArray3.length() <= 5) {
                return;
            }
            this.a.a(this);
            this.j = new JSONArray();
            return;
        }
        float y2 = 0.0f;
        if (actionMasked == 2) {
            JSONArray jSONArray4 = this.j;
            int i = this.g;
            if (i == -1 || this.h == -1) {
                if (i == -1 || jSONArray4 == null || jSONArray4.length() <= 0 || jSONArray4.length() >= 50) {
                    return;
                }
                try {
                    int iC = N3.c(motionEvent.getX());
                    int iC2 = N3.c(motionEvent.getY());
                    JSONArray jSONArray5 = jSONArray4.getJSONArray(jSONArray4.length() - 1);
                    JSONArray jSONArray6 = new JSONArray((Collection) AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(Integer.valueOf(iC), Integer.valueOf(iC2)));
                    float f2 = jSONArray5.getInt(0) - jSONArray6.getInt(0);
                    float f3 = jSONArray5.getInt(1) - jSONArray6.getInt(1);
                    if (((int) Math.sqrt((f3 * f3) + (f2 * f2))) > 100) {
                        jSONArray4.put(jSONArray6);
                        return;
                    }
                    return;
                } catch (JSONException unused) {
                    return;
                }
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(i);
            int iFindPointerIndex2 = motionEvent.findPointerIndex(this.h);
            if (iFindPointerIndex >= 0) {
                x = motionEvent.getX(iFindPointerIndex);
                y = motionEvent.getY(iFindPointerIndex);
            } else {
                InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                AbstractC2619aa.a(new Q2(new IllegalArgumentException("Index for mPtrID1=" + this.g + " is " + iFindPointerIndex + " | Pointer count=" + motionEvent.getPointerCount())));
                y = 0.0f;
                x = 0.0f;
            }
            if (iFindPointerIndex2 >= 0) {
                float x2 = motionEvent.getX(iFindPointerIndex2);
                y2 = motionEvent.getY(iFindPointerIndex2);
                f = x2;
            } else {
                InterfaceC1049p2 interfaceC1049p3 = AbstractC2619aa.a;
                AbstractC2619aa.a(new Q2(new IllegalArgumentException("Index for mPtrID1=" + this.h + " is " + iFindPointerIndex2 + " | Pointer count=" + motionEvent.getPointerCount())));
                f = 0.0f;
            }
            float degrees = ((float) Math.toDegrees(((float) Math.atan2(this.d - this.f, this.c - this.e)) - ((float) Math.atan2(y2 - y, f - x)))) % 360;
            if (degrees < -180.0f) {
                degrees += 360.0f;
            }
            if (degrees > 180.0f) {
                degrees -= 360.0f;
            }
            this.i = Math.abs(degrees);
            return;
        }
        if (actionMasked == 3) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.b, "TAG");
            motionEvent.toString();
            this.g = -1;
            this.h = -1;
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.b, "TAG");
            motionEvent.toString();
            this.h = -1;
            if (this.i > 30.0f) {
                MotionEvent motionEvent2 = this.k;
                if (motionEvent2 != null) {
                    this.a.b(this, motionEvent2, motionEvent);
                }
                this.i = 0.0f;
            }
            float x3 = motionEvent.getX() - motionEvent.getX(1);
            float y3 = motionEvent.getY() - motionEvent.getY(1);
            if (Math.abs(((int) Math.sqrt((y3 * y3) + (x3 * x3))) - this.l) > 500) {
                MotionEvent motionEvent3 = this.k;
                if (motionEvent3 != null) {
                    this.a.a(this, motionEvent3, motionEvent);
                }
                this.l = Integer.MAX_VALUE;
                return;
            }
            return;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.b, "TAG");
        motionEvent.toString();
        this.h = motionEvent.getPointerId(motionEvent.getActionIndex());
        this.k = MotionEvent.obtain(motionEvent);
        int iFindPointerIndex3 = motionEvent.findPointerIndex(this.g);
        int iFindPointerIndex4 = motionEvent.findPointerIndex(this.h);
        if (iFindPointerIndex3 >= 0) {
            this.e = motionEvent.getX(iFindPointerIndex3);
            this.f = motionEvent.getY(iFindPointerIndex3);
        } else {
            InterfaceC1049p2 interfaceC1049p4 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(new IllegalArgumentException("Index for mPtrID1=" + this.g + " is " + iFindPointerIndex3 + " | Pointer count=" + motionEvent.getPointerCount())));
        }
        if (iFindPointerIndex4 >= 0) {
            this.c = motionEvent.getX(iFindPointerIndex4);
            this.d = motionEvent.getY(iFindPointerIndex4);
        } else {
            InterfaceC1049p2 interfaceC1049p5 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(new IllegalArgumentException("Index for mPtrID2=" + this.h + " is " + iFindPointerIndex4 + " | Pointer count=" + motionEvent.getPointerCount())));
        }
        float f4 = this.e - this.c;
        float f5 = this.f - this.d;
        this.l = (int) Math.sqrt((f5 * f5) + (f4 * f4));
    }
}
