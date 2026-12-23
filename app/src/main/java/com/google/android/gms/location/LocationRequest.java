package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new zzbf();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public long f47499lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f47500VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f47501RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public float f47502zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f47503ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f47504EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f47505LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f47506jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f47507hKqkFVOX;

    @Deprecated
    public LocationRequest() {
        this.f47507hKqkFVOX = 102;
        this.f47504EcrQTnpuWeUz = 3600000L;
        this.f47500VOXoBRSAa = 600000L;
        this.f47501RSAaY = false;
        this.f47505LdHgwGPDjtfZsNJM = Long.MAX_VALUE;
        this.f47506jtfZsNJMlC = Integer.MAX_VALUE;
        this.f47502zyhKqkFVO = 0.0f;
        this.f47499lCixm = 0L;
        this.f47503ZsNJMlCixm = false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f47507hKqkFVOX == locationRequest.f47507hKqkFVOX && this.f47504EcrQTnpuWeUz == locationRequest.f47504EcrQTnpuWeUz && this.f47500VOXoBRSAa == locationRequest.f47500VOXoBRSAa && this.f47501RSAaY == locationRequest.f47501RSAaY && this.f47505LdHgwGPDjtfZsNJM == locationRequest.f47505LdHgwGPDjtfZsNJM && this.f47506jtfZsNJMlC == locationRequest.f47506jtfZsNJMlC && this.f47502zyhKqkFVO == locationRequest.f47502zyhKqkFVO && m44606x30d4d93a() == locationRequest.m44606x30d4d93a() && this.f47503ZsNJMlCixm == locationRequest.f47503ZsNJMlCixm) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.m28471EcrQTnpuWeUzy(Integer.valueOf(this.f47507hKqkFVOX), Long.valueOf(this.f47504EcrQTnpuWeUz), Float.valueOf(this.f47502zyhKqkFVO), Long.valueOf(this.f47499lCixm));
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i = this.f47507hKqkFVOX;
        if (i == 100) {
            str = "PRIORITY_HIGH_ACCURACY";
        } else if (i == 102) {
            str = "PRIORITY_BALANCED_POWER_ACCURACY";
        } else if (i != 104) {
            str = i != 105 ? "???" : "PRIORITY_NO_POWER";
        } else {
            str = "PRIORITY_LOW_POWER";
        }
        sb.append(str);
        if (this.f47507hKqkFVOX != 105) {
            sb.append(" requested=");
            sb.append(this.f47504EcrQTnpuWeUz);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.f47500VOXoBRSAa);
        sb.append("ms");
        if (this.f47499lCixm > this.f47504EcrQTnpuWeUz) {
            sb.append(" maxWait=");
            sb.append(this.f47499lCixm);
            sb.append("ms");
        }
        if (this.f47502zyhKqkFVO > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.f47502zyhKqkFVO);
            sb.append("m");
        }
        long j = this.f47505LdHgwGPDjtfZsNJM;
        if (j != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j - jElapsedRealtime);
            sb.append("ms");
        }
        if (this.f47506jtfZsNJMlC != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f47506jtfZsNJMlC);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28555DjtfZs(parcel, 1, this.f47507hKqkFVOX);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 2, this.f47504EcrQTnpuWeUz);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 3, this.f47500VOXoBRSAa);
        SafeParcelWriter.m28568ixm(parcel, 4, this.f47501RSAaY);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 5, this.f47505LdHgwGPDjtfZsNJM);
        SafeParcelWriter.m28555DjtfZs(parcel, 6, this.f47506jtfZsNJMlC);
        SafeParcelWriter.m28559lCixm(parcel, 7, this.f47502zyhKqkFVO);
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 8, this.f47499lCixm);
        SafeParcelWriter.m28568ixm(parcel, 9, this.f47503ZsNJMlCixm);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public long m44606x30d4d93a() {
        long j = this.f47499lCixm;
        long j2 = this.f47504EcrQTnpuWeUz;
        return j < j2 ? j2 : j;
    }

    public LocationRequest(int i, long j, long j2, boolean z, long j3, int i2, float f, long j4, boolean z2) {
        this.f47507hKqkFVOX = i;
        this.f47504EcrQTnpuWeUz = j;
        this.f47500VOXoBRSAa = j2;
        this.f47501RSAaY = z;
        this.f47505LdHgwGPDjtfZsNJM = j3;
        this.f47506jtfZsNJMlC = i2;
        this.f47502zyhKqkFVO = f;
        this.f47499lCixm = j4;
        this.f47503ZsNJMlCixm = z2;
    }
}
