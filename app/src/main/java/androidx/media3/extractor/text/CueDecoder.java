package androidx.media3.extractor.text;

import android.os.Bundle;
import android.os.Parcel;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleCollectionUtil;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class CueDecoder {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public CuesWithTiming m12761zyhKqkFVOX(long j, byte[] bArr, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i, i2);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new CuesWithTiming(BundleCollectionUtil.m8074zyhKqkFVOX(new InterfaceC1631oBRSAaYbLdHgw() { // from class: com.dev47apps.obsdroidcam.ᵆó㷮Ê㬧Ü㞲Æ㱦ªⰍº㘤E㺸cᯂrỒîᤖQᲔøᙱTㅜnណÌ㴒p㨏u㕀W㾙õᱬe㡠UⰹÈバÉ㡐Úᣲzⲋûᗳy㺲ÅᏍÃㄿÄⳓïᣝÝ㪷hឫô
            @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
            public final Object apply(Object obj) {
                return Cue.m8024EcrQTnpuWeUzy((Bundle) obj);
            }
        }, (ArrayList) Assertions.m8066oBRSAaY(bundle.getParcelableArrayList("c"))), j, bundle.getLong("d"));
    }
}
