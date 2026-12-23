package androidx.core.app;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class NotificationCompatJellybean {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Object f4721zyhKqkFVOX = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Object f4720EcrQTnpuWeUzy = new Object();

    private NotificationCompatJellybean() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Bundle m3902EcrQTnpuWeUzy(RemoteInput remoteInput) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", remoteInput.m3982lCixm());
        bundle.putCharSequence("label", remoteInput.m3984puWeUzyhK());
        bundle.putCharSequenceArray("choices", remoteInput.m3987oBRSAaY());
        bundle.putBoolean("allowFreeFormInput", remoteInput.m3983ixm());
        bundle.putBundle("extras", remoteInput.m3986qkFVOXoBRSAaY());
        Set setM3980RSAaYb = remoteInput.m3980RSAaYb();
        if (setM3980RSAaYb != null && !setM3980RSAaYb.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setM3980RSAaYb.size());
            Iterator it = setM3980RSAaYb.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Bundle[] m3903ixm(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i = 0; i < remoteInputArr.length; i++) {
            bundleArr[i] = m3902EcrQTnpuWeUzy(remoteInputArr[i]);
        }
        return bundleArr;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Bundle m3904zyhKqkFVOX(NotificationCompat.Action action) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatM3665RSAaYb = action.m3665RSAaYb();
        bundle.putInt("icon", iconCompatM3665RSAaYb != null ? iconCompatM3665RSAaYb.m4376qkFVOXoB() : 0);
        bundle.putCharSequence("title", action.m3669puWeUzyhK());
        bundle.putParcelable("actionIntent", action.m3670zyhKqkFVOX());
        Bundle bundle2 = action.m3668ixm() != null ? new Bundle(action.m3668ixm()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", action.m3664EcrQTnpuWeUzy());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m3903ixm(action.m3673oBRSAaY()));
        bundle.putBoolean("showsUserInterface", action.m3672qkFVOXoBRSAaY());
        bundle.putInt("semanticAction", action.m3671jtfZsNJMlC());
        return bundle;
    }
}
