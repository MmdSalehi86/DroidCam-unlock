package com.google.android.gms.measurement.internal;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.Build;
import android.os.PersistableBundle;
import com.google.android.gms.common.internal.Preconditions;
import com.inmobi.ads.listeners.MDga.pMSxj;

/* JADX INFO: loaded from: classes2.dex */
public final class zzlp extends zzg {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public JobScheduler f48516ixm;

    public zzlp(zzib zzibVar) {
        super(zzibVar);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int m45280EcrQTnpuWeU() {
        return "measurement-client".concat(String.valueOf(this.f48345zyhKqkFVOX.mo45158oBRSAaY().getPackageName())).hashCode();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo44867qkFVOXoB() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo44869zyhKq() {
        this.f48516ixm = (JobScheduler) this.f48345zyhKqkFVOX.mo45158oBRSAaY().getSystemService("jobscheduler");
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final com.google.android.gms.internal.measurement.zzin m45282zyhKqkFVOX() {
        m44865fZsNJMl();
        mo44836puWeUzyhK();
        if (this.f48516ixm == null) {
            return com.google.android.gms.internal.measurement.zzin.MISSING_JOB_SCHEDULER;
        }
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (!zzibVar.m45141sNJMlCixm().m44694VOXoBRSAaYb()) {
            return com.google.android.gms.internal.measurement.zzin.f46416ZsNJMlCixm;
        }
        zzib zzibVar2 = this.f48345zyhKqkFVOX;
        if (zzibVar2.m45142OXoBRSAa().m44876lCixm() < 119000) {
            return com.google.android.gms.internal.measurement.zzin.SDK_TOO_OLD;
        }
        if (!zzpo.m45590lCixm(zzibVar.mo45158oBRSAaY(), "com.google.android.gms.measurement.AppMeasurementJobService")) {
            return com.google.android.gms.internal.measurement.zzin.MEASUREMENT_SERVICE_NOT_ENABLED;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return !zzibVar2.m45137XoBRSAaYbLdHgw().m45361hKqkFVOX() ? com.google.android.gms.internal.measurement.zzin.NON_PLAY_MODE : com.google.android.gms.internal.measurement.zzin.CLIENT_UPLOAD_ELIGIBLE;
        }
        return com.google.android.gms.internal.measurement.zzin.ANDROID_TOO_OLD;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m45281RSAaYbLdHgwGP(long j) {
        String str;
        m44865fZsNJMl();
        mo44836puWeUzyhK();
        JobScheduler jobScheduler = this.f48516ixm;
        if (jobScheduler != null && jobScheduler.getPendingJob(m45280EcrQTnpuWeU()) != null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        com.google.android.gms.internal.measurement.zzin zzinVarM45282zyhKqkFVOX = m45282zyhKqkFVOX();
        if (zzinVarM45282zyhKqkFVOX == com.google.android.gms.internal.measurement.zzin.CLIENT_UPLOAD_ELIGIBLE) {
            zzib zzibVar = this.f48345zyhKqkFVOX;
            zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Scheduling Scion upload, millis", Long.valueOf(j));
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("action", pMSxj.BcKyJXao);
            int iSchedule = ((JobScheduler) Preconditions.m28484qkFVOXoB(this.f48516ixm)).schedule(new JobInfo.Builder(m45280EcrQTnpuWeU(), new ComponentName(zzibVar.mo45158oBRSAaY(), "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build());
            zzgr zzgrVarM44922sNJMlCixm = zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm();
            if (iSchedule == 1) {
                str = "SUCCESS";
            } else {
                str = "FAILURE";
            }
            zzgrVarM44922sNJMlCixm.m44908EcrQTnpuWeUzy("[sgtm] Scion upload job scheduled with result", str);
            return;
        }
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("[sgtm] Not eligible for Scion upload", zzinVarM45282zyhKqkFVOX.name());
    }
}
