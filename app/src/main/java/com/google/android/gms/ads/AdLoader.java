package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzbn;
import com.google.android.gms.ads.internal.client.zzbq;
import com.google.android.gms.ads.internal.client.zzeh;
import com.google.android.gms.ads.internal.client.zzff;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbko;
import com.google.android.gms.internal.ads.zzblt;
import com.google.android.gms.internal.ads.zzbob;
import com.google.android.gms.internal.ads.zzboe;
import com.google.android.gms.internal.ads.zzbuy;
import com.google.android.gms.internal.ads.zzbyq;

/* JADX INFO: loaded from: classes2.dex */
public class AdLoader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f23856EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzbn f23857ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzq f23858zyhKqkFVOX;

    public static class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final zzbq f23859EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Context f23860zyhKqkFVOX;

        public Builder(Context context, String str) {
            Context context2 = (Context) Preconditions.m28489zyhKq(context, "context cannot be null");
            zzbq zzbqVarM26543ixm = zzay.m26556EcrQTnpuWeUzy().m26543ixm(context, str, new zzbuy());
            this.f23860zyhKqkFVOX = context2;
            this.f23859EcrQTnpuWeUzy = zzbqVarM26543ixm;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m26375EcrQTnpuWeUzy(NativeAd.OnNativeAdLoadedListener onNativeAdLoadedListener) {
            try {
                this.f23859EcrQTnpuWeUzy.mo26593x1804d471(new zzbyq(onNativeAdLoadedListener));
                return this;
            } catch (RemoteException e) {
                zzo.m27059qkFVOXoBRSAaY("Failed to add google native ad listener", e);
                return this;
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Builder m26376RSAaYb(NativeAdOptions nativeAdOptions) {
            try {
                this.f23859EcrQTnpuWeUzy.mo26591qkFVOX(new zzblt(4, nativeAdOptions.m27570oBRSAaY(), -1, nativeAdOptions.m27563RSAaYb(), nativeAdOptions.m27567zyhKqkFVOX(), nativeAdOptions.m27565ixm() != null ? new zzfw(nativeAdOptions.m27565ixm()) : null, nativeAdOptions.m27568jtfZsNJMlC(), nativeAdOptions.m27562EcrQTnpuWeUzy(), nativeAdOptions.m27569qkFVOXoBRSAaY(), nativeAdOptions.m27566puWeUzyhK(), nativeAdOptions.m27564lCixm() - 1));
                return this;
            } catch (RemoteException e) {
                zzo.m27059qkFVOXoBRSAaY("Failed to specify native ad options", e);
                return this;
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m26377ixm(AdListener adListener) {
            try {
                this.f23859EcrQTnpuWeUzy.mo26592bLdHgwGPDjtfZsNJM(new com.google.android.gms.ads.internal.client.zzg(adListener));
                return this;
            } catch (RemoteException e) {
                zzo.m27059qkFVOXoBRSAaY("Failed to set AdListener.", e);
                return this;
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public AdLoader m26378zyhKqkFVOX() {
            try {
                return new AdLoader(this.f23860zyhKqkFVOX, this.f23859EcrQTnpuWeUzy.mo26594ixm(), zzq.f24189zyhKqkFVOX);
            } catch (RemoteException e) {
                zzo.m27052RSAaYb("Failed to build AdLoader.", e);
                return new AdLoader(this.f23860zyhKqkFVOX, new zzff().m26837hKqkFVOXoBRS(), zzq.f24189zyhKqkFVOX);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Builder m26379jtfZsNJMlC(String str, com.google.android.gms.ads.formats.zze zzeVar, com.google.android.gms.ads.formats.zzd zzdVar) {
            zzbob zzbobVar = new zzbob(zzeVar, zzdVar);
            try {
                this.f23859EcrQTnpuWeUzy.mo26595MlCixm(str, zzbobVar.m31632zyhKqkFVOX(), zzbobVar.m31629EcrQTnpuWeUzy());
                return this;
            } catch (RemoteException e) {
                zzo.m27059qkFVOXoBRSAaY("Failed to add custom template ad listener", e);
                return this;
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final Builder m26380qkFVOXoBRSAaY(com.google.android.gms.ads.formats.NativeAdOptions nativeAdOptions) {
            try {
                this.f23859EcrQTnpuWeUzy.mo26591qkFVOX(new zzblt(nativeAdOptions));
                return this;
            } catch (RemoteException e) {
                zzo.m27059qkFVOXoBRSAaY("Failed to specify native ad options", e);
                return this;
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Builder m26381oBRSAaY(com.google.android.gms.ads.formats.zzg zzgVar) {
            try {
                this.f23859EcrQTnpuWeUzy.mo26593x1804d471(new zzboe(zzgVar));
                return this;
            } catch (RemoteException e) {
                zzo.m27059qkFVOXoBRSAaY("Failed to add google native ad listener", e);
                return this;
            }
        }
    }

    public AdLoader(Context context, zzbn zzbnVar, zzq zzqVar) {
        this.f23856EcrQTnpuWeUzy = context;
        this.f23857ixm = zzbnVar;
        this.f23858zyhKqkFVOX = zzqVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m26372EcrQTnpuWeUzy(zzeh zzehVar) {
        try {
            this.f23857ixm.mo26586puWeUzyh(this.f23858zyhKqkFVOX.m26886zyhKqkFVOX(this.f23856EcrQTnpuWeUzy, zzehVar));
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Failed to load ad.", e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m26373ixm(final zzeh zzehVar) {
        Context context = this.f23856EcrQTnpuWeUzy;
        zzbiq.m31383zyhKqkFVOX(context);
        if (((Boolean) zzbko.f30536ixm.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29712XoBRSAaYbLdH)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.google.android.gms.ads.zza
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f25060hKqkFVOX.m26372EcrQTnpuWeUzy(zzehVar);
                    }
                });
                return;
            }
        }
        try {
            this.f23857ixm.mo26586puWeUzyh(this.f23858zyhKqkFVOX.m26886zyhKqkFVOX(context, zzehVar));
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Failed to load ad.", e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m26374zyhKqkFVOX(AdRequest adRequest) {
        m26373ixm(adRequest.f23861zyhKqkFVOX);
    }
}
