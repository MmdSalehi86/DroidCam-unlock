package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new Parcelable.Creator<ChapterTocFrame>() { // from class: androidx.media3.extractor.metadata.id3.ChapterTocFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ChapterTocFrame[] newArray(int i) {
            return new ChapterTocFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean f12113VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean f12114RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f12115EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final String[] f12116LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Id3Frame[] f12117jtfZsNJMlC;

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.f12115EcrQTnpuWeUz = str;
        this.f12113VOXoBRSAa = z;
        this.f12114RSAaY = z2;
        this.f12116LdHgwGPDjtfZsNJM = strArr;
        this.f12117jtfZsNJMlC = id3FrameArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterTocFrame.class == obj.getClass()) {
            ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
            if (this.f12113VOXoBRSAa == chapterTocFrame.f12113VOXoBRSAa && this.f12114RSAaY == chapterTocFrame.f12114RSAaY && Util.m8380ixm(this.f12115EcrQTnpuWeUz, chapterTocFrame.f12115EcrQTnpuWeUz) && Arrays.equals(this.f12116LdHgwGPDjtfZsNJM, chapterTocFrame.f12116LdHgwGPDjtfZsNJM) && Arrays.equals(this.f12117jtfZsNJMlC, chapterTocFrame.f12117jtfZsNJMlC)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (((527 + (this.f12113VOXoBRSAa ? 1 : 0)) * 31) + (this.f12114RSAaY ? 1 : 0)) * 31;
        String str = this.f12115EcrQTnpuWeUz;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12115EcrQTnpuWeUz);
        parcel.writeByte(this.f12113VOXoBRSAa ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12114RSAaY ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f12116LdHgwGPDjtfZsNJM);
        parcel.writeInt(this.f12117jtfZsNJMlC.length);
        for (Id3Frame id3Frame : this.f12117jtfZsNJMlC) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        this.f12115EcrQTnpuWeUz = (String) Util.m8338lCixm(parcel.readString());
        this.f12113VOXoBRSAa = parcel.readByte() != 0;
        this.f12114RSAaY = parcel.readByte() != 0;
        this.f12116LdHgwGPDjtfZsNJM = (String[]) Util.m8338lCixm(parcel.createStringArray());
        int i = parcel.readInt();
        this.f12117jtfZsNJMlC = new Id3Frame[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.f12117jtfZsNJMlC[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
