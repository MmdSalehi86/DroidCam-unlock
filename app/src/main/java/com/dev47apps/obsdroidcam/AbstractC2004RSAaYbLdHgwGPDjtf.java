package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ⶖÎ㔓ÔᇭýᾱRᤅSᴕAよÑỽaႽêᝌãᰒæⳲY㤗ÐヴbቇÓᅗLငd㤢H㭠ìᗷgዶwတá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2004RSAaYbLdHgwGPDjtf extends AbstractC2380oBRS {
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final boolean m24443RSAaYb(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static String m24444oBRSAaY(char c) {
        return Ds.m17292zyhKqkFVOX(c);
    }
}
