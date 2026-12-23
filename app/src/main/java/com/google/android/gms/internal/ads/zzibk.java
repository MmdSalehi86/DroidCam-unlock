package com.google.android.gms.internal.ads;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzibk extends zzibg {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f43246hKqkFVOX;

    public zzibk(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f43246hKqkFVOX = bool;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static boolean m39205zyhKqkFVOX(zzibk zzibkVar) {
        Object obj = zzibkVar.f43246hKqkFVOX;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzibk.class != obj.getClass()) {
            return false;
        }
        zzibk zzibkVar = (zzibk) obj;
        Object obj2 = this.f43246hKqkFVOX;
        if (obj2 == null) {
            return zzibkVar.f43246hKqkFVOX == null;
        }
        if (m39205zyhKqkFVOX(this) && m39205zyhKqkFVOX(zzibkVar)) {
            if ((obj2 instanceof BigInteger) || (zzibkVar.f43246hKqkFVOX instanceof BigInteger)) {
                return m39207EcrQTnpuWeU().equals(zzibkVar.m39207EcrQTnpuWeU());
            }
            return m39209qkFVOXoB().longValue() == zzibkVar.m39209qkFVOXoB().longValue();
        }
        if (obj2 instanceof Number) {
            Object obj3 = zzibkVar.f43246hKqkFVOX;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return m39208RSAaYbLdHgwGP().compareTo(zzibkVar.m39208RSAaYbLdHgwGP()) == 0;
                }
                double dM39211zyhKq = m39211zyhKq();
                double dM39211zyhKq2 = zzibkVar.m39211zyhKq();
                if (dM39211zyhKq != dM39211zyhKq2) {
                    return Double.isNaN(dM39211zyhKq) && Double.isNaN(dM39211zyhKq2);
                }
                return true;
            }
        }
        return obj2.equals(zzibkVar.f43246hKqkFVOX);
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Object obj = this.f43246hKqkFVOX;
        if (obj == null) {
            return 31;
        }
        if (m39205zyhKqkFVOX(this)) {
            jDoubleToLongBits = m39209qkFVOXoB().longValue();
        } else {
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(m39209qkFVOXoB().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final boolean zzc() {
        return this.f43246hKqkFVOX instanceof Number;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m39206DjtfZs() {
        Object obj = this.f43246hKqkFVOX;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(mo39196ixm());
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final BigInteger m39207EcrQTnpuWeU() {
        Object obj = this.f43246hKqkFVOX;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        return m39205zyhKqkFVOX(this) ? BigInteger.valueOf(m39209qkFVOXoB().longValue()) : zzibx.m39222EcrQTnpuWeUzy(mo39196ixm());
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final BigDecimal m39208RSAaYbLdHgwGP() {
        Object obj = this.f43246hKqkFVOX;
        return obj instanceof BigDecimal ? (BigDecimal) obj : zzibx.m39224zyhKqkFVOX(mo39196ixm());
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Number m39209qkFVOXoB() {
        Object obj = this.f43246hKqkFVOX;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new zzibo((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    @Override // com.google.android.gms.internal.ads.zzibg
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final String mo39196ixm() {
        Object obj = this.f43246hKqkFVOX;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            return m39209qkFVOXoB().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        throw new AssertionError("Unexpected value type: ".concat(String.valueOf(obj.getClass())));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m39210zyhKqkFVOX() {
        return this.f43246hKqkFVOX instanceof Boolean;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final double m39211zyhKq() {
        return this.f43246hKqkFVOX instanceof Number ? m39209qkFVOXoB().doubleValue() : Double.parseDouble(mo39196ixm());
    }

    public zzibk(Number number) {
        Objects.requireNonNull(number);
        this.f43246hKqkFVOX = number;
    }

    public zzibk(String str) {
        Objects.requireNonNull(str);
        this.f43246hKqkFVOX = str;
    }
}
