package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import androidx.p000activity.result.ActivityResultLauncher;
import androidx.p000activity.result.IntentSenderRequest;

/* JADX INFO: loaded from: classes2.dex */
final class zac implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ ActivityResultLauncher f26068VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ GoogleApiAvailability f26069RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ int f26070EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Activity f26071hKqkFVOX;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        PendingIntent pendingIntentMo27847oBRSAaY = this.f26069RSAaY.mo27847oBRSAaY(this.f26071hKqkFVOX, this.f26070EcrQTnpuWeUz, 0);
        if (pendingIntentMo27847oBRSAaY == null) {
            return;
        }
        this.f26068VOXoBRSAa.m128zyhKqkFVOX(new IntentSenderRequest.Builder(pendingIntentMo27847oBRSAaY.getIntentSender()).m148zyhKqkFVOX());
    }
}
