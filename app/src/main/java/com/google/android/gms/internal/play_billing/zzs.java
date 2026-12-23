package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzs extends zzo {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final /* synthetic */ zzt f47448lCixm;

    public zzs(zzt zztVar) {
        Objects.requireNonNull(zztVar);
        this.f47448lCixm = zztVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzo
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final String mo44576zyhKqkFVOX() {
        zzp zzpVar = (zzp) this.f47448lCixm.f47450hKqkFVOX.get();
        if (zzpVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + String.valueOf(zzpVar.f47447zyhKqkFVOX) + "]";
    }
}
