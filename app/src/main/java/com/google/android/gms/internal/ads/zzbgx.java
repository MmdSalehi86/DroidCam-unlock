package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.RemoteException;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgx {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzbha f29320RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzbhd f29323jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Context f29324oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ScheduledFuture f29322zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Runnable f29319EcrQTnpuWeUzy = new zzbgt(this);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object f29321ixm = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m31036EcrQTnpuWeUzy() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29742kFVOXoBRSAaY)).booleanValue()) {
            synchronized (this.f29321ixm) {
                try {
                    m31045jtfZsNJMlC();
                    ScheduledFuture scheduledFuture = this.f29322zyhKqkFVOX;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f29322zyhKqkFVOX = zzcfr.f31538RSAaYb.schedule(this.f29319EcrQTnpuWeUzy, ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30108Cixm)).longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m31045jtfZsNJMlC() {
        synchronized (this.f29321ixm) {
            try {
                if (this.f29324oBRSAaY != null && this.f29320RSAaYb == null) {
                    zzbha zzbhaVarM31047oBRSAaY = m31047oBRSAaY(new zzbgv(this), new zzbgw(this));
                    this.f29320RSAaYb = zzbhaVarM31047oBRSAaY;
                    zzbhaVarM31047oBRSAaY.m28421xm();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long m31038RSAaYb(zzbhb zzbhbVar) {
        synchronized (this.f29321ixm) {
            try {
                if (this.f29323jtfZsNJMlC == null) {
                    return -2L;
                }
                if (this.f29320RSAaYb.m31055AaYbLdH()) {
                    try {
                        return this.f29323jtfZsNJMlC.m31059XoB(zzbhbVar);
                    } catch (RemoteException e) {
                        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to call into cache service.", e);
                    }
                }
                return -2L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ void m31039fZsNJMl(zzbha zzbhaVar) {
        this.f29320RSAaYb = null;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ zzbha m31040lCixm() {
        return this.f29320RSAaYb;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbgy m31041ixm(zzbhb zzbhbVar) {
        synchronized (this.f29321ixm) {
            if (this.f29323jtfZsNJMlC == null) {
                return new zzbgy();
            }
            try {
                if (this.f29320RSAaYb.m31055AaYbLdH()) {
                    return this.f29323jtfZsNJMlC.m31058Cixm(zzbhbVar);
                }
                return this.f29323jtfZsNJMlC.m31060ZsNJMlCi(zzbhbVar);
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to call into cache service.", e);
                return new zzbgy();
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ Object m31042puWeUzyhK() {
        return this.f29321ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m31043zyhKqkFVOX(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.f29321ixm) {
            try {
                if (this.f29324oBRSAaY != null) {
                    return;
                }
                this.f29324oBRSAaY = context.getApplicationContext();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30355EcrQTnpuWeUzyhK)).booleanValue()) {
                    m31045jtfZsNJMlC();
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29901sNJMlCixm)).booleanValue()) {
                        com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30984EcrQTnpuWeUzy(new zzbgu(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ void m31044YbLdHgwGPDjtfZsN(zzbhd zzbhdVar) {
        this.f29323jtfZsNJMlC = zzbhdVar;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m31046qkFVOXoBRSAaY() {
        synchronized (this.f29321ixm) {
            try {
                zzbha zzbhaVar = this.f29320RSAaYb;
                if (zzbhaVar == null) {
                    return;
                }
                if (zzbhaVar.m28413zyhKqkFVOX() || this.f29320RSAaYb.m28420jtfZsNJMlC()) {
                    this.f29320RSAaYb.mo27895lCixm();
                }
                this.f29320RSAaYb = null;
                this.f29323jtfZsNJMlC = null;
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized zzbha m31047oBRSAaY(BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener baseOnConnectionFailedListener) {
        return new zzbha(this.f29324oBRSAaY, com.google.android.gms.ads.internal.zzt.m27401sNJMlCixm().m27161zyhKqkFVOX(), baseConnectionCallbacks, baseOnConnectionFailedListener);
    }
}
