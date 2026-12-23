package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzewy implements zzfck {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Executor f38481RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Clock f38482ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f38484jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzdzl f38485qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfck f38486oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AtomicReference f38483zyhKqkFVOX = new AtomicReference();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AtomicReference f38480EcrQTnpuWeUzy = new AtomicReference(Boolean.FALSE);

    public zzewy(zzfck zzfckVar, long j, Clock clock, Executor executor, zzdzl zzdzlVar) {
        this.f38482ixm = clock;
        this.f38486oBRSAaY = zzfckVar;
        this.f38484jtfZsNJMlC = j;
        this.f38481RSAaYb = executor;
        this.f38485qkFVOXoBRSAaY = zzdzlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return this.f38486oBRSAaY.mo35223EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m35277RSAaYb() {
        this.f38483zyhKqkFVOX.set(new zzewv(this.f38486oBRSAaY.mo35224zyhKqkFVOX(), this.f38484jtfZsNJMlC, this.f38482ixm));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m35278ixm() {
        this.f38481RSAaYb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeww
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f38478hKqkFVOX.m35277RSAaYb();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        zzewv zzewvVar;
        zzewv zzewvVar2;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30062yhKqkFVOXoB)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29667MlCixm)).booleanValue() && !((Boolean) this.f38480EcrQTnpuWeUzy.getAndSet(Boolean.TRUE)).booleanValue()) {
                ScheduledExecutorService scheduledExecutorService = zzcfr.f31538RSAaYb;
                Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzewx
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f38479hKqkFVOX.m35278ixm();
                    }
                };
                long j = this.f38484jtfZsNJMlC;
                scheduledExecutorService.scheduleWithFixedDelay(runnable, j, j, TimeUnit.MILLISECONDS);
            }
            synchronized (this) {
                try {
                    AtomicReference atomicReference = this.f38483zyhKqkFVOX;
                    zzewvVar = (zzewv) atomicReference.get();
                    if (zzewvVar == null) {
                        zzewv zzewvVar3 = new zzewv(this.f38486oBRSAaY.mo35224zyhKqkFVOX(), this.f38484jtfZsNJMlC, this.f38482ixm);
                        atomicReference.set(zzewvVar3);
                        return zzewvVar3.f38477zyhKqkFVOX;
                    }
                    if (!((Boolean) this.f38480EcrQTnpuWeUzy.get()).booleanValue() && zzewvVar.m35276zyhKqkFVOX()) {
                        InterfaceFutureC0647g3 interfaceFutureC0647g3 = zzewvVar.f38477zyhKqkFVOX;
                        zzfck zzfckVar = this.f38486oBRSAaY;
                        zzewvVar2 = new zzewv(zzfckVar.mo35224zyhKqkFVOX(), this.f38484jtfZsNJMlC, this.f38482ixm);
                        this.f38483zyhKqkFVOX.set(zzewvVar2);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29985bLdHgwGPDjtfZsNJMl)).booleanValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29779hKqkFVOX)).booleanValue()) {
                                zzdzk zzdzkVarM34439zyhKqkFVOX = this.f38485qkFVOXoBRSAaY.m34439zyhKqkFVOX();
                                zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "scs");
                                zzdzkVarM34439zyhKqkFVOX.m34430ixm("sid", String.valueOf(zzfckVar.mo35223EcrQTnpuWeUzy()));
                                zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
                            }
                            return interfaceFutureC0647g3;
                        }
                        zzewvVar = zzewvVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            AtomicReference atomicReference2 = this.f38483zyhKqkFVOX;
            zzewvVar = (zzewv) atomicReference2.get();
            if (zzewvVar == null || zzewvVar.m35276zyhKqkFVOX()) {
                zzfck zzfckVar2 = this.f38486oBRSAaY;
                zzewvVar2 = new zzewv(zzfckVar2.mo35224zyhKqkFVOX(), this.f38484jtfZsNJMlC, this.f38482ixm);
                atomicReference2.set(zzewvVar2);
                zzewvVar = zzewvVar2;
            }
        }
        return zzewvVar.f38477zyhKqkFVOX;
    }
}
