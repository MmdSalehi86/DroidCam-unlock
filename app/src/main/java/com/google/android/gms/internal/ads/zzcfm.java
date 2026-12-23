package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcfm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzdzl f31526EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Context f31528ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhcg f31529zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AtomicBoolean f31527RSAaYb = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final AtomicBoolean f31532oBRSAaY = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f31530jtfZsNJMlC = -1;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f31531qkFVOXoBRSAaY = -1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32316EcrQTnpuWeUzy() {
        zzhcg zzhcgVar;
        if (!this.f31527RSAaYb.get() || this.f31530jtfZsNJMlC < 0 || this.f31531qkFVOXoBRSAaY < 0 || !this.f31532oBRSAaY.compareAndSet(false, true) || (zzhcgVar = this.f31529zyhKqkFVOX) == null) {
            return;
        }
        zzhcgVar.mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfk
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31525hKqkFVOX.m32317ixm();
            }
        });
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m32317ixm() {
        zzdzl zzdzlVar;
        ActivityManager.MemoryInfo memoryInfoM26995EcrQTnpuWeU;
        while (this.f31532oBRSAaY.get()) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcfj
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    atomicBoolean.getAndSet(true);
                }
            });
            try {
                Thread.sleep(this.f31530jtfZsNJMlC);
                if (!atomicBoolean.get()) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30104aYbLdHgwGPDjtfZ)).booleanValue() && (zzdzlVar = this.f31526EcrQTnpuWeUzy) != null) {
                        zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVar.m34439zyhKqkFVOX();
                        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "panr");
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30064lCix)).booleanValue() && (memoryInfoM26995EcrQTnpuWeU = com.google.android.gms.ads.internal.util.client.zzf.m26995EcrQTnpuWeU(this.f31528ixm)) != null) {
                            zzdzkVarM34439zyhKqkFVOX.m34430ixm("mem_avl", String.valueOf(memoryInfoM26995EcrQTnpuWeU.availMem));
                            zzdzkVarM34439zyhKqkFVOX.m34430ixm("mem_tt", String.valueOf(memoryInfoM26995EcrQTnpuWeU.totalMem));
                            zzdzkVarM34439zyhKqkFVOX.m34430ixm("low_m", true != memoryInfoM26995EcrQTnpuWeU.lowMemory ? "0" : "1");
                        }
                        zzdzkVarM34439zyhKqkFVOX.m34433jtfZsNJMlC();
                    }
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29629jtfZsNJM)).booleanValue()) {
                        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                        zzcfl zzcflVar = new zzcfl("Potential ANR detected");
                        zzcflVar.setStackTrace(stackTrace);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29919oBRSAaYbLdHgwGPD)).booleanValue()) {
                            zzbzy.m32032oBRSAaY(this.f31528ixm).mo32033EcrQTnpuWeUzy(zzcflVar, "AnrWatchdog", ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29986NJMlCixm)).intValue() / 100.0f);
                        } else {
                            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(zzcflVar, "AnrWatchdog");
                        }
                    }
                }
                do {
                    try {
                        Thread.sleep(this.f31531qkFVOXoBRSAaY);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                } while (!atomicBoolean.get());
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32318zyhKqkFVOX(zzhcg zzhcgVar, zzdzl zzdzlVar, Context context) {
        if (this.f31527RSAaYb.getAndSet(true)) {
            return;
        }
        this.f31529zyhKqkFVOX = zzhcgVar;
        this.f31526EcrQTnpuWeUzy = zzdzlVar;
        this.f31530jtfZsNJMlC = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30243NJMlC)).longValue();
        this.f31531qkFVOXoBRSAaY = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29931QTnpuWeUzyh)).longValue();
        this.f31528ixm = context;
    }
}
