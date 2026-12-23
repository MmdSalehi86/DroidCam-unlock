package com.inmobi.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.dev47apps.obsdroidcam.vIEcrQ;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class U1 {
    public final Context a;
    public boolean b;
    public WeakReference c;
    public final AudioAttributes d;
    public AudioFocusRequest e;
    public AudioManager.OnAudioFocusChangeListener f;

    public U1(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        Context applicationContext = context.getApplicationContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(applicationContext, "getApplicationContext(...)");
        this.a = applicationContext;
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(audioAttributesBuild, "build(...)");
        this.d = audioAttributesBuild;
    }

    public final void a() {
        this.b = false;
        try {
            Object systemService = this.a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest audioFocusRequest = this.e;
                    if (audioFocusRequest != null) {
                        audioManager.abandonAudioFocusRequest(audioFocusRequest);
                        return;
                    }
                    return;
                }
                AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f;
                if (onAudioFocusChangeListener != null) {
                    audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final AudioManager.OnAudioFocusChangeListener b() {
        return new AudioManager.OnAudioFocusChangeListener() { // from class: com.dev47apps.obsdroidcam.Gn
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                com.inmobi.media.U1.a(this.f16943zyhKqkFVOX, i);
            }
        };
    }

    public final AudioFocusRequest c() {
        AudioFocusRequest.Builder audioAttributes = vIEcrQ.m22672zyhKqkFVOX(2).setAudioAttributes(this.d);
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f;
        com.dev47apps.obsdroidcam.N.m18273ixm(onAudioFocusChangeListener);
        AudioFocusRequest audioFocusRequestBuild = audioAttributes.setOnAudioFocusChangeListener(onAudioFocusChangeListener, ((ExecutorC2853jc) AbstractC3184w6.e.getValue()).a).build();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(audioFocusRequestBuild, "build(...)");
        return audioFocusRequestBuild;
    }

    public final void d() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.c = null;
        a();
        if (Build.VERSION.SDK_INT >= 26) {
            this.e = null;
        }
        this.f = null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    public final boolean e() {
        int iRequestAudioFocus;
        try {
            Object systemService = this.a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager == null) {
                iRequestAudioFocus = 0;
            } else {
                if (this.f == null) {
                    this.f = b();
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    if (this.e == null) {
                        this.e = c();
                    }
                    AudioFocusRequest audioFocusRequest = this.e;
                    if (audioFocusRequest != null) {
                        iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
                    } else {
                        iRequestAudioFocus = 0;
                    }
                } else {
                    iRequestAudioFocus = audioManager.requestAudioFocus(this.f, 3, 2);
                }
            }
            return iRequestAudioFocus == 1;
        } catch (Throwable unused) {
        }
    }

    public static final void a(U1 u1, int i) {
        T1 t1;
        T1 t2;
        WeakReference weakReference;
        T1 t3;
        if (i == -2) {
            u1.b = true;
            WeakReference weakReference2 = u1.c;
            if (weakReference2 == null || (t1 = (T1) weakReference2.get()) == null) {
                return;
            }
            t1.a();
            return;
        }
        if (i == -1) {
            u1.b = false;
            WeakReference weakReference3 = u1.c;
            if (weakReference3 == null || (t2 = (T1) weakReference3.get()) == null) {
                return;
            }
            t2.a();
            return;
        }
        if (i != 1) {
            return;
        }
        if (u1.b && (weakReference = u1.c) != null && (t3 = (T1) weakReference.get()) != null) {
            t3.b();
        }
        u1.b = false;
    }
}
