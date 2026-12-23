package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfrt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.client.zzu f39796EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfru f39797RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhch f39798ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.client.zzx f39799zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzcng f39800oBRSAaY;

    public zzfrt(com.google.android.gms.ads.internal.util.client.zzx zzxVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzhch zzhchVar, zzfru zzfruVar, zzcng zzcngVar) {
        this.f39799zyhKqkFVOX = zzxVar;
        this.f39796EcrQTnpuWeUzy = zzuVar;
        this.f39798ixm = zzhchVar;
        this.f39797RSAaYb = zzfruVar;
        this.f39800oBRSAaY = zzcngVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m36108EcrQTnpuWeUzy(int i, long j, String str, com.google.android.gms.ads.internal.util.client.zzt zztVar) {
        if (zztVar != com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE) {
            return zzhbw.m37807zyhKqkFVOX(zztVar);
        }
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = this.f39799zyhKqkFVOX;
        long jMo27047EcrQTnpuWeUzy = zzxVar.mo27047EcrQTnpuWeUzy();
        if (i != 1) {
            jMo27047EcrQTnpuWeUzy = (long) (zzxVar.mo27049ixm() * j);
        }
        return m36113oBRSAaY(str, jMo27047EcrQTnpuWeUzy, i + 1);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m36111zyhKqkFVOX(String str) {
        if (str != null) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30188qkFVOXoBRSAaY)).booleanValue() || !str.isEmpty()) {
                try {
                    return m36113oBRSAaY(str, 0L, 1);
                } catch (NullPointerException | RejectedExecutionException unused) {
                    return zzhbw.m37807zyhKqkFVOX(com.google.android.gms.ads.internal.util.client.zzt.PERMANENT_FAILURE);
                }
            }
        }
        return zzhbw.m37807zyhKqkFVOX(com.google.android.gms.ads.internal.util.client.zzt.PERMANENT_FAILURE);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final com.google.android.gms.ads.internal.util.client.zzt m36110ixm(String str) {
        zzcng zzcngVar;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30068QTnpuWeUz)).booleanValue() || (zzcngVar = this.f39800oBRSAaY) == null || (!com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27320YbLdHgwGPDjtfZsN(str) && !com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27324Cixm(str))) {
            return this.f39796EcrQTnpuWeUzy.m27066ixm(str, null);
        }
        String strM32858EcrQTnpuWeUzy = zzcngVar.m32858EcrQTnpuWeUzy();
        HashMap map = new HashMap();
        if (strM32858EcrQTnpuWeUzy != null) {
            map.put((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29736xa4f321cc), strM32858EcrQTnpuWeUzy);
        }
        return this.f39796EcrQTnpuWeUzy.m27066ixm(str, map);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m36113oBRSAaY(final String str, final long j, final int i) {
        final String string;
        com.google.android.gms.ads.internal.util.client.zzx zzxVar = this.f39799zyhKqkFVOX;
        if (i > zzxVar.mo27050zyhKqkFVOX()) {
            zzfru zzfruVar = this.f39797RSAaYb;
            if (zzfruVar == null || !zzxVar.mo27048RSAaYb()) {
                return zzhbw.m37807zyhKqkFVOX(com.google.android.gms.ads.internal.util.client.zzt.RETRIABLE_FAILURE);
            }
            zzfruVar.m36114zyhKqkFVOX(str, "", 2);
            return zzhbw.m37807zyhKqkFVOX(com.google.android.gms.ads.internal.util.client.zzt.BUFFERED);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30050Cixm)).booleanValue()) {
            Uri uri = Uri.parse(str);
            String encodedQuery = uri.getEncodedQuery();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            builderClearQuery.appendQueryParameter("pa", Integer.toString(i));
            String strValueOf = String.valueOf(builderClearQuery.build());
            StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + String.valueOf(encodedQuery).length());
            sb.append(strValueOf);
            sb.append("&");
            sb.append(encodedQuery);
            string = sb.toString();
        } else {
            string = str;
        }
        zzhbe zzhbeVar = new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfrs
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f39795zyhKqkFVOX.m36108EcrQTnpuWeUzy(i, j, str, (com.google.android.gms.ads.internal.util.client.zzt) obj);
            }
        };
        if (j == 0) {
            zzhch zzhchVar = this.f39798ixm;
            return zzhbw.m37798fZsNJMl(zzhchVar.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzfrr
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f39791zyhKqkFVOX.m36109RSAaYb(string);
                }
            }), zzhbeVar, zzhchVar);
        }
        zzhch zzhchVar2 = this.f39798ixm;
        return zzhbw.m37798fZsNJMl(zzhchVar2.schedule(new Callable() { // from class: com.google.android.gms.internal.ads.zzfrq
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f39789zyhKqkFVOX.m36110ixm(string);
            }
        }, j, TimeUnit.MILLISECONDS), zzhbeVar, zzhchVar2);
    }
}
