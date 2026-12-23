package com.google.android.gms.internal.ads;

import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzqg {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzqg f44382RSAaYb;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f44383EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgww f44384ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f44385zyhKqkFVOX;

    static {
        zzqg zzqgVar;
        if (Build.VERSION.SDK_INT >= 33) {
            zzgwv zzgwvVar = new zzgwv();
            for (int i = 1; i <= 10; i++) {
                zzgwvVar.m37586qkFVOXoBRSAaY(Integer.valueOf(zzfl.m35714oBRSAaY(i)));
            }
            zzqgVar = new zzqg(2, zzgwvVar.m37584lCixm());
        } else {
            zzqgVar = new zzqg(2, 10);
        }
        f44382RSAaYb = zzqgVar;
    }

    public zzqg(int i, int i2) {
        this.f44385zyhKqkFVOX = i;
        this.f44383EcrQTnpuWeUzy = i2;
        this.f44384ixm = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzqg)) {
            return false;
        }
        zzqg zzqgVar = (zzqg) obj;
        return this.f44385zyhKqkFVOX == zzqgVar.f44385zyhKqkFVOX && this.f44383EcrQTnpuWeUzy == zzqgVar.f44383EcrQTnpuWeUzy && Objects.equals(this.f44384ixm, zzqgVar.f44384ixm);
    }

    public final int hashCode() {
        zzgww zzgwwVar = this.f44384ixm;
        return (((this.f44385zyhKqkFVOX * 31) + this.f44383EcrQTnpuWeUzy) * 31) + (zzgwwVar == null ? 0 : zzgwwVar.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f44384ixm);
        int i = this.f44385zyhKqkFVOX;
        int length = String.valueOf(i).length();
        int i2 = this.f44383EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 38 + String.valueOf(i2).length() + 15 + strValueOf.length() + 1);
        sb.append("AudioProfile[format=");
        sb.append(i);
        sb.append(", maxChannelCount=");
        sb.append(i2);
        sb.append(", channelMasks=");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m40632EcrQTnpuWeUzy(int i, zzd zzdVar) {
        if (this.f44384ixm != null) {
            return this.f44383EcrQTnpuWeUzy;
        }
        if (Build.VERSION.SDK_INT < 29) {
            Integer num = (Integer) zzqh.f44386lCixm.getOrDefault(Integer.valueOf(this.f44385zyhKqkFVOX), 0);
            num.getClass();
            return num.intValue();
        }
        int i2 = this.f44385zyhKqkFVOX;
        for (int i3 = 10; i3 > 0; i3--) {
            int iM35714oBRSAaY = zzfl.m35714oBRSAaY(i3);
            if (iM35714oBRSAaY != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i2).setSampleRate(i).setChannelMask(iM35714oBRSAaY).build(), zzdVar.m33497zyhKqkFVOX())) {
                return i3;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m40633zyhKqkFVOX(int i) {
        zzgww zzgwwVar = this.f44384ixm;
        if (zzgwwVar == null) {
            return i <= this.f44383EcrQTnpuWeUzy;
        }
        int iM35714oBRSAaY = zzfl.m35714oBRSAaY(i);
        if (iM35714oBRSAaY == 0) {
            return false;
        }
        return zzgwwVar.contains(Integer.valueOf(iM35714oBRSAaY));
    }

    public zzqg(int i, Set set) {
        this.f44385zyhKqkFVOX = i;
        zzgww zzgwwVarM37592sNJMlCixm = zzgww.m37592sNJMlCixm(set);
        this.f44384ixm = zzgwwVarM37592sNJMlCixm;
        zzgza it = zzgwwVarM37592sNJMlCixm.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.f44383EcrQTnpuWeUzy = iMax;
    }
}
