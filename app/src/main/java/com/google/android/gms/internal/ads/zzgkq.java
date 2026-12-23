package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgkq implements zzfza {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgpc f41232EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f41233RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f41234ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f41235zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f41236oBRSAaY;

    public zzgkq(Context context, zzgdf zzgdfVar, zzgpc zzgpcVar) {
        this.f41235zyhKqkFVOX = context;
        this.f41234ixm = zzgdfVar.m36830fZsNJMlCixm();
        this.f41233RSAaYb = zzgdfVar.m36854bLdHgwGPDjtfZs();
        this.f41236oBRSAaY = zzgdfVar.m36834LdHgwGPDj();
        this.f41232EcrQTnpuWeUzy = zzgpcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfza
    public final Map zzc() {
        Map mapM37210ixm = this.f41232EcrQTnpuWeUzy.m37210ixm(this.f41235zyhKqkFVOX, null);
        m37072zyhKqkFVOX(mapM37210ixm);
        return mapM37210ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzfza
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Map mo30730EcrQTnpuWeUzy() {
        Map mapM37208EcrQTnpuWeUzy = this.f41232EcrQTnpuWeUzy.m37208EcrQTnpuWeUzy();
        m37072zyhKqkFVOX(mapM37208EcrQTnpuWeUzy);
        return mapM37208EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzfza
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final Map mo30732ixm() {
        HashMap map = new HashMap();
        map.put("t", new Throwable());
        return map;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m37072zyhKqkFVOX(Map map) {
        String strM30551DjtfZsNJ;
        zzaym zzaymVar;
        map.put("v", this.f41234ixm);
        map.put("t", new Throwable());
        try {
            InterfaceFutureC0647g3 interfaceFutureC0647g3 = (InterfaceFutureC0647g3) map.get("gs");
            strM30551DjtfZsNJ = (interfaceFutureC0647g3 == null || (Build.VERSION.SDK_INT >= 31 && !interfaceFutureC0647g3.isDone()) || (zzaymVar = (zzaym) interfaceFutureC0647g3.get(this.f41233RSAaYb, TimeUnit.MILLISECONDS)) == null || zzaymVar.m30551DjtfZsNJ().length() <= 1) ? "E" : zzaymVar.m30551DjtfZsNJ();
        } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused) {
        }
        if (strM30551DjtfZsNJ.equals("E")) {
            try {
                InterfaceFutureC0647g3 interfaceFutureC0647g4 = (InterfaceFutureC0647g3) map.get("ai");
                if (interfaceFutureC0647g4 != null) {
                    String str = (String) interfaceFutureC0647g4.get(this.f41236oBRSAaY, TimeUnit.MILLISECONDS);
                    if (!zzgua.m37410ixm(str)) {
                        strM30551DjtfZsNJ = str;
                    }
                }
            } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused2) {
            }
        }
        map.put("int", strM30551DjtfZsNJ);
    }

    @Override // com.google.android.gms.internal.ads.zzfza
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final Map mo30734qkFVOXoBRSAaY() {
        Map mapM37209RSAaYb = this.f41232EcrQTnpuWeUzy.m37209RSAaYb();
        m37072zyhKqkFVOX(mapM37209RSAaYb);
        return mapM37209RSAaYb;
    }
}
