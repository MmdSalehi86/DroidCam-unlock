package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbcj extends zzbdf {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final long f29088puWeUzyhK;

    public zzbcj(zzbbs zzbbsVar, String str, String str2, zzaxm zzaxmVar, long j, int i, int i2) {
        super(zzbbsVar, "y0L1OSEMWW8/imV1M3pvQITWJfkGk5GAMqJuL5aNLdq8sTbK6BFpI8/D5pLc65zr", "dBSRUGPKY8JzIPoAEV0GB9RkRHGvAJPAM3BhqN1QQjE=", zzaxmVar, i, 25);
        this.f29088puWeUzyhK = j;
    }

    @Override // com.google.android.gms.internal.ads.zzbdf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo30802zyhKqkFVOX() {
        long jLongValue = ((Long) this.f29131oBRSAaY.invoke(null, null)).longValue();
        zzaxm zzaxmVar = this.f29126RSAaYb;
        synchronized (zzaxmVar) {
            try {
                zzaxmVar.m30427jtfZsNJMl(jLongValue);
                long j = this.f29088puWeUzyhK;
                if (j != 0) {
                    zzaxmVar.m30387puWeUzyh(jLongValue - j);
                    zzaxmVar.m30407EcrQTnpuWeUzyhK(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
