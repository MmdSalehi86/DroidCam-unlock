package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzhcs extends zzhbn {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public InterfaceFutureC0647g3 f42096lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ScheduledFuture f42097ZsNJMlCixm;

    public zzhcs(InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        interfaceFutureC0647g3.getClass();
        this.f42096lCixm = interfaceFutureC0647g3;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m37832jtfZsNJMlC(InterfaceFutureC0647g3 interfaceFutureC0647g3, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzhcs zzhcsVar = new zzhcs(interfaceFutureC0647g3);
        zzhcq zzhcqVar = new zzhcq(zzhcsVar);
        zzhcsVar.f42097ZsNJMlCixm = scheduledExecutorService.schedule(zzhcqVar, j, timeUnit);
        interfaceFutureC0647g3.mo2251qkFVOXoB(zzhcqVar, zzhbl.INSTANCE);
        return zzhcsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo36786DjtfZs() {
        m37742sNJMlCixm(this.f42096lCixm);
        ScheduledFuture scheduledFuture = this.f42097ZsNJMlCixm;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f42096lCixm = null;
        this.f42097ZsNJMlCixm = null;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final /* synthetic */ ScheduledFuture m37833lCixm() {
        return this.f42097ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m37834zyhKqkFVO() {
        return this.f42096lCixm;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final /* synthetic */ void m37835ZsNJMlCixm(ScheduledFuture scheduledFuture) {
        this.f42097ZsNJMlCixm = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final String mo36789zyhKq() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f42096lCixm;
        ScheduledFuture scheduledFuture = this.f42097ZsNJMlCixm;
        if (interfaceFutureC0647g3 == null) {
            return null;
        }
        String string = interfaceFutureC0647g3.toString();
        StringBuilder sb = new StringBuilder(string.length() + 14);
        sb.append("inputFuture=[");
        sb.append(string);
        sb.append("]");
        String string2 = sb.toString();
        if (scheduledFuture == null) {
            return string2;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return string2;
        }
        StringBuilder sb2 = new StringBuilder(string2.length() + 19 + String.valueOf(delay).length() + 4);
        sb2.append(string2);
        sb2.append(", remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }
}
