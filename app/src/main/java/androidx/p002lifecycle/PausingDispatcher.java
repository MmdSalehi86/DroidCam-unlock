package androidx.p002lifecycle;

import com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt;
import com.dev47apps.obsdroidcam.N;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/PausingDispatcher;", "Lcom/dev47apps/obsdroidcam/ヨÞ㢍öኺÒᆧä㵤o㫗BῨí㶨ü㖀Î㶕Ô㭟ýᧄRᨔSዴAᓾÑ㐡aゐêⳫãኸæ㡨YⷖÐ㙠b㶐ÓᵻLᦢdⴂH;", "<init>", "()V", "Lcom/dev47apps/obsdroidcam/㡺LᖩdὄH㠵ìᐜg㔸wᎧá㿇G㦒PᛛDᓒjᣜÇᑴt㮜â;", "context", "", "ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H", "(Lcom/dev47apps/obsdroidcam/㡺LᖩdὄH㠵ìᐜg㔸wᎧá㿇G㦒PᛛDᓒjᣜÇᑴt㮜â;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lcom/dev47apps/obsdroidcam/Ho;", "ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS", "(Lcom/dev47apps/obsdroidcam/㡺LᖩdὄH㠵ìᐜg㔸wᎧá㿇G㦒PᛛDᓒjᣜÇᑴt㮜â;Ljava/lang/Runnable;)V", "Landroidx/lifecycle/DispatchQueue;", "ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz", "Landroidx/lifecycle/DispatchQueue;", "dispatchQueue", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PausingDispatcher extends AbstractC2035oBRSAaYbLdH {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters and from kotlin metadata */
    public final DispatchQueue dispatchQueue = new DispatchQueue();

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public void mo7140x30d4d93a(InterfaceC2263LdHgwGPDjt context, Runnable block) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(block, "block");
        this.dispatchQueue.m7069ixm(context, block);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public boolean mo7141AaYbLdH(InterfaceC2263LdHgwGPDjt context) {
        N.m18278jtfZsNJMlC(context, "context");
        if (C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB().mo7141AaYbLdH(context)) {
            return true;
        }
        return !this.dispatchQueue.m7067EcrQTnpuWeUzy();
    }
}
