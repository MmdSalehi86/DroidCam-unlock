package androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new Parcelable.Creator<DownloadRequest>() { // from class: androidx.media3.exoplayer.offline.DownloadRequest.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public DownloadRequest[] newArray(int i) {
            return new DownloadRequest[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f10108VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final List f10109RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final byte[] f10110zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Uri f10111EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final byte[] f10112LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final String f10113jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f10114hKqkFVOX;

    public static class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Uri f10115EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public List f10116RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public String f10117ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String f10118zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public String f10119jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public byte[] f10120qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public byte[] f10121oBRSAaY;

        public Builder(String str, Uri uri) {
            this.f10118zyhKqkFVOX = str;
            this.f10115EcrQTnpuWeUzy = uri;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m10647EcrQTnpuWeUzy(String str) {
            this.f10119jtfZsNJMlC = str;
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Builder m10648RSAaYb(byte[] bArr) {
            this.f10121oBRSAaY = bArr;
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m10649ixm(byte[] bArr) {
            this.f10120qkFVOXoBRSAaY = bArr;
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public DownloadRequest m10650zyhKqkFVOX() {
            String str = this.f10118zyhKqkFVOX;
            Uri uri = this.f10115EcrQTnpuWeUzy;
            String str2 = this.f10117ixm;
            List listM22168AaYbLdHgwGPDjtfZ = this.f10116RSAaYb;
            if (listM22168AaYbLdHgwGPDjtfZ == null) {
                listM22168AaYbLdHgwGPDjtfZ = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
            }
            return new DownloadRequest(str, uri, str2, listM22168AaYbLdHgwGPDjtfZ, this.f10121oBRSAaY, this.f10119jtfZsNJMlC, this.f10120qkFVOXoBRSAaY);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Builder m10651jtfZsNJMlC(List list) {
            this.f10116RSAaYb = list;
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Builder m10652oBRSAaY(String str) {
            this.f10117ixm = MimeTypes.m7649RSAaYbLdHgwGP(str);
            return this;
        }
    }

    public static class UnsupportedRequestException extends IOException {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f10114hKqkFVOX.equals(downloadRequest.f10114hKqkFVOX) && this.f10111EcrQTnpuWeUz.equals(downloadRequest.f10111EcrQTnpuWeUz) && Util.m8380ixm(this.f10108VOXoBRSAa, downloadRequest.f10108VOXoBRSAa) && this.f10109RSAaY.equals(downloadRequest.f10109RSAaY) && Arrays.equals(this.f10112LdHgwGPDjtfZsNJM, downloadRequest.f10112LdHgwGPDjtfZsNJM) && Util.m8380ixm(this.f10113jtfZsNJMlC, downloadRequest.f10113jtfZsNJMlC) && Arrays.equals(this.f10110zyhKqkFVO, downloadRequest.f10110zyhKqkFVO);
    }

    public final int hashCode() {
        int iHashCode = ((this.f10114hKqkFVOX.hashCode() * 961) + this.f10111EcrQTnpuWeUz.hashCode()) * 31;
        String str = this.f10108VOXoBRSAa;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f10109RSAaY.hashCode()) * 31) + Arrays.hashCode(this.f10112LdHgwGPDjtfZsNJM)) * 31;
        String str2 = this.f10113jtfZsNJMlC;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f10110zyhKqkFVO);
    }

    public String toString() {
        return this.f10108VOXoBRSAa + ":" + this.f10114hKqkFVOX;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10114hKqkFVOX);
        parcel.writeString(this.f10111EcrQTnpuWeUz.toString());
        parcel.writeString(this.f10108VOXoBRSAa);
        parcel.writeInt(this.f10109RSAaY.size());
        for (int i2 = 0; i2 < this.f10109RSAaY.size(); i2++) {
            parcel.writeParcelable((Parcelable) this.f10109RSAaY.get(i2), 0);
        }
        parcel.writeByteArray(this.f10112LdHgwGPDjtfZsNJM);
        parcel.writeString(this.f10113jtfZsNJMlC);
        parcel.writeByteArray(this.f10110zyhKqkFVO);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public DownloadRequest m10644zyhKqkFVOX(DownloadRequest downloadRequest) {
        List arrayList;
        Assertions.m8063zyhKqkFVOX(this.f10114hKqkFVOX.equals(downloadRequest.f10114hKqkFVOX));
        if (this.f10109RSAaY.isEmpty() || downloadRequest.f10109RSAaY.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList(this.f10109RSAaY);
            for (int i = 0; i < downloadRequest.f10109RSAaY.size(); i++) {
                StreamKey streamKey = (StreamKey) downloadRequest.f10109RSAaY.get(i);
                if (!arrayList.contains(streamKey)) {
                    arrayList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.f10114hKqkFVOX, downloadRequest.f10111EcrQTnpuWeUz, downloadRequest.f10108VOXoBRSAa, arrayList, downloadRequest.f10112LdHgwGPDjtfZsNJM, downloadRequest.f10113jtfZsNJMlC, downloadRequest.f10110zyhKqkFVO);
    }

    public DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2) {
        int iM8395sNJMlC = Util.m8395sNJMlC(uri, str2);
        if (iM8395sNJMlC == 0 || iM8395sNJMlC == 2 || iM8395sNJMlC == 1) {
            Assertions.m8057EcrQTnpuWeUzy(str3 == null, "customCacheKey must be null for type: " + iM8395sNJMlC);
        }
        this.f10114hKqkFVOX = str;
        this.f10111EcrQTnpuWeUz = uri;
        this.f10108VOXoBRSAa = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f10109RSAaY = Collections.unmodifiableList(arrayList);
        this.f10112LdHgwGPDjtfZsNJM = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f10113jtfZsNJMlC = str3;
        this.f10110zyhKqkFVO = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : Util.f8242jtfZsNJMlC;
    }

    public DownloadRequest(Parcel parcel) {
        this.f10114hKqkFVOX = (String) Util.m8338lCixm(parcel.readString());
        this.f10111EcrQTnpuWeUz = Uri.parse((String) Util.m8338lCixm(parcel.readString()));
        this.f10108VOXoBRSAa = parcel.readString();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f10109RSAaY = Collections.unmodifiableList(arrayList);
        this.f10112LdHgwGPDjtfZsNJM = parcel.createByteArray();
        this.f10113jtfZsNJMlC = parcel.readString();
        this.f10110zyhKqkFVO = (byte[]) Util.m8338lCixm(parcel.createByteArray());
    }
}
