package com.google.android.gms.internal.consent_sdk;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzsd extends zzsi {
    public zzsd() {
        super(null);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo42064zyhKqkFVOX() {
        if (!m42074fZsNJMl()) {
            for (int i = 0; i < m42078ixm(); i++) {
                Map.Entry entryM42081qkFVOXoBRSAaY = m42081qkFVOXoBRSAaY(i);
                if (((zzqe) ((zzse) entryM42081qkFVOXoBRSAaY).m42066RSAaYb()).mo41902ixm()) {
                    entryM42081qkFVOXoBRSAaY.setValue(Collections.unmodifiableList((List) entryM42081qkFVOXoBRSAaY.getValue()));
                }
            }
            for (Map.Entry entry : m42073RSAaYb()) {
                if (((zzqe) entry.getKey()).mo41902ixm()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo42064zyhKqkFVOX();
    }
}
