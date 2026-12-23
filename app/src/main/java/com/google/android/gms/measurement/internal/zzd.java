package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends zzf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f47806EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f47807RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f47808ixm;

    public zzd(zzib zzibVar) {
        super(zzibVar);
        this.f47808ixm = new ArrayMap();
        this.f47806EcrQTnpuWeUzy = new ArrayMap();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ void m44824DjtfZs(String str, long j) {
        mo44836puWeUzyhK();
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Map map = this.f47808ixm;
        if (map.isEmpty()) {
            this.f47807RSAaYb = j;
        }
        Integer num = (Integer) map.get(str);
        if (num != null) {
            map.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (map.size() >= 100) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Too many ads visible");
        } else {
            map.put(str, 1);
            this.f47806EcrQTnpuWeUzy.put(str, Long.valueOf(j));
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m44825fZsNJMl(String str, long j) {
        if (str == null || str.length() == 0) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Ad unit id must be a non-empty string");
        } else {
            this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zzb(this, str, j));
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m44826EcrQTnpuWeU(String str, long j, zzlt zzltVar) {
        if (zzltVar == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        zzpo.m45591EcrQTnpuW(zzltVar, bundle, true);
        this.f48345zyhKqkFVOX.m45136RSAaY().m45253ixm("am", "_xu", bundle);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m44827lCixm(String str, long j) {
        if (str == null || str.length() == 0) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Ad unit id must be a non-empty string");
        } else {
            this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new zza(this, str, j));
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m44828RSAaYbLdHgwGP(long j, zzlt zzltVar) {
        if (zzltVar == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        zzpo.m45591EcrQTnpuW(zzltVar, bundle, true);
        this.f48345zyhKqkFVOX.m45136RSAaY().m45253ixm("am", "_xa", bundle);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final /* synthetic */ void m44829qkFVOXoB(String str, long j) {
        mo44836puWeUzyhK();
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Map map = this.f47808ixm;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        zzlt zzltVarM45304zyhKqkFVOX = this.f48345zyhKqkFVOX.m45145Cixm().m45304zyhKqkFVOX(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            map.put(str, Integer.valueOf(iIntValue));
            return;
        }
        map.remove(str);
        Map map2 = this.f47806EcrQTnpuWeUzy;
        Long l = (Long) map2.get(str);
        if (l == null) {
            this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("First ad unit exposure time was never set");
        } else {
            long jLongValue = j - l.longValue();
            map2.remove(str);
            m44826EcrQTnpuWeU(str, jLongValue, zzltVarM45304zyhKqkFVOX);
        }
        if (map.isEmpty()) {
            long j2 = this.f47807RSAaYb;
            if (j2 == 0) {
                this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("First ad exposure time was never set");
            } else {
                m44828RSAaYbLdHgwGP(j - j2, zzltVarM45304zyhKqkFVOX);
                this.f47807RSAaYb = 0L;
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m44830YbLdHgwGPDjtfZsN(long j) {
        zzlt zzltVarM45304zyhKqkFVOX = this.f48345zyhKqkFVOX.m45145Cixm().m45304zyhKqkFVOX(false);
        Map map = this.f47806EcrQTnpuWeUzy;
        for (String str : map.keySet()) {
            m44826EcrQTnpuWeU(str, j - ((Long) map.get(str)).longValue(), zzltVarM45304zyhKqkFVOX);
        }
        if (!map.isEmpty()) {
            m44828RSAaYbLdHgwGP(j - this.f47807RSAaYb, zzltVarM45304zyhKqkFVOX);
        }
        m44831zyhKq(j);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m44831zyhKq(long j) {
        Map map = this.f47806EcrQTnpuWeUzy;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            map.put((String) it.next(), Long.valueOf(j));
        }
        if (map.isEmpty()) {
            return;
        }
        this.f47807RSAaYb = j;
    }
}
