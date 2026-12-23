package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.dev47apps.obsdroidcam.AbstractC0881lE;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzacm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f26360EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Spatializer$OnSpatializerStateChangedListener f26361RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Handler f26362ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Spatializer f26363zyhKqkFVOX;

    public zzacm(Context context, Runnable runnable, Boolean bool) {
        AudioManager audioManagerM32565zyhKqkFVOX = context == null ? null : zzcj.m32565zyhKqkFVOX(context);
        if (audioManagerM32565zyhKqkFVOX == null || (bool != null && bool.booleanValue())) {
            this.f26363zyhKqkFVOX = null;
            this.f26360EcrQTnpuWeUzy = false;
            this.f26362ixm = null;
            this.f26361RSAaYb = null;
            return;
        }
        Spatializer spatializer = audioManagerM32565zyhKqkFVOX.getSpatializer();
        this.f26363zyhKqkFVOX = spatializer;
        this.f26360EcrQTnpuWeUzy = spatializer.getImmersiveAudioLevel() != 0;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        final Handler handler = new Handler(looperMyLooper);
        this.f26362ixm = handler;
        zzack zzackVar = new zzack(this, runnable);
        this.f26361RSAaYb = zzackVar;
        Objects.requireNonNull(handler);
        spatializer.addOnSpatializerStateChangedListener(new Executor() { // from class: com.google.android.gms.internal.ads.zzacl
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable2) {
                handler.post(runnable2);
            }
        }, zzackVar);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m29028EcrQTnpuWeUzy() {
        return this.f26360EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m29029RSAaYb() {
        Spatializer spatializer = this.f26363zyhKqkFVOX;
        return spatializer != null && spatializer.isEnabled();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m29030ixm() {
        Spatializer spatializer = this.f26363zyhKqkFVOX;
        return spatializer != null && spatializer.isAvailable();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m29031zyhKqkFVOX() {
        return this.f26363zyhKqkFVOX != null && this.f26360EcrQTnpuWeUzy && m29030ixm() && m29029RSAaYb();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final List m29032jtfZsNJMlC() {
        if (!m29031zyhKqkFVOX()) {
            return zzgwm.m37552EcrQTnpuWeU();
        }
        if (Build.VERSION.SDK_INT < 36) {
            return zzgwm.m37563zyhKqkFVOX(252);
        }
        Spatializer spatializer = this.f26363zyhKqkFVOX;
        spatializer.getClass();
        return AbstractC0881lE.m20693zyhKqkFVOX(spatializer).getSpatializedChannelMasks();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m29033qkFVOXoBRSAaY() {
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
        Handler handler;
        Spatializer spatializer = this.f26363zyhKqkFVOX;
        if (spatializer == null || (spatializer$OnSpatializerStateChangedListener = this.f26361RSAaYb) == null || (handler = this.f26362ixm) == null) {
            return;
        }
        spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
        handler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m29034oBRSAaY(zzd zzdVar, zzv zzvVar) {
        int i;
        if (!m29031zyhKqkFVOX()) {
            return false;
        }
        String str = zzvVar.f44838EcrQTnpuWeU;
        if (Objects.equals(str, "audio/eac3-joc")) {
            i = zzvVar.f44841EcrQTnpuWeU;
            if (i == 16) {
                i = 12;
            }
        } else if (Objects.equals(str, "audio/iamf")) {
            i = zzvVar.f44841EcrQTnpuWeU;
            if (i == -1) {
                i = 6;
            }
        } else if (Objects.equals(str, "audio/ac4")) {
            i = zzvVar.f44841EcrQTnpuWeU;
            if (i == 18 || i == 21) {
                i = 24;
            }
        } else {
            i = zzvVar.f44841EcrQTnpuWeU;
        }
        int iM35714oBRSAaY = zzfl.m35714oBRSAaY(i);
        if (iM35714oBRSAaY == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iM35714oBRSAaY);
        int i2 = zzvVar.f44854Cixm;
        if (i2 != -1) {
            channelMask.setSampleRate(i2);
        }
        Spatializer spatializer = this.f26363zyhKqkFVOX;
        spatializer.getClass();
        return AbstractC0881lE.m20693zyhKqkFVOX(spatializer).canBeSpatialized(zzdVar.m33497zyhKqkFVOX(), channelMask.build());
    }
}
