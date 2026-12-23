package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzns {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f48696zyhKqkFVOX;

    public zzns(Context context) {
        Preconditions.m28484qkFVOXoB(context);
        this.f48696zyhKqkFVOX = context;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final boolean m45365fZsNJMl(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final void m45366lCixm(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45367EcrQTnpuWeUzy() {
        Log.v("FA", this.f48696zyhKqkFVOX.getClass().getSimpleName().concat(" is shutting down."));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final IBinder m45368RSAaYb(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzjc(zzpf.m45435lCixm(this.f48696zyhKqkFVOX), null);
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m45369ixm(final Intent intent, int i, final int i2) {
        if (intent == null) {
            Log.w("FA", JmghxPSwNM.HqG);
            return 2;
        }
        Context context = this.f48696zyhKqkFVOX;
        zzib zzibVarM45120xb13f1487 = zzib.m45120xb13f1487(context, null, null);
        final zzgt zzgtVarMo45150zyhKqkFVOX = zzibVarM45120xb13f1487.mo45150zyhKqkFVOX();
        String action = intent.getAction();
        zzibVarM45120xb13f1487.mo45146ixm();
        zzgtVarMo45150zyhKqkFVOX.m44922sNJMlCixm().m44910ixm("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            m45372YbLdHgwGPDjtfZsN(zzpf.m45435lCixm(context), new Runnable() { // from class: com.google.android.gms.measurement.internal.zznr
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f48695hKqkFVOX.m45373jtfZsNJMlC(i2, zzgtVarMo45150zyhKqkFVOX, intent);
                }
            });
        }
        return 2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ void m45370puWeUzyhK(JobParameters jobParameters) {
        Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        ((zzno) this.f48696zyhKqkFVOX).mo44634EcrQTnpuWeUzy(jobParameters, false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m45371zyhKqkFVOX() {
        Log.v("FA", this.f48696zyhKqkFVOX.getClass().getSimpleName().concat(" is starting up."));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m45372YbLdHgwGPDjtfZsN(zzpf zzpfVar, Runnable runnable) {
        zzpfVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zznn(this, zzpfVar, runnable));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m45373jtfZsNJMlC(int i, zzgt zzgtVar, Intent intent) {
        Context context = this.f48696zyhKqkFVOX;
        zzno zznoVar = (zzno) context;
        if (zznoVar.mo44635ZsNJMlCixm(i)) {
            zzgtVar.m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            zzib.m45120xb13f1487(context, null, null).mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Completed wakeful intent.");
            zznoVar.mo44637zyhKqkFVOX(intent);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m45374qkFVOXoBRSAaY(zzgt zzgtVar, JobParameters jobParameters) {
        zzgtVar.m44922sNJMlCixm().m44911zyhKqkFVOX("AppMeasurementJobService processed last upload request.");
        ((zzno) this.f48696zyhKqkFVOX).mo44634EcrQTnpuWeUzy(jobParameters, false);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m45375oBRSAaY(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            String str = (String) Preconditions.m28484qkFVOXoB(string);
            zzpf zzpfVarM45435lCixm = zzpf.m45435lCixm(this.f48696zyhKqkFVOX);
            final zzgt zzgtVarMo45150zyhKqkFVOX = zzpfVarM45435lCixm.mo45150zyhKqkFVOX();
            zzpfVarM45435lCixm.mo45146ixm();
            zzgtVarMo45150zyhKqkFVOX.m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Local AppMeasurementJobService called. action", str);
            m45372YbLdHgwGPDjtfZsN(zzpfVarM45435lCixm, new Runnable() { // from class: com.google.android.gms.measurement.internal.zznp
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f48689hKqkFVOX.m45374qkFVOXoBRSAaY(zzgtVarMo45150zyhKqkFVOX, jobParameters);
                }
            });
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        com.google.android.gms.internal.measurement.zzfb.m42363RSAaYbLdHgwGP(this.f48696zyhKqkFVOX, null).m42378EcrQTnpuWeUz(new Runnable() { // from class: com.google.android.gms.measurement.internal.zznq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48691hKqkFVOX.m45370puWeUzyhK(jobParameters);
            }
        });
        return true;
    }
}
