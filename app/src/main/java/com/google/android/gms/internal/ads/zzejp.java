package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public final class zzejp implements zzfpl {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzejh f37453EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzejd f37454hKqkFVOX;

    public zzejp(zzejd zzejdVar, zzejh zzejhVar) {
        this.f37454hKqkFVOX = zzejdVar;
        this.f37453EcrQTnpuWeUz = zzejhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfpl
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo34376EcrQTnpuWeU(zzfpe zzfpeVar, String str, Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30114vIEcrQ)).booleanValue() && zzfpe.RENDERER == zzfpeVar) {
            zzejd zzejdVar = this.f37454hKqkFVOX;
            if (zzejdVar.m34823puWeUzyhK() != 0) {
                zzejdVar.m34821lCixm(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - zzejdVar.m34823puWeUzyhK());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfpl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo34377zyhKqkFVOX(zzfpe zzfpeVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30114vIEcrQ)).booleanValue() && zzfpe.RENDERER == zzfpeVar) {
            zzejd zzejdVar = this.f37454hKqkFVOX;
            if (zzejdVar.m34823puWeUzyhK() != 0) {
                zzejdVar.m34821lCixm(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - zzejdVar.m34823puWeUzyhK());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfpl
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo34378YbLdHgwGPDjtfZsN(zzfpe zzfpeVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzfpl
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo34379zyhKq(zzfpe zzfpeVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30114vIEcrQ)).booleanValue()) {
            if (zzfpe.RENDERER == zzfpeVar) {
                this.f37454hKqkFVOX.m34826qkFVOXoBRSAaY(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy());
                return;
            }
            if (zzfpe.PRELOADED_LOADER == zzfpeVar || zzfpe.SERVER_TRANSACTION == zzfpeVar) {
                zzejd zzejdVar = this.f37454hKqkFVOX;
                zzejdVar.m34824zyhKqkFVOX(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy());
                final zzejh zzejhVar = this.f37453EcrQTnpuWeUz;
                final long jM34818EcrQTnpuWeUzy = zzejdVar.m34818EcrQTnpuWeUzy();
                zzejhVar.f37446EcrQTnpuWeUzy.m34811zyhKqkFVOX(new zzfok() { // from class: com.google.android.gms.internal.ads.zzejg
                    @Override // com.google.android.gms.internal.ads.zzfok
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ Object mo33448RSAaYb(Object obj) {
                        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                        if (zzejhVar.m34837zyhKqkFVOX()) {
                            return null;
                        }
                        long j = jM34818EcrQTnpuWeUzy;
                        zzbhv.zzaf.zza.C0112zza c0112zzaM31133JMlC = zzbhv.zzaf.zza.m31133JMlC();
                        c0112zzaM31133JMlC.m31177VOXoBRSAaYb(j);
                        byte[] bArrM39282fZsNJMl = ((zzbhv.zzaf.zza) c0112zzaM31133JMlC.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl();
                        zzejo.m34846jtfZsNJMlC(sQLiteDatabase, false, false);
                        zzejo.m34848oBRSAaY(sQLiteDatabase, j, bArrM39282fZsNJMl);
                        return null;
                    }
                });
            }
        }
    }
}
