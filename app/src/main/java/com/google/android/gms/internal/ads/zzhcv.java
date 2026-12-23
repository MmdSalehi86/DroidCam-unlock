package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes2.dex */
final class zzhcv extends zzhbn implements RunnableFuture {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public volatile zzhcd f42102lCixm;

    public zzhcv(zzhbd zzhbdVar) {
        this.f42102lCixm = new zzhct(this, zzhbdVar);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static zzhcv m37836jtfZsNJMlC(Runnable runnable, Object obj) {
        return new zzhcv(Executors.callable(runnable, obj));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zzhcd zzhcdVar = this.f42102lCixm;
        if (zzhcdVar != null) {
            zzhcdVar.run();
        }
        this.f42102lCixm = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo36786DjtfZs() {
        zzhcd zzhcdVar;
        if (m37741lCixm() && (zzhcdVar = this.f42102lCixm) != null) {
            zzhcdVar.m37817qkFVOXoBRSAaY();
        }
        this.f42102lCixm = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final String mo36789zyhKq() {
        zzhcd zzhcdVar = this.f42102lCixm;
        if (zzhcdVar == null) {
            return super.mo36789zyhKq();
        }
        String string = zzhcdVar.toString();
        StringBuilder sb = new StringBuilder(string.length() + 7);
        sb.append("task=[");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }

    public zzhcv(Callable callable) {
        this.f42102lCixm = new zzhcu(this, callable);
    }
}
