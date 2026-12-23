package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeju {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f37461EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final VersionInfoParcel f37462RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzeiz f37463ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbhp f37464zyhKqkFVOX;

    public zzeju(Context context, VersionInfoParcel versionInfoParcel, zzbhp zzbhpVar, zzeiz zzeizVar) {
        this.f37461EcrQTnpuWeUzy = context;
        this.f37462RSAaYb = versionInfoParcel;
        this.f37464zyhKqkFVOX = zzbhpVar;
        this.f37463ixm = zzeizVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ Void m34851EcrQTnpuWeUzy(boolean z, SQLiteDatabase sQLiteDatabase) {
        if (z) {
            this.f37461EcrQTnpuWeUzy.deleteDatabase("OfflineUpload.db");
        } else {
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(zzbhv.zzaf.zza.m31134zyhKq(cursorQuery.getBlob(cursorQuery.getColumnIndexOrThrow("serialized_proto_data"))));
                } catch (zziet e) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Unable to deserialize proto from offline signals database:");
                    com.google.android.gms.ads.internal.util.client.zzo.m27055ixm(e.getMessage());
                }
            }
            cursorQuery.close();
            Context context = this.f37461EcrQTnpuWeUzy;
            zzbhv.zzaf.zzc zzcVarM31114SAaYbLdH = zzbhv.zzaf.m31114SAaYbLdH();
            zzcVarM31114SAaYbLdH.m31184Cixm(context.getPackageName());
            zzcVarM31114SAaYbLdH.m31181XoBRSAaYbLdHgw(Build.MODEL);
            zzcVarM31114SAaYbLdH.m31179xb13f1487(zzejo.m34843ixm(sQLiteDatabase, 0));
            zzcVarM31114SAaYbLdH.m31180OXoBRS(arrayList);
            zzcVarM31114SAaYbLdH.m31186VOXoBRSAaYb(zzejo.m34843ixm(sQLiteDatabase, 1));
            zzcVarM31114SAaYbLdH.m31185YbLdHgw(zzejo.m34843ixm(sQLiteDatabase, 3));
            zzcVarM31114SAaYbLdH.m31183sNJMlCixm(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
            zzcVarM31114SAaYbLdH.m31182eUzyhK(zzejo.m34841RSAaYb(sQLiteDatabase, 2));
            final zzbhv.zzaf zzafVar = (zzbhv.zzaf) zzcVarM31114SAaYbLdH.m39587LdHgwGPDjtfZsNJM();
            int size = arrayList.size();
            long jM31141LdHgwGPDj = 0;
            for (int i2 = 0; i2 < size; i2++) {
                zzbhv.zzaf.zza zzaVar = (zzbhv.zzaf.zza) arrayList.get(i2);
                if (zzaVar.m31163x9b5a29ab() == zzbhv.zzq.ENUM_TRUE && zzaVar.m31141LdHgwGPDj() > jM31141LdHgwGPDj) {
                    jM31141LdHgwGPDj = zzaVar.m31141LdHgwGPDj();
                }
            }
            if (jM31141LdHgwGPDj != 0) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("value", Long.valueOf(jM31141LdHgwGPDj));
                sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
            }
            zzbhp zzbhpVar = this.f37464zyhKqkFVOX;
            zzbhpVar.m31076EcrQTnpuWeUzy(new zzbho() { // from class: com.google.android.gms.internal.ads.zzejr
                @Override // com.google.android.gms.internal.ads.zzbho
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final /* synthetic */ void mo31074zyhKqkFVOX(zzbhv.zzt.zza zzaVar2) {
                    zzaVar2.m31329VOXoBRSAaYb(zzafVar);
                }
            });
            VersionInfoParcel versionInfoParcel = this.f37462RSAaYb;
            zzbhv.zzar.zza zzaVarM31196JMlC = zzbhv.zzar.m31196JMlC();
            zzaVarM31196JMlC.m31205Cixm(versionInfoParcel.f24338EcrQTnpuWeUz);
            zzaVarM31196JMlC.m31203XoBRSAaYbLdHgw(versionInfoParcel.f24336VOXoBRSAa);
            zzaVarM31196JMlC.m31204eUzyhK(true == versionInfoParcel.f24337RSAaY ? 0 : 2);
            final zzbhv.zzar zzarVar = (zzbhv.zzar) zzaVarM31196JMlC.m39587LdHgwGPDjtfZsNJM();
            zzbhpVar.m31076EcrQTnpuWeUzy(new zzbho() { // from class: com.google.android.gms.internal.ads.zzejs
                @Override // com.google.android.gms.internal.ads.zzbho
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final /* synthetic */ void mo31074zyhKqkFVOX(zzbhv.zzt.zza zzaVar2) {
                    zzbhv.zzm.zza zzaVar3 = (zzbhv.zzm.zza) zzaVar2.m31324eUzyhK().m39622zyhKq();
                    zzaVar3.m31286XoBRSAaYbLdHgw(zzarVar);
                    zzaVar2.m31328YbLdHgw(zzaVar3);
                }
            });
            zzbhpVar.m31078ixm(10004);
            zzejo.m34840EcrQTnpuWeUzy(sQLiteDatabase);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34852zyhKqkFVOX(final boolean z) {
        try {
            this.f37463ixm.m34811zyhKqkFVOX(new zzfok() { // from class: com.google.android.gms.internal.ads.zzejt
                @Override // com.google.android.gms.internal.ads.zzfok
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ Object mo33448RSAaYb(Object obj) {
                    this.f37460zyhKqkFVOX.m34851EcrQTnpuWeUzy(z, (SQLiteDatabase) obj);
                    return null;
                }
            });
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Error in offline signals database startup: ".concat(strValueOf));
        }
    }
}
