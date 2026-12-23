package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzpb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public List f48769EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f48770RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public List f48771ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public com.google.android.gms.internal.measurement.zzid f48772zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzpf f48773oBRSAaY;

    public /* synthetic */ zzpb(zzpf zzpfVar, byte[] bArr) {
        Objects.requireNonNull(zzpfVar);
        this.f48773oBRSAaY = zzpfVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final long m45429EcrQTnpuWeUzy(com.google.android.gms.internal.measurement.zzhs zzhsVar) {
        return ((zzhsVar.m42736YbLdHgw() / 1000) / 60) / 60;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m45430zyhKqkFVOX(long j, com.google.android.gms.internal.measurement.zzhs zzhsVar) {
        Preconditions.m28484qkFVOXoB(zzhsVar);
        if (this.f48771ixm == null) {
            this.f48771ixm = new ArrayList();
        }
        if (this.f48769EcrQTnpuWeUzy == null) {
            this.f48769EcrQTnpuWeUzy = new ArrayList();
        }
        if (!this.f48771ixm.isEmpty() && m45429EcrQTnpuWeUzy((com.google.android.gms.internal.measurement.zzhs) this.f48771ixm.get(0)) != m45429EcrQTnpuWeUzy(zzhsVar)) {
            return false;
        }
        long jMo43415zyhKqkFVOX = this.f48770RSAaYb + ((long) zzhsVar.mo43415zyhKqkFVOX());
        zzpf zzpfVar = this.f48773oBRSAaY;
        if (!zzpfVar.m45514HgwGPDjtfZsNJMl().m44673EcrQTnpuWeU(null, zzfx.f47945xb182ba07)) {
            zzpfVar.m45514HgwGPDjtfZsNJMl();
            if (jMo43415zyhKqkFVOX >= zzal.m44662RSAaYbLdHgwGP()) {
                return false;
            }
        } else if (!this.f48771ixm.isEmpty()) {
            zzpfVar.m45514HgwGPDjtfZsNJMl();
            if (jMo43415zyhKqkFVOX >= zzal.m44662RSAaYbLdHgwGP()) {
                return false;
            }
        }
        this.f48770RSAaYb = jMo43415zyhKqkFVOX;
        this.f48771ixm.add(zzhsVar);
        this.f48769EcrQTnpuWeUzy.add(Long.valueOf(j));
        int size = this.f48771ixm.size();
        zzpfVar.m45514HgwGPDjtfZsNJMl();
        return size < Math.max(1, ((Integer) zzfx.f47970YbLdHgwGPDjtfZsN.m44837EcrQTnpuWeUzy(null)).intValue());
    }
}
