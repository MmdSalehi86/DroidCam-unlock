package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
final class zzggh implements zzgfr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzimo f40756EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgpc f40757RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzimo f40758ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ExecutorService f40759zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzinj f40760jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzgdf f40761qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzimo f40762oBRSAaY;

    public zzggh(ExecutorService executorService, zzimo zzimoVar, zzimo zzimoVar2, zzgpc zzgpcVar, zzimo zzimoVar3, zzinj zzinjVar, zzgdf zzgdfVar) {
        this.f40759zyhKqkFVOX = executorService;
        this.f40756EcrQTnpuWeUzy = zzimoVar;
        this.f40758ixm = zzimoVar2;
        this.f40757RSAaYb = zzgpcVar;
        this.f40762oBRSAaY = zzimoVar3;
        this.f40760jtfZsNJMlC = zzinjVar;
        this.f40761qkFVOXoBRSAaY = zzgdfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgfr
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final InterfaceFutureC0647g3 mo36973EcrQTnpuWeUzy() {
        return zzhbw.m37797RSAaYb(new Callable() { // from class: com.google.android.gms.internal.ads.zzggg
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.f40755zyhKqkFVOX.m36996puWeUzyhK();
                return null;
            }
        }, this.f40759zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzgfr
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final InterfaceFutureC0647g3 mo36974RSAaYb(Context context, String str, View view, Activity activity) {
        zzggx zzggxVarMo36880oBRSAaY = ((zzggx) this.f40760jtfZsNJMlC.mo27186EcrQTnpuWeUzy()).mo36880oBRSAaY(context);
        zzggxVarMo36880oBRSAaY.mo36879qkFVOXoBRSAaY(view);
        zzggxVarMo36880oBRSAaY.mo36878jtfZsNJMlC(activity);
        zzggxVarMo36880oBRSAaY.mo36875sNJMlCixm(true != this.f40761qkFVOXoBRSAaY.m36856oBRSAaYbLdHgwGPD() ? "" : null);
        zzggxVarMo36880oBRSAaY.mo36873EcrQTnpuWeUzy(this.f40757RSAaYb.m37210ixm(context, view));
        zzggxVarMo36880oBRSAaY.mo36874RSAaYb(zzaym.m30494hKqkFVOXoB());
        zzggxVarMo36880oBRSAaY.mo36876ixm(zzgec.VIEW);
        return zzggxVarMo36880oBRSAaY.mo36877zyhKqkFVOX().mo36881zyhKqkFVOX().m37007zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzgfr
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final InterfaceFutureC0647g3 mo36975ixm(Context context, String str, View view, Activity activity) {
        zzimo zzimoVar = this.f40762oBRSAaY;
        Map mapM37209RSAaYb = this.f40757RSAaYb.m37209RSAaYb();
        ((zzggp) zzimoVar.m40042EcrQTnpuWeUzy()).m37001EcrQTnpuWeUzy(mapM37209RSAaYb);
        zzggx zzggxVarMo36880oBRSAaY = ((zzggx) this.f40760jtfZsNJMlC.mo27186EcrQTnpuWeUzy()).mo36880oBRSAaY(context);
        zzggxVarMo36880oBRSAaY.mo36879qkFVOXoBRSAaY(view);
        zzggxVarMo36880oBRSAaY.mo36878jtfZsNJMlC(null);
        zzggxVarMo36880oBRSAaY.mo36875sNJMlCixm(str);
        zzggxVarMo36880oBRSAaY.mo36873EcrQTnpuWeUzy(mapM37209RSAaYb);
        zzggxVarMo36880oBRSAaY.mo36876ixm(zzgec.CLICK);
        zzggxVarMo36880oBRSAaY.mo36874RSAaYb(zzaym.m30494hKqkFVOXoB());
        return zzggxVarMo36880oBRSAaY.mo36877zyhKqkFVOX().mo36881zyhKqkFVOX().m37007zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ Void m36996puWeUzyhK() {
        ((zzgha) this.f40758ixm.m40042EcrQTnpuWeUzy()).m37013zyhKqkFVOX();
        ((zzght) this.f40756EcrQTnpuWeUzy.m40042EcrQTnpuWeUzy()).mo37024zyhKqkFVOX();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgfr
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final String mo36976zyhKqkFVOX() {
        return "1.878096153";
    }

    @Override // com.google.android.gms.internal.ads.zzgfr
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo36977jtfZsNJMlC(InputEvent inputEvent) {
        if (inputEvent instanceof MotionEvent) {
            ((zzggp) this.f40762oBRSAaY.m40042EcrQTnpuWeUzy()).m37002zyhKqkFVOX((MotionEvent) inputEvent);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgfr
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final InterfaceFutureC0647g3 mo36978qkFVOXoBRSAaY(Context context) {
        zzggx zzggxVarMo36880oBRSAaY = ((zzggx) this.f40760jtfZsNJMlC.mo27186EcrQTnpuWeUzy()).mo36880oBRSAaY(context);
        zzggxVarMo36880oBRSAaY.mo36873EcrQTnpuWeUzy(this.f40757RSAaYb.m37208EcrQTnpuWeUzy());
        zzggxVarMo36880oBRSAaY.mo36874RSAaYb(zzaym.m30494hKqkFVOXoB());
        zzggxVarMo36880oBRSAaY.mo36876ixm(zzgec.QUERY);
        return zzggxVarMo36880oBRSAaY.mo36877zyhKqkFVOX().mo36881zyhKqkFVOX().m37007zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzgfr
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final int mo36979oBRSAaY() {
        return 2;
    }
}
