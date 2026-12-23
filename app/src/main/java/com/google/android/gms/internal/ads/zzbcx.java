package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbcx extends zzbdf {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final StackTraceElement[] f29105puWeUzyhK;

    public zzbcx(zzbbs zzbbsVar, String str, String str2, zzaxm zzaxmVar, int i, int i2, StackTraceElement[] stackTraceElementArr) {
        super(zzbbsVar, "X/GUPFxOS4avlKtq36LXcZb7PXup/zZuW1HHrjvnbrOdArq87fiVHm1/XdqEH3+6", "yUIicuApz/OaGeh0f0RdAIADq1zJ0l0UU+b4jbryt0s=", zzaxmVar, i, 45);
        this.f29105puWeUzyhK = stackTraceElementArr;
    }

    @Override // com.google.android.gms.internal.ads.zzbdf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo30802zyhKqkFVOX() {
        StackTraceElement[] stackTraceElementArr = this.f29105puWeUzyhK;
        if (stackTraceElementArr != null) {
            zzbbj zzbbjVar = new zzbbj((String) this.f29131oBRSAaY.invoke(null, stackTraceElementArr));
            zzaxm zzaxmVar = this.f29126RSAaYb;
            synchronized (zzaxmVar) {
                try {
                    zzaxmVar.m30391eUzyhK(zzbbjVar.f28994EcrQTnpuWeUzy.longValue());
                    if (zzbbjVar.f28996ixm.booleanValue()) {
                        zzaxmVar.m30403xm(true != zzbbjVar.f28995RSAaYb.booleanValue() ? 2 : 1);
                    } else {
                        zzaxmVar.m30403xm(3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
