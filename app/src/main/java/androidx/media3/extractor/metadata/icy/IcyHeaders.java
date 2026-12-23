package androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1145r8;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new Parcelable.Creator<IcyHeaders>() { // from class: androidx.media3.extractor.metadata.icy.IcyHeaders.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IcyHeaders[] newArray(int i) {
            return new IcyHeaders[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f12093VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f12094RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f12095EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final boolean f12096LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int f12097jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f12098hKqkFVOX;

    public IcyHeaders(int i, String str, String str2, String str3, boolean z, int i2) {
        Assertions.m8063zyhKqkFVOX(i2 == -1 || i2 > 0);
        this.f12098hKqkFVOX = i;
        this.f12095EcrQTnpuWeUz = str;
        this.f12093VOXoBRSAa = str2;
        this.f12094RSAaY = str3;
        this.f12096LdHgwGPDjtfZsNJM = z;
        this.f12097jtfZsNJMlC = i2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static IcyHeaders m12345zyhKqkFVOX(Map map) {
        boolean z;
        int i;
        String str;
        String str2;
        boolean zEquals;
        int i2;
        List list = (List) map.get("icy-br");
        boolean z2 = true;
        int i3 = -1;
        if (list != null) {
            String str3 = (String) list.get(0);
            try {
                i2 = Integer.parseInt(str3) * 1000;
                if (i2 > 0) {
                    z = true;
                } else {
                    try {
                        Log.m8166puWeUzyhK("IcyHeaders", "Invalid bitrate: " + str3);
                        z = false;
                        i2 = -1;
                    } catch (NumberFormatException unused) {
                        Log.m8166puWeUzyhK("IcyHeaders", "Invalid bitrate header: " + str3);
                        z = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i2 = -1;
            }
            i = i2;
        } else {
            z = false;
            i = -1;
        }
        List list2 = (List) map.get("icy-genre");
        String str4 = null;
        if (list2 != null) {
            str4 = (String) list2.get(0);
            z = true;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str = (String) list3.get(0);
            z = true;
        } else {
            str = str4;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str2 = (String) list4.get(0);
            z = true;
        } else {
            str2 = str4;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i4 = Integer.parseInt(str5);
                if (i4 > 0) {
                    i3 = i4;
                } else {
                    try {
                        Log.m8166puWeUzyhK("IcyHeaders", "Invalid metadata interval: " + str5);
                        z2 = z;
                    } catch (NumberFormatException unused3) {
                        i3 = i4;
                        Log.m8166puWeUzyhK("IcyHeaders", "Invalid metadata interval: " + str5);
                    }
                }
                z = z2;
            } catch (NumberFormatException unused4) {
            }
        }
        return z ? new IcyHeaders(i, str4, str, str2, zEquals, i3) : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && IcyHeaders.class == obj.getClass()) {
            IcyHeaders icyHeaders = (IcyHeaders) obj;
            if (this.f12098hKqkFVOX == icyHeaders.f12098hKqkFVOX && Util.m8380ixm(this.f12095EcrQTnpuWeUz, icyHeaders.f12095EcrQTnpuWeUz) && Util.m8380ixm(this.f12093VOXoBRSAa, icyHeaders.f12093VOXoBRSAa) && Util.m8380ixm(this.f12094RSAaY, icyHeaders.f12094RSAaY) && this.f12096LdHgwGPDjtfZsNJM == icyHeaders.f12096LdHgwGPDjtfZsNJM && this.f12097jtfZsNJMlC == icyHeaders.f12097jtfZsNJMlC) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (527 + this.f12098hKqkFVOX) * 31;
        String str = this.f12095EcrQTnpuWeUz;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f12093VOXoBRSAa;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f12094RSAaY;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f12096LdHgwGPDjtfZsNJM ? 1 : 0)) * 31) + this.f12097jtfZsNJMlC;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f12093VOXoBRSAa + "\", genre=\"" + this.f12095EcrQTnpuWeUz + "\", bitrate=" + this.f12098hKqkFVOX + ", metadataInterval=" + this.f12097jtfZsNJMlC;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12098hKqkFVOX);
        parcel.writeString(this.f12095EcrQTnpuWeUz);
        parcel.writeString(this.f12093VOXoBRSAa);
        parcel.writeString(this.f12094RSAaY);
        Util.m8383ZsNJMlCixm(parcel, this.f12096LdHgwGPDjtfZsNJM);
        parcel.writeInt(this.f12097jtfZsNJMlC);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public /* synthetic */ Format mo7641RSAaYb() {
        return AbstractC1145r8.m21298EcrQTnpuWeUzy(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
    public /* synthetic */ byte[] mo7642() {
        return AbstractC1145r8.m21300zyhKqkFVOX(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public void mo7643VOXoBRSAa(MediaMetadata.Builder builder) {
        String str = this.f12093VOXoBRSAa;
        if (str != null) {
            builder.m7633jtfZsNJMl(str);
        }
        String str2 = this.f12095EcrQTnpuWeUz;
        if (str2 != null) {
            builder.m7601(str2);
        }
    }

    public IcyHeaders(Parcel parcel) {
        this.f12098hKqkFVOX = parcel.readInt();
        this.f12095EcrQTnpuWeUz = parcel.readString();
        this.f12093VOXoBRSAa = parcel.readString();
        this.f12094RSAaY = parcel.readString();
        this.f12096LdHgwGPDjtfZsNJM = Util.m8337kFVOXoB(parcel);
        this.f12097jtfZsNJMlC = parcel.readInt();
    }
}
