package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzcjq implements zzhp {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f31895EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f31896RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhp f31897ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhp f31898zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Uri f31899oBRSAaY;

    public zzcjq(zzhp zzhpVar, int i, zzhp zzhpVar2) {
        this.f31898zyhKqkFVOX = zzhpVar;
        this.f31895EcrQTnpuWeUzy = i;
        this.f31897ixm = zzhpVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        return this.f31899oBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo32545EcrQTnpuWeUzy(zzin zzinVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final Map mo32547puWeUzyhK() {
        return zzgwp.m37575zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) {
        Uri uri;
        zzht zzhtVar2;
        Uri uri2 = zzhtVar.f42773zyhKqkFVOX;
        this.f31899oBRSAaY = uri2;
        long j = zzhtVar.f42776oBRSAaY;
        long j2 = this.f31895EcrQTnpuWeUzy;
        zzht zzhtVar3 = null;
        if (j >= j2) {
            uri = uri2;
            zzhtVar2 = null;
        } else {
            long j3 = zzhtVar.f42774jtfZsNJMlC;
            long jMin = j2 - j;
            if (j3 != -1) {
                jMin = Math.min(j3, jMin);
            }
            uri = uri2;
            zzhtVar2 = new zzht(uri, j, jMin, null);
        }
        long j4 = zzhtVar.f42774jtfZsNJMlC;
        if (j4 == -1 || j + j4 > j2) {
            zzhtVar3 = new zzht(uri, Math.max(j2, j), j4 != -1 ? Math.min(j4, (j + j4) - j2) : -1L, null);
        }
        long jMo32548zyhKqkFVOX = zzhtVar2 != null ? this.f31898zyhKqkFVOX.mo32548zyhKqkFVOX(zzhtVar2) : 0L;
        long jMo32548zyhKqkFVOX2 = zzhtVar3 != null ? this.f31897ixm.mo32548zyhKqkFVOX(zzhtVar3) : 0L;
        this.f31896RSAaYb = j;
        if (jMo32548zyhKqkFVOX == -1 || jMo32548zyhKqkFVOX2 == -1) {
            return -1L;
        }
        return jMo32548zyhKqkFVOX + jMo32548zyhKqkFVOX2;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        this.f31898zyhKqkFVOX.mo32549qkFVOXoBRSAaY();
        this.f31897ixm.mo32549qkFVOXoBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) {
        int i3;
        long j = this.f31896RSAaYb;
        long j2 = this.f31895EcrQTnpuWeUzy;
        if (j < j2) {
            int iMo29380VOXoBRSAaYb = this.f31898zyhKqkFVOX.mo29380VOXoBRSAaYb(bArr, i, (int) Math.min(i2, j2 - j));
            long j3 = this.f31896RSAaYb + ((long) iMo29380VOXoBRSAaYb);
            this.f31896RSAaYb = j3;
            i3 = iMo29380VOXoBRSAaYb;
            j = j3;
        } else {
            i3 = 0;
        }
        if (j < j2) {
            return i3;
        }
        int iMo29380VOXoBRSAaYb2 = this.f31897ixm.mo29380VOXoBRSAaYb(bArr, i + i3, i2 - i3);
        int i4 = i3 + iMo29380VOXoBRSAaYb2;
        this.f31896RSAaYb += (long) iMo29380VOXoBRSAaYb2;
        return i4;
    }
}
