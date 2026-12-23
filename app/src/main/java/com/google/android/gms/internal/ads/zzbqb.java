package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbqb implements com.google.android.gms.ads.internal.overlay.zzaa {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ boolean f30772EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ Map f30773RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zza f30774ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f30775zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ Map f30776oBRSAaY;

    public zzbqb(zzbqd zzbqdVar, boolean z, com.google.android.gms.ads.internal.client.zza zzaVar, Map map, Map map2) {
        this.f30772EcrQTnpuWeUzy = z;
        this.f30774ixm = zzaVar;
        this.f30773RSAaYb = map;
        this.f30776oBRSAaY = map2;
        Objects.requireNonNull(zzbqdVar);
        this.f30775zyhKqkFVOX = false;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzaa
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo26907EcrQTnpuWeUzy(int i) {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzaa
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public final void mo26908AaYbLdH(boolean z) {
        if (this.f30775zyhKqkFVOX) {
            return;
        }
        if (z && this.f30772EcrQTnpuWeUzy) {
            ((zzdky) this.f30774ixm).mo32737lCixm();
        }
        this.f30775zyhKqkFVOX = true;
        Map map = this.f30773RSAaYb;
        map.put((String) this.f30776oBRSAaY.get("event_id"), Boolean.valueOf(z));
        ((zzbsm) this.f30774ixm).mo31706XoBRSAaYbLdH("openIntentAsync", map);
    }
}
