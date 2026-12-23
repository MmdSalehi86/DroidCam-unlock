package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzejk implements zzhbt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzejl f37438EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ boolean f37439zyhKqkFVOX;

    public zzejk(zzejl zzejlVar, boolean z) {
        this.f37439zyhKqkFVOX = z;
        Objects.requireNonNull(zzejlVar);
        this.f37438EcrQTnpuWeUzy = zzejlVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* bridge */ /* synthetic */ void mo27618EcrQTnpuWeUzy(Object obj) {
        List listUnmodifiableList;
        List listAsList;
        final ArrayList arrayList;
        Iterator it;
        zzbhv.zzd.zza zzaVar;
        zzejl zzejlVar = this.f37438EcrQTnpuWeUzy;
        Bundle bundle = (Bundle) obj;
        if (zzejlVar.m34837zyhKqkFVOX()) {
            return;
        }
        Object obj2 = bundle.get("ad_types");
        if (!(obj2 instanceof List)) {
            if (obj2 instanceof String[]) {
                listAsList = Arrays.asList((String[]) obj2);
            } else {
                listUnmodifiableList = Collections.EMPTY_LIST;
            }
            arrayList = new ArrayList();
            it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                switch ((String) it.next()) {
                    case "banner":
                        zzaVar = zzbhv.zzd.zza.BANNER;
                        break;
                    case "native":
                        zzaVar = zzbhv.zzd.zza.NATIVE_APP_INSTALL;
                        break;
                    case "rewarded":
                        zzaVar = zzbhv.zzd.zza.REWARD_BASED_VIDEO_AD;
                        break;
                    case "interstitial":
                        zzaVar = zzbhv.zzd.zza.INTERSTITIAL;
                        break;
                    default:
                        zzaVar = zzbhv.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                        break;
                }
                arrayList.add(zzaVar);
            }
            final zzbhv.zzaf.zzd zzdVarM34831jtfZsNJMlC = zzejl.m34831jtfZsNJMlC(bundle);
            final zzbhv.zzab zzabVarM34835ixm = zzejlVar.m34835ixm(bundle);
            final boolean z = this.f37439zyhKqkFVOX;
            zzejlVar.f37446EcrQTnpuWeUzy.m34811zyhKqkFVOX(new zzfok() { // from class: com.google.android.gms.internal.ads.zzejj
                @Override // com.google.android.gms.internal.ads.zzfok
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ Object mo33448RSAaYb(Object obj3) {
                    zzejl zzejlVar2 = this.f37436zyhKqkFVOX.f37438EcrQTnpuWeUzy;
                    SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj3;
                    if (zzejlVar2.m34837zyhKqkFVOX()) {
                        return null;
                    }
                    zzbhv.zzaf.zzd zzdVar = zzdVarM34831jtfZsNJMlC;
                    zzbhv.zzab zzabVar = zzabVarM34835ixm;
                    ArrayList arrayList2 = arrayList;
                    boolean z2 = z;
                    byte[] bArrM34834RSAaYb = zzejlVar2.m34834RSAaYb(z2, arrayList2, zzabVar, zzdVar);
                    zzejo.m34846jtfZsNJMlC(sQLiteDatabase, z2, true);
                    zzejo.m34848oBRSAaY(sQLiteDatabase, zzejlVar2.m34836oBRSAaY().m34818EcrQTnpuWeUzy(), bArrM34834RSAaYb);
                    return null;
                }
            });
        }
        listAsList = (List) obj2;
        ArrayList arrayList2 = new ArrayList(listAsList.size());
        for (Object obj3 : listAsList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        arrayList = new ArrayList();
        it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            switch ((String) it.next()) {
                case -1396342996:
                    if (!r2.equals("banner")) {
                        zzaVar = zzbhv.zzd.zza.BANNER;
                    } else {
                        zzaVar = zzbhv.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -1052618729:
                    if (!r2.equals("native")) {
                        zzaVar = zzbhv.zzd.zza.NATIVE_APP_INSTALL;
                    } else {
                        zzaVar = zzbhv.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case -239580146:
                    if (!r2.equals("rewarded")) {
                        zzaVar = zzbhv.zzd.zza.REWARD_BASED_VIDEO_AD;
                    } else {
                        zzaVar = zzbhv.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                case 604727084:
                    if (!r2.equals("interstitial")) {
                        zzaVar = zzbhv.zzd.zza.INTERSTITIAL;
                    } else {
                        zzaVar = zzbhv.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    }
                    break;
                default:
                    zzaVar = zzbhv.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                    break;
            }
            arrayList.add(zzaVar);
        }
        final zzbhv.zzaf.zzd zzdVarM34831jtfZsNJMlC2 = zzejl.m34831jtfZsNJMlC(bundle);
        final zzbhv.zzab zzabVarM34835ixm2 = zzejlVar.m34835ixm(bundle);
        final boolean z2 = this.f37439zyhKqkFVOX;
        zzejlVar.f37446EcrQTnpuWeUzy.m34811zyhKqkFVOX(new zzfok() { // from class: com.google.android.gms.internal.ads.zzejj
            @Override // com.google.android.gms.internal.ads.zzfok
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ Object mo33448RSAaYb(Object obj4) {
                zzejl zzejlVar2 = this.f37436zyhKqkFVOX.f37438EcrQTnpuWeUzy;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj4;
                if (zzejlVar2.m34837zyhKqkFVOX()) {
                    return null;
                }
                zzbhv.zzaf.zzd zzdVar = zzdVarM34831jtfZsNJMlC2;
                zzbhv.zzab zzabVar = zzabVarM34835ixm2;
                ArrayList arrayList3 = arrayList;
                boolean z3 = z2;
                byte[] bArrM34834RSAaYb = zzejlVar2.m34834RSAaYb(z3, arrayList3, zzabVar, zzdVar);
                zzejo.m34846jtfZsNJMlC(sQLiteDatabase, z3, true);
                zzejo.m34848oBRSAaY(sQLiteDatabase, zzejlVar2.m34836oBRSAaY().m34818EcrQTnpuWeUzy(), bArrM34834RSAaYb);
                return null;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzhbt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo27619zyhKqkFVOX(Throwable th) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Failed to get signals bundle");
    }
}
