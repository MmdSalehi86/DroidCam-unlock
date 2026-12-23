package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzpk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzpk> CREATOR = new zzpl();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long f48836VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Long f48837RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Double f48838zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f48839EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final String f48840LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final String f48841jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f48842hKqkFVOX;

    public zzpk(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.f48842hKqkFVOX = i;
        this.f48839EcrQTnpuWeUz = str;
        this.f48836VOXoBRSAa = j;
        this.f48837RSAaY = l;
        this.f48838zyhKqkFVO = i == 1 ? f != null ? Double.valueOf(f.doubleValue()) : null : d;
        this.f48840LdHgwGPDjtfZsNJM = str2;
        this.f48841jtfZsNJMlC = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        zzpl.m45588zyhKqkFVOX(this, parcel, i);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object m45587zyhKqkFVOX() {
        Long l = this.f48837RSAaY;
        if (l != null) {
            return l;
        }
        Double d = this.f48838zyhKqkFVO;
        if (d != null) {
            return d;
        }
        String str = this.f48840LdHgwGPDjtfZsNJM;
        if (str != null) {
            return str;
        }
        return null;
    }

    public zzpk(zzpm zzpmVar) {
        this(zzpmVar.f48845ixm, zzpmVar.f48844RSAaYb, zzpmVar.f48847oBRSAaY, zzpmVar.f48843EcrQTnpuWeUzy);
    }

    public zzpk(String str, long j, Object obj, String str2) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        this.f48842hKqkFVOX = 2;
        this.f48839EcrQTnpuWeUz = str;
        this.f48836VOXoBRSAa = j;
        this.f48841jtfZsNJMlC = str2;
        if (obj == null) {
            this.f48837RSAaY = null;
            this.f48838zyhKqkFVO = null;
            this.f48840LdHgwGPDjtfZsNJM = null;
            return;
        }
        if (obj instanceof Long) {
            this.f48837RSAaY = (Long) obj;
            this.f48838zyhKqkFVO = null;
            this.f48840LdHgwGPDjtfZsNJM = null;
        } else if (obj instanceof String) {
            this.f48837RSAaY = null;
            this.f48838zyhKqkFVO = null;
            this.f48840LdHgwGPDjtfZsNJM = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f48837RSAaY = null;
                this.f48838zyhKqkFVO = (Double) obj;
                this.f48840LdHgwGPDjtfZsNJM = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
