package androidx.media3.exoplayer.source;

import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC0870l3;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;

/* JADX INFO: loaded from: classes.dex */
public final class TrackGroupArray {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final TrackGroupArray f10646RSAaYb = new TrackGroupArray(new TrackGroup[0]);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String f10647oBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(0);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TnpuWeUzyhK f10648EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f10649ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f10650zyhKqkFVOX;

    public TrackGroupArray(TrackGroup... trackGroupArr) {
        this.f10648EcrQTnpuWeUzy = TnpuWeUzyhK.m22165ixm(trackGroupArr);
        this.f10650zyhKqkFVOX = trackGroupArr.length;
        m11157oBRSAaY();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && TrackGroupArray.class == obj.getClass()) {
            TrackGroupArray trackGroupArray = (TrackGroupArray) obj;
            if (this.f10650zyhKqkFVOX == trackGroupArray.f10650zyhKqkFVOX && this.f10648EcrQTnpuWeUzy.equals(trackGroupArray.f10648EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f10649ixm == 0) {
            this.f10649ixm = this.f10648EcrQTnpuWeUzy.hashCode();
        }
        return this.f10649ixm;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public TrackGroup m11154EcrQTnpuWeUzy(int i) {
        return (TrackGroup) this.f10648EcrQTnpuWeUzy.get(i);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int m11155RSAaYb(TrackGroup trackGroup) {
        int iIndexOf = this.f10648EcrQTnpuWeUzy.indexOf(trackGroup);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TnpuWeUzyhK m11156ixm() {
        return TnpuWeUzyhK.m22163DjtfZsNJMl(AbstractC0870l3.m20673lCixm(this.f10648EcrQTnpuWeUzy, new InterfaceC1631oBRSAaYbLdHgw() { // from class: com.dev47apps.obsdroidcam.Tm
            @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
            public final Object apply(Object obj) {
                return Integer.valueOf(((TrackGroup) obj).f7841ixm);
            }
        }));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m11157oBRSAaY() {
        int i = 0;
        while (i < this.f10648EcrQTnpuWeUzy.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.f10648EcrQTnpuWeUzy.size(); i3++) {
                if (((TrackGroup) this.f10648EcrQTnpuWeUzy.get(i)).equals(this.f10648EcrQTnpuWeUzy.get(i3))) {
                    Log.m8163RSAaYb("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }
}
