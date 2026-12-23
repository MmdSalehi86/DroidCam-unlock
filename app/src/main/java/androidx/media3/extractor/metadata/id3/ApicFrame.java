package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new Parcelable.Creator<ApicFrame>() { // from class: androidx.media3.extractor.metadata.id3.ApicFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ApicFrame[] newArray(int i) {
            return new ApicFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f12102VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f12103RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f12104EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final byte[] f12105LdHgwGPDjtfZsNJM;

    public ApicFrame(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.f12104EcrQTnpuWeUz = str;
        this.f12102VOXoBRSAa = str2;
        this.f12103RSAaY = i;
        this.f12105LdHgwGPDjtfZsNJM = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ApicFrame.class == obj.getClass()) {
            ApicFrame apicFrame = (ApicFrame) obj;
            if (this.f12103RSAaY == apicFrame.f12103RSAaY && Util.m8380ixm(this.f12104EcrQTnpuWeUz, apicFrame.f12104EcrQTnpuWeUz) && Util.m8380ixm(this.f12102VOXoBRSAa, apicFrame.f12102VOXoBRSAa) && Arrays.equals(this.f12105LdHgwGPDjtfZsNJM, apicFrame.f12105LdHgwGPDjtfZsNJM)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (527 + this.f12103RSAaY) * 31;
        String str = this.f12104EcrQTnpuWeUz;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f12102VOXoBRSAa;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f12105LdHgwGPDjtfZsNJM);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f12130hKqkFVOX + ": mimeType=" + this.f12104EcrQTnpuWeUz + ", description=" + this.f12102VOXoBRSAa;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12104EcrQTnpuWeUz);
        parcel.writeString(this.f12102VOXoBRSAa);
        parcel.writeInt(this.f12103RSAaY);
        parcel.writeByteArray(this.f12105LdHgwGPDjtfZsNJM);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public void mo7643VOXoBRSAa(MediaMetadata.Builder builder) {
        builder.m7609XoBRSAaYbLdHgw(this.f12105LdHgwGPDjtfZsNJM, this.f12103RSAaY);
    }

    public ApicFrame(Parcel parcel) {
        super("APIC");
        this.f12104EcrQTnpuWeUz = (String) Util.m8338lCixm(parcel.readString());
        this.f12102VOXoBRSAa = parcel.readString();
        this.f12103RSAaY = parcel.readInt();
        this.f12105LdHgwGPDjtfZsNJM = (byte[]) Util.m8338lCixm(parcel.createByteArray());
    }
}
