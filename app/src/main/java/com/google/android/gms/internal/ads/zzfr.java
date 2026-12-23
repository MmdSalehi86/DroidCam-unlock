package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdz f39783EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f39784RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdz f39785ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfq f39786zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f39787oBRSAaY;

    public zzfr(Context context, Looper looper, zzdo zzdoVar) {
        this.f39786zyhKqkFVOX = new zzfq(context.getApplicationContext());
        this.f39783EcrQTnpuWeUzy = zzdoVar.mo33867ixm(looper, null);
        this.f39785ixm = zzdoVar.mo33867ixm(Looper.getMainLooper(), null);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m36087puWeUzyhK(boolean z, boolean z2) {
        return z && z2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36089EcrQTnpuWeUzy(boolean z) {
        if (this.f39787oBRSAaY == z) {
            return;
        }
        this.f39787oBRSAaY = z;
        if (this.f39784RSAaYb) {
            m36093qkFVOXoBRSAaY(true, z);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m36090RSAaYb(AtomicBoolean atomicBoolean, boolean z, boolean z2) {
        atomicBoolean.set(false);
        this.f39786zyhKqkFVOX.m35976EcrQTnpuWeUzy(z, z2);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m36091ixm(final AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get()) {
            final zzfq zzfqVar = this.f39786zyhKqkFVOX;
            new Thread(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfp
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzfqVar.m35979zyhKqkFVOX(atomicBoolean);
                }
            }, "ExoPlayer:WakeLockManager").start();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m36092zyhKqkFVOX(boolean z) {
        if (this.f39784RSAaYb == z) {
            return;
        }
        this.f39784RSAaYb = z;
        m36093qkFVOXoBRSAaY(z, this.f39787oBRSAaY);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m36093qkFVOXoBRSAaY(final boolean z, final boolean z2) {
        if (m36087puWeUzyhK(z, z2)) {
            this.f39783EcrQTnpuWeUzy.mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfn
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f39568hKqkFVOX.m36094oBRSAaY(z, z2);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f39785ixm.mo34399DjtfZs(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfo
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f39610hKqkFVOX.m36091ixm(atomicBoolean);
            }
        }, 1000L);
        this.f39783EcrQTnpuWeUzy.mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfm
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f39516hKqkFVOX.m36090RSAaYb(atomicBoolean, z, z2);
            }
        });
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m36094oBRSAaY(boolean z, boolean z2) {
        this.f39786zyhKqkFVOX.m35976EcrQTnpuWeUzy(z, z2);
    }
}
