package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzl extends com.google.android.gms.ads.internal.util.zzb {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzm f24284ixm;

    public /* synthetic */ zzl(zzm zzmVar, byte[] bArr) {
        Objects.requireNonNull(zzmVar);
        this.f24284ixm = zzmVar;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo26929zyhKqkFVOX() {
        final BitmapDrawable bitmapDrawable;
        zzm zzmVar = this.f24284ixm;
        Bitmap bitmapM27162zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27411LdHgwGPDjtfZsNJM().m27162zyhKqkFVOX(Integer.valueOf(zzmVar.f24301EcrQTnpuWeUz.f24245YbLdHgw.f24624jtfZsNJMlC));
        if (bitmapM27162zyhKqkFVOX != null) {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            com.google.android.gms.ads.internal.zzl zzlVar = zzmVar.f24301EcrQTnpuWeUz.f24245YbLdHgw;
            boolean z = zzlVar.f24619RSAaY;
            float f = zzlVar.f24623LdHgwGPDjtfZsNJM;
            Activity activity = zzmVar.f24307hKqkFVOX;
            if (!z || f <= 0.0f || f > 25.0f) {
                bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmapM27162zyhKqkFVOX);
            } else {
                try {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapM27162zyhKqkFVOX, bitmapM27162zyhKqkFVOX.getWidth(), bitmapM27162zyhKqkFVOX.getHeight(), false);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
                    RenderScript renderScriptCreate = RenderScript.create(activity);
                    ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                    Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
                    Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                    scriptIntrinsicBlurCreate.setRadius(f);
                    scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                    scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
                    allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
                    bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmapCreateBitmap);
                } catch (RuntimeException unused) {
                    bitmapDrawable = new BitmapDrawable(activity.getResources(), bitmapM27162zyhKqkFVOX);
                }
            }
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzk
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f24283hKqkFVOX.f24284ixm.f24307hKqkFVOX.getWindow().setBackgroundDrawable(bitmapDrawable);
                }
            });
        }
    }
}
