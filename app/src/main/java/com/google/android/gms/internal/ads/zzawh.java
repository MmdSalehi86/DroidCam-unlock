package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class zzawh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzawd f28641EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzavv f28642RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzawa f28643ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzavc f28644zyhKqkFVOX;

    public zzawh(zzavc zzavcVar, zzawd zzawdVar, zzavv zzavvVar) {
        int[] iArr = {343945053, 300943123, 276960570, 1098387973, 1376531620, 1545514151, 271059426, 857490000, 454333378};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        this.f28644zyhKqkFVOX = zzavcVar;
        this.f28641EcrQTnpuWeUzy = zzawdVar;
        this.f28642RSAaYb = zzavvVar;
        this.f28643ixm = new zzawa((i7 + ((((i2 & (~i)) | i3) + ((i & i4) | i5)) - i6)) ^ (i8 % 454333378));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Optional m30256zyhKqkFVOX() {
        zzauw zzauwVar;
        try {
            ArrayDeque arrayDeque = this.f28643ixm.f28636zyhKqkFVOX;
            if (arrayDeque.isEmpty()) {
                throw new zzavz();
            }
            zzavx zzavxVar = (zzavx) arrayDeque.pop();
            long j = zzavxVar.f28634zyhKqkFVOX;
            long j2 = zzavxVar.f28632EcrQTnpuWeUzy;
            long j3 = zzavxVar.f28633ixm;
            zzawd zzawdVar = this.f28641EcrQTnpuWeUzy;
            if (zzawdVar.f28637EcrQTnpuWeUzy < j2) {
                return Optional.of(zzauw.f28458zyhK);
            }
            this.f28642RSAaYb.m30240zyhKqkFVOX(j);
            if (j3 == 0) {
                while (zzawdVar.f28637EcrQTnpuWeUzy > j2) {
                    zzawdVar.m30253ixm();
                }
            }
            return Optional.empty();
        } catch (zzavt e) {
            e = e;
            throw new AssertionError(zzavo.m30227zyhKqkFVOX("CEiv6BFfPnitUE+D"), e);
        } catch (zzavu e2) {
            e = e2;
            throw new AssertionError(zzavo.m30227zyhKqkFVOX("CEiv6BFfPnitUE+D"), e);
        } catch (zzavz unused) {
            zzauwVar = zzauw.f28461ixm;
            return Optional.of(zzauwVar);
        } catch (zzawb unused2) {
            zzauwVar = zzauw.f28458zyhK;
            return Optional.of(zzauwVar);
        }
    }
}
