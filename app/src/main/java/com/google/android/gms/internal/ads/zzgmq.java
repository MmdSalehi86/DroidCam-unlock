package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgmq implements zzgme {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ExecutorService f41375EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f41376RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgee f41377ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f41378puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f41379zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgqh f41380jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzgms f41381qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f41382oBRSAaY;

    public zzgmq(Context context, ExecutorService executorService, zzgdf zzgdfVar, zzgee zzgeeVar, zzgqh zzgqhVar, zzgms zzgmsVar) {
        this.f41379zyhKqkFVOX = context;
        this.f41375EcrQTnpuWeUzy = executorService;
        this.f41377ixm = zzgeeVar;
        this.f41380jtfZsNJMlC = zzgqhVar;
        this.f41381qkFVOXoBRSAaY = zzgmsVar;
        this.f41376RSAaYb = zzgdfVar.m36830fZsNJMlCixm();
        this.f41378puWeUzyhK = zzbdv.m30863EcrQTnpuWeUzy(zzgde.m36823zyhKqkFVOX(zzgdfVar.m36858jtfZsNJMl()));
        this.f41382oBRSAaY = zzgdfVar.m36826yhKqkFVOX().m36899Cixm();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzgfo m37130oBRSAaY(int i) {
        zzgfn zzgfnVarM36947RSAaYbLdHg = zzgfo.m36947RSAaYbLdHg();
        zzgfnVarM36947RSAaYbLdHg.m36946YbLdHgw(i);
        return (zzgfo) zzgfnVarM36947RSAaYbLdHg.m39587LdHgwGPDjtfZsNJM();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzgfo m37131EcrQTnpuWeUzy(zzged zzgedVar) {
        if (zzgedVar.mo36909zyhKqkFVOX() != 200) {
            this.f41380jtfZsNJMlC.m37254ixm(20003, new String(zzava.m30220zyhKqkFVOX(), StandardCharsets.UTF_8));
            return m37130oBRSAaY(7);
        }
        try {
            String strMo36908EcrQTnpuWeUzy = zzgedVar.mo36908EcrQTnpuWeUzy();
            if (TextUtils.isEmpty(strMo36908EcrQTnpuWeUzy)) {
                this.f41380jtfZsNJMlC.m37252EcrQTnpuWeUzy(20004);
                return m37130oBRSAaY(8);
            }
            zzbdm zzbdmVarM30841Cixm = zzbdm.m30841Cixm(zzgea.m36905EcrQTnpuWeUzy(strMo36908EcrQTnpuWeUzy, true), zzido.m39542EcrQTnpuWeUzy());
            if (zzbdmVarM30841Cixm.m30842SAaYbLdH().m30868Cixm() && zzbdmVarM30841Cixm.m30842SAaYbLdH().m30869SAaYbLdH()) {
                if (!this.f41381qkFVOXoBRSAaY.m37135zyhKqkFVOX(zzbdmVarM30841Cixm)) {
                    this.f41380jtfZsNJMlC.m37252EcrQTnpuWeUzy(20006);
                    return m37130oBRSAaY(12);
                }
                zzgfn zzgfnVarM36947RSAaYbLdHg = zzgfo.m36947RSAaYbLdHg();
                zzgfp zzgfpVarM36963JMlC = zzgfq.m36963JMlC();
                zzgfpVarM36963JMlC.m36957XoBRSAaYbLdHgw(zzbdmVarM30841Cixm.m30842SAaYbLdH().m30870zyhK());
                zzgfpVarM36963JMlC.m36960YbLdHgw(zzbdmVarM30841Cixm.m30843zyhK());
                zzgfnVarM36947RSAaYbLdHg.m36945Cixm((zzgfq) zzgfpVarM36963JMlC.m39587LdHgwGPDjtfZsNJM());
                zzgfnVarM36947RSAaYbLdHg.m36943XoBRSAaYbLdHgw(zzbdmVarM30841Cixm.m30842SAaYbLdH().m30867RSAaYbLdHg());
                zzgfnVarM36947RSAaYbLdHg.m36946YbLdHgw(2);
                return (zzgfo) zzgfnVarM36947RSAaYbLdHg.m39587LdHgwGPDjtfZsNJM();
            }
            this.f41380jtfZsNJMlC.m37252EcrQTnpuWeUzy(20004);
            return m37130oBRSAaY(8);
        } catch (Throwable th) {
            this.f41380jtfZsNJMlC.m37253RSAaYb(20005, th);
            return m37130oBRSAaY(6);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzgfo m37132RSAaYb(SocketException socketException) {
        this.f41380jtfZsNJMlC.m37252EcrQTnpuWeUzy(20008);
        return m37130oBRSAaY(13);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzgfo m37133ixm(UnknownHostException unknownHostException) {
        this.f41380jtfZsNJMlC.m37252EcrQTnpuWeUzy(20007);
        return m37130oBRSAaY(13);
    }

    @Override // com.google.android.gms.internal.ads.zzgme
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo37123zyhKqkFVOX() {
        int i;
        zzbdj zzbdjVarM30831SAaYbLdH = zzbdk.m30831SAaYbLdH();
        byte[] bArrM30220zyhKqkFVOX = zzava.m30220zyhKqkFVOX();
        zzida zzidaVar = zzida.f43338EcrQTnpuWeUz;
        zzbdjVarM30831SAaYbLdH.m30827Cixm(zzida.m39347LdHgwGPDjtfZsNJM(bArrM30220zyhKqkFVOX, 0, bArrM30220zyhKqkFVOX.length));
        zzbdjVarM30831SAaYbLdH.m30824XoBRSAaYbLdHgw(Build.VERSION.SDK_INT);
        zzbdjVarM30831SAaYbLdH.m30825eUzyhK(Build.MODEL);
        Context context = this.f41379zyhKqkFVOX;
        zzbdjVarM30831SAaYbLdH.m30828YbLdHgw(context.getPackageName());
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i = -1;
        }
        zzgee zzgeeVar = this.f41377ixm;
        zzgqh zzgqhVar = this.f41380jtfZsNJMlC;
        zzbdjVarM30831SAaYbLdH.m30823OXoBRS(i);
        zzbdjVarM30831SAaYbLdH.m30822xb13f1487(this.f41376RSAaYb);
        zzbdjVarM30831SAaYbLdH.m30829VOXoBRSAaYb(3);
        zzbdjVarM30831SAaYbLdH.m30826sNJMlCixm(this.f41378puWeUzyhK);
        zzhbo zzhboVar = (zzhbo) zzhbw.m37811qkFVOXoBRSAaY((zzhbo) zzhbw.m37811qkFVOXoBRSAaY((zzhbo) zzhbw.m37808YbLdHgwGPDjtfZsN(zzhbo.m37791LdHgwGPDjtfZsNJM(zzgeeVar.mo36910EcrQTnpuWeUzy(Uri.parse(this.f41382oBRSAaY).buildUpon().appendQueryParameter("aspq", zzgea.m36907zyhKqkFVOX(((zzbdk) zzbdjVarM30831SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), true)).build().toString())), new zzgta() { // from class: com.google.android.gms.internal.ads.zzgmp
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return this.f41374zyhKqkFVOX.m37131EcrQTnpuWeUzy((zzged) obj);
            }
        }, this.f41375EcrQTnpuWeUzy), UnknownHostException.class, new zzgta() { // from class: com.google.android.gms.internal.ads.zzgmn
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return this.f41372zyhKqkFVOX.m37133ixm((UnknownHostException) obj);
            }
        }, zzhcn.m37826zyhKqkFVOX()), SocketException.class, new zzgta() { // from class: com.google.android.gms.internal.ads.zzgmo
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return this.f41373zyhKqkFVOX.m37132RSAaYb((SocketException) obj);
            }
        }, zzhcn.m37826zyhKqkFVOX());
        zzgqhVar.m37257oBRSAaY(20002, zzhboVar);
        return zzhboVar;
    }
}
