package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1145r8;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new Parcelable.Creator<VorbisComment>() { // from class: androidx.media3.extractor.metadata.flac.VorbisComment.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public VorbisComment[] newArray(int i) {
            return new VorbisComment[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }
    };

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final String f12088EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f12089hKqkFVOX;

    public VorbisComment(String str, String str2) {
        this.f12089hKqkFVOX = AbstractC2286hKqkFVOXoB.m25455jtfZsNJMlC(str);
        this.f12088EcrQTnpuWeUz = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.f12089hKqkFVOX.equals(vorbisComment.f12089hKqkFVOX) && this.f12088EcrQTnpuWeUz.equals(vorbisComment.f12088EcrQTnpuWeUz)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f12089hKqkFVOX.hashCode()) * 31) + this.f12088EcrQTnpuWeUz.hashCode();
    }

    public String toString() {
        return "VC: " + this.f12089hKqkFVOX + "=" + this.f12088EcrQTnpuWeUz;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12089hKqkFVOX);
        parcel.writeString(this.f12088EcrQTnpuWeUz);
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
        String str = this.f12089hKqkFVOX;
        str.getClass();
        switch (str) {
            case "ALBUM":
                builder.m7603xb13f1487(this.f12088EcrQTnpuWeUz);
                break;
            case "TITLE":
                builder.m7606AaYbLdH(this.f12088EcrQTnpuWeUz);
                break;
            case "DESCRIPTION":
                builder.m7626ixm(this.f12088EcrQTnpuWeUz);
                break;
            case "ALBUMARTIST":
                builder.m7605OXoBRS(this.f12088EcrQTnpuWeUz);
                break;
            case "ARTIST":
                builder.m7628VOXoBRSAaYb(this.f12088EcrQTnpuWeUz);
                break;
        }
    }

    public VorbisComment(Parcel parcel) {
        this.f12089hKqkFVOX = (String) Util.m8338lCixm(parcel.readString());
        this.f12088EcrQTnpuWeUz = (String) Util.m8338lCixm(parcel.readString());
    }
}
