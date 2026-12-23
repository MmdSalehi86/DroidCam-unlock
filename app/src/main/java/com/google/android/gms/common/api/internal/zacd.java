package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
final class zacd implements OnCompleteListener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f25499EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f25500RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ApiKey f25501ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final GoogleApiManager f25502zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f25503oBRSAaY;

    public zacd(GoogleApiManager googleApiManager, int i, ApiKey apiKey, long j, long j2, String str, String str2) {
        this.f25502zyhKqkFVOX = googleApiManager;
        this.f25499EcrQTnpuWeUzy = i;
        this.f25501ixm = apiKey;
        this.f25500RSAaYb = j;
        this.f25503oBRSAaY = j2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static ConnectionTelemetryConfiguration m28272EcrQTnpuWeUzy(zabq zabqVar, BaseGmsClient baseGmsClient, int i) {
        int[] iArrM28451AaYbLdH;
        int[] iArrM28455oBRSAaYb;
        ConnectionTelemetryConfiguration connectionTelemetryConfigurationM28411YbLdHgw = baseGmsClient.m28411YbLdHgw();
        if (connectionTelemetryConfigurationM28411YbLdHgw == null || !connectionTelemetryConfigurationM28411YbLdHgw.m28452xm() || ((iArrM28451AaYbLdH = connectionTelemetryConfigurationM28411YbLdHgw.m28451AaYbLdH()) != null ? !ArrayUtils.m28727zyhKqkFVOX(iArrM28451AaYbLdH, i) : !((iArrM28455oBRSAaYb = connectionTelemetryConfigurationM28411YbLdHgw.m28455oBRSAaYb()) == null || !ArrayUtils.m28727zyhKqkFVOX(iArrM28455oBRSAaYb, i))) || zabqVar.m28255zyhKqkFVOX() >= connectionTelemetryConfigurationM28411YbLdHgw.m28450x30d4d93a()) {
            return null;
        }
        return connectionTelemetryConfigurationM28411YbLdHgw;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zacd m28273zyhKqkFVOX(GoogleApiManager googleApiManager, int i, ApiKey apiKey) {
        boolean zM28500xm;
        if (!googleApiManager.m28041RSAaYb()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationM28497zyhKqkFVOX = RootTelemetryConfigManager.m28495EcrQTnpuWeUzy().m28497zyhKqkFVOX();
        if (rootTelemetryConfigurationM28497zyhKqkFVOX == null) {
            zM28500xm = true;
        } else {
            if (!rootTelemetryConfigurationM28497zyhKqkFVOX.m28502oBRSAaYb()) {
                return null;
            }
            zM28500xm = rootTelemetryConfigurationM28497zyhKqkFVOX.m28500xm();
            zabq zabqVarM28048DjtfZsNJMl = googleApiManager.m28048DjtfZsNJMl(apiKey);
            if (zabqVarM28048DjtfZsNJMl != null) {
                if (!(zabqVarM28048DjtfZsNJMl.m28244ixm() instanceof BaseGmsClient)) {
                    return null;
                }
                BaseGmsClient baseGmsClient = (BaseGmsClient) zabqVarM28048DjtfZsNJMl.m28244ixm();
                if (baseGmsClient.m28386xb13f1487() && !baseGmsClient.m28420jtfZsNJMlC()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationM28272EcrQTnpuWeUzy = m28272EcrQTnpuWeUzy(zabqVarM28048DjtfZsNJMl, baseGmsClient, i);
                    if (connectionTelemetryConfigurationM28272EcrQTnpuWeUzy == null) {
                        return null;
                    }
                    zabqVarM28048DjtfZsNJMl.m28238zyhKqkFVO();
                    zM28500xm = connectionTelemetryConfigurationM28272EcrQTnpuWeUzy.m28453qkFVOXoB();
                }
            }
        }
        return new zacd(googleApiManager, i, apiKey, zM28500xm ? System.currentTimeMillis() : 0L, zM28500xm ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a A[PHI: r9
  0x009a: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x0098, B:44:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        zabq zabqVarM28048DjtfZsNJMl;
        int iM28501qkFVOXoB;
        int i;
        int i2;
        int iM27821AaYbLdH;
        long j;
        long j2;
        if (this.f25502zyhKqkFVOX.m28041RSAaYb()) {
            RootTelemetryConfiguration rootTelemetryConfigurationM28497zyhKqkFVOX = RootTelemetryConfigManager.m28495EcrQTnpuWeUzy().m28497zyhKqkFVOX();
            if ((rootTelemetryConfigurationM28497zyhKqkFVOX == null || rootTelemetryConfigurationM28497zyhKqkFVOX.m28502oBRSAaYb()) && (zabqVarM28048DjtfZsNJMl = this.f25502zyhKqkFVOX.m28048DjtfZsNJMl(this.f25501ixm)) != null && (zabqVarM28048DjtfZsNJMl.m28244ixm() instanceof BaseGmsClient)) {
                BaseGmsClient baseGmsClient = (BaseGmsClient) zabqVarM28048DjtfZsNJMl.m28244ixm();
                int i3 = 0;
                boolean zM28500xm = this.f25500RSAaYb > 0;
                int iM28395zyhKqkFVO = baseGmsClient.m28395zyhKqkFVO();
                int iM27985AaYbLdH = 100;
                if (rootTelemetryConfigurationM28497zyhKqkFVOX != null) {
                    zM28500xm &= rootTelemetryConfigurationM28497zyhKqkFVOX.m28500xm();
                    int iM28498x30d4d93a = rootTelemetryConfigurationM28497zyhKqkFVOX.m28498x30d4d93a();
                    int iM28499AaYbLdH = rootTelemetryConfigurationM28497zyhKqkFVOX.m28499AaYbLdH();
                    iM28501qkFVOXoB = rootTelemetryConfigurationM28497zyhKqkFVOX.m28501qkFVOXoB();
                    if (baseGmsClient.m28386xb13f1487() && !baseGmsClient.m28420jtfZsNJMlC()) {
                        ConnectionTelemetryConfiguration connectionTelemetryConfigurationM28272EcrQTnpuWeUzy = m28272EcrQTnpuWeUzy(zabqVarM28048DjtfZsNJMl, baseGmsClient, this.f25499EcrQTnpuWeUzy);
                        if (connectionTelemetryConfigurationM28272EcrQTnpuWeUzy == null) {
                            return;
                        }
                        boolean z = connectionTelemetryConfigurationM28272EcrQTnpuWeUzy.m28453qkFVOXoB() && this.f25500RSAaYb > 0;
                        iM28499AaYbLdH = connectionTelemetryConfigurationM28272EcrQTnpuWeUzy.m28450x30d4d93a();
                        zM28500xm = z;
                    }
                    i2 = iM28498x30d4d93a;
                    i = iM28499AaYbLdH;
                } else {
                    iM28501qkFVOXoB = 0;
                    i = 100;
                    i2 = 5000;
                }
                GoogleApiManager googleApiManager = this.f25502zyhKqkFVOX;
                int iElapsedRealtime = -1;
                if (task.isSuccessful()) {
                    iM27821AaYbLdH = 0;
                } else if (task.isCanceled()) {
                    i3 = iM27985AaYbLdH;
                    iM27821AaYbLdH = -1;
                } else {
                    Exception exception = task.getException();
                    if (exception instanceof ApiException) {
                        Status statusM27909zyhKqkFVOX = ((ApiException) exception).m27909zyhKqkFVOX();
                        iM27985AaYbLdH = statusM27909zyhKqkFVOX.m27985AaYbLdH();
                        ConnectionResult connectionResultM27984x30d4d93a = statusM27909zyhKqkFVOX.m27984x30d4d93a();
                        if (connectionResultM27984x30d4d93a == null) {
                            i3 = iM27985AaYbLdH;
                            iM27821AaYbLdH = -1;
                        } else {
                            iM27821AaYbLdH = connectionResultM27984x30d4d93a.m27821AaYbLdH();
                            i3 = iM27985AaYbLdH;
                        }
                    } else {
                        i3 = 101;
                        iM27821AaYbLdH = -1;
                    }
                }
                if (zM28500xm) {
                    long j3 = this.f25500RSAaYb;
                    long j4 = this.f25503oBRSAaY;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                    j2 = jCurrentTimeMillis;
                    j = j3;
                } else {
                    j = 0;
                    j2 = 0;
                }
                googleApiManager.m28056jtfZsNJMlC(new MethodInvocation(this.f25499EcrQTnpuWeUzy, i3, iM27821AaYbLdH, j, j2, null, null, iM28395zyhKqkFVO, iElapsedRealtime), iM28501qkFVOXoB, i2, i);
            }
        }
    }
}
