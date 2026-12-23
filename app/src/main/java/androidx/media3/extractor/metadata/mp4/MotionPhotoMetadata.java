package androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import com.dev47apps.obsdroidcam.AbstractC1145r8;
import com.dev47apps.obsdroidcam.V3;

/* JADX INFO: loaded from: classes.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new Parcelable.Creator<MotionPhotoMetadata>() { // from class: androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MotionPhotoMetadata[] newArray(int i) {
            return new MotionPhotoMetadata[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long f12147VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final long f12148RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f12149EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long f12150LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long f12151hKqkFVOX;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MotionPhotoMetadata.class == obj.getClass()) {
            MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
            if (this.f12151hKqkFVOX == motionPhotoMetadata.f12151hKqkFVOX && this.f12149EcrQTnpuWeUz == motionPhotoMetadata.f12149EcrQTnpuWeUz && this.f12147VOXoBRSAa == motionPhotoMetadata.f12147VOXoBRSAa && this.f12148RSAaY == motionPhotoMetadata.f12148RSAaY && this.f12150LdHgwGPDjtfZsNJM == motionPhotoMetadata.f12150LdHgwGPDjtfZsNJM) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + V3.m19169EcrQTnpuWeUzy(this.f12151hKqkFVOX)) * 31) + V3.m19169EcrQTnpuWeUzy(this.f12149EcrQTnpuWeUz)) * 31) + V3.m19169EcrQTnpuWeUzy(this.f12147VOXoBRSAa)) * 31) + V3.m19169EcrQTnpuWeUzy(this.f12148RSAaY)) * 31) + V3.m19169EcrQTnpuWeUzy(this.f12150LdHgwGPDjtfZsNJM);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f12151hKqkFVOX + ", photoSize=" + this.f12149EcrQTnpuWeUz + ", photoPresentationTimestampUs=" + this.f12147VOXoBRSAa + ", videoStartPosition=" + this.f12148RSAaY + ", videoSize=" + this.f12150LdHgwGPDjtfZsNJM;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f12151hKqkFVOX);
        parcel.writeLong(this.f12149EcrQTnpuWeUz);
        parcel.writeLong(this.f12147VOXoBRSAa);
        parcel.writeLong(this.f12148RSAaY);
        parcel.writeLong(this.f12150LdHgwGPDjtfZsNJM);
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
    public /* synthetic */ void mo7643VOXoBRSAa(MediaMetadata.Builder builder) {
        AbstractC1145r8.m21299ixm(this, builder);
    }

    public MotionPhotoMetadata(long j, long j2, long j3, long j4, long j5) {
        this.f12151hKqkFVOX = j;
        this.f12149EcrQTnpuWeUz = j2;
        this.f12147VOXoBRSAa = j3;
        this.f12148RSAaY = j4;
        this.f12150LdHgwGPDjtfZsNJM = j5;
    }

    public MotionPhotoMetadata(Parcel parcel) {
        this.f12151hKqkFVOX = parcel.readLong();
        this.f12149EcrQTnpuWeUz = parcel.readLong();
        this.f12147VOXoBRSAa = parcel.readLong();
        this.f12148RSAaY = parcel.readLong();
        this.f12150LdHgwGPDjtfZsNJM = parcel.readLong();
    }
}
