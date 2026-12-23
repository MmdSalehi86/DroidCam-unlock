package androidx.media3.extractor.text;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.BundleCollectionUtil;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CueEncoder {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] m12762zyhKqkFVOX(List list, long j) {
        ArrayList<? extends Parcelable> arrayListM8073EcrQTnpuWeUzy = BundleCollectionUtil.m8073EcrQTnpuWeUzy(list, new InterfaceC1631oBRSAaYbLdHgw() { // from class: com.dev47apps.obsdroidcam.ጷäảoႎB㧺íⲧüᔞÎ㦈Ô㗘ý㚦RᏊS㬄AừÑ㦃aᠱêᾑãᾦæᯐYᢐÐሃb㹙Ó㓫L㬓d㲨Hᆟìộg㝌w㲆áᆻGᵍPⳀDṴjḐÇ㵔t㹻â
            @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
            public final Object apply(Object obj) {
                return ((Cue) obj).m8025RSAaYb();
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListM8073EcrQTnpuWeUzy);
        bundle.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
