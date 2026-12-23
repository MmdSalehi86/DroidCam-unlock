package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzccr extends RewardedAd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzcci f31324EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzcda f31325RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f31326ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final AtomicReference f31327zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f31328jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final AtomicLong f31329qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public FullScreenContentCallback f31330oBRSAaY;

    public zzccr(Context context, String str) {
        this(context, str, com.google.android.gms.ads.internal.client.zzay.m26556EcrQTnpuWeUzy().m26548jtfZsNJMlC(context, str, new zzbuy()));
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo27766RSAaYb(boolean z) {
        try {
            zzcci zzcciVar = this.f31324EcrQTnpuWeUzy;
            if (zzcciVar != null) {
                zzcciVar.mo26851GPDjtfZsNJMl(z);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo27767ixm(FullScreenContentCallback fullScreenContentCallback) {
        this.f31330oBRSAaY = fullScreenContentCallback;
        this.f31325RSAaYb.m32156hKqkFVOXoBRS(fullScreenContentCallback);
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final ResponseInfo mo27768zyhKqkFVOX() {
        com.google.android.gms.ads.internal.client.zzdx zzdxVarMo26860qkFVOXoB = null;
        try {
            zzcci zzcciVar = this.f31324EcrQTnpuWeUzy;
            if (zzcciVar != null) {
                zzdxVarMo26860qkFVOXoB = zzcciVar.mo26860qkFVOXoB();
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
        return ResponseInfo.m26433jtfZsNJMlC(zzdxVarMo26860qkFVOXoB);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m32146jtfZsNJMlC(com.google.android.gms.ads.internal.client.zzeh zzehVar, RewardedAdLoadCallback rewardedAdLoadCallback) {
        try {
            zzcci zzcciVar = this.f31324EcrQTnpuWeUzy;
            if (zzcciVar != null) {
                zzehVar.m26773RSAaYbLdHgwGP(this.f31328jtfZsNJMlC);
                zzcciVar.mo26855YbLdHgwGPDjtfZ(com.google.android.gms.ads.internal.client.zzq.f24189zyhKqkFVOX.m26886zyhKqkFVOX(this.f31326ixm, zzehVar), new zzccv(rewardedAdLoadCallback, this));
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.ads.rewarded.RewardedAd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo27769oBRSAaY(Activity activity, OnUserEarnedRewardListener onUserEarnedRewardListener) {
        zzcda zzcdaVar = this.f31325RSAaYb;
        zzcdaVar.m32157gwGPDjtfZsNJMl(onUserEarnedRewardListener);
        if (activity == null) {
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            zzcci zzcciVar = this.f31324EcrQTnpuWeUzy;
            if (zzcciVar != null) {
                zzcciVar.mo26866vIEcr(zzcdaVar);
                zzcciVar.mo26856lCixm(ObjectWrapper.m28858xa7fb02d5(activity));
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
        }
    }

    public zzccr(Context context, String str, zzcci zzcciVar) {
        this.f31328jtfZsNJMlC = System.currentTimeMillis();
        this.f31329qkFVOXoBRSAaY = new AtomicLong();
        this.f31326ixm = context.getApplicationContext();
        this.f31327zyhKqkFVOX = new AtomicReference(str);
        this.f31324EcrQTnpuWeUzy = zzcciVar;
        this.f31325RSAaYb = new zzcda();
    }
}
