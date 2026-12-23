package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzbjf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f30394EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f30395ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f30396zyhKqkFVOX = new LinkedList();

    public zzbjf(boolean z, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f30394EcrQTnpuWeUzy = linkedHashMap;
        this.f30395ixm = new Object();
        linkedHashMap.put("action", "make_wv");
        linkedHashMap.put("ad_format", str2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzbjc m31411jtfZsNJMlC() {
        return new zzbjc(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy(), null, null);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m31412EcrQTnpuWeUzy(zzbjc zzbjcVar, long j, String... strArr) {
        synchronized (this.f30395ixm) {
            this.f30396zyhKqkFVOX.add(new zzbjc(j, strArr[0], zzbjcVar));
        }
        return true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m31413RSAaYb(String str, String str2) {
        zzbiv zzbivVarM32264RSAaYb;
        if (TextUtils.isEmpty(str2) || (zzbivVarM32264RSAaYb = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32264RSAaYb()) == null) {
            return;
        }
        synchronized (this.f30395ixm) {
            zzbjb zzbjbVarM31393RSAaYb = zzbivVarM32264RSAaYb.m31393RSAaYb(str);
            Map map = this.f30394EcrQTnpuWeUzy;
            map.put(str, zzbjbVarM31393RSAaYb.mo31401zyhKqkFVOX((String) map.get(str), str2));
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbje m31414ixm() {
        zzbje zzbjeVar;
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29513x2c73e2ee)).booleanValue();
        StringBuilder sb = new StringBuilder();
        HashMap map = new HashMap();
        synchronized (this.f30395ixm) {
            try {
                List<zzbjc> list = this.f30396zyhKqkFVOX;
                for (zzbjc zzbjcVar : list) {
                    long jM31405zyhKqkFVOX = zzbjcVar.m31405zyhKqkFVOX();
                    String strM31403EcrQTnpuWeUzy = zzbjcVar.m31403EcrQTnpuWeUzy();
                    zzbjc zzbjcVarM31404ixm = zzbjcVar.m31404ixm();
                    if (zzbjcVarM31404ixm != null && jM31405zyhKqkFVOX > 0) {
                        long jM31405zyhKqkFVOX2 = jM31405zyhKqkFVOX - zzbjcVarM31404ixm.m31405zyhKqkFVOX();
                        sb.append(strM31403EcrQTnpuWeUzy);
                        sb.append('.');
                        sb.append(jM31405zyhKqkFVOX2);
                        sb.append(',');
                        if (zBooleanValue) {
                            if (map.containsKey(Long.valueOf(zzbjcVarM31404ixm.m31405zyhKqkFVOX()))) {
                                StringBuilder sb2 = (StringBuilder) map.get(Long.valueOf(zzbjcVarM31404ixm.m31405zyhKqkFVOX()));
                                sb2.append('+');
                                sb2.append(strM31403EcrQTnpuWeUzy);
                            } else {
                                map.put(Long.valueOf(zzbjcVarM31404ixm.m31405zyhKqkFVOX()), new StringBuilder(strM31403EcrQTnpuWeUzy));
                            }
                        }
                    }
                }
                list.clear();
                String string = null;
                if (!TextUtils.isEmpty(null)) {
                    sb.append((String) null);
                } else if (sb.length() > 0) {
                    sb.setLength(sb.length() - 1);
                }
                StringBuilder sb3 = new StringBuilder();
                if (zBooleanValue) {
                    for (Map.Entry entry : map.entrySet()) {
                        sb3.append((CharSequence) entry.getValue());
                        sb3.append('.');
                        sb3.append(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() + (((Long) entry.getKey()).longValue() - com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy()));
                        sb3.append(',');
                    }
                    if (sb3.length() > 0) {
                        sb3.setLength(sb3.length() - 1);
                    }
                    string = sb3.toString();
                }
                zzbjeVar = new zzbje(sb.toString(), string);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbjeVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m31415zyhKqkFVOX(zzbjf zzbjfVar) {
        synchronized (this.f30395ixm) {
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Map m31416oBRSAaY() {
        Map map;
        synchronized (this.f30395ixm) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32264RSAaYb();
            map = this.f30394EcrQTnpuWeUzy;
        }
        return map;
    }
}
