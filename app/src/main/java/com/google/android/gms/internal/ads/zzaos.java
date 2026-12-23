package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaos implements zzanl {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zzand f27798oBRSAaY = new zzand(zzgwm.m37552EcrQTnpuWeU(), -9223372036854775807L, -9223372036854775807L);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Inflater f27800RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzaor f27801ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzet f27802zyhKqkFVOX = new zzet();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f27799EcrQTnpuWeUzy = new zzet();

    public zzaos(List list) {
        zzaor zzaorVar = new zzaor();
        this.f27801ixm = zzaorVar;
        zzaorVar.m29873zyhKqkFVOX(new String((byte[]) list.get(0), StandardCharsets.UTF_8));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    @Override // com.google.android.gms.internal.ads.zzanl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29772zyhKqkFVOX(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        zzand zzandVar;
        zzet zzetVar = this.f27802zyhKqkFVOX;
        zzetVar.m35149VOXoBRSAa(bArr, i2 + i);
        zzetVar.m35156ZsNJMlCixm(i);
        if (this.f27800RSAaYb == null) {
            this.f27800RSAaYb = new Inflater();
        }
        zzet zzetVar2 = this.f27799EcrQTnpuWeUzy;
        if (zzfl.m35694RSAaYbLdHgwGP(zzetVar, zzetVar2, this.f27800RSAaYb)) {
            zzetVar.m35149VOXoBRSAa(zzetVar2.m35148EcrQTnpuWeU(), zzetVar2.m35183jtfZsNJMlC());
        }
        zzaor zzaorVar = this.f27801ixm;
        zzaorVar.m29872ixm();
        int iM35173LdHgwGPDjtfZsNJM = zzetVar.m35173LdHgwGPDjtfZsNJM();
        if (iM35173LdHgwGPDjtfZsNJM < 2 || zzetVar.m35161YbLdHgwGPDjtfZsN() != iM35173LdHgwGPDjtfZsNJM) {
            zzandVar = f27798oBRSAaY;
        } else {
            zzaorVar.m29870RSAaYb(zzetVar);
            long jM29874jtfZsNJMlC = zzaorVar.m29874jtfZsNJMlC();
            zzcx zzcxVarM29869EcrQTnpuWeUzy = zzaorVar.m29869EcrQTnpuWeUzy(zzetVar);
            long jM29874jtfZsNJMlC2 = -9223372036854775807L;
            if (jM29874jtfZsNJMlC != -9223372036854775807L) {
                if (zzaorVar.m29875oBRSAaY() != -9223372036854775807L) {
                    if (zzaorVar.m29874jtfZsNJMlC() > zzaorVar.m29875oBRSAaY()) {
                        jM29874jtfZsNJMlC2 = zzaorVar.m29874jtfZsNJMlC() - zzaorVar.m29875oBRSAaY();
                    } else {
                        jM29874jtfZsNJMlC2 = zzaorVar.m29874jtfZsNJMlC();
                    }
                } else {
                    jM29874jtfZsNJMlC2 = zzaorVar.m29874jtfZsNJMlC();
                }
            }
            zzandVar = new zzand(zzcxVarM29869EcrQTnpuWeUzy != null ? zzgwm.m37563zyhKqkFVOX(zzcxVarM29869EcrQTnpuWeUzy) : zzgwm.m37552EcrQTnpuWeU(), zzaorVar.m29875oBRSAaY(), jM29874jtfZsNJMlC2);
        }
        zzdtVar.mo29002RSAaYb(zzandVar);
    }
}
