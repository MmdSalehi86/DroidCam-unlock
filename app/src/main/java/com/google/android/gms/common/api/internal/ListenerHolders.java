package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ListenerHolders {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Set f25306zyhKqkFVOX = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static ListenerHolder.ListenerKey m28070EcrQTnpuWeUzy(Object obj, String str) {
        Preconditions.m28489zyhKq(obj, "Listener must not be null");
        Preconditions.m28489zyhKq(str, "Listener type must not be null");
        Preconditions.m28486puWeUzyhK(str, "Listener type must not be empty");
        return new ListenerHolder.ListenerKey(obj, str);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static ListenerHolder m28071zyhKqkFVOX(Object obj, Looper looper, String str) {
        Preconditions.m28489zyhKq(obj, "Listener must not be null");
        Preconditions.m28489zyhKq(looper, "Looper must not be null");
        Preconditions.m28489zyhKq(str, "Listener type must not be null");
        return new ListenerHolder(looper, obj, str);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m28072ixm() {
        Iterator it = this.f25306zyhKqkFVOX.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).m28069zyhKqkFVOX();
        }
        this.f25306zyhKqkFVOX.clear();
    }
}
