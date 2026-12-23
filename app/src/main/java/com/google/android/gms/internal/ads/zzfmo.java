package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzfmo implements zzfmn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfmu f39532EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfmq f39533ixm = new zzfmq();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ConcurrentHashMap f39534zyhKqkFVOX;

    public zzfmo(zzfmu zzfmuVar) {
        this.f39534zyhKqkFVOX = new ConcurrentHashMap(zzfmuVar.f39558jtfZsNJMlC);
        this.f39532EcrQTnpuWeUzy = zzfmuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmn
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final synchronized zzfmw mo35818EcrQTnpuWeUzy(zzfmx zzfmxVar) {
        zzfmw zzfmwVarM35809EcrQTnpuWeUzy;
        try {
            zzfmm zzfmmVar = (zzfmm) this.f39534zyhKqkFVOX.get(zzfmxVar);
            if (zzfmmVar != null) {
                zzfmwVarM35809EcrQTnpuWeUzy = zzfmmVar.m35809EcrQTnpuWeUzy();
                if (zzfmwVarM35809EcrQTnpuWeUzy == null) {
                    this.f39533ixm.m35825EcrQTnpuWeUzy();
                }
                zzfnk zzfnkVarM35813puWeUzyhK = zzfmmVar.m35813puWeUzyhK();
                if (zzfmwVarM35809EcrQTnpuWeUzy != null) {
                    zzbhv.zzb.zzc zzcVarM31213RSAaYbLdHg = zzbhv.zzb.m31213RSAaYbLdHg();
                    zzbhv.zzb.zza.C0113zza c0113zzaM31219JMlC = zzbhv.zzb.zza.m31219JMlC();
                    c0113zzaM31219JMlC.m31228Cixm(zzbhv.zzb.zzd.IN_MEMORY);
                    zzbhv.zzb.zze.zza zzaVarM31236zyhK = zzbhv.zzb.zze.m31236zyhK();
                    zzaVarM31236zyhK.m31242Cixm(zzfnkVarM35813puWeUzyhK.f39585hKqkFVOX);
                    zzaVarM31236zyhK.m31241XoBRSAaYbLdHgw(zzfnkVarM35813puWeUzyhK.f39584EcrQTnpuWeUz);
                    c0113zzaM31219JMlC.m31227eUzyhK(zzaVarM31236zyhK);
                    zzcVarM31213RSAaYbLdHg.m31230Cixm(c0113zzaM31219JMlC);
                    zzfmwVarM35809EcrQTnpuWeUzy.f39563zyhKqkFVOX.mo33010zyhKqkFVOX().m33450RSAaYb().mo33471x30d4d93a((zzbhv.zzb) zzcVarM31213RSAaYbLdHg.m39587LdHgwGPDjtfZsNJM());
                }
                m35823jtfZsNJMlC();
            } else {
                this.f39533ixm.m35828zyhKqkFVOX();
                m35823jtfZsNJMlC();
                zzfmwVarM35809EcrQTnpuWeUzy = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzfmwVarM35809EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzfmn
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final synchronized boolean mo35819RSAaYb(zzfmx zzfmxVar, zzfmw zzfmwVar) {
        boolean zM35814zyhKqkFVOX;
        try {
            ConcurrentHashMap concurrentHashMap = this.f39534zyhKqkFVOX;
            zzfmm zzfmmVar = (zzfmm) concurrentHashMap.get(zzfmxVar);
            zzfmwVar.f39561RSAaYb = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
            if (zzfmmVar == null) {
                zzfmu zzfmuVar = this.f39532EcrQTnpuWeUzy;
                zzfmm zzfmmVar2 = new zzfmm(zzfmuVar.f39558jtfZsNJMlC, zzfmuVar.f39552zyhKqkFVO * 1000);
                if (concurrentHashMap.size() == zzfmuVar.f39557LdHgwGPDjtfZsNJM) {
                    int i = zzfmuVar.f39553eUzyhK;
                    int i2 = i - 1;
                    zzfmx zzfmxVar2 = null;
                    if (i == 0) {
                        throw null;
                    }
                    long jM35810RSAaYb = Long.MAX_VALUE;
                    if (i2 == 0) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            if (((zzfmm) entry.getValue()).m35810RSAaYb() < jM35810RSAaYb) {
                                jM35810RSAaYb = ((zzfmm) entry.getValue()).m35810RSAaYb();
                                zzfmxVar2 = (zzfmx) entry.getKey();
                            }
                        }
                        if (zzfmxVar2 != null) {
                            concurrentHashMap.remove(zzfmxVar2);
                        }
                    } else if (i2 == 1) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            if (((zzfmm) entry2.getValue()).m35817oBRSAaY() < jM35810RSAaYb) {
                                jM35810RSAaYb = ((zzfmm) entry2.getValue()).m35817oBRSAaY();
                                zzfmxVar2 = (zzfmx) entry2.getKey();
                            }
                        }
                        if (zzfmxVar2 != null) {
                            concurrentHashMap.remove(zzfmxVar2);
                        }
                    } else if (i2 == 2) {
                        int iM35815jtfZsNJMlC = Integer.MAX_VALUE;
                        for (Map.Entry entry3 : concurrentHashMap.entrySet()) {
                            if (((zzfmm) entry3.getValue()).m35815jtfZsNJMlC() < iM35815jtfZsNJMlC) {
                                iM35815jtfZsNJMlC = ((zzfmm) entry3.getValue()).m35815jtfZsNJMlC();
                                zzfmxVar2 = (zzfmx) entry3.getKey();
                            }
                        }
                        if (zzfmxVar2 != null) {
                            concurrentHashMap.remove(zzfmxVar2);
                        }
                    }
                    this.f39533ixm.m35826RSAaYb();
                }
                concurrentHashMap.put(zzfmxVar, zzfmmVar2);
                this.f39533ixm.m35827ixm();
                zzfmmVar = zzfmmVar2;
            }
            zM35814zyhKqkFVOX = zzfmmVar.m35814zyhKqkFVOX(zzfmwVar);
            zzfmq zzfmqVar = this.f39533ixm;
            zzfmqVar.m35831oBRSAaY();
            zzfmp zzfmpVarM35829jtfZsNJMlC = zzfmqVar.m35829jtfZsNJMlC();
            zzfnk zzfnkVarM35813puWeUzyhK = zzfmmVar.m35813puWeUzyhK();
            zzbhv.zzb.zzc zzcVarM31213RSAaYbLdHg = zzbhv.zzb.m31213RSAaYbLdHg();
            zzbhv.zzb.zza.C0113zza c0113zzaM31219JMlC = zzbhv.zzb.zza.m31219JMlC();
            c0113zzaM31219JMlC.m31228Cixm(zzbhv.zzb.zzd.IN_MEMORY);
            zzbhv.zzb.zzg.zza zzaVarM31245JMlC = zzbhv.zzb.zzg.m31245JMlC();
            zzaVarM31245JMlC.m31253Cixm(zzfmpVarM35829jtfZsNJMlC.f39536hKqkFVOX);
            zzaVarM31245JMlC.m31251XoBRSAaYbLdHgw(zzfmpVarM35829jtfZsNJMlC.f39535EcrQTnpuWeUz);
            zzaVarM31245JMlC.m31252eUzyhK(zzfnkVarM35813puWeUzyhK.f39584EcrQTnpuWeUz);
            c0113zzaM31219JMlC.m31229YbLdHgw(zzaVarM31245JMlC);
            zzcVarM31213RSAaYbLdHg.m31230Cixm(c0113zzaM31219JMlC);
            zzfmwVar.f39563zyhKqkFVOX.mo33010zyhKqkFVOX().m33450RSAaYb().mo33474EcrQTnpuWeUzy((zzbhv.zzb) zzcVarM31213RSAaYbLdHg.m39587LdHgwGPDjtfZsNJM());
            m35823jtfZsNJMlC();
        } catch (Throwable th) {
            throw th;
        }
        return zM35814zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzfmn
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzfmu mo35820ixm() {
        return this.f39532EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzfmn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final synchronized boolean mo35821zyhKqkFVOX(zzfmx zzfmxVar) {
        zzfmm zzfmmVar = (zzfmm) this.f39534zyhKqkFVOX.get(zzfmxVar);
        if (zzfmmVar == null) {
            return true;
        }
        return zzfmmVar.m35812ixm() < this.f39532EcrQTnpuWeUzy.f39558jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m35823jtfZsNJMlC() {
        Parcelable.Creator<zzfmu> creator = zzfmu.CREATOR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30149YbLdHgwGPDjt)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            zzfmu zzfmuVar = this.f39532EcrQTnpuWeUzy;
            sb.append(zzfmuVar.f39550RSAaY);
            sb.append(" PoolCollection");
            sb.append(this.f39533ixm.m35830qkFVOXoBRSAaY());
            int i = 0;
            for (Map.Entry entry : this.f39534zyhKqkFVOX.entrySet()) {
                i++;
                sb.append(i);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append("#");
                sb.append(((zzfmx) entry.getKey()).hashCode());
                sb.append("    ");
                for (int i2 = 0; i2 < ((zzfmm) entry.getValue()).m35812ixm(); i2++) {
                    sb.append("[O]");
                }
                for (int iM35812ixm = ((zzfmm) entry.getValue()).m35812ixm(); iM35812ixm < zzfmuVar.f39558jtfZsNJMlC; iM35812ixm++) {
                    sb.append("[ ]");
                }
                sb.append("\n");
                sb.append(((zzfmm) entry.getValue()).m35816qkFVOXoBRSAaY());
                sb.append("\n");
            }
            while (i < zzfmuVar.f39557LdHgwGPDjtfZsNJM) {
                i++;
                sb.append(i);
                sb.append(".\n");
            }
            String string = sb.toString();
            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmn
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final zzfmx mo35822oBRSAaY(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, com.google.android.gms.ads.internal.client.zzx zzxVar) {
        zzfmu zzfmuVar = this.f39532EcrQTnpuWeUzy;
        return new zzfmy(zzmVar, str, new zzcbg(zzfmuVar.f39556EcrQTnpuWeUz).m32080zyhKqkFVOX().f31302fZsNJMl, zzfmuVar.f39547lCixm, zzxVar);
    }
}
