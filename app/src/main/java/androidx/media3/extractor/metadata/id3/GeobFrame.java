package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new Parcelable.Creator<GeobFrame>() { // from class: androidx.media3.extractor.metadata.id3.GeobFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public GeobFrame[] newArray(int i) {
            return new GeobFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f12121VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f12122RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f12123EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final byte[] f12124LdHgwGPDjtfZsNJM;

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f12123EcrQTnpuWeUz = str;
        this.f12121VOXoBRSAa = str2;
        this.f12122RSAaY = str3;
        this.f12124LdHgwGPDjtfZsNJM = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GeobFrame.class == obj.getClass()) {
            GeobFrame geobFrame = (GeobFrame) obj;
            if (Util.m8380ixm(this.f12123EcrQTnpuWeUz, geobFrame.f12123EcrQTnpuWeUz) && Util.m8380ixm(this.f12121VOXoBRSAa, geobFrame.f12121VOXoBRSAa) && Util.m8380ixm(this.f12122RSAaY, geobFrame.f12122RSAaY) && Arrays.equals(this.f12124LdHgwGPDjtfZsNJM, geobFrame.f12124LdHgwGPDjtfZsNJM)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f12123EcrQTnpuWeUz;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f12121VOXoBRSAa;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f12122RSAaY;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f12124LdHgwGPDjtfZsNJM);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f12130hKqkFVOX + ": mimeType=" + this.f12123EcrQTnpuWeUz + ", filename=" + this.f12121VOXoBRSAa + ", description=" + this.f12122RSAaY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12123EcrQTnpuWeUz);
        parcel.writeString(this.f12121VOXoBRSAa);
        parcel.writeString(this.f12122RSAaY);
        parcel.writeByteArray(this.f12124LdHgwGPDjtfZsNJM);
    }

    public GeobFrame(Parcel parcel) {
        super("GEOB");
        this.f12123EcrQTnpuWeUz = (String) Util.m8338lCixm(parcel.readString());
        this.f12121VOXoBRSAa = (String) Util.m8338lCixm(parcel.readString());
        this.f12122RSAaY = (String) Util.m8338lCixm(parcel.readString());
        this.f12124LdHgwGPDjtfZsNJM = (byte[]) Util.m8338lCixm(parcel.createByteArray());
    }
}
