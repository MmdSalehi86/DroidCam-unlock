package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzfxo implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final long f40210lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f40211VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzbds f40212RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzfxg f40213zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f40214EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final LinkedBlockingQueue f40215LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final HandlerThread f40216jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzfyi f40217hKqkFVOX;

    public zzfxo(Context context, int i, zzbds zzbdsVar, String str, String str2, String str3, zzfxg zzfxgVar) {
        this.f40214EcrQTnpuWeUz = str;
        this.f40212RSAaY = zzbdsVar;
        this.f40211VOXoBRSAa = str2;
        this.f40213zyhKqkFVO = zzfxgVar;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.f40216jtfZsNJMlC = handlerThread;
        handlerThread.start();
        this.f40210lCixm = System.currentTimeMillis();
        zzfyi zzfyiVar = new zzfyi(context, handlerThread.getLooper(), this, this, 19621000);
        this.f40217hKqkFVOX = zzfyiVar;
        this.f40215LdHgwGPDjtfZsNJM = new LinkedBlockingQueue();
        zzfyiVar.m28421xm();
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        zzfyn zzfynVarM36521ixm = m36521ixm();
        if (zzfynVarM36521ixm != null) {
            try {
                zzfyu zzfyuVarM36554XoB = zzfynVarM36521ixm.m36554XoB(new zzfys(1, this.f40212RSAaY, this.f40214EcrQTnpuWeUz, this.f40211VOXoBRSAa));
                m36520RSAaYb(5011, this.f40210lCixm, null);
                this.f40215LdHgwGPDjtfZsNJM.put(zzfyuVarM36554XoB);
            } catch (Throwable th) {
                try {
                    m36520RSAaYb(2010, this.f40210lCixm, new Exception(th));
                } finally {
                    m36519EcrQTnpuWeUzy();
                    this.f40216jtfZsNJMlC.quit();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        try {
            m36520RSAaYb(4011, this.f40210lCixm, null);
            this.f40215LdHgwGPDjtfZsNJM.put(new zzfyu(null, 1));
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36519EcrQTnpuWeUzy() {
        zzfyi zzfyiVar = this.f40217hKqkFVOX;
        if (zzfyiVar != null) {
            if (zzfyiVar.m28413zyhKqkFVOX() || zzfyiVar.m28420jtfZsNJMlC()) {
                zzfyiVar.mo27895lCixm();
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m36520RSAaYb(int i, long j, Exception exc) {
        zzfxg zzfxgVar = this.f40213zyhKqkFVO;
        if (zzfxgVar != null) {
            zzfxgVar.mo36490ixm(i, System.currentTimeMillis() - j, exc);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfyn m36521ixm() {
        try {
            return this.f40217hKqkFVOX.m36550AaYbLdH();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfyu m36522zyhKqkFVOX(int i) {
        zzfyu zzfyuVar;
        try {
            zzfyuVar = (zzfyu) this.f40215LdHgwGPDjtfZsNJM.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            m36520RSAaYb(2009, this.f40210lCixm, e);
            zzfyuVar = null;
        }
        m36520RSAaYb(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS_VALUE, this.f40210lCixm, null);
        if (zzfyuVar != null) {
            if (zzfyuVar.f40264VOXoBRSAa == 7) {
                zzfxg.m36487qkFVOXoBRSAaY(3);
            } else {
                zzfxg.m36487qkFVOXoBRSAaY(2);
            }
        }
        return zzfyuVar == null ? new zzfyu(null, 1) : zzfyuVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo28433Cixm(ConnectionResult connectionResult) {
        try {
            m36520RSAaYb(4012, this.f40210lCixm, null);
            this.f40215LdHgwGPDjtfZsNJM.put(new zzfyu(null, 1));
        } catch (InterruptedException unused) {
        }
    }
}
