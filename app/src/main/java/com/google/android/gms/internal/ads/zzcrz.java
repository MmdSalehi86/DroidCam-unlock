package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcrz implements zzcrt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzecr f34700zyhKqkFVOX;

    public zzcrz(zzecr zzecrVar) {
        this.f34700zyhKqkFVOX = zzecrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcrt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo33163zyhKqkFVOX(Map map) {
        String str = (String) map.get("gesture");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 97520651) {
            if (iHashCode == 109399814 && str.equals("shake")) {
                this.f34700zyhKqkFVOX.m34606jtfZsNJMlC(zzecn.SHAKE);
                return;
            }
        } else if (str.equals("flick")) {
            this.f34700zyhKqkFVOX.m34606jtfZsNJMlC(zzecn.FLICK);
            return;
        }
        this.f34700zyhKqkFVOX.m34606jtfZsNJMlC(zzecn.NONE);
    }
}
