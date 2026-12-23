package com.google.android.gms.internal.ads;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzciy implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ long f31807VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzcja f31808RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f31809EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f31810hKqkFVOX;

    public zzciy(zzcja zzcjaVar, String str, String str2, long j) {
        this.f31810hKqkFVOX = str;
        this.f31809EcrQTnpuWeUz = str2;
        this.f31807VOXoBRSAa = j;
        Objects.requireNonNull(zzcjaVar);
        this.f31808RSAaY = zzcjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        map.put("event", "precacheComplete");
        map.put(SqRlGGiSd.WJpzPZMIkPpPGxT, this.f31810hKqkFVOX);
        map.put("cachedSrc", this.f31809EcrQTnpuWeUz);
        map.put("totalDuration", Long.toString(this.f31807VOXoBRSAa));
        this.f31808RSAaY.m32568sNJMlCixm("onPrecacheEvent", map);
    }
}
