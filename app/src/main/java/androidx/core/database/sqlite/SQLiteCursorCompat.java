package androidx.core.database.sqlite;

import android.database.sqlite.SQLiteCursor;

/* JADX INFO: loaded from: classes.dex */
public final class SQLiteCursorCompat {

    public static class Api28Impl {
        private Api28Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m4218zyhKqkFVOX(SQLiteCursor sQLiteCursor, boolean z) {
            sQLiteCursor.setFillWindowForwardOnly(z);
        }
    }

    private SQLiteCursorCompat() {
    }
}
