package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.privacysandbox.ads.adservices.topics.GetTopicsResponse;
import androidx.privacysandbox.ads.adservices.topics.Topic;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfde implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f38895EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ScheduledExecutorService f38896RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhcg f38897ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f38898zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzfky f38899jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final VersionInfoParcel f38900qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzelq f38901oBRSAaY;

    public zzfde(com.google.android.gms.ads.internal.util.zzg zzgVar, Context context, zzhcg zzhcgVar, ScheduledExecutorService scheduledExecutorService, zzelq zzelqVar, zzfky zzfkyVar, VersionInfoParcel versionInfoParcel) {
        this.f38898zyhKqkFVOX = zzgVar;
        this.f38895EcrQTnpuWeUzy = context;
        this.f38897ixm = zzhcgVar;
        this.f38896RSAaYb = scheduledExecutorService;
        this.f38901oBRSAaY = zzelqVar;
        this.f38899jtfZsNJMlC = zzfkyVar;
        this.f38900qkFVOXoBRSAaY = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 56;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m35411ixm(final Throwable th) {
        zzfdf zzfdfVar;
        this.f38897ixm.mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfdc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29492qkFVOX)).booleanValue();
                Throwable th2 = th;
                if (zBooleanValue) {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32263DjtfZs(th2, "TopicsSignalUnsampled.fetchTopicsSignal");
                } else {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(th2, "TopicsSignal.fetchTopicsSignal");
                }
            }
        });
        if (th instanceof SecurityException) {
            zzfdfVar = new zzfdf("", 2, null);
        } else if (th instanceof IllegalStateException) {
            zzfdfVar = new zzfdf("", 3, null);
        } else if (th instanceof IllegalArgumentException) {
            zzfdfVar = new zzfdf("", 4, null);
        } else {
            zzfdfVar = th instanceof TimeoutException ? new zzfdf("", 5, null) : new zzfdf("", 0, null);
        }
        return zzhbw.m37807zyhKqkFVOX(zzfdfVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    /* JADX WARN: Code duplicated, block: B:20:0x008a  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009e, code lost:
    
        if (java.util.Arrays.asList(r0.split(",")).contains(r5.f38895EcrQTnpuWeUzy.getPackageName()) != false) goto L30;
     */
    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37805ixm;
        String str;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30049VOXoBRSAa)).booleanValue() && this.f38898zyhKqkFVOX.mo27256hKqkFVOX()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30221jtfZs)).booleanValue()) {
                if (this.f38899jtfZsNJMlC.f39441RSAaYb.f24172Cixm != RequestConfiguration.PublisherPrivacyPersonalizationState.DISABLED.m26432RSAaYb()) {
                    if (this.f38900qkFVOXoBRSAaY.f24336VOXoBRSAa >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30081sNJMlC)).intValue()) {
                        if (Build.VERSION.SDK_INT >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30093gwGPDjtfZsNJM)).intValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29637MlCixm)).booleanValue()) {
                                str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29923Cixm);
                                if (!TextUtils.isEmpty(str)) {
                                }
                            }
                            try {
                                interfaceFutureC0647g3M37805ixm = zzhbw.m37800lCixm(this.f38901oBRSAaY.m34927zyhKqkFVOX(false), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29976xaf2332eb)).intValue(), TimeUnit.MILLISECONDS, this.f38896RSAaYb);
                            } catch (Exception e) {
                                interfaceFutureC0647g3M37805ixm = zzhbw.m37805ixm(e);
                            }
                            zzhcg zzhcgVar = this.f38897ixm;
                            return zzhbw.m37800lCixm((zzhbo) zzhbw.m37806puWeUzyhK((zzhbo) zzhbw.m37798fZsNJMl(zzhbo.m37791LdHgwGPDjtfZsNJM(interfaceFutureC0647g3M37805ixm), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfdd
                                @Override // com.google.android.gms.internal.ads.zzhbe
                                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                                public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                                    GetTopicsResponse getTopicsResponse = (GetTopicsResponse) obj;
                                    if (getTopicsResponse == null) {
                                        return zzhbw.m37807zyhKqkFVOX(new zzfdf("", 1, null));
                                    }
                                    zzihy zzihyVarM39914SAaYbLdH = zzihz.m39914SAaYbLdH();
                                    for (Topic topic : getTopicsResponse.getTopics()) {
                                        zzihw zzihwVarM39908SAaYbLdH = zzihx.m39908SAaYbLdH();
                                        zzihwVarM39908SAaYbLdH.m39906Cixm(topic.getTopicCode());
                                        zzihwVarM39908SAaYbLdH.m39904XoBRSAaYbLdHgw(topic.getModelVersion());
                                        zzihwVarM39908SAaYbLdH.m39905eUzyhK(topic.getTaxonomyVersion());
                                        zzihyVarM39914SAaYbLdH.m39912Cixm((zzihx) zzihwVarM39908SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
                                    }
                                    return zzhbw.m37807zyhKqkFVOX(new zzfdf(Base64.encodeToString(((zzihz) zzihyVarM39914SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), 1), 1, null));
                                }
                            }, zzhcgVar), Throwable.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfdb
                                @Override // com.google.android.gms.internal.ads.zzhbe
                                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                                public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                                    return this.f38892zyhKqkFVOX.m35411ixm((Throwable) obj);
                                }
                            }, zzhcgVar), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29976xaf2332eb)).intValue(), TimeUnit.MILLISECONDS, this.f38896RSAaYb);
                        }
                    }
                }
            } else {
                if (this.f38900qkFVOXoBRSAaY.f24336VOXoBRSAa >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30081sNJMlC)).intValue()) {
                    if (Build.VERSION.SDK_INT >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30093gwGPDjtfZsNJM)).intValue()) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29637MlCixm)).booleanValue()) {
                            str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29923Cixm);
                            if (!TextUtils.isEmpty(str)) {
                            }
                        }
                        interfaceFutureC0647g3M37805ixm = zzhbw.m37800lCixm(this.f38901oBRSAaY.m34927zyhKqkFVOX(false), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29976xaf2332eb)).intValue(), TimeUnit.MILLISECONDS, this.f38896RSAaYb);
                        zzhcg zzhcgVar2 = this.f38897ixm;
                        return zzhbw.m37800lCixm((zzhbo) zzhbw.m37806puWeUzyhK((zzhbo) zzhbw.m37798fZsNJMl(zzhbo.m37791LdHgwGPDjtfZsNJM(interfaceFutureC0647g3M37805ixm), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfdd
                            @Override // com.google.android.gms.internal.ads.zzhbe
                            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                                GetTopicsResponse getTopicsResponse = (GetTopicsResponse) obj;
                                if (getTopicsResponse == null) {
                                    return zzhbw.m37807zyhKqkFVOX(new zzfdf("", 1, null));
                                }
                                zzihy zzihyVarM39914SAaYbLdH = zzihz.m39914SAaYbLdH();
                                for (Topic topic : getTopicsResponse.getTopics()) {
                                    zzihw zzihwVarM39908SAaYbLdH = zzihx.m39908SAaYbLdH();
                                    zzihwVarM39908SAaYbLdH.m39906Cixm(topic.getTopicCode());
                                    zzihwVarM39908SAaYbLdH.m39904XoBRSAaYbLdHgw(topic.getModelVersion());
                                    zzihwVarM39908SAaYbLdH.m39905eUzyhK(topic.getTaxonomyVersion());
                                    zzihyVarM39914SAaYbLdH.m39912Cixm((zzihx) zzihwVarM39908SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
                                }
                                return zzhbw.m37807zyhKqkFVOX(new zzfdf(Base64.encodeToString(((zzihz) zzihyVarM39914SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), 1), 1, null));
                            }
                        }, zzhcgVar2), Throwable.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfdb
                            @Override // com.google.android.gms.internal.ads.zzhbe
                            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                                return this.f38892zyhKqkFVOX.m35411ixm((Throwable) obj);
                            }
                        }, zzhcgVar2), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29976xaf2332eb)).intValue(), TimeUnit.MILLISECONDS, this.f38896RSAaYb);
                    }
                }
            }
        }
        return zzhbw.m37807zyhKqkFVOX(new zzfdf("", -1, null));
    }
}
