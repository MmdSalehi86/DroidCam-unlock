package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzav implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Context f24435hKqkFVOX;

    public zzav(zzaw zzawVar, Context context) {
        this.f24435hKqkFVOX = context;
        Objects.requireNonNull(zzawVar);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        zzs.m27296EcrQTnpuWeUz(this.f24435hKqkFVOX, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
    }
}
