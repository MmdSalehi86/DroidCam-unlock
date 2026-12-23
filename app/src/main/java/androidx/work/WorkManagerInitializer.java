package androidx.work;

import android.content.Context;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements Initializer<WorkManager> {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String f15674zyhKqkFVOX = Logger.m15677jtfZsNJMlC("WrkMgrInitializer");

    @Override // androidx.startup.Initializer
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public WorkManager mo6097EcrQTnpuWeUzy(Context context) {
        Logger.m15676ixm().mo15682zyhKqkFVOX(f15674zyhKqkFVOX, "Initializing WorkManager with default configuration.", new Throwable[0]);
        WorkManager.m15697oBRSAaY(context, new Configuration.Builder().m15618zyhKqkFVOX());
        return WorkManager.m15696RSAaYb(context);
    }

    @Override // androidx.startup.Initializer
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public List mo6100zyhKqkFVOX() {
        return Collections.EMPTY_LIST;
    }
}
