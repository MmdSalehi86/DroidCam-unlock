package androidx.media3.common.util;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1110qa;
import com.dev47apps.obsdroidcam.AbstractC1290ua;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationUtil {

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Importance {
    }

    private NotificationUtil() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m8206zyhKqkFVOX(Context context, String str, int i, int i2, int i3) {
        if (Util.f8239zyhKqkFVOX >= 26) {
            NotificationManager notificationManager = (NotificationManager) Assertions.m8066oBRSAaY((NotificationManager) context.getSystemService("notification"));
            AbstractC1290ua.m21586zyhKqkFVOX();
            NotificationChannel notificationChannelM21204zyhKqkFVOX = AbstractC1110qa.m21204zyhKqkFVOX(str, context.getString(i), i3);
            if (i2 != 0) {
                notificationChannelM21204zyhKqkFVOX.setDescription(context.getString(i2));
            }
            notificationManager.createNotificationChannel(notificationChannelM21204zyhKqkFVOX);
        }
    }
}
