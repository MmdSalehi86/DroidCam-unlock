package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzhcl extends zzhap.zzf implements Runnable {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Runnable f42093lCixm;

    public zzhcl(Runnable runnable) {
        runnable.getClass();
        this.f42093lCixm = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f42093lCixm.run();
        } catch (Throwable th) {
            mo36788YbLdHgwGPDjtfZsN(th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final String mo36789zyhKq() {
        String string = this.f42093lCixm.toString();
        StringBuilder sb = new StringBuilder(string.length() + 7);
        sb.append("task=[");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }
}
