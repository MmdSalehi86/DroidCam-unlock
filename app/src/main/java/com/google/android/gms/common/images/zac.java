package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Asserts;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
final class zac implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final CountDownLatch f25658VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ ImageManager f25659RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Bitmap f25660EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Uri f25661hKqkFVOX;

    public zac(ImageManager imageManager, Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
        this.f25659RSAaY = imageManager;
        this.f25661hKqkFVOX = uri;
        this.f25660EcrQTnpuWeUz = bitmap;
        this.f25658VOXoBRSAa = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Asserts.m28374zyhKqkFVOX("OnBitmapLoadedRunnable must be executed in the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) this.f25659RSAaY.f25641jtfZsNJMlC.remove(this.f25661hKqkFVOX);
        if (imageReceiver != null) {
            ArrayList arrayList = imageReceiver.f25645EcrQTnpuWeUz;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zag zagVar = (zag) arrayList.get(i);
                Bitmap bitmap = this.f25660EcrQTnpuWeUz;
                if (bitmap != null) {
                    zagVar.m28368ixm(this.f25659RSAaY.f25640zyhKqkFVOX, bitmap, false);
                } else {
                    this.f25659RSAaY.f25642qkFVOXoBRSAaY.put(this.f25661hKqkFVOX, Long.valueOf(SystemClock.elapsedRealtime()));
                    ImageManager imageManager = this.f25659RSAaY;
                    zagVar.m28367EcrQTnpuWeUzy(imageManager.f25640zyhKqkFVOX, imageManager.f25638RSAaYb, false);
                }
                if (!(zagVar instanceof zaf)) {
                    this.f25659RSAaY.f25643oBRSAaY.remove(zagVar);
                }
            }
        }
        this.f25658VOXoBRSAa.countDown();
        synchronized (ImageManager.f25636puWeUzyhK) {
            ImageManager.f25635lCixm.remove(this.f25661hKqkFVOX);
        }
    }
}
