package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes2.dex */
final class zzof {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m43574zyhKqkFVOX(zzlg zzlgVar) {
        StringBuilder sb = new StringBuilder(zzlgVar.mo43262jtfZsNJMlC());
        for (int i = 0; i < zzlgVar.mo43262jtfZsNJMlC(); i++) {
            byte bMo43261ixm = zzlgVar.mo43261ixm(i);
            if (bMo43261ixm == 34) {
                sb.append("\\\"");
            } else if (bMo43261ixm == 39) {
                sb.append("\\'");
            } else if (bMo43261ixm != 92) {
                switch (bMo43261ixm) {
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
                        if (bMo43261ixm < 32 || bMo43261ixm > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo43261ixm >>> 6) & 3) + 48));
                            sb.append((char) (((bMo43261ixm >>> 3) & 7) + 48));
                            sb.append((char) ((bMo43261ixm & 7) + 48));
                        } else {
                            sb.append((char) bMo43261ixm);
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
