package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcfi implements zzbfk {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzcff f31518RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.zzg f31520EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f31523hKqkFVOX = new Object();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final HashSet f31521LdHgwGPDjtfZsNJM = new HashSet();

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final HashSet f31522jtfZsNJMlC = new HashSet();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f31519zyhKqkFVO = false;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzcfg f31517VOXoBRSAa = new zzcfg();

    public zzcfi(String str, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.f31518RSAaY = new zzcff(str, zzgVar);
        this.f31520EcrQTnpuWeUz = zzgVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32303EcrQTnpuWeUzy(HashSet hashSet) {
        synchronized (this.f31523hKqkFVOX) {
            this.f31521LdHgwGPDjtfZsNJM.addAll(hashSet);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzcfe m32304DjtfZs(Set set, String str) {
        return this.f31518RSAaY.m32294lCixm(set, str);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32305RSAaYb() {
        synchronized (this.f31523hKqkFVOX) {
            this.f31518RSAaY.m32291EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzcex m32306fZsNJMl(Clock clock, String str) {
        return new zzcex(clock, this, this.f31517VOXoBRSAa.m32302zyhKqkFVOX(), str);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m32307lCixm() {
        int iM32292RSAaYb;
        synchronized (this.f31523hKqkFVOX) {
            iM32292RSAaYb = this.f31518RSAaY.m32292RSAaYb();
        }
        return iM32292RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzbfk
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public final void mo26916AaYbLdH(boolean z) {
        long jMo28736zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
        if (!z) {
            com.google.android.gms.ads.internal.util.zzg zzgVar = this.f31520EcrQTnpuWeUz;
            zzgVar.mo27222JMlC(jMo28736zyhKqkFVOX);
            zzgVar.mo27255fZsNJMl(this.f31518RSAaY.f31502RSAaYb);
            return;
        }
        com.google.android.gms.ads.internal.util.zzg zzgVar2 = this.f31520EcrQTnpuWeUz;
        if (jMo28736zyhKqkFVOX - zzgVar2.mo27234qkFVOXoB() > ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29617x6321fc81)).longValue()) {
            this.f31518RSAaY.f31502RSAaYb = -1;
        } else {
            this.f31518RSAaY.f31502RSAaYb = zzgVar2.mo27218EcrQTnpuWeU();
        }
        this.f31519zyhKqkFVO = true;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Bundle m32308qkFVOXoB(Context context, zzfmg zzfmgVar) {
        HashSet hashSet = new HashSet();
        synchronized (this.f31523hKqkFVOX) {
            HashSet hashSet2 = this.f31521LdHgwGPDjtfZsNJM;
            hashSet.addAll(hashSet2);
            hashSet2.clear();
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("app", this.f31518RSAaY.m32296puWeUzyhK(context, this.f31517VOXoBRSAa.m32301EcrQTnpuWeUzy()));
        Bundle bundle2 = new Bundle();
        Iterator it = this.f31522jtfZsNJMlC.iterator();
        if (it.hasNext()) {
            throw null;
        }
        bundle.putBundle("slots", bundle2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((zzcex) it2.next()).m32240lCixm());
        }
        bundle.putParcelableArrayList("ads", arrayList);
        zzfmgVar.m35803zyhKqkFVOX(hashSet);
        return bundle;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m32309ixm() {
        synchronized (this.f31523hKqkFVOX) {
            this.f31518RSAaY.m32297zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m32310puWeUzyhK() {
        synchronized (this.f31523hKqkFVOX) {
            this.f31518RSAaY.m32295ixm();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32311zyhKqkFVOX(zzcex zzcexVar) {
        synchronized (this.f31523hKqkFVOX) {
            this.f31521LdHgwGPDjtfZsNJM.add(zzcexVar);
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m32312YbLdHgwGPDjtfZsN() {
        return this.f31519zyhKqkFVO;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m32313jtfZsNJMlC() {
        synchronized (this.f31523hKqkFVOX) {
            this.f31518RSAaY.m32298jtfZsNJMlC();
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m32314qkFVOXoBRSAaY() {
        synchronized (this.f31523hKqkFVOX) {
            this.f31518RSAaY.m32299qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m32315oBRSAaY(com.google.android.gms.ads.internal.client.zzm zzmVar, long j) {
        synchronized (this.f31523hKqkFVOX) {
            this.f31518RSAaY.m32300oBRSAaY(zzmVar, j);
        }
    }
}
