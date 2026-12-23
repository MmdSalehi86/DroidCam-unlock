package com.google.android.gms.internal.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1288uG;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfsc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Executor f39830EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.client.zzu f39831RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhch f39832ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f39833zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzfqj f39834jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzcng f39835qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfru f39836oBRSAaY;

    public zzfsc(Context context, Executor executor, zzhch zzhchVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzfru zzfruVar, zzfqj zzfqjVar, zzcng zzcngVar) {
        this.f39833zyhKqkFVOX = context;
        this.f39830EcrQTnpuWeUzy = executor;
        this.f39832ixm = zzhchVar;
        this.f39831RSAaYb = zzuVar;
        this.f39836oBRSAaY = zzfruVar;
        this.f39834jtfZsNJMlC = zzfqjVar;
        this.f39835qkFVOXoBRSAaY = zzcngVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36125EcrQTnpuWeUzy(final String str, com.google.android.gms.ads.internal.util.client.zzv zzvVar, zzfqg zzfqgVar, zzdfg zzdfgVar) {
        InterfaceFutureC0647g3 interfaceFutureC0647g3Mo37761MlCixm;
        zzfpw zzfpwVarM21584zyhKqkFVOX = null;
        if (zzfqj.m35999zyhKqkFVOX() && ((Boolean) zzbkj.f30501RSAaYb.m31482oBRSAaY()).booleanValue()) {
            zzfpwVarM21584zyhKqkFVOX = AbstractC1288uG.m21584zyhKqkFVOX(this.f39833zyhKqkFVOX, 14);
            zzfpwVarM21584zyhKqkFVOX.mo35929zyhKqkFVOX();
        }
        if (zzvVar != null) {
            interfaceFutureC0647g3Mo37761MlCixm = new zzfrt(zzvVar.m27071zyhKqkFVOX(), this.f39831RSAaYb, this.f39832ixm, this.f39836oBRSAaY, this.f39835qkFVOXoBRSAaY).m36111zyhKqkFVOX(str);
        } else {
            interfaceFutureC0647g3Mo37761MlCixm = this.f39832ixm.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzfsb
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f39829zyhKqkFVOX.m36127ixm(str);
                }
            });
        }
        zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3Mo37761MlCixm, new zzfsa(this, zzfpwVarM21584zyhKqkFVOX, zzfqgVar, zzdfgVar), this.f39830EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzu m36126RSAaYb() {
        return this.f39831RSAaYb;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzt m36127ixm(String str) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30068QTnpuWeUz)).booleanValue() || (!com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27320YbLdHgwGPDjtfZsN(str) && !com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27324Cixm(str))) {
            return this.f39831RSAaYb.m27066ixm(str, null);
        }
        String strM32858EcrQTnpuWeUzy = this.f39835qkFVOXoBRSAaY.m32858EcrQTnpuWeUzy();
        HashMap map = new HashMap();
        if (strM32858EcrQTnpuWeUzy != null) {
            map.put((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29736xa4f321cc), strM32858EcrQTnpuWeUzy);
        }
        return this.f39831RSAaYb.m27066ixm(str, map);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m36128zyhKqkFVOX(List list, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m36125EcrQTnpuWeUzy((String) it.next(), zzvVar, null, null);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzfqj m36129oBRSAaY() {
        return this.f39834jtfZsNJMlC;
    }
}
