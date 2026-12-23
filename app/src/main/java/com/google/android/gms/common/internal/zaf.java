package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* JADX INFO: loaded from: classes2.dex */
final class zaf extends zag {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ LifecycleFragment f25804EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Intent f25805hKqkFVOX;

    public zaf(Intent intent, LifecycleFragment lifecycleFragment, int i) {
        this.f25805hKqkFVOX = intent;
        this.f25804EcrQTnpuWeUz = lifecycleFragment;
    }

    @Override // com.google.android.gms.common.internal.zag
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo28598zyhKqkFVOX() {
        Intent intent = this.f25805hKqkFVOX;
        if (intent != null) {
            this.f25804EcrQTnpuWeUz.startActivityForResult(intent, 2);
        }
    }
}
