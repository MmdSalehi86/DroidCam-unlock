package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Jc {
    public final GestureDetectorOnGestureListenerC3222xi a;
    public final InterfaceC3213x9 b;
    public C3138uc c;
    public C2957nc d;
    public C2957nc e;
    public C2957nc f;

    public Jc(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, InterfaceC3213x9 interfaceC3213x9) {
        this.a = gestureDetectorOnGestureListenerC3222xi;
        this.b = interfaceC3213x9;
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    public static boolean b() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return false;
        }
        AudioManager audioManager = null;
        try {
            Object systemService = context.getSystemService("audio");
            if (!(systemService instanceof AudioManager)) {
                systemService = null;
            }
            audioManager = (AudioManager) systemService;
        } catch (Throwable unused) {
        }
        return audioManager != null && audioManager.isWiredHeadsetOn();
    }

    public final void a(Activity activity, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("MraidMediaProcessor", "doPlayMedia");
        }
        C3138uc c3138uc = new C3138uc(activity, this.b);
        this.c = c3138uc;
        c3138uc.setPlaybackData(str);
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        C3138uc c3138uc2 = this.c;
        if (c3138uc2 != null) {
            c3138uc2.setLayoutParams(layoutParams);
        }
        C3164vc c3164vc = new C3164vc(activity);
        c3164vc.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.g0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.inmobi.media.Jc.a(view, motionEvent);
            }
        });
        c3164vc.setBackgroundColor(-16777216);
        c3164vc.addView(this.c);
        InterfaceC3213x9 interfaceC3213x10 = this.b;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a("MraidMediaProcessor", "adding media view on top");
        }
        viewGroup.addView(c3164vc, new ViewGroup.LayoutParams(-1, -1));
        C3138uc c3138uc3 = this.c;
        if (c3138uc3 != null) {
            c3138uc3.setViewContainer(c3164vc);
        }
        C3138uc c3138uc4 = this.c;
        if (c3138uc4 != null) {
            c3138uc4.requestFocus();
        }
        C3138uc c3138uc5 = this.c;
        if (c3138uc5 != null) {
            c3138uc5.setOnKeyListener(new View.OnKeyListener() { // from class: com.dev47apps.obsdroidcam.h0
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                    return com.inmobi.media.Jc.a(this.f19101hKqkFVOX, view, i, keyEvent);
                }
            });
        }
        C3138uc c3138uc6 = this.c;
        if (c3138uc6 != null) {
            c3138uc6.setListener(new Ic(this));
        }
        C3138uc c3138uc7 = this.c;
        if (c3138uc7 != null) {
            c3138uc7.a();
        }
    }

    public final void b(String str, boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("MraidMediaProcessor", "fireHeadphonePluggedEvent");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.a(str, "fireHeadphonePluggedEvent(" + z + ");");
        }
    }

    public static final boolean a(Jc jc, View view, int i, KeyEvent keyEvent) {
        if (4 != i || keyEvent.getAction() != 0) {
            return false;
        }
        C3138uc c3138uc = jc.c;
        if (c3138uc == null) {
            return true;
        }
        c3138uc.b();
        return true;
    }

    public final int a() {
        AdConfig.RenderingConfig renderingConfig;
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("MraidMediaProcessor", "deviceVolume");
        }
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return -1;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (((gestureDetectorOnGestureListenerC3222xi == null || (renderingConfig = gestureDetectorOnGestureListenerC3222xi.getRenderingConfig()) == null) ? false : renderingConfig.getEnablePubMuteControl()) && AbstractC2757fj.f) {
            return 0;
        }
        AudioManager audioManager = null;
        try {
            Object systemService = context.getSystemService("audio");
            if (!(systemService instanceof AudioManager)) {
                systemService = null;
            }
            audioManager = (AudioManager) systemService;
        } catch (Throwable unused) {
        }
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return -1;
    }

    public final void a(String str, boolean z) {
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("MraidMediaProcessor", "fireDeviceMuteChangeEvent");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.a(str, "fireDeviceMuteChangeEvent(" + z + ");");
        }
    }

    public final void a(String str, int i) {
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("MraidMediaProcessor", "fireDeviceVolumeChangeEvent");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.a(str, "fireDeviceVolumeChangeEvent(" + i + ");");
        }
    }
}
