package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzfxm implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f40205VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final LinkedBlockingQueue f40206RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f40207EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final HandlerThread f40208LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzfyi f40209hKqkFVOX;

    public zzfxm(Context context, String str, String str2) {
        this.f40207EcrQTnpuWeUz = str;
        this.f40205VOXoBRSAa = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.f40208LdHgwGPDjtfZsNJM = handlerThread;
        handlerThread.start();
        zzfyi zzfyiVar = new zzfyi(context, handlerThread.getLooper(), this, this, 9200000);
        this.f40209hKqkFVOX = zzfyiVar;
        this.f40206RSAaY = new LinkedBlockingQueue();
        zzfyiVar.m28421xm();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzaym m36514ixm() {
        zzaxm zzaxmVarM30494hKqkFVOXoB = zzaym.m30494hKqkFVOXoB();
        zzaxmVarM30494hKqkFVOXoB.m30384fZsNJMlCix(32768L);
        return (zzaym) zzaxmVarM30494hKqkFVOXoB.m39587LdHgwGPDjtfZsNJM();
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzfyn zzfynVarM36516RSAaYb = m36516RSAaYb();
        if (zzfynVarM36516RSAaYb != null) {
            try {
                try {
                    this.f40206RSAaY.put(zzfynVarM36516RSAaYb.m36555ZsNJMlCi(new zzfyj(this.f40207EcrQTnpuWeUz, this.f40205VOXoBRSAa)).m36552x30d4d93a());
                } catch (Throwable unused) {
                    this.f40206RSAaY.put(m36514ixm());
                }
            } catch (InterruptedException unused2) {
            } finally {
                m36515EcrQTnpuWeUzy();
                this.f40208LdHgwGPDjtfZsNJM.quit();
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        try {
            this.f40206RSAaY.put(m36514ixm());
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36515EcrQTnpuWeUzy() {
        zzfyi zzfyiVar = this.f40209hKqkFVOX;
        if (zzfyiVar != null) {
            if (zzfyiVar.m28413zyhKqkFVOX() || zzfyiVar.m28420jtfZsNJMlC()) {
                zzfyiVar.mo27895lCixm();
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfyn m36516RSAaYb() {
        try {
            return this.f40209hKqkFVOX.m36550AaYbLdH();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzaym m36517zyhKqkFVOX(int i) {
        zzaym zzaymVar;
        try {
            zzaymVar = (zzaym) this.f40206RSAaY.poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            zzaymVar = null;
        }
        return zzaymVar == null ? m36514ixm() : zzaymVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo28433Cixm(ConnectionResult connectionResult) {
        try {
            this.f40206RSAaY.put(m36514ixm());
        } catch (InterruptedException unused) {
        }
    }
}
