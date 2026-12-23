package androidx.media3.extractor.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1145r8;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class EventMessage implements Metadata.Entry {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long f12072VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final long f12073RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f12074EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final byte[] f12075LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f12076jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f12077hKqkFVOX;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final Format f12071zyhKqkFVO = new Format.Builder().m7450AaYbLdH("application/id3").m7454eUzyhK();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final Format f12070lCixm = new Format.Builder().m7450AaYbLdH("application/x-scte35").m7454eUzyhK();
    public static final Parcelable.Creator<EventMessage> CREATOR = new Parcelable.Creator<EventMessage>() { // from class: androidx.media3.extractor.metadata.emsg.EventMessage.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public EventMessage[] newArray(int i) {
            return new EventMessage[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }
    };

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr) {
        this.f12077hKqkFVOX = str;
        this.f12074EcrQTnpuWeUz = str2;
        this.f12072VOXoBRSAa = j;
        this.f12073RSAaY = j2;
        this.f12075LdHgwGPDjtfZsNJM = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && EventMessage.class == obj.getClass()) {
            EventMessage eventMessage = (EventMessage) obj;
            if (this.f12072VOXoBRSAa == eventMessage.f12072VOXoBRSAa && this.f12073RSAaY == eventMessage.f12073RSAaY && Util.m8380ixm(this.f12077hKqkFVOX, eventMessage.f12077hKqkFVOX) && Util.m8380ixm(this.f12074EcrQTnpuWeUz, eventMessage.f12074EcrQTnpuWeUz) && Arrays.equals(this.f12075LdHgwGPDjtfZsNJM, eventMessage.f12075LdHgwGPDjtfZsNJM)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f12076jtfZsNJMlC == 0) {
            String str = this.f12077hKqkFVOX;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f12074EcrQTnpuWeUz;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j = this.f12072VOXoBRSAa;
            int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f12073RSAaY;
            this.f12076jtfZsNJMlC = ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.f12075LdHgwGPDjtfZsNJM);
        }
        return this.f12076jtfZsNJMlC;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f12077hKqkFVOX + ", id=" + this.f12073RSAaY + ", durationMs=" + this.f12072VOXoBRSAa + ", value=" + this.f12074EcrQTnpuWeUz;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12077hKqkFVOX);
        parcel.writeString(this.f12074EcrQTnpuWeUz);
        parcel.writeLong(this.f12072VOXoBRSAa);
        parcel.writeLong(this.f12073RSAaY);
        parcel.writeByteArray(this.f12075LdHgwGPDjtfZsNJM);
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public Format mo7641RSAaYb() {
        String str = this.f12077hKqkFVOX;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f12070lCixm;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f12071zyhKqkFVO;
            default:
                return null;
        }
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪 */
    public byte[] mo7642() {
        if (mo7641RSAaYb() != null) {
            return this.f12075LdHgwGPDjtfZsNJM;
        }
        return null;
    }

    @Override // androidx.media3.common.Metadata.Entry
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public /* synthetic */ void mo7643VOXoBRSAa(MediaMetadata.Builder builder) {
        AbstractC1145r8.m21299ixm(this, builder);
    }

    public EventMessage(Parcel parcel) {
        this.f12077hKqkFVOX = (String) Util.m8338lCixm(parcel.readString());
        this.f12074EcrQTnpuWeUz = (String) Util.m8338lCixm(parcel.readString());
        this.f12072VOXoBRSAa = parcel.readLong();
        this.f12073RSAaY = parcel.readLong();
        this.f12075LdHgwGPDjtfZsNJM = (byte[]) Util.m8338lCixm(parcel.createByteArray());
    }
}
