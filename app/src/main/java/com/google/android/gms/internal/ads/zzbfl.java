package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbfl {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f29245zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzbfj f29243EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f29244ixm = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m30984EcrQTnpuWeUzy(zzbfk zzbfkVar) {
        synchronized (this.f29245zyhKqkFVOX) {
            try {
                if (this.f29243EcrQTnpuWeUzy == null) {
                    this.f29243EcrQTnpuWeUzy = new zzbfj();
                }
                this.f29243EcrQTnpuWeUzy.m30973EcrQTnpuWeUzy(zzbfkVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Activity m30985RSAaYb() {
        synchronized (this.f29245zyhKqkFVOX) {
            try {
                zzbfj zzbfjVar = this.f29243EcrQTnpuWeUzy;
                if (zzbfjVar == null) {
                    return null;
                }
                return zzbfjVar.m30974RSAaYb();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m30986ixm(zzbfk zzbfkVar) {
        synchronized (this.f29245zyhKqkFVOX) {
            try {
                zzbfj zzbfjVar = this.f29243EcrQTnpuWeUzy;
                if (zzbfjVar == null) {
                    return;
                }
                zzbfjVar.m30977ixm(zzbfkVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30987zyhKqkFVOX(Context context) {
        synchronized (this.f29245zyhKqkFVOX) {
            try {
                if (!this.f29244ixm) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = context;
                    }
                    Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                    if (application == null) {
                        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Can not cast Context to Application");
                    } else {
                        if (this.f29243EcrQTnpuWeUzy == null) {
                            this.f29243EcrQTnpuWeUzy = new zzbfj();
                        }
                        this.f29243EcrQTnpuWeUzy.m30979zyhKqkFVOX(application, context);
                        this.f29244ixm = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m30988jtfZsNJMlC() {
        synchronized (this.f29245zyhKqkFVOX) {
            try {
                zzbfj zzbfjVar = this.f29243EcrQTnpuWeUzy;
                if (zzbfjVar == null) {
                    return false;
                }
                return zzbfjVar.m30982qkFVOXoBRSAaY().get();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m30989qkFVOXoBRSAaY(zzdwu zzdwuVar) {
        synchronized (this.f29245zyhKqkFVOX) {
            try {
                if (this.f29243EcrQTnpuWeUzy == null) {
                    this.f29243EcrQTnpuWeUzy = new zzbfj();
                }
                this.f29243EcrQTnpuWeUzy.m30975fZsNJMl(zzdwuVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context m30990oBRSAaY() {
        synchronized (this.f29245zyhKqkFVOX) {
            try {
                zzbfj zzbfjVar = this.f29243EcrQTnpuWeUzy;
                if (zzbfjVar == null) {
                    return null;
                }
                return zzbfjVar.m30983oBRSAaY();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
