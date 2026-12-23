package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;

/* JADX INFO: loaded from: classes2.dex */
public final class zzoj extends zzor {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AlarmManager f48733RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Integer f48734jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzay f48735oBRSAaY;

    public zzoj(zzpf zzpfVar) {
        super(zzpfVar);
        this.f48733RSAaYb = (AlarmManager) this.f48345zyhKqkFVOX.mo45158oBRSAaY().getSystemService("alarm");
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    private final void m45411EcrQTnpuWeU() {
        JobScheduler jobScheduler = (JobScheduler) this.f48345zyhKqkFVOX.mo45158oBRSAaY().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(m45412zyhKqkFVOX());
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    private final int m45412zyhKqkFVOX() {
        if (this.f48734jtfZsNJMlC == null) {
            this.f48734jtfZsNJMlC = Integer.valueOf("measurement".concat(String.valueOf(this.f48345zyhKqkFVOX.mo45158oBRSAaY().getPackageName())).hashCode());
        }
        return this.f48734jtfZsNJMlC.intValue();
    }

    @Override // com.google.android.gms.measurement.internal.zzor
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo44655DjtfZs() {
        AlarmManager alarmManager = this.f48733RSAaYb;
        if (alarmManager != null) {
            alarmManager.cancel(m45416OXoBRSAaYbL());
        }
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        m45411EcrQTnpuWeU();
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzay m45413RSAaYbLdHgwGP() {
        if (this.f48735oBRSAaY == null) {
            this.f48735oBRSAaY = new zzoi(this, this.f48736EcrQTnpuWeUzy.m45503zyhK());
        }
        return this.f48735oBRSAaY;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m45414qkFVOXoB(long j) {
        m45418fZsNJMl();
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.mo45146ixm();
        Context contextMo45158oBRSAaY = zzibVar.mo45158oBRSAaY();
        if (!zzpo.m45598JMlC(contextMo45158oBRSAaY)) {
            zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Receiver not registered/enabled");
        }
        if (!zzpo.m45594zyhKqkFVO(contextMo45158oBRSAaY, false)) {
            zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Service not registered/enabled");
        }
        m45415zyhKq();
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Scheduling upload, millis", Long.valueOf(j));
        long jMo28735EcrQTnpuWeUzy = zzibVar.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy() + j;
        zzibVar.m45141sNJMlCixm();
        if (j < Math.max(0L, ((Long) zzfx.f47963YbLdHgw.m44837EcrQTnpuWeUzy(null)).longValue()) && !m45413RSAaYbLdHgwGP().m44791ixm()) {
            m45413RSAaYbLdHgwGP().m44789EcrQTnpuWeUzy(j);
        }
        zzibVar.mo45146ixm();
        if (Build.VERSION.SDK_INT < 24) {
            AlarmManager alarmManager = this.f48733RSAaYb;
            if (alarmManager != null) {
                zzibVar.m45141sNJMlCixm();
                alarmManager.setInexactRepeating(2, jMo28735EcrQTnpuWeUzy, Math.max(((Long) zzfx.f47919EcrQTnpuWeU.m44837EcrQTnpuWeUzy(null)).longValue(), j), m45416OXoBRSAaYbL());
                return;
            }
            return;
        }
        Context contextMo45158oBRSAaY2 = zzibVar.mo45158oBRSAaY();
        ComponentName componentName = new ComponentName(contextMo45158oBRSAaY2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iM45412zyhKqkFVOX = m45412zyhKqkFVOX();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        com.google.android.gms.internal.measurement.zzch.m42349zyhKqkFVOX(contextMo45158oBRSAaY2, new JobInfo.Builder(iM45412zyhKqkFVOX, componentName).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m45415zyhKq() {
        m45418fZsNJMl();
        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Unscheduling upload");
        AlarmManager alarmManager = this.f48733RSAaYb;
        if (alarmManager != null) {
            alarmManager.cancel(m45416OXoBRSAaYbL());
        }
        m45413RSAaYbLdHgwGP().m44790RSAaYb();
        if (Build.VERSION.SDK_INT >= 24) {
            m45411EcrQTnpuWeU();
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final PendingIntent m45416OXoBRSAaYbL() {
        Context contextMo45158oBRSAaY = this.f48345zyhKqkFVOX.mo45158oBRSAaY();
        return PendingIntent.getBroadcast(contextMo45158oBRSAaY, 0, new Intent().setClassName(contextMo45158oBRSAaY, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.zzcg.f46249zyhKqkFVOX);
    }
}
