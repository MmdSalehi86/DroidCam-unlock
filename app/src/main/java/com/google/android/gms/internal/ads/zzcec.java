package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcec implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzcef f31433EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f31434hKqkFVOX;

    public zzcec(zzcef zzcefVar, String str) {
        Objects.requireNonNull(zzcefVar);
        this.f31433EcrQTnpuWeUz = zzcefVar;
        this.f31434hKqkFVOX = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        zzcef zzcefVar = this.f31433EcrQTnpuWeUz;
        synchronized (zzcefVar) {
            try {
                Iterator it = zzcefVar.m32225RSAaYb().iterator();
                while (it.hasNext()) {
                    ((zzced) it.next()).mo32223zyhKqkFVOX(sharedPreferences, this.f31434hKqkFVOX, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
