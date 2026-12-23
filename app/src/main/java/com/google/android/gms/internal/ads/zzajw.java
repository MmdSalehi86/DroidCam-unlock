package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.DE;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajw implements zzao {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f27049zyhKqkFVOX;

    public zzajw(List list) {
        this.f27049zyhKqkFVOX = list;
        boolean z = false;
        if (!list.isEmpty()) {
            long j = ((zzajv) list.get(0)).f27046EcrQTnpuWeUzy;
            for (int i = 1; i < list.size(); i++) {
                if (((zzajv) list.get(i)).f27048zyhKqkFVOX < j) {
                    z = true;
                    break;
                }
                j = ((zzajv) list.get(i)).f27046EcrQTnpuWeUzy;
            }
        }
        zzgtj.m37387zyhKqkFVOX(!z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzajw.class != obj.getClass()) {
            return false;
        }
        return this.f27049zyhKqkFVOX.equals(((zzajw) obj).f27049zyhKqkFVOX);
    }

    public final int hashCode() {
        return this.f27049zyhKqkFVOX.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.f27049zyhKqkFVOX.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public /* synthetic */ void mo29511zyhKqkFVOX(zzam zzamVar) {
        DE.m17231zyhKqkFVOX(this, zzamVar);
    }
}
