package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1145r8;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new Parcelable.Creator<PictureFrame>() { // from class: androidx.media3.extractor.metadata.flac.PictureFrame.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int i) {
            return new PictureFrame[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }
    };

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final byte[] f12080lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f12081VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f12082RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int f12083zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f12084EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final int f12085LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final int f12086jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int f12087hKqkFVOX;

    public PictureFrame(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f12087hKqkFVOX = i;
        this.f12084EcrQTnpuWeUz = str;
        this.f12081VOXoBRSAa = str2;
        this.f12082RSAaY = i2;
        this.f12085LdHgwGPDjtfZsNJM = i3;
        this.f12086jtfZsNJMlC = i4;
        this.f12083zyhKqkFVO = i5;
        this.f12080lCixm = bArr;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static PictureFrame m12339zyhKqkFVOX(ParsableByteArray parsableByteArray) {
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        String strM7649RSAaYbLdHgwGP = MimeTypes.m7649RSAaYbLdHgwGP(parsableByteArray.m8228lCixm(parsableByteArray.m8268zyhKqkFVOX(), AbstractC2498yhKqkFVOX.f23470zyhKqkFVOX));
        String strM8240zyhKqkFVO = parsableByteArray.m8240zyhKqkFVO(parsableByteArray.m8268zyhKqkFVOX());
        int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
        int iM8268zyhKqkFVOX3 = parsableByteArray.m8268zyhKqkFVOX();
        int iM8268zyhKqkFVOX4 = parsableByteArray.m8268zyhKqkFVOX();
        int iM8268zyhKqkFVOX5 = parsableByteArray.m8268zyhKqkFVOX();
        int iM8268zyhKqkFVOX6 = parsableByteArray.m8268zyhKqkFVOX();
        byte[] bArr = new byte[iM8268zyhKqkFVOX6];
        parsableByteArray.m8227DjtfZs(bArr, 0, iM8268zyhKqkFVOX6);
        return new PictureFrame(iM8268zyhKqkFVOX, strM7649RSAaYbLdHgwGP, strM8240zyhKqkFVO, iM8268zyhKqkFVOX2, iM8268zyhKqkFVOX3, iM8268zyhKqkFVOX4, iM8268zyhKqkFVOX5, bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PictureFrame.class == obj.getClass()) {
            PictureFrame pictureFrame = (PictureFrame) obj;
            if (this.f12087hKqkFVOX == pictureFrame.f12087hKqkFVOX && this.f12084EcrQTnpuWeUz.equals(pictureFrame.f12084EcrQTnpuWeUz) && this.f12081VOXoBRSAa.equals(pictureFrame.f12081VOXoBRSAa) && this.f12082RSAaY == pictureFrame.f12082RSAaY && this.f12085LdHgwGPDjtfZsNJM == pictureFrame.f12085LdHgwGPDjtfZsNJM && this.f12086jtfZsNJMlC == pictureFrame.f12086jtfZsNJMlC && this.f12083zyhKqkFVO == pictureFrame.f12083zyhKqkFVO && Arrays.equals(this.f12080lCixm, pictureFrame.f12080lCixm)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f12087hKqkFVOX) * 31) + this.f12084EcrQTnpuWeUz.hashCode()) * 31) + this.f12081VOXoBRSAa.hashCode()) * 31) + this.f12082RSAaY) * 31) + this.f12085LdHgwGPDjtfZsNJM) * 31) + this.f12086jtfZsNJMlC) * 31) + this.f12083zyhKqkFVO) * 31) + Arrays.hashCode(this.f12080lCixm);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f12084EcrQTnpuWeUz + ", description=" + this.f12081VOXoBRSAa;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12087hKqkFVOX);
        parcel.writeString(this.f12084EcrQTnpuWeUz);
        parcel.writeString(this.f12081VOXoBRSAa);
        parcel.writeInt(this.f12082RSAaY);
        parcel.writeInt(this.f12085LdHgwGPDjtfZsNJM);
        parcel.writeInt(this.f12086jtfZsNJMlC);
        parcel.writeInt(this.f12083zyhKqkFVO);
        parcel.writeByteArray(this.f12080lCixm);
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
        builder.m7609XoBRSAaYbLdHgw(this.f12080lCixm, this.f12087hKqkFVOX);
    }

    public PictureFrame(Parcel parcel) {
        this.f12087hKqkFVOX = parcel.readInt();
        this.f12084EcrQTnpuWeUz = (String) Util.m8338lCixm(parcel.readString());
        this.f12081VOXoBRSAa = (String) Util.m8338lCixm(parcel.readString());
        this.f12082RSAaY = parcel.readInt();
        this.f12085LdHgwGPDjtfZsNJM = parcel.readInt();
        this.f12086jtfZsNJMlC = parcel.readInt();
        this.f12083zyhKqkFVO = parcel.readInt();
        this.f12080lCixm = (byte[]) Util.m8338lCixm(parcel.createByteArray());
    }
}
