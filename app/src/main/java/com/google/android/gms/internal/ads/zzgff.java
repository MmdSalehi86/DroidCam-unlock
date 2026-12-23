package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgff {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzimo f40676EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzimo f40677RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ExecutorService f40678ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzimo f40679zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public InterfaceFutureC0647g3 f40680oBRSAaY = null;

    public zzgff(zzimo zzimoVar, zzimo zzimoVar2, ExecutorService executorService, zzimo zzimoVar3) {
        this.f40679zyhKqkFVOX = zzimoVar;
        this.f40676EcrQTnpuWeUzy = zzimoVar2;
        this.f40678ixm = executorService;
        this.f40677RSAaYb = zzimoVar3;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized InterfaceFutureC0647g3 m36933EcrQTnpuWeUzy() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3;
        interfaceFutureC0647g3 = this.f40680oBRSAaY;
        if (interfaceFutureC0647g3 == null) {
            throw null;
        }
        return interfaceFutureC0647g3;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized InterfaceFutureC0647g3 m36934zyhKqkFVOX() {
        try {
            InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f40680oBRSAaY;
            if (interfaceFutureC0647g3 != null) {
                return interfaceFutureC0647g3;
            }
            Set set = (Set) this.f40676EcrQTnpuWeUzy.m40042EcrQTnpuWeUzy();
            ArrayList arrayList = new ArrayList(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((zzgfd) it.next()).mo36932zyhKqkFVOX());
            }
            zzgqh zzgqhVar = (zzgqh) this.f40677RSAaYb.m40042EcrQTnpuWeUzy();
            InterfaceFutureC0647g3 interfaceFutureC0647g3M37808YbLdHgwGPDjtfZsN = zzhbw.m37808YbLdHgwGPDjtfZsN(zzhbw.m37803qkFVOXoB(arrayList), new zzgta() { // from class: com.google.android.gms.internal.ads.zzgfe
                @Override // com.google.android.gms.internal.ads.zzgta
                public final /* synthetic */ Object apply(Object obj) {
                    return null;
                }
            }, this.f40678ixm);
            zzgqhVar.m37257oBRSAaY(2, interfaceFutureC0647g3M37808YbLdHgwGPDjtfZsN);
            this.f40680oBRSAaY = interfaceFutureC0647g3M37808YbLdHgwGPDjtfZsN;
            Iterator it2 = ((Set) this.f40679zyhKqkFVOX.m40042EcrQTnpuWeUzy()).iterator();
            while (it2.hasNext()) {
                ((zzgfd) it2.next()).mo36932zyhKqkFVOX();
            }
            InterfaceFutureC0647g3 interfaceFutureC0647g4 = this.f40680oBRSAaY;
            if (interfaceFutureC0647g4 != null) {
                return interfaceFutureC0647g4;
            }
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
