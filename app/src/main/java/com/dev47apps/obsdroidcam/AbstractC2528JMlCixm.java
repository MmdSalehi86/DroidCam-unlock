package com.dev47apps.obsdroidcam;

import java.io.File;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㹖JṱÀヨð㢍Mኺéᆧú㵤l㫗þῨù㶨ò㖀ÿ㶕C㭟µᧄñᨔåዴiᓾx㐡m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2528JMlCixm {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String m25977EcrQTnpuWeUzy(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": " + str);
        }
        String string = sb.toString();
        N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }
}
