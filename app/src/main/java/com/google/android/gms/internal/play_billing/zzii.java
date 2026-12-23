package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class zzii implements zzfj {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzfj f47418zyhKqkFVOX = new zzii();

    private zzii() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzfj
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public final boolean mo44062ZsNJMlCixm(int i) {
        zzij zzijVar;
        if (i == 0) {
            zzijVar = zzij.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i == 1) {
            zzijVar = zzij.PURCHASES_UPDATED_ACTION;
        } else if (i != 2) {
            zzijVar = i != 3 ? null : zzij.ALTERNATIVE_BILLING_ACTION;
        } else {
            zzijVar = zzij.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        return zzijVar != null;
    }
}
