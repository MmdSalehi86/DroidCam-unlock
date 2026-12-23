package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = new Parcelable.Creator<BinaryFrame>() { // from class: androidx.media3.extractor.metadata.id3.BinaryFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BinaryFrame[] newArray(int i) {
            return new BinaryFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BinaryFrame createFromParcel(Parcel parcel) {
            return new BinaryFrame(parcel);
        }
    };

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final byte[] f12106EcrQTnpuWeUz;

    public BinaryFrame(String str, byte[] bArr) {
        super(str);
        this.f12106EcrQTnpuWeUz = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && BinaryFrame.class == obj.getClass()) {
            BinaryFrame binaryFrame = (BinaryFrame) obj;
            if (this.f12130hKqkFVOX.equals(binaryFrame.f12130hKqkFVOX) && Arrays.equals(this.f12106EcrQTnpuWeUz, binaryFrame.f12106EcrQTnpuWeUz)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f12130hKqkFVOX.hashCode()) * 31) + Arrays.hashCode(this.f12106EcrQTnpuWeUz);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12130hKqkFVOX);
        parcel.writeByteArray(this.f12106EcrQTnpuWeUz);
    }

    public BinaryFrame(Parcel parcel) {
        super((String) Util.m8338lCixm(parcel.readString()));
        this.f12106EcrQTnpuWeUz = (byte[]) Util.m8338lCixm(parcel.createByteArray());
    }
}
