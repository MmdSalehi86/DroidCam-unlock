package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VOXoBRSAaYb {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Void m25745EcrQTnpuWeUzy(String str, F1 f1) {
        String str2;
        N.m18278jtfZsNJMlC(f1, "baseClass");
        String str3 = "in the scope of '" + f1.mo17399RSAaYb() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default polymorphic serializers were registered " + str3;
        } else {
            str2 = "Class '" + str + "' is not registered for polymorphic serialization " + str3 + ".\nMark the base class as 'sealed' or register the serializer explicitly.";
        }
        throw new C0301Ph(str2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Void m25746zyhKqkFVOX(F1 f1, F1 f2) {
        N.m18278jtfZsNJMlC(f1, "subClass");
        N.m18278jtfZsNJMlC(f2, "baseClass");
        String strMo17399RSAaYb = f1.mo17399RSAaYb();
        if (strMo17399RSAaYb == null) {
            strMo17399RSAaYb = String.valueOf(f1);
        }
        m25745EcrQTnpuWeUzy(strMo17399RSAaYb, f2);
        throw new C0691h2();
    }
}
