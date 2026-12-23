package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzsr implements zzte {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzsy f44539zyhKqkFVOX;

    public /* synthetic */ zzsr(zzsy zzsyVar, byte[] bArr) {
        Objects.requireNonNull(zzsyVar);
        this.f44539zyhKqkFVOX = zzsyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzte
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo40809EcrQTnpuWeUzy(final long j) {
        zzsy zzsyVar = this.f44539zyhKqkFVOX;
        if (zzsyVar.m40818ixm().m34699EcrQTnpuWeUzy()) {
            zzef zzefVarM40818ixm = zzsyVar.m40818ixm();
            zzefVarM40818ixm.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzsq
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                    ((zzqt) obj).mo40670zyhKqkFVOX(j);
                }
            });
            zzefVarM40818ixm.m34705jtfZsNJMlC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzte
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo40810zyhKqkFVOX(long j) {
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 41);
        sb.append("Ignoring impossibly large audio latency: ");
        sb.append(j);
        zzeg.m34738ixm("AudioTrackAudioOutput", sb.toString());
    }
}
