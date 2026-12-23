package com.google.android.gms.internal.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1288uG;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.io.InputStreamReader;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzefk implements zzegq {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Pattern f37208puWeUzyhK = Pattern.compile("Received error HTTP response code: (.*)");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhcg f37209EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ScheduledExecutorService f37210RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfky f37211ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzeel f37212zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzfqg f37213jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Context f37214qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzejd f37215oBRSAaY;

    public zzefk(Context context, zzfky zzfkyVar, zzeel zzeelVar, zzhcg zzhcgVar, ScheduledExecutorService scheduledExecutorService, zzejd zzejdVar, zzfqg zzfqgVar) {
        this.f37214qkFVOXoBRSAaY = context;
        this.f37211ixm = zzfkyVar;
        this.f37212zyhKqkFVOX = zzeelVar;
        this.f37209EcrQTnpuWeUzy = zzhcgVar;
        this.f37210RSAaYb = scheduledExecutorService;
        this.f37215oBRSAaY = zzejdVar;
        this.f37213jtfZsNJMlC = zzfqgVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m34715EcrQTnpuWeUzy(zzegs zzegsVar) {
        return zzhbw.m37807zyhKqkFVOX(new zzfkq(new zzfkn(this.f37211ixm), zzfkp.m35611zyhKqkFVOX(new InputStreamReader(zzegsVar.m34758zyhKqkFVOX()), zzegsVar.m34757EcrQTnpuWeUzy().f31250eUzyhK)));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzejd m34716ixm() {
        return this.f37215oBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzegq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 mo34717zyhKqkFVOX(zzcbd zzcbdVar) {
        Context context = this.f37214qkFVOXoBRSAaY;
        InterfaceFutureC0647g3 interfaceFutureC0647g3M34685zyhKqkFVOX = this.f37212zyhKqkFVOX.m34685zyhKqkFVOX(zzcbdVar);
        zzfpw zzfpwVarM21584zyhKqkFVOX = AbstractC1288uG.m21584zyhKqkFVOX(context, 11);
        zzfqf.m35981EcrQTnpuWeUzy(interfaceFutureC0647g3M34685zyhKqkFVOX, zzfpwVarM21584zyhKqkFVOX);
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37798fZsNJMl(interfaceFutureC0647g3M34685zyhKqkFVOX, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzefj
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f37207zyhKqkFVOX.m34715EcrQTnpuWeUzy((zzegs) obj);
            }
        }, this.f37209EcrQTnpuWeUzy);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29838OXoBRSA)).booleanValue()) {
            interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37806puWeUzyhK(zzhbw.m37800lCixm(interfaceFutureC0647g3M37798fZsNJMl, ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29767gwGPDjtfZ)).intValue(), TimeUnit.SECONDS, this.f37210RSAaYb), TimeoutException.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzefi
                @Override // com.google.android.gms.internal.ads.zzhbe
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                    return zzhbw.m37805ixm(new zzeed(5));
                }
            }, zzcfr.f31540puWeUzyhK);
        }
        zzfqf.m35982RSAaYb(interfaceFutureC0647g3M37798fZsNJMl, this.f37213jtfZsNJMlC, zzfpwVarM21584zyhKqkFVOX);
        zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3M37798fZsNJMl, new zzefh(this), zzcfr.f31540puWeUzyhK);
        return interfaceFutureC0647g3M37798fZsNJMl;
    }
}
