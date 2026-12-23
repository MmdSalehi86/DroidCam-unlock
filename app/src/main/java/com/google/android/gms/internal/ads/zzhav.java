package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhav extends zzhbn implements Runnable {

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final /* synthetic */ int f42045EcrQTnpuWeU = 0;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public InterfaceFutureC0647g3 f42046lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Object f42047ZsNJMlCixm;

    public zzhav(InterfaceFutureC0647g3 interfaceFutureC0647g3, Object obj) {
        interfaceFutureC0647g3.getClass();
        this.f42046lCixm = interfaceFutureC0647g3;
        this.f42047ZsNJMlCixm = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f42046lCixm;
        Object obj = this.f42047ZsNJMlCixm;
        if ((isCancelled() | (interfaceFutureC0647g3 == null)) || (obj == null)) {
            return;
        }
        this.f42046lCixm = null;
        if (interfaceFutureC0647g3.isCancelled()) {
            m37745xm(interfaceFutureC0647g3);
            return;
        }
        try {
            try {
                Object objMo37763zyhKqkFVO = mo37763zyhKqkFVO(obj, zzhbw.m37801DjtfZsNJMl(interfaceFutureC0647g3));
                this.f42047ZsNJMlCixm = null;
                mo37764jtfZsNJMlC(objMo37763zyhKqkFVO);
            } catch (Throwable th) {
                try {
                    zzhco.m37830zyhKqkFVOX(th);
                    mo36788YbLdHgwGPDjtfZsN(th);
                } finally {
                    this.f42047ZsNJMlCixm = null;
                }
            }
        } catch (Error e) {
            mo36788YbLdHgwGPDjtfZsN(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            mo36788YbLdHgwGPDjtfZsN(e2.getCause());
        } catch (Exception e3) {
            mo36788YbLdHgwGPDjtfZsN(e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo36786DjtfZs() {
        m37742sNJMlCixm(this.f42046lCixm);
        this.f42046lCixm = null;
        this.f42047ZsNJMlCixm = null;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public abstract Object mo37763zyhKqkFVO(Object obj, Object obj2);

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public abstract void mo37764jtfZsNJMlC(Object obj);

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final String mo36789zyhKq() {
        String string;
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f42046lCixm;
        Object obj = this.f42047ZsNJMlCixm;
        String strMo36789zyhKq = super.mo36789zyhKq();
        if (interfaceFutureC0647g3 != null) {
            String string2 = interfaceFutureC0647g3.toString();
            StringBuilder sb = new StringBuilder(string2.length() + 16);
            sb.append("inputFuture=[");
            sb.append(string2);
            sb.append("], ");
            string = sb.toString();
        } else {
            string = "";
        }
        if (obj == null) {
            if (strMo36789zyhKq != null) {
                return string.concat(strMo36789zyhKq);
            }
            return null;
        }
        int length = string.length();
        String string3 = obj.toString();
        StringBuilder sb2 = new StringBuilder(length + 10 + string3.length() + 1);
        sb2.append(string);
        sb2.append(KLiisXuGtUW.ZjDAv);
        sb2.append(string3);
        sb2.append("]");
        return sb2.toString();
    }
}
