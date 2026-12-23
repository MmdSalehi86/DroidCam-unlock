package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzejl extends zzejm {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final SparseArray f37440puWeUzyhK;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzdbw f37441RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f37442ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzejd f37443jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public zzbhv.zzq f37444qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final TelephonyManager f37445oBRSAaY;

    static {
        SparseArray sparseArray = new SparseArray();
        f37440puWeUzyhK = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), zzbhv.zzaf.zzd.CONNECTED);
        int iOrdinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        zzbhv.zzaf.zzd zzdVar = zzbhv.zzaf.zzd.CONNECTING;
        sparseArray.put(iOrdinal, zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), zzbhv.zzaf.zzd.DISCONNECTING);
        int iOrdinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        zzbhv.zzaf.zzd zzdVar2 = zzbhv.zzaf.zzd.DISCONNECTED;
        sparseArray.put(iOrdinal2, zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), zzdVar2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), zzbhv.zzaf.zzd.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), zzdVar);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), zzdVar);
    }

    public zzejl(Context context, zzdbw zzdbwVar, zzejd zzejdVar, zzeiz zzeizVar, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        super(zzeizVar, zzgVar);
        this.f37442ixm = context;
        this.f37441RSAaYb = zzdbwVar;
        this.f37443jtfZsNJMlC = zzejdVar;
        this.f37445oBRSAaY = (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final /* synthetic */ zzbhv.zzaf.zzd m34831jtfZsNJMlC(Bundle bundle) {
        return (zzbhv.zzaf.zzd) f37440puWeUzyhK.get(zzfln.m35740zyhKqkFVOX(zzfln.m35740zyhKqkFVOX(bundle, "device"), "network").getInt("active_network_state", -1), zzbhv.zzaf.zzd.UNSPECIFIED);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final zzbhv.zzq m34832qkFVOXoBRSAaY(boolean z) {
        return z ? zzbhv.zzq.ENUM_TRUE : zzbhv.zzq.ENUM_FALSE;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34833EcrQTnpuWeUzy(boolean z) {
        zzhbw.m37812OXoBRSAaYbL(this.f37441RSAaYb.m33552zyhKqkFVOX(new Bundle()), new zzejk(this, z), zzcfr.f31540puWeUzyhK);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ byte[] m34834RSAaYb(boolean z, ArrayList arrayList, zzbhv.zzab zzabVar, zzbhv.zzaf.zzd zzdVar) {
        zzbhv.zzaf.zza.C0112zza c0112zzaM31133JMlC = zzbhv.zzaf.zza.m31133JMlC();
        c0112zzaM31133JMlC.m31171x6428a58a(arrayList);
        Context context = this.f37442ixm;
        c0112zzaM31133JMlC.m31169XoBRSAaYbLdHgw(m34832qkFVOXoBRSAaY(Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0));
        c0112zzaM31133JMlC.m31170eUzyhK(com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27335oBRSAaY(context, this.f37445oBRSAaY));
        zzejd zzejdVar = this.f37443jtfZsNJMlC;
        c0112zzaM31133JMlC.m31172YbLdHgwGPDjtfZsN(zzejdVar.m34825jtfZsNJMlC());
        c0112zzaM31133JMlC.m31178Cixm(zzejdVar.m34820fZsNJMl());
        c0112zzaM31133JMlC.m31175YbLdHgw(zzejdVar.m34819RSAaYb());
        c0112zzaM31133JMlC.m31166xb13f1487(zzdVar);
        c0112zzaM31133JMlC.m31176ixm(zzabVar);
        c0112zzaM31133JMlC.m31167OXoBRS(this.f37444qkFVOXoBRSAaY);
        c0112zzaM31133JMlC.m31168zyhKq(m34832qkFVOXoBRSAaY(z));
        c0112zzaM31133JMlC.m31177VOXoBRSAaYb(zzejdVar.m34818EcrQTnpuWeUzy());
        c0112zzaM31133JMlC.m31173sNJMlCixm(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        c0112zzaM31133JMlC.m31174Cixm(m34832qkFVOXoBRSAaY(Settings.Global.getInt(context.getContentResolver(), "wifi_on", 0) != 0));
        return ((zzbhv.zzaf.zza) c0112zzaM31133JMlC.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzbhv.zzab m34835ixm(Bundle bundle) {
        zzbhv.zzab.zzb zzbVar;
        zzbhv.zzab.zza zzaVarM31099zyhK = zzbhv.zzab.m31099zyhK();
        int i = bundle.getInt("cnt", -2);
        int i2 = bundle.getInt("gnt", 0);
        if (i == -1) {
            this.f37444qkFVOXoBRSAaY = zzbhv.zzq.ENUM_TRUE;
        } else {
            this.f37444qkFVOXoBRSAaY = zzbhv.zzq.ENUM_FALSE;
            if (i == 0) {
                zzaVarM31099zyhK.m31105Cixm(zzbhv.zzab.zzc.CELL);
            } else if (i != 1) {
                zzaVarM31099zyhK.m31105Cixm(zzbhv.zzab.zzc.NETWORKTYPE_UNSPECIFIED);
            } else {
                zzaVarM31099zyhK.m31105Cixm(zzbhv.zzab.zzc.WIFI);
            }
            switch (i2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    zzbVar = zzbhv.zzab.zzb.TWO_G;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    zzbVar = zzbhv.zzab.zzb.THREE_G;
                    break;
                case 13:
                    zzbVar = zzbhv.zzab.zzb.LTE;
                    break;
                default:
                    zzbVar = zzbhv.zzab.zzb.CELLULAR_NETWORK_TYPE_UNSPECIFIED;
                    break;
            }
            zzaVarM31099zyhK.m31104XoBRSAaYbLdHgw(zzbVar);
        }
        return (zzbhv.zzab) zzaVarM31099zyhK.m39587LdHgwGPDjtfZsNJM();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzejd m34836oBRSAaY() {
        return this.f37443jtfZsNJMlC;
    }
}
