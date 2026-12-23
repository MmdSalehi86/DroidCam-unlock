package com.google.android.gms.ads.internal;

import android.os.AsyncTask;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzq extends AsyncTask {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzs f24627zyhKqkFVOX;

    public /* synthetic */ zzq(zzs zzsVar, byte[] bArr) {
        Objects.requireNonNull(zzsVar);
        this.f24627zyhKqkFVOX = zzsVar;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        return this.f24627zyhKqkFVOX.m27387XoBRSAaYbLdHgw();
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        zzs zzsVar = this.f24627zyhKqkFVOX;
        String str = (String) obj;
        if (zzsVar.m27389wGPDjtfZ() == null || str == null) {
            return;
        }
        zzsVar.m27389wGPDjtfZ().loadUrl(str);
    }
}
