package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.Intent;
import com.inmobi.media.C2835ik;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.vx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1358vx implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ Context f20199EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Intent f20200hKqkFVOX;

    public /* synthetic */ RunnableC1358vx(Intent intent, Context context) {
        this.f20200hKqkFVOX = intent;
        this.f20199EcrQTnpuWeUz = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2835ik.a(this.f20200hKqkFVOX, this.f20199EcrQTnpuWeUz);
    }
}
