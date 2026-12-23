package androidx.media3.common.util;

import android.os.Bundle;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BundleCollectionUtil {
    private BundleCollectionUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static ArrayList m8073EcrQTnpuWeUzy(Collection collection, InterfaceC1631oBRSAaYbLdHgw interfaceC1631oBRSAaYbLdHgw) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) interfaceC1631oBRSAaYbLdHgw.apply(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static TnpuWeUzyhK m8074zyhKqkFVOX(InterfaceC1631oBRSAaYbLdHgw interfaceC1631oBRSAaYbLdHgw, List list) {
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
        for (int i = 0; i < list.size(); i++) {
            zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(interfaceC1631oBRSAaYbLdHgw.apply((Bundle) Assertions.m8066oBRSAaY((Bundle) list.get(i))));
        }
        return zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
    }
}
