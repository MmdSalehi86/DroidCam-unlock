package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzdd extends zzcp {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public zzcy f47035lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ScheduledFuture f47036ZsNJMlCixm;

    public zzdd(zzcy zzcyVar) {
        this.f47035lCixm = zzcyVar;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static zzcy m44052EcrQTnpuWeUz(zzcy zzcyVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzdd zzddVar = new zzdd(zzcyVar);
        zzda zzdaVar = new zzda(zzddVar);
        zzddVar.f47036ZsNJMlCixm = scheduledExecutorService.schedule(zzdaVar, 28500L, timeUnit);
        zzcyVar.mo44017EcrQTnpuWeU(zzdaVar, zzco.INSTANCE);
        return zzddVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzci
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final String mo44016DjtfZs() {
        zzcy zzcyVar = this.f47035lCixm;
        ScheduledFuture scheduledFuture = this.f47036ZsNJMlCixm;
        if (zzcyVar == null) {
            return null;
        }
        String str = "inputFuture=[" + zzcyVar.toString() + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.zzci
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo44019RSAaYbLdHgwGP() {
        zzcy zzcyVar = this.f47035lCixm;
        if ((this.f47010hKqkFVOX instanceof zzci.zza) & (zzcyVar != null)) {
            Object obj = this.f47010hKqkFVOX;
            zzcyVar.cancel((obj instanceof zzci.zza) && ((zzci.zza) obj).f46995zyhKqkFVOX);
        }
        ScheduledFuture scheduledFuture = this.f47036ZsNJMlCixm;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f47035lCixm = null;
        this.f47036ZsNJMlCixm = null;
    }
}
