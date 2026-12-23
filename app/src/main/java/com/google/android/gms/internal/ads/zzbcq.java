package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbcq extends zzbdf {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final long f29097fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long f29098lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzbav f29099puWeUzyhK;

    public zzbcq(zzbbs zzbbsVar, String str, String str2, zzaxm zzaxmVar, int i, int i2, zzbav zzbavVar, long j, long j2) {
        super(zzbbsVar, "0RGuaC1LZ8p4RZIWK5IFPvVh1XqX7pdLKGQgqTXZ1mkub6VwNtebK8xyUGpHkvMn", "mIcXOfgrOloP6pQFjXZ3aL2iJ7mq+own2SaqzDvu6Tk=", zzaxmVar, i, 11);
        this.f29099puWeUzyhK = zzbavVar;
        this.f29098lCixm = j;
        this.f29097fZsNJMl = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzbdf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo30802zyhKqkFVOX() {
        zzbav zzbavVar = this.f29099puWeUzyhK;
        if (zzbavVar != null) {
            zzbat zzbatVar = new zzbat((String) this.f29131oBRSAaY.invoke(null, zzbavVar.m30691EcrQTnpuWeUzy(), Long.valueOf(this.f29098lCixm), Long.valueOf(this.f29097fZsNJMl)));
            zzaxm zzaxmVar = this.f29126RSAaYb;
            synchronized (zzaxmVar) {
                try {
                    zzaxmVar.m30368yhKqkFVOX(zzbatVar.f28972EcrQTnpuWeUzy.longValue());
                    if (zzbatVar.f28974ixm.longValue() >= 0) {
                        zzaxmVar.m30408zyhK(zzbatVar.f28974ixm.longValue());
                    }
                    if (zzbatVar.f28973RSAaYb.longValue() >= 0) {
                        zzaxmVar.m30379Cixm(zzbatVar.f28973RSAaYb.longValue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
