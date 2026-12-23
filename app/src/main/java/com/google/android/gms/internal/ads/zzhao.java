package com.google.android.gms.internal.ads;

import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzhao extends zzhbn implements Runnable {

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final /* synthetic */ int f42007Cixm = 0;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public InterfaceFutureC0647g3 f42008lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public Object f42009EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Class f42010ZsNJMlCixm;

    public zzhao(InterfaceFutureC0647g3 interfaceFutureC0647g3, Class cls, Object obj) {
        interfaceFutureC0647g3.getClass();
        this.f42008lCixm = interfaceFutureC0647g3;
        this.f42010ZsNJMlCixm = cls;
        this.f42009EcrQTnpuWeU = obj;
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo36786DjtfZs() {
        m37742sNJMlCixm(this.f42008lCixm);
        this.f42008lCixm = null;
        this.f42010ZsNJMlCixm = null;
        this.f42009EcrQTnpuWeU = null;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public abstract Object mo37730zyhKqkFVO(Object obj, Throwable th);

    @Override // com.google.android.gms.internal.ads.zzhap
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final String mo36789zyhKq() {
        String string;
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f42008lCixm;
        Class cls = this.f42010ZsNJMlCixm;
        Object obj = this.f42009EcrQTnpuWeU;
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
        if (cls == null || obj == null) {
            if (strMo36789zyhKq != null) {
                return string.concat(strMo36789zyhKq);
            }
            return null;
        }
        int length = string.length();
        String string3 = cls.toString();
        int length2 = string3.length();
        String string4 = obj.toString();
        StringBuilder sb2 = new StringBuilder(length + 15 + length2 + 13 + string4.length() + 1);
        sb2.append(string);
        sb2.append("exceptionType=[");
        sb2.append(string3);
        sb2.append("], fallback=[");
        sb2.append(string4);
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public abstract void mo37731jtfZsNJMlC(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM37801DjtfZsNJMl;
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f42008lCixm;
        Class cls = this.f42010ZsNJMlCixm;
        Object obj = this.f42009EcrQTnpuWeU;
        if (((obj == null) || ((interfaceFutureC0647g3 == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.f42008lCixm = null;
        try {
            th = interfaceFutureC0647g3 instanceof zzhcy ? ((zzhcy) interfaceFutureC0647g3).mo37744zyhKqkFVOX() : null;
            objM37801DjtfZsNJMl = th == null ? zzhbw.m37801DjtfZsNJMl(interfaceFutureC0647g3) : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(interfaceFutureC0647g3.getClass());
                String strValueOf2 = String.valueOf(e.getClass());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 19 + strValueOf2.length() + 16);
                sb.append("Future type ");
                sb.append(strValueOf);
                sb.append(" threw ");
                sb.append(strValueOf2);
                sb.append(RUOsaeAVubb.UqcLYwZqaJiYU);
                cause = new NullPointerException(sb.toString());
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            mo36787fZsNJMl(objM37801DjtfZsNJMl);
            return;
        }
        if (!cls.isInstance(th)) {
            m37745xm(interfaceFutureC0647g3);
            return;
        }
        try {
            Object objMo37730zyhKqkFVO = mo37730zyhKqkFVO(obj, th);
            this.f42010ZsNJMlCixm = null;
            this.f42009EcrQTnpuWeU = null;
            mo37731jtfZsNJMlC(objMo37730zyhKqkFVO);
        } catch (Throwable th2) {
            try {
                zzhco.m37830zyhKqkFVOX(th2);
                mo36788YbLdHgwGPDjtfZsN(th2);
            } finally {
                this.f42010ZsNJMlCixm = null;
                this.f42009EcrQTnpuWeU = null;
            }
        }
    }
}
