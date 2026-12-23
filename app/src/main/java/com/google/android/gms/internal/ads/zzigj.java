package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzigj extends zzign {
    public zzigj() {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzign
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo39798zyhKqkFVOX() {
        if (!m39802EcrQTnpuWeUzy()) {
            for (int i = 0; i < m39809ixm(); i++) {
                Map.Entry entryM39803RSAaYb = m39803RSAaYb(i);
                if (((zzids) ((zzigk) entryM39803RSAaYb).m39800RSAaYb()).mo39551qkFVOXoBRSAaY()) {
                    entryM39803RSAaYb.setValue(Collections.unmodifiableList((List) entryM39803RSAaYb.getValue()));
                }
            }
            for (Map.Entry entry : m39815oBRSAaY()) {
                if (((zzids) entry.getKey()).mo39551qkFVOXoBRSAaY()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo39798zyhKqkFVOX();
    }
}
