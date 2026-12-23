package com.google.android.gms.ads.internal.util;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbw implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzbz f24488EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f24489hKqkFVOX;

    public zzbw(zzbz zzbzVar, String str) {
        Objects.requireNonNull(zzbzVar);
        this.f24488EcrQTnpuWeUz = zzbzVar;
        this.f24489hKqkFVOX = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        zzbz zzbzVar = this.f24488EcrQTnpuWeUz;
        synchronized (zzbzVar) {
            try {
                Iterator it = zzbzVar.m27182RSAaYb().iterator();
                while (it.hasNext()) {
                    ((zzbx) it.next()).mo27180zyhKqkFVOX(sharedPreferences, this.f24489hKqkFVOX, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
