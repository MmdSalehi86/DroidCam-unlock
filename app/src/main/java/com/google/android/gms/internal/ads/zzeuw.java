package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.graphics.Insets;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeuw implements zzfci {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f38353EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzeut f38354DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f38355RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean f38356fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f38357lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f38358ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f38359puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzr f38360zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Insets f38361YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f38362jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f38363qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final float f38364oBRSAaY;

    public zzeuw(com.google.android.gms.ads.internal.client.zzr zzrVar, String str, boolean z, String str2, float f, int i, int i2, String str3, int i3, boolean z2, Insets insets, zzeut zzeutVar) {
        Preconditions.m28489zyhKq(zzrVar, "the adSize must not be null");
        this.f38360zyhKqkFVOX = zzrVar;
        this.f38353EcrQTnpuWeUzy = str;
        this.f38358ixm = z;
        this.f38355RSAaYb = str2;
        this.f38364oBRSAaY = f;
        this.f38362jtfZsNJMlC = i;
        this.f38363qkFVOXoBRSAaY = i2;
        this.f38359puWeUzyhK = str3;
        this.f38357lCixm = i3;
        this.f38356fZsNJMl = z2;
        this.f38361YbLdHgwGPDjtfZsN = insets;
        this.f38354DjtfZs = zzeutVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfci
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* bridge */ /* synthetic */ void mo35225RSAaYb(Object obj) {
        com.google.android.gms.ads.internal.client.zzr zzrVar = this.f38360zyhKqkFVOX;
        Bundle bundle = (Bundle) obj;
        int i = zzrVar.f24203LdHgwGPDjtfZsNJM;
        zzfln.m35736EcrQTnpuWeUzy(bundle, "smart_w", "full", i == -1);
        int i2 = zzrVar.f24201EcrQTnpuWeUz;
        zzfln.m35736EcrQTnpuWeUzy(bundle, "smart_h", "auto", i2 == -2);
        zzfln.m35737RSAaYb(bundle, "ene", true, zzrVar.f24192EcrQTnpuWeU);
        zzfln.m35736EcrQTnpuWeUzy(bundle, "rafmt", "102", zzrVar.f24197eUzyhK);
        zzfln.m35736EcrQTnpuWeUzy(bundle, "rafmt", "108", zzrVar.f24191OXoBRS);
        zzfln.m35736EcrQTnpuWeUzy(bundle, "rafmt", "103", zzrVar.f24199OXoBRSAa);
        zzfln.m35736EcrQTnpuWeUzy(bundle, "rafmt", "105", zzrVar.f24202YbLdHgw);
        zzfln.m35737RSAaYb(bundle, "inline_adaptive_slot", true, this.f38356fZsNJMl);
        zzfln.m35737RSAaYb(bundle, "interscroller_slot", true, zzrVar.f24202YbLdHgw);
        zzfln.m35743oBRSAaY(bundle, "format", this.f38353EcrQTnpuWeUzy);
        zzfln.m35736EcrQTnpuWeUzy(bundle, "fluid", "height", this.f38358ixm);
        String str = this.f38355RSAaYb;
        zzfln.m35736EcrQTnpuWeUzy(bundle, "sz", str, !TextUtils.isEmpty(str));
        bundle.putFloat("u_sd", this.f38364oBRSAaY);
        bundle.putInt("sw", this.f38362jtfZsNJMlC);
        bundle.putInt("sh", this.f38363qkFVOXoBRSAaY);
        String str2 = this.f38359puWeUzyhK;
        zzfln.m35736EcrQTnpuWeUzy(bundle, "sc", str2, true ^ TextUtils.isEmpty(str2));
        int i3 = this.f38357lCixm;
        if (i3 != -1) {
            bundle.putInt("u_mso", i3);
        }
        Insets insets = this.f38361YbLdHgwGPDjtfZsN;
        if (insets != null) {
            bundle.putInt("sam_t", insets.f4907EcrQTnpuWeUzy);
            bundle.putInt("sam_b", insets.f4908RSAaYb);
            bundle.putInt("sam_l", insets.f4910zyhKqkFVOX);
            bundle.putInt("sam_r", insets.f4909ixm);
        }
        zzeut zzeutVar = this.f38354DjtfZs;
        if (zzeutVar != null) {
            bundle.putInt("rc_tl", zzeutVar.f38347zyhKqkFVOX);
            bundle.putInt("rc_tr", zzeutVar.f38344EcrQTnpuWeUzy);
            bundle.putInt("rc_bl", zzeutVar.f38346ixm);
            bundle.putInt("rc_br", zzeutVar.f38345RSAaYb);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        com.google.android.gms.ads.internal.client.zzr[] zzrVarArr = zzrVar.f24196zyhKqkFVO;
        if (zzrVarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", i2);
            bundle2.putInt("width", i);
            bundle2.putBoolean("is_fluid_height", zzrVar.f24198ZsNJMlCixm);
            arrayList.add(bundle2);
        } else {
            for (com.google.android.gms.ads.internal.client.zzr zzrVar2 : zzrVarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", zzrVar2.f24198ZsNJMlCixm);
                bundle3.putInt("height", zzrVar2.f24201EcrQTnpuWeUz);
                bundle3.putInt("width", zzrVar2.f24203LdHgwGPDjtfZsNJM);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
