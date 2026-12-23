package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfry {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f39805EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f39806RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzbap f39807lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f39808ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Clock f39809puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzepd f39810zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzfkr f39811jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzfks f39812qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context f39813oBRSAaY;

    public zzfry(zzepd zzepdVar, VersionInfoParcel versionInfoParcel, String str, String str2, Context context, zzfkr zzfkrVar, zzfks zzfksVar, Clock clock, zzbap zzbapVar) {
        this.f39810zyhKqkFVOX = zzepdVar;
        this.f39805EcrQTnpuWeUzy = versionInfoParcel.f24340hKqkFVOX;
        this.f39808ixm = str;
        this.f39806RSAaYb = str2;
        this.f39813oBRSAaY = context;
        this.f39811jtfZsNJMlC = zzfkrVar;
        this.f39812qkFVOXoBRSAaY = zzfksVar;
        this.f39809puWeUzyhK = clock;
        this.f39807lCixm = zzbapVar;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m36116RSAaYb(String str, String str2, String str3) {
        if (true == TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        return str.replaceAll(str2, str3);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m36118qkFVOXoBRSAaY(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return com.google.android.gms.ads.internal.util.client.zzl.m27027fZsNJMl() ? "fakeForAdDebugLog" : str;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060 A[LOOP:0: B:13:0x005a->B:15:0x0060, LOOP_END] */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List m36121ixm(zzfkf zzfkfVar, List list, zzcbp zzcbpVar) {
        zzfkr zzfkrVar;
        zzgth zzgthVarM37374RSAaYb;
        String str;
        String str2;
        Iterator it;
        ArrayList arrayList = new ArrayList();
        long jMo28736zyhKqkFVOX = this.f39809puWeUzyhK.mo28736zyhKqkFVOX();
        try {
            String strMo32083EcrQTnpuWeUzy = zzcbpVar.mo32083EcrQTnpuWeUzy();
            String string = Integer.toString(zzcbpVar.zzc());
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30090)).booleanValue()) {
                zzfks zzfksVar = this.f39812qkFVOXoBRSAaY;
                if (zzfksVar == null) {
                    zzgthVarM37374RSAaYb = zzgth.m37375ixm();
                } else {
                    zzfkrVar = zzfksVar.f39412zyhKqkFVOX;
                }
                str = (String) zzgthVarM37374RSAaYb.mo37353EcrQTnpuWeUzy(new zzgta() { // from class: com.google.android.gms.internal.ads.zzfrx
                    @Override // com.google.android.gms.internal.ads.zzgta
                    public final /* synthetic */ Object apply(Object obj) {
                        return zzfry.m36118qkFVOXoBRSAaY(((zzfkr) obj).f39411zyhKqkFVOX);
                    }
                }).mo37354zyhKqkFVOX("");
                str2 = (String) zzgthVarM37374RSAaYb.mo37353EcrQTnpuWeUzy(new zzgta() { // from class: com.google.android.gms.internal.ads.zzfrw
                    @Override // com.google.android.gms.internal.ads.zzgta
                    public final /* synthetic */ Object apply(Object obj) {
                        return zzfry.m36118qkFVOXoBRSAaY(((zzfkr) obj).f39410EcrQTnpuWeUzy);
                    }
                }).mo37354zyhKqkFVOX("");
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(zzceb.m32222zyhKqkFVOX(m36116RSAaYb(m36116RSAaYb(m36116RSAaYb(m36116RSAaYb(m36116RSAaYb(m36116RSAaYb((String) it.next(), "@gw_rwd_userid@", Uri.encode(str)), "@gw_rwd_custom_data@", Uri.encode(str2)), "@gw_tmstmp@", Long.toString(jMo28736zyhKqkFVOX)), "@gw_rwd_itm@", Uri.encode(strMo32083EcrQTnpuWeUzy)), "@gw_rwd_amt@", string), "@gw_sdkver@", this.f39805EcrQTnpuWeUzy), this.f39813oBRSAaY, zzfkfVar.f39364Cixm, zzfkfVar.f39288yhKqkFVOXoB));
                }
                return arrayList;
            }
            zzfkrVar = this.f39811jtfZsNJMlC;
            zzgthVarM37374RSAaYb = zzgth.m37374RSAaYb(zzfkrVar);
            str = (String) zzgthVarM37374RSAaYb.mo37353EcrQTnpuWeUzy(new zzgta() { // from class: com.google.android.gms.internal.ads.zzfrx
                @Override // com.google.android.gms.internal.ads.zzgta
                public final /* synthetic */ Object apply(Object obj) {
                    return zzfry.m36118qkFVOXoBRSAaY(((zzfkr) obj).f39411zyhKqkFVOX);
                }
            }).mo37354zyhKqkFVOX("");
            str2 = (String) zzgthVarM37374RSAaYb.mo37353EcrQTnpuWeUzy(new zzgta() { // from class: com.google.android.gms.internal.ads.zzfrw
                @Override // com.google.android.gms.internal.ads.zzgta
                public final /* synthetic */ Object apply(Object obj) {
                    return zzfry.m36118qkFVOXoBRSAaY(((zzfkr) obj).f39410EcrQTnpuWeUzy);
                }
            }).mo37354zyhKqkFVOX("");
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzceb.m32222zyhKqkFVOX(m36116RSAaYb(m36116RSAaYb(m36116RSAaYb(m36116RSAaYb(m36116RSAaYb(m36116RSAaYb((String) it.next(), "@gw_rwd_userid@", Uri.encode(str)), "@gw_rwd_custom_data@", Uri.encode(str2)), "@gw_tmstmp@", Long.toString(jMo28736zyhKqkFVOX)), "@gw_rwd_itm@", Uri.encode(strMo32083EcrQTnpuWeUzy)), "@gw_rwd_amt@", string), "@gw_sdkver@", this.f39805EcrQTnpuWeUzy), this.f39813oBRSAaY, zzfkfVar.f39364Cixm, zzfkfVar.f39288yhKqkFVOXoB));
            }
            return arrayList;
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Unable to determine award type and amount.", e);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List m36122zyhKqkFVOX(zzfkq zzfkqVar, zzfkf zzfkfVar, List list) {
        return m36120EcrQTnpuWeUzy(zzfkqVar, zzfkfVar, false, "", "", list, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0158  */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final List m36120EcrQTnpuWeUzy(zzfkq zzfkqVar, zzfkf zzfkfVar, boolean z, String str, String str2, List list, zzdbn zzdbnVar, zzcfe zzcfeVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            boolean z2 = true;
            String strM36116RSAaYb = m36116RSAaYb(m36116RSAaYb(m36116RSAaYb((String) it.next(), "@gw_adlocid@", zzfkqVar.f39409zyhKqkFVOX.f39401zyhKqkFVOX.f39459qkFVOXoBRSAaY), "@gw_adnetrefresh@", true != z ? "0" : "1"), "@gw_sdkver@", this.f39805EcrQTnpuWeUzy);
            if (zzfkfVar != null) {
                String strM36116RSAaYb2 = m36116RSAaYb(m36116RSAaYb(m36116RSAaYb(strM36116RSAaYb, "@gw_qdata@", zzfkfVar.f39370hKqkFVOX), NIUmUeJA.VoxLgMllxRZl, zzfkfVar.f39350AaYbLdHgwGPDjtfZ), "@gw_allocid@", zzfkfVar.f39320sNJMlCixm);
                Context context = this.f39813oBRSAaY;
                strM36116RSAaYb = zzceb.m32222zyhKqkFVOX(strM36116RSAaYb2, context, zzfkfVar.f39364Cixm, zzfkfVar.f39288yhKqkFVOXoB);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29953RSAaYb)).booleanValue() && zzfkfVar.f39360oBRSAaY == 4) {
                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                    strM36116RSAaYb = m36116RSAaYb(strM36116RSAaYb, "@gw_aps@", true != com.google.android.gms.ads.internal.util.zzs.m27272fZsNJMl(context) ? "0" : "1");
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29752RSAaYbLdHgwGPDjtf)).booleanValue() && zzcfeVar != null) {
                    int i = zzcfeVar.f31499zyhKqkFVOX;
                    String strM36116RSAaYb3 = m36116RSAaYb(strM36116RSAaYb, "@gw_is@", i >= 0 ? Integer.toString(i) : "");
                    int i2 = zzcfeVar.f31497EcrQTnpuWeUzy;
                    String strM36116RSAaYb4 = m36116RSAaYb(strM36116RSAaYb3, "@gw_fis@", i2 >= 0 ? Integer.toString(i2) : "");
                    int i3 = zzcfeVar.f31498ixm;
                    strM36116RSAaYb = m36116RSAaYb(strM36116RSAaYb4, "@gw_sfis@", i3 >= 0 ? Integer.toString(i3) : "");
                }
            }
            zzepd zzepdVar = this.f39810zyhKqkFVOX;
            String strM36116RSAaYb5 = m36116RSAaYb(m36116RSAaYb(m36116RSAaYb(m36116RSAaYb(strM36116RSAaYb, "@gw_adnetstatus@", zzepdVar.m35029qkFVOXoBRSAaY()), "@gw_ttr@", Long.toString(zzepdVar.m35024puWeUzyhK(), 10)), "@gw_seqnum@", this.f39808ixm), "@gw_sessid@", this.f39806RSAaYb);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30147YbLdHgwGPDjt)).booleanValue()) {
                strM36116RSAaYb5 = (zzdbnVar == null || zzdbnVar.m33539zyhKqkFVOX() <= 0) ? m36116RSAaYb(strM36116RSAaYb5, "@gw_placement_id@", "") : m36116RSAaYb(strM36116RSAaYb5, "@gw_placement_id@", Long.toString(zzdbnVar.m33539zyhKqkFVOX(), 10));
            }
            boolean z3 = false;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29645wGPDjtfZ)).booleanValue() && !TextUtils.isEmpty(str)) {
                z3 = true;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean z4 = !zIsEmpty;
            if (z3) {
                z2 = z4;
            } else {
                if (!zIsEmpty) {
                }
                arrayList.add(strM36116RSAaYb5);
            }
            if (this.f39807lCixm.m30686zyhKqkFVOX(Uri.parse(strM36116RSAaYb5))) {
                Uri.Builder builderBuildUpon = Uri.parse(strM36116RSAaYb5).buildUpon();
                if (z3) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("ms", str);
                }
                if (z2) {
                    builderBuildUpon = builderBuildUpon.appendQueryParameter("attok", str2);
                }
                strM36116RSAaYb5 = builderBuildUpon.build().toString();
            }
            arrayList.add(strM36116RSAaYb5);
        }
        return arrayList;
    }
}
