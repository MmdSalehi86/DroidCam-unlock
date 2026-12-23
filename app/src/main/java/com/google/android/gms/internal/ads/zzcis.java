package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcis extends com.google.android.gms.ads.internal.util.zzb {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzcja f31772RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzchn f31773ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String[] f31774jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f31775oBRSAaY;

    public zzcis(zzchn zzchnVar, zzcja zzcjaVar, String str, String[] strArr) {
        this.f31773ixm = zzchnVar;
        this.f31772RSAaYb = zzcjaVar;
        this.f31775oBRSAaY = str;
        this.f31774jtfZsNJMlC = strArr;
        com.google.android.gms.ads.internal.zzt.m27392EcrQTnpuWeUzy().m32562jtfZsNJMlC(this);
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final InterfaceFutureC0647g3 mo27124EcrQTnpuWeUzy() {
        return (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29588hKqkFV)).booleanValue() && (this.f31772RSAaYb instanceof zzcjj)) ? zzcfr.f31542jtfZsNJMlC.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzcir
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f31771zyhKqkFVOX.m32559oBRSAaY();
            }
        }) : super.mo27124EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m32558RSAaYb() {
        return this.f31775oBRSAaY;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo26929zyhKqkFVOX() {
        try {
            this.f31772RSAaYb.mo32573puWeUzyhK(this.f31775oBRSAaY, this.f31774jtfZsNJMlC);
        } finally {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new zzciq(this));
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ Boolean m32559oBRSAaY() {
        return Boolean.valueOf(this.f31772RSAaYb.mo32574YbLdHgwGPDjtfZsN(this.f31775oBRSAaY, this.f31774jtfZsNJMlC, this));
    }
}
