package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᣅñᛋå㐺iᐎx㙋mᔴË㓳ë㽴ᩑⴳ㩌ⳅ㷕ᾝ㘌ἃᢅᜌⲦᗣᄷ㣘㿯㵜ῄጄứ㛐ᥙ㺌㺽㓍ᐘ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1742ixm extends AbstractC2032crQTnpuWeUzyh {
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zyhKq m23282RSAaYb(char c, boolean z) {
        if (!z) {
            if (c == 'D') {
                return zyhKq.DAYS;
            }
            throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + c);
        }
        if (c == 'H') {
            return zyhKq.HOURS;
        }
        if (c == 'M') {
            return zyhKq.MINUTES;
        }
        if (c == 'S') {
            return zyhKq.SECONDS;
        }
        throw new IllegalArgumentException("Invalid duration ISO time unit: " + c);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zyhKq m23283oBRSAaY(String str) {
        N.m18278jtfZsNJMlC(str, "shortName");
        int iHashCode = str.hashCode();
        if (iHashCode != 100) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 115) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 3525) {
                                if (iHashCode == 3742 && str.equals("us")) {
                                    return zyhKq.MICROSECONDS;
                                }
                            } else if (str.equals("ns")) {
                                return zyhKq.NANOSECONDS;
                            }
                        } else if (str.equals("ms")) {
                            return zyhKq.MILLISECONDS;
                        }
                    } else if (str.equals("s")) {
                        return zyhKq.SECONDS;
                    }
                } else if (str.equals("m")) {
                    return zyhKq.MINUTES;
                }
            } else if (str.equals("h")) {
                return zyhKq.HOURS;
            }
        } else if (str.equals("d")) {
            return zyhKq.DAYS;
        }
        throw new IllegalArgumentException("Unknown duration unit short name: " + str);
    }
}
