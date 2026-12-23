package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zznz extends zzod {
    public zznz() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzod
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo43555zyhKqkFVOX() {
        if (!m43560EcrQTnpuWeUzy()) {
            for (int i = 0; i < m43567ixm(); i++) {
                Map.Entry entryM43561RSAaYb = m43561RSAaYb(i);
                if (((zzlu) ((zzoa) entryM43561RSAaYb).m43558RSAaYb()).mo43361qkFVOXoBRSAaY()) {
                    entryM43561RSAaYb.setValue(Collections.unmodifiableList((List) entryM43561RSAaYb.getValue()));
                }
            }
            for (Map.Entry entry : m43573oBRSAaY()) {
                if (((zzlu) entry.getKey()).mo43361qkFVOXoBRSAaY()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo43555zyhKqkFVOX();
    }
}
