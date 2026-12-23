package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes2.dex */
final class zzsk {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m42082zyhKqkFVOX(zzpm zzpmVar) {
        StringBuilder sb = new StringBuilder(zzpmVar.mo41810jtfZsNJMlC());
        for (int i = 0; i < zzpmVar.mo41810jtfZsNJMlC(); i++) {
            byte bMo41809ixm = zzpmVar.mo41809ixm(i);
            if (bMo41809ixm == 34) {
                sb.append("\\\"");
            } else if (bMo41809ixm == 39) {
                sb.append("\\'");
            } else if (bMo41809ixm != 92) {
                switch (bMo41809ixm) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo41809ixm < 32 || bMo41809ixm > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo41809ixm >>> 6) & 3) + 48));
                            sb.append((char) (((bMo41809ixm >>> 3) & 7) + 48));
                            sb.append((char) ((bMo41809ixm & 7) + 48));
                        } else {
                            sb.append((char) bMo41809ixm);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
