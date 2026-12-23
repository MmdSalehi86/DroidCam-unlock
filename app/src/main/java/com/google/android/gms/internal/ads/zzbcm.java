package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbcm extends zzbdf {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzbbt f29093puWeUzyhK;

    public zzbcm(zzbbs zzbbsVar, String str, String str2, zzaxm zzaxmVar, int i, int i2, zzbbt zzbbtVar) {
        super(zzbbsVar, "4UiqdD16WGcqj9vsERkA6tbA4c/2yE/sXnYMi3TR5nPXoyMXncc0iB8g5zhndeqU", "5yR6P4d4j2VnbvLNLQtiv9yBd7AWiKZJ6Mp0Kq9QPto=", zzaxmVar, i, 85);
        this.f29093puWeUzyhK = zzbbtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbdf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo30802zyhKqkFVOX() {
        Method method = this.f29131oBRSAaY;
        zzbbt zzbbtVar = this.f29093puWeUzyhK;
        long[] jArr = (long[]) method.invoke(null, Long.valueOf(zzbbtVar.m30769jtfZsNJMlC()), Long.valueOf(zzbbtVar.m30770qkFVOXoBRSAaY()), Long.valueOf(zzbbtVar.m30764lCixm()), Long.valueOf(zzbbtVar.m30766puWeUzyhK()));
        zzaxm zzaxmVar = this.f29126RSAaYb;
        synchronized (zzaxmVar) {
            zzaxmVar.m30369RSAaYbLdHg(jArr[0]);
            zzaxmVar.m30390kFVOXoBRSAaY(jArr[1]);
        }
    }
}
