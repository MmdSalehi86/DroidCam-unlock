package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzev extends zzeq {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ Activity f46366LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ zzfa f46367jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzev(zzfa zzfaVar, Activity activity) {
        super(zzfaVar.f46381hKqkFVOX, true);
        this.f46366LdHgwGPDjtfZsNJM = activity;
        Objects.requireNonNull(zzfaVar);
        this.f46367jtfZsNJMlC = zzfaVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzeq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo42360zyhKqkFVOX() {
        ((zzcr) Preconditions.m28484qkFVOXoB(this.f46367jtfZsNJMlC.f46381hKqkFVOX.m42367fZsNJMl())).onActivityResumedByScionActivityInfo(zzdf.m42359x30d4d93a(this.f46366LdHgwGPDjtfZsNJM), this.f46357EcrQTnpuWeUz);
    }
}
