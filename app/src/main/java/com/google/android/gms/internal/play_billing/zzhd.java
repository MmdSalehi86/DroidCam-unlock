package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
final class zzhd {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m44392zyhKqkFVOX(zzeg zzegVar) {
        StringBuilder sb = new StringBuilder(zzegVar.mo44102qkFVOXoBRSAaY());
        for (int i = 0; i < zzegVar.mo44102qkFVOXoBRSAaY(); i++) {
            byte bMo44099ixm = zzegVar.mo44099ixm(i);
            if (bMo44099ixm == 34) {
                sb.append("\\\"");
            } else if (bMo44099ixm == 39) {
                sb.append("\\'");
            } else if (bMo44099ixm != 92) {
                switch (bMo44099ixm) {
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
                        if (bMo44099ixm < 32 || bMo44099ixm > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo44099ixm >>> 6) & 3) + 48));
                            sb.append((char) (((bMo44099ixm >>> 3) & 7) + 48));
                            sb.append((char) ((bMo44099ixm & 7) + 48));
                        } else {
                            sb.append((char) bMo44099ixm);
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
