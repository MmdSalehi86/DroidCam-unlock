package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new Parcelable.Creator<MlltFrame>() { // from class: androidx.media3.extractor.metadata.id3.MlltFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MlltFrame[] newArray(int i) {
            return new MlltFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f12135VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f12136RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f12137EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int[] f12138LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int[] f12139jtfZsNJMlC;

    public MlltFrame(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f12137EcrQTnpuWeUz = i;
        this.f12135VOXoBRSAa = i2;
        this.f12136RSAaY = i3;
        this.f12138LdHgwGPDjtfZsNJM = iArr;
        this.f12139jtfZsNJMlC = iArr2;
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MlltFrame.class == obj.getClass()) {
            MlltFrame mlltFrame = (MlltFrame) obj;
            if (this.f12137EcrQTnpuWeUz == mlltFrame.f12137EcrQTnpuWeUz && this.f12135VOXoBRSAa == mlltFrame.f12135VOXoBRSAa && this.f12136RSAaY == mlltFrame.f12136RSAaY && Arrays.equals(this.f12138LdHgwGPDjtfZsNJM, mlltFrame.f12138LdHgwGPDjtfZsNJM) && Arrays.equals(this.f12139jtfZsNJMlC, mlltFrame.f12139jtfZsNJMlC)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f12137EcrQTnpuWeUz) * 31) + this.f12135VOXoBRSAa) * 31) + this.f12136RSAaY) * 31) + Arrays.hashCode(this.f12138LdHgwGPDjtfZsNJM)) * 31) + Arrays.hashCode(this.f12139jtfZsNJMlC);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12137EcrQTnpuWeUz);
        parcel.writeInt(this.f12135VOXoBRSAa);
        parcel.writeInt(this.f12136RSAaY);
        parcel.writeIntArray(this.f12138LdHgwGPDjtfZsNJM);
        parcel.writeIntArray(this.f12139jtfZsNJMlC);
    }

    public MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f12137EcrQTnpuWeUz = parcel.readInt();
        this.f12135VOXoBRSAa = parcel.readInt();
        this.f12136RSAaY = parcel.readInt();
        this.f12138LdHgwGPDjtfZsNJM = (int[]) Util.m8338lCixm(parcel.createIntArray());
        this.f12139jtfZsNJMlC = (int[]) Util.m8338lCixm(parcel.createIntArray());
    }
}
