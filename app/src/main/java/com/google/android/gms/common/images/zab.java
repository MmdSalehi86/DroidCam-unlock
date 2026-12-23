package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.images.ImageManager.ImageReceiver;
import com.google.android.gms.common.internal.Asserts;

/* JADX INFO: loaded from: classes2.dex */
final class zab implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ ImageManager f25656EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zag f25657hKqkFVOX;

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.m28374zyhKqkFVOX("LoadImageRunnable must be executed on the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) this.f25656EcrQTnpuWeUz.f25643oBRSAaY.get(this.f25657hKqkFVOX);
        if (imageReceiver != null) {
            ImageManager imageManager = this.f25656EcrQTnpuWeUz;
            imageManager.f25643oBRSAaY.remove(this.f25657hKqkFVOX);
            imageReceiver.m28360ixm(this.f25657hKqkFVOX);
        }
        zag zagVar = this.f25657hKqkFVOX;
        zad zadVar = zagVar.f25666zyhKqkFVOX;
        Uri uri = zadVar.f25662zyhKqkFVOX;
        if (uri == null) {
            ImageManager imageManager2 = this.f25656EcrQTnpuWeUz;
            zagVar.m28367EcrQTnpuWeUzy(imageManager2.f25640zyhKqkFVOX, imageManager2.f25638RSAaYb, true);
            return;
        }
        Long l = (Long) this.f25656EcrQTnpuWeUz.f25642qkFVOXoBRSAaY.get(uri);
        if (l != null) {
            if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                zag zagVar2 = this.f25657hKqkFVOX;
                ImageManager imageManager3 = this.f25656EcrQTnpuWeUz;
                zagVar2.m28367EcrQTnpuWeUzy(imageManager3.f25640zyhKqkFVOX, imageManager3.f25638RSAaYb, true);
                return;
            } else {
                ImageManager imageManager4 = this.f25656EcrQTnpuWeUz;
                imageManager4.f25642qkFVOXoBRSAaY.remove(zadVar.f25662zyhKqkFVOX);
            }
        }
        this.f25657hKqkFVOX.mo28366zyhKqkFVOX(null, false, true, false);
        ImageManager imageManager5 = this.f25656EcrQTnpuWeUz;
        ImageManager.ImageReceiver imageReceiver2 = (ImageManager.ImageReceiver) imageManager5.f25641jtfZsNJMlC.get(zadVar.f25662zyhKqkFVOX);
        if (imageReceiver2 == null) {
            ImageManager.ImageReceiver imageReceiver3 = this.f25656EcrQTnpuWeUz.new ImageReceiver(zadVar.f25662zyhKqkFVOX);
            ImageManager imageManager6 = this.f25656EcrQTnpuWeUz;
            imageManager6.f25641jtfZsNJMlC.put(zadVar.f25662zyhKqkFVOX, imageReceiver3);
            imageReceiver2 = imageReceiver3;
        }
        imageReceiver2.m28359EcrQTnpuWeUzy(this.f25657hKqkFVOX);
        zag zagVar3 = this.f25657hKqkFVOX;
        if (!(zagVar3 instanceof zaf)) {
            this.f25656EcrQTnpuWeUz.f25643oBRSAaY.put(zagVar3, imageReceiver2);
        }
        synchronized (ImageManager.f25636puWeUzyhK) {
            try {
                if (!ImageManager.f25635lCixm.contains(zadVar.f25662zyhKqkFVOX)) {
                    ImageManager.f25635lCixm.add(zadVar.f25662zyhKqkFVOX);
                    imageReceiver2.m28361oBRSAaY();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
