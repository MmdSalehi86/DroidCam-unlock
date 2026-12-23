package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzegc implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public zzcbd f37272LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzcaf f37273jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzcfw f37274hKqkFVOX = new zzcfw();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Object f37271EcrQTnpuWeUz = new Object();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f37269VOXoBRSAa = false;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f37270RSAaY = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m34743EcrQTnpuWeUzy(Context context, InterfaceFutureC0647g3 interfaceFutureC0647g3, Executor executor) {
        if (((Boolean) zzbki.f30492fZsNJMl.m31482oBRSAaY()).booleanValue() || ((Boolean) zzbki.f30495puWeUzyhK.m31482oBRSAaY()).booleanValue()) {
            zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3, new zzefz(context), executor);
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public void onConnectionSuspended(int i) {
        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Cannot connect to remote service, fallback to local instance.");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34744zyhKqkFVOX() {
        synchronized (this.f37271EcrQTnpuWeUz) {
            try {
                this.f37270RSAaY = true;
                if (this.f37273jtfZsNJMlC.m28413zyhKqkFVOX() || this.f37273jtfZsNJMlC.m28420jtfZsNJMlC()) {
                    this.f37273jtfZsNJMlC.mo27895lCixm();
                }
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public void mo28433Cixm(ConnectionResult connectionResult) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Disconnected from remote ad request service.");
        this.f37274hKqkFVOX.m32325ixm(new zzegr(1));
    }
}
