package com.google.android.gms.ads.internal.util;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzaw implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ boolean f24436VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ boolean f24437RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f24438EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Context f24439hKqkFVOX;

    public zzaw(zzax zzaxVar, Context context, String str, boolean z, boolean z2) {
        this.f24439hKqkFVOX = context;
        this.f24438EcrQTnpuWeUz = str;
        this.f24436VOXoBRSAa = z;
        this.f24437RSAaY = z2;
        Objects.requireNonNull(zzaxVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        Context context = this.f24439hKqkFVOX;
        AlertDialog.Builder builderM27305zyhKq = zzs.m27305zyhKq(context);
        builderM27305zyhKq.setMessage(this.f24438EcrQTnpuWeUz);
        if (this.f24436VOXoBRSAa) {
            builderM27305zyhKq.setTitle("Error");
        } else {
            builderM27305zyhKq.setTitle("Info");
        }
        if (this.f24437RSAaY) {
            builderM27305zyhKq.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
        } else {
            builderM27305zyhKq.setPositiveButton("Learn More", new zzav(this, context));
            builderM27305zyhKq.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
        }
        builderM27305zyhKq.create().show();
    }
}
