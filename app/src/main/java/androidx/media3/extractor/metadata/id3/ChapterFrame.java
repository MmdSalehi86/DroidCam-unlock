package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new Parcelable.Creator<ChapterFrame>() { // from class: androidx.media3.extractor.metadata.id3.ChapterFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ChapterFrame[] newArray(int i) {
            return new ChapterFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f12107VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f12108RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Id3Frame[] f12109zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f12110EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long f12111LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final long f12112jtfZsNJMlC;

    public ChapterFrame(String str, int i, int i2, long j, long j2, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f12110EcrQTnpuWeUz = str;
        this.f12107VOXoBRSAa = i;
        this.f12108RSAaY = i2;
        this.f12111LdHgwGPDjtfZsNJM = j;
        this.f12112jtfZsNJMlC = j2;
        this.f12109zyhKqkFVO = id3FrameArr;
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterFrame.class == obj.getClass()) {
            ChapterFrame chapterFrame = (ChapterFrame) obj;
            if (this.f12107VOXoBRSAa == chapterFrame.f12107VOXoBRSAa && this.f12108RSAaY == chapterFrame.f12108RSAaY && this.f12111LdHgwGPDjtfZsNJM == chapterFrame.f12111LdHgwGPDjtfZsNJM && this.f12112jtfZsNJMlC == chapterFrame.f12112jtfZsNJMlC && Util.m8380ixm(this.f12110EcrQTnpuWeUz, chapterFrame.f12110EcrQTnpuWeUz) && Arrays.equals(this.f12109zyhKqkFVO, chapterFrame.f12109zyhKqkFVO)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (((((((527 + this.f12107VOXoBRSAa) * 31) + this.f12108RSAaY) * 31) + ((int) this.f12111LdHgwGPDjtfZsNJM)) * 31) + ((int) this.f12112jtfZsNJMlC)) * 31;
        String str = this.f12110EcrQTnpuWeUz;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12110EcrQTnpuWeUz);
        parcel.writeInt(this.f12107VOXoBRSAa);
        parcel.writeInt(this.f12108RSAaY);
        parcel.writeLong(this.f12111LdHgwGPDjtfZsNJM);
        parcel.writeLong(this.f12112jtfZsNJMlC);
        parcel.writeInt(this.f12109zyhKqkFVO.length);
        for (Id3Frame id3Frame : this.f12109zyhKqkFVO) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        this.f12110EcrQTnpuWeUz = (String) Util.m8338lCixm(parcel.readString());
        this.f12107VOXoBRSAa = parcel.readInt();
        this.f12108RSAaY = parcel.readInt();
        this.f12111LdHgwGPDjtfZsNJM = parcel.readLong();
        this.f12112jtfZsNJMlC = parcel.readLong();
        int i = parcel.readInt();
        this.f12109zyhKqkFVO = new Id3Frame[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.f12109zyhKqkFVO[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
