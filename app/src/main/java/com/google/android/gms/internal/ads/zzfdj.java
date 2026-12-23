package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfdj implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ScheduledExecutorService f38912EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f38913RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Executor f38914ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f38915zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f38916jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzcev f38917qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f38918oBRSAaY;

    public zzfdj(zzcev zzcevVar, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i, boolean z, boolean z2) {
        this.f38917qkFVOXoBRSAaY = zzcevVar;
        this.f38915zyhKqkFVOX = context;
        this.f38912EcrQTnpuWeUzy = scheduledExecutorService;
        this.f38914ixm = executor;
        this.f38913RSAaYb = i;
        this.f38918oBRSAaY = z;
        this.f38916jtfZsNJMlC = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 40;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzfdk m35413RSAaYb(Throwable th) {
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        ContentResolver contentResolver = this.f38915zyhKqkFVOX.getContentResolver();
        return new zzfdk(null, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new zzgcg());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfdk m35414ixm(AdvertisingIdClient.Info info) {
        zzgcg zzgcgVar = new zzgcg();
        if (this.f38918oBRSAaY) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29849bLdHgwGPDjtfZsNJ)).booleanValue()) {
                Context context = this.f38915zyhKqkFVOX;
                zzgck zzgckVarM36775lCixm = zzgck.m36775lCixm(context);
                Objects.requireNonNull(info);
                String id = info.getId();
                Objects.requireNonNull(id);
                zzgcgVar = zzgckVarM36775lCixm.m36779YbLdHgwGPDjtfZsN(id, context.getPackageName(), ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30310TnpuWeUzyhK)).longValue(), this.f38916jtfZsNJMlC);
            }
        } else {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30143hKqkFVOXoB)).booleanValue()) {
                try {
                    Context context2 = this.f38915zyhKqkFVOX;
                    zzgck zzgckVarM36775lCixm2 = zzgck.m36775lCixm(context2);
                    Objects.requireNonNull(info);
                    String id2 = info.getId();
                    Objects.requireNonNull(id2);
                    zzgcgVar = zzgckVarM36775lCixm2.m36779YbLdHgwGPDjtfZsN(id2, context2.getPackageName(), ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30310TnpuWeUzyhK)).longValue(), this.f38916jtfZsNJMlC);
                } catch (IOException | IllegalArgumentException e) {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdIdInfoSignalSource.getPaidV1");
                    zzgcgVar = new zzgcg();
                }
            }
        }
        return new zzfdk(info, null, zzgcgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        zzhbo zzhboVarM37791LdHgwGPDjtfZsNJM = zzhbo.m37791LdHgwGPDjtfZsNJM(this.f38917qkFVOXoBRSAaY.m32232zyhKqkFVOX(this.f38915zyhKqkFVOX, this.f38913RSAaYb));
        zzgta zzgtaVar = new zzgta() { // from class: com.google.android.gms.internal.ads.zzfdi
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return this.f38911zyhKqkFVOX.m35414ixm((AdvertisingIdClient.Info) obj);
            }
        };
        Executor executor = this.f38914ixm;
        return (zzhbo) zzhbw.m37811qkFVOXoBRSAaY((zzhbo) zzhbw.m37800lCixm((zzhbo) zzhbw.m37808YbLdHgwGPDjtfZsN(zzhboVarM37791LdHgwGPDjtfZsNJM, zzgtaVar, executor), ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30269bLdHgwGPDj)).longValue(), TimeUnit.MILLISECONDS, this.f38912EcrQTnpuWeUzy), Throwable.class, new zzgta() { // from class: com.google.android.gms.internal.ads.zzfdh
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                return this.f38910zyhKqkFVOX.m35413RSAaYb((Throwable) obj);
            }
        }, executor);
    }
}
