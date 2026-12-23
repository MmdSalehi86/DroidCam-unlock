package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1145r8;
import com.dev47apps.obsdroidcam.Q;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new Parcelable.Creator<MdtaMetadataEntry>() { // from class: androidx.media3.container.MdtaMetadataEntry.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MdtaMetadataEntry[] newArray(int i) {
            return new MdtaMetadataEntry[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MdtaMetadataEntry createFromParcel(Parcel parcel) {
            return new MdtaMetadataEntry(parcel);
        }
    };

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f8246VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int f8247RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final byte[] f8248EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f8249hKqkFVOX;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MdtaMetadataEntry.class == obj.getClass()) {
            MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
            if (this.f8249hKqkFVOX.equals(mdtaMetadataEntry.f8249hKqkFVOX) && Arrays.equals(this.f8248EcrQTnpuWeUz, mdtaMetadataEntry.f8248EcrQTnpuWeUz) && this.f8246VOXoBRSAa == mdtaMetadataEntry.f8246VOXoBRSAa && this.f8247RSAaY == mdtaMetadataEntry.f8247RSAaY) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f8249hKqkFVOX.hashCode()) * 31) + Arrays.hashCode(this.f8248EcrQTnpuWeUz)) * 31) + this.f8246VOXoBRSAa) * 31) + this.f8247RSAaY;
    }

    public String toString() {
        String strM8376Cixm;
        int i = this.f8247RSAaY;
        if (i == 1) {
            strM8376Cixm = Util.m8376Cixm(this.f8248EcrQTnpuWeUz);
        } else if (i != 23) {
            strM8376Cixm = i != 67 ? Util.m8353vIEcrQTnpuWeUz(this.f8248EcrQTnpuWeUz) : String.valueOf(Q.m18603qkFVOXoBRSAaY(this.f8248EcrQTnpuWeUz));
        } else {
            strM8376Cixm = String.valueOf(Float.intBitsToFloat(Q.m18603qkFVOXoBRSAaY(this.f8248EcrQTnpuWeUz)));
        }
        return "mdta: key=" + this.f8249hKqkFVOX + ", value=" + strM8376Cixm;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f8249hKqkFVOX);
        parcel.writeByteArray(this.f8248EcrQTnpuWeUz);
        parcel.writeInt(this.f8246VOXoBRSAa);
        parcel.writeInt(this.f8247RSAaY);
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

    public MdtaMetadataEntry(String str, byte[] bArr, int i, int i2) {
        this.f8249hKqkFVOX = str;
        this.f8248EcrQTnpuWeUz = bArr;
        this.f8246VOXoBRSAa = i;
        this.f8247RSAaY = i2;
    }

    public MdtaMetadataEntry(Parcel parcel) {
        this.f8249hKqkFVOX = (String) Util.m8338lCixm(parcel.readString());
        this.f8248EcrQTnpuWeUz = (byte[]) Util.m8338lCixm(parcel.createByteArray());
        this.f8246VOXoBRSAa = parcel.readInt();
        this.f8247RSAaY = parcel.readInt();
    }
}
