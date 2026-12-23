package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceC0494cl;

/* JADX INFO: loaded from: classes2.dex */
final class zzjn extends zzkg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC0494cl f46445EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f46446zyhKqkFVOX;

    public zzjn(Context context, InterfaceC0494cl interfaceC0494cl) {
        this.f46446zyhKqkFVOX = context;
        this.f46445EcrQTnpuWeUzy = interfaceC0494cl;
    }

    public final boolean equals(Object obj) {
        InterfaceC0494cl interfaceC0494cl;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzkg) {
            zzkg zzkgVar = (zzkg) obj;
            if (this.f46446zyhKqkFVOX.equals(zzkgVar.mo43188zyhKqkFVOX()) && ((interfaceC0494cl = this.f46445EcrQTnpuWeUzy) != null ? interfaceC0494cl.equals(zzkgVar.mo43187EcrQTnpuWeUzy()) : zzkgVar.mo43187EcrQTnpuWeUzy() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f46446zyhKqkFVOX.hashCode() ^ 1000003;
        InterfaceC0494cl interfaceC0494cl = this.f46445EcrQTnpuWeUzy;
        return (iHashCode * 1000003) ^ (interfaceC0494cl == null ? 0 : interfaceC0494cl.hashCode());
    }

    public final String toString() {
        String string = this.f46446zyhKqkFVOX.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f46445EcrQTnpuWeUzy);
        StringBuilder sb = new StringBuilder(length + 45 + strValueOf.length() + 1);
        sb.append("FlagsContext{context=");
        sb.append(string);
        sb.append(", hermeticFileOverrides=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC0494cl mo43187EcrQTnpuWeUzy() {
        return this.f46445EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.measurement.zzkg
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context mo43188zyhKqkFVOX() {
        return this.f46446zyhKqkFVOX;
    }
}
