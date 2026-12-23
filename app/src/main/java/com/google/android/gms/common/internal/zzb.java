package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
final class zzb extends com.google.android.gms.internal.common.zzg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ BaseGmsClient f25848EcrQTnpuWeUzy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzb(BaseGmsClient baseGmsClient, Looper looper) {
        super(looper);
        java.util.Objects.requireNonNull(baseGmsClient);
        this.f25848EcrQTnpuWeUzy = baseGmsClient;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final boolean m28629EcrQTnpuWeUzy(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final void m28630zyhKqkFVOX(Message message) {
        zzc zzcVar = (zzc) message.obj;
        if (zzcVar != null) {
            zzcVar.m28633ixm();
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        BaseGmsClient baseGmsClient = this.f25848EcrQTnpuWeUzy;
        if (baseGmsClient.f25672.get() != message.arg1) {
            if (m28629EcrQTnpuWeUzy(message)) {
                m28630zyhKqkFVOX(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !baseGmsClient.m28432hKqkFVOX()) || message.what == 5)) && !baseGmsClient.m28420jtfZsNJMlC()) {
            m28630zyhKqkFVOX(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            baseGmsClient.m28379hKqkFVOXoB(new ConnectionResult(message.arg2));
            if (baseGmsClient.m28398SAaYbLdH() && !baseGmsClient.m28431jtfZsNJMl()) {
                baseGmsClient.m28383(3, null);
                return;
            }
            ConnectionResult connectionResultM28381EcrQTnpuW = baseGmsClient.m28381EcrQTnpuW() != null ? baseGmsClient.m28381EcrQTnpuW() : new ConnectionResult(8);
            baseGmsClient.f25674OXoBRS.mo28159zyhKqkFVOX(connectionResultM28381EcrQTnpuW);
            baseGmsClient.m28407sNJMlCixm(connectionResultM28381EcrQTnpuW);
            return;
        }
        if (i2 == 5) {
            ConnectionResult connectionResultM28381EcrQTnpuW2 = baseGmsClient.m28381EcrQTnpuW() != null ? baseGmsClient.m28381EcrQTnpuW() : new ConnectionResult(8);
            baseGmsClient.f25674OXoBRS.mo28159zyhKqkFVOX(connectionResultM28381EcrQTnpuW2);
            baseGmsClient.m28407sNJMlCixm(connectionResultM28381EcrQTnpuW2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            baseGmsClient.f25674OXoBRS.mo28159zyhKqkFVOX(connectionResult);
            baseGmsClient.m28407sNJMlCixm(connectionResult);
            return;
        }
        if (i2 == 6) {
            baseGmsClient.m28383(5, null);
            if (baseGmsClient.m28396kFVOXoBRSAaY() != null) {
                baseGmsClient.m28396kFVOXoBRSAaY().onConnectionSuspended(message.arg2);
            }
            baseGmsClient.m28389zyhKq(message.arg2);
            baseGmsClient.m28406Cixm(5, 1, null);
            return;
        }
        if (i2 == 2 && !baseGmsClient.m28413zyhKqkFVOX()) {
            m28630zyhKqkFVOX(message);
            return;
        }
        if (m28629EcrQTnpuWeUzy(message)) {
            ((zzc) message.obj).m28631EcrQTnpuWeUzy();
            return;
        }
        int i3 = message.what;
        StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 34);
        sb.append("Don't know how to handle message: ");
        sb.append(i3);
        Log.wtf("GmsClient", sb.toString(), new Exception());
    }
}
