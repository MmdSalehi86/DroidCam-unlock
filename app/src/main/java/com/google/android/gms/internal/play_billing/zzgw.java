package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzgw extends zzhb {
    public zzgw() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo44374zyhKqkFVOX() {
        if (!m44384fZsNJMl()) {
            for (int i = 0; i < m44388ixm(); i++) {
                Map.Entry entryM44391qkFVOXoBRSAaY = m44391qkFVOXoBRSAaY(i);
                if (((zzew) ((zzgx) entryM44391qkFVOXoBRSAaY).m44376RSAaYb()).mo44190ixm()) {
                    entryM44391qkFVOXoBRSAaY.setValue(Collections.unmodifiableList((List) entryM44391qkFVOXoBRSAaY.getValue()));
                }
            }
            for (Map.Entry entry : m44383RSAaYb()) {
                if (((zzew) entry.getKey()).mo44190ixm()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo44374zyhKqkFVOX();
    }
}
