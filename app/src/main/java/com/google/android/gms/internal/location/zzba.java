package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzba extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean f46034lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public String f46035EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f46036VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f46037RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final String f46038zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f46039ZsNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public long f46040Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final List f46041EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean f46042LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean f46043jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final LocationRequest f46044hKqkFVOX;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final List f46033XoBRSAaYbLdHgw = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<zzba> CREATOR = new zzbb();

    public zzba(LocationRequest locationRequest, List list, String str, boolean z, boolean z2, boolean z3, String str2, boolean z4, boolean z5, String str3, long j) {
        this.f46044hKqkFVOX = locationRequest;
        this.f46041EcrQTnpuWeUz = list;
        this.f46036VOXoBRSAa = str;
        this.f46037RSAaY = z;
        this.f46042LdHgwGPDjtfZsNJM = z2;
        this.f46043jtfZsNJMlC = z3;
        this.f46038zyhKqkFVO = str2;
        this.f46034lCixm = z4;
        this.f46039ZsNJMlCixm = z5;
        this.f46035EcrQTnpuWeU = str3;
        this.f46040Cixm = j;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static zzba m42222x30d4d93a(String str, LocationRequest locationRequest) {
        return new zzba(locationRequest, f46033XoBRSAaYbLdHgw, null, false, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzba) {
            zzba zzbaVar = (zzba) obj;
            if (Objects.m28473zyhKqkFVOX(this.f46044hKqkFVOX, zzbaVar.f46044hKqkFVOX) && Objects.m28473zyhKqkFVOX(this.f46041EcrQTnpuWeUz, zzbaVar.f46041EcrQTnpuWeUz) && Objects.m28473zyhKqkFVOX(this.f46036VOXoBRSAa, zzbaVar.f46036VOXoBRSAa) && this.f46037RSAaY == zzbaVar.f46037RSAaY && this.f46042LdHgwGPDjtfZsNJM == zzbaVar.f46042LdHgwGPDjtfZsNJM && this.f46043jtfZsNJMlC == zzbaVar.f46043jtfZsNJMlC && Objects.m28473zyhKqkFVOX(this.f46038zyhKqkFVO, zzbaVar.f46038zyhKqkFVO) && this.f46034lCixm == zzbaVar.f46034lCixm && this.f46039ZsNJMlCixm == zzbaVar.f46039ZsNJMlCixm && Objects.m28473zyhKqkFVOX(this.f46035EcrQTnpuWeU, zzbaVar.f46035EcrQTnpuWeU)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f46044hKqkFVOX.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f46044hKqkFVOX);
        if (this.f46036VOXoBRSAa != null) {
            sb.append(" tag=");
            sb.append(this.f46036VOXoBRSAa);
        }
        if (this.f46038zyhKqkFVO != null) {
            sb.append(" moduleId=");
            sb.append(this.f46038zyhKqkFVO);
        }
        if (this.f46035EcrQTnpuWeU != null) {
            sb.append(" contextAttributionTag=");
            sb.append(this.f46035EcrQTnpuWeU);
        }
        sb.append(" hideAppOps=");
        sb.append(this.f46037RSAaY);
        sb.append(" clients=");
        sb.append(this.f46041EcrQTnpuWeUz);
        sb.append(" forceCoarseLocation=");
        sb.append(this.f46042LdHgwGPDjtfZsNJM);
        if (this.f46043jtfZsNJMlC) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        if (this.f46034lCixm) {
            sb.append(" locationSettingsIgnored");
        }
        if (this.f46039ZsNJMlCixm) {
            sb.append(" inaccurateLocationsDelayed");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 1, this.f46044hKqkFVOX, i, false);
        SafeParcelWriter.m28582hKqkFVOX(parcel, 5, this.f46041EcrQTnpuWeUz, false);
        SafeParcelWriter.m28562lCixm(parcel, 6, this.f46036VOXoBRSAa, false);
        SafeParcelWriter.m28568ixm(parcel, 7, this.f46037RSAaY);
        SafeParcelWriter.m28568ixm(parcel, 8, this.f46042LdHgwGPDjtfZsNJM);
        SafeParcelWriter.m28568ixm(parcel, 9, this.f46043jtfZsNJMlC);
        SafeParcelWriter.m28562lCixm(parcel, 10, this.f46038zyhKqkFVO, false);
        SafeParcelWriter.m28568ixm(parcel, 11, this.f46034lCixm);
        SafeParcelWriter.m28568ixm(parcel, 12, this.f46039ZsNJMlCixm);
        SafeParcelWriter.m28562lCixm(parcel, 13, this.f46035EcrQTnpuWeU, false);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 14, this.f46040Cixm);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final zzba m42223AaYbLdH(String str) {
        this.f46035EcrQTnpuWeU = str;
        return this;
    }
}
