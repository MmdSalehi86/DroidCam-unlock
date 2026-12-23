package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzma extends zzg {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Object f48558DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public volatile zzlt f48559RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public zzlt f48560fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public volatile zzlt f48561lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public volatile zzlt f48562ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public volatile boolean f48563puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f48564YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map f48565jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public com.google.android.gms.internal.measurement.zzdf f48566qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzlt f48567oBRSAaY;

    public zzma(zzib zzibVar) {
        super(zzibVar);
        this.f48558DjtfZs = new Object();
        this.f48565jtfZsNJMlC = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m45288lCixm(String str, zzlt zzltVar, boolean z) {
        zzlt zzltVar2;
        zzlt zzltVar3 = this.f48562ixm == null ? this.f48559RSAaYb : this.f48562ixm;
        if (zzltVar.f48531EcrQTnpuWeUzy == null) {
            zzltVar2 = new zzlt(zzltVar.f48534zyhKqkFVOX, str != null ? m45303OXoBRSAaYbL(str, "Activity") : null, zzltVar.f48533ixm, zzltVar.f48536oBRSAaY, zzltVar.f48535jtfZsNJMlC);
        } else {
            zzltVar2 = zzltVar;
        }
        this.f48559RSAaYb = this.f48562ixm;
        this.f48562ixm = zzltVar2;
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzlv(this, zzltVar2, zzltVar3, zzibVar.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy(), z));
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzlt m45289EcrQTnpuWeU(com.google.android.gms.internal.measurement.zzdf zzdfVar) {
        Preconditions.m28484qkFVOXoB(zzdfVar);
        Integer numValueOf = Integer.valueOf(zzdfVar.f46264hKqkFVOX);
        Map map = this.f48565jtfZsNJMlC;
        zzlt zzltVar = (zzlt) map.get(numValueOf);
        if (zzltVar == null) {
            zzlt zzltVar2 = new zzlt(null, m45303OXoBRSAaYbL(zzdfVar.f46263EcrQTnpuWeUz, "Activity"), this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45655oBRSAaYb());
            map.put(numValueOf, zzltVar2);
            zzltVar = zzltVar2;
        }
        return this.f48561lCixm != null ? this.f48561lCixm : zzltVar;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ void m45290VOXoBRSAa(Bundle bundle, zzlt zzltVar, zzlt zzltVar2, long j) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        m45294ZsNJMlCixm(zzltVar, zzltVar2, j, true, this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45634ixm(null, "screen_view", bundle, null, false));
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ void m45291RSAaY(zzlt zzltVar, zzlt zzltVar2, long j, boolean z, Bundle bundle) {
        m45294ZsNJMlCixm(zzltVar, zzltVar2, j, z, null);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ void m45292zyhKqkFVO(zzlt zzltVar) {
        this.f48560fZsNJMl = null;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final zzlt m45293lCixm() {
        return this.f48562ixm;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m45294ZsNJMlCixm(zzlt zzltVar, zzlt zzltVar2, long j, boolean z, Bundle bundle) {
        boolean z2;
        long j2;
        mo44836puWeUzyhK();
        boolean z3 = false;
        if (zzltVar2 != null) {
            if (zzltVar2.f48533ixm == zzltVar.f48533ixm && Objects.equals(zzltVar2.f48531EcrQTnpuWeUzy, zzltVar.f48531EcrQTnpuWeUzy) && Objects.equals(zzltVar2.f48534zyhKqkFVOX, zzltVar.f48534zyhKqkFVOX)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        if (z && this.f48567oBRSAaY != null) {
            z3 = true;
        }
        if (z2) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            zzpo.m45591EcrQTnpuW(zzltVar, bundle2, true);
            if (zzltVar2 != null) {
                String str = zzltVar2.f48534zyhKqkFVOX;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = zzltVar2.f48531EcrQTnpuWeUzy;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", zzltVar2.f48533ixm);
            }
            if (z3) {
                zznz zznzVar = this.f48345zyhKqkFVOX.m45147EcrQTnpuWeUz().f48717jtfZsNJMlC;
                long j3 = j - zznzVar.f48708EcrQTnpuWeUzy;
                zznzVar.f48708EcrQTnpuWeUzy = j;
                if (j3 > 0) {
                    this.f48345zyhKqkFVOX.m45152LdHgwGPDjtfZsNJM().m45636YbLdHgwG(bundle2, j3);
                }
            }
            zzib zzibVar = this.f48345zyhKqkFVOX;
            if (!zzibVar.m45141sNJMlCixm().m44670OXoBRS()) {
                bundle2.putLong("_mst", 1L);
            }
            boolean z4 = zzltVar.f48536oBRSAaY;
            String str3 = true != z4 ? "auto" : "app";
            long jMo28736zyhKqkFVOX = zzibVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX();
            if (z4) {
                long j4 = zzltVar.f48535jtfZsNJMlC;
                if (j4 == 0) {
                    j2 = jMo28736zyhKqkFVOX;
                } else {
                    j2 = j4;
                }
            } else {
                j2 = jMo28736zyhKqkFVOX;
            }
            this.f48345zyhKqkFVOX.m45136RSAaY().m45238lCixm(str3, "_vs", j2, bundle2);
        }
        if (z3) {
            m45297RSAaYbLdHgwGP(this.f48567oBRSAaY, true, j);
        }
        this.f48567oBRSAaY = zzltVar;
        if (zzltVar.f48536oBRSAaY) {
            this.f48560fZsNJMl = zzltVar;
        }
        this.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45330lCixm(zzltVar);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m45295sNJMlCixm(com.google.android.gms.internal.measurement.zzdf zzdfVar) {
        Object obj = this.f48558DjtfZs;
        synchronized (obj) {
            this.f48564YbLdHgwGPDjtfZsN = true;
            if (!Objects.equals(zzdfVar, this.f48566qkFVOXoBRSAaY)) {
                synchronized (obj) {
                    this.f48566qkFVOXoBRSAaY = zzdfVar;
                    this.f48563puWeUzyhK = false;
                    zzib zzibVar = this.f48345zyhKqkFVOX;
                    if (zzibVar.m45141sNJMlCixm().m44670OXoBRS()) {
                        this.f48561lCixm = null;
                        zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzlz(this));
                    }
                }
            }
        }
        zzib zzibVar2 = this.f48345zyhKqkFVOX;
        if (!zzibVar2.m45141sNJMlCixm().m44670OXoBRS()) {
            this.f48562ixm = this.f48561lCixm;
            zzibVar2.mo45126EcrQTnpuWeUzy().m45109ixm(new zzlw(this));
            return;
        }
        m45288lCixm(zzdfVar.f46263EcrQTnpuWeUz, m45289EcrQTnpuWeU(zzdfVar), false);
        zzd zzdVarM45148YbLdHgw = this.f48345zyhKqkFVOX.m45148YbLdHgw();
        zzib zzibVar3 = zzdVarM45148YbLdHgw.f48345zyhKqkFVOX;
        zzibVar3.mo45126EcrQTnpuWeUzy().m45109ixm(new zzc(zzdVarM45148YbLdHgw, zzibVar3.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy()));
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m45296DjtfZsNJMl(Bundle bundle, long j) {
        synchronized (this.f48558DjtfZs) {
            try {
                if (!this.f48564YbLdHgwGPDjtfZsN) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44692AaYbLdHgwGPDjtfZ(null, false))) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44925ixm().m44908EcrQTnpuWeUzy("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null && (string2.length() <= 0 || string2.length() > this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44692AaYbLdHgwGPDjtfZ(null, false))) {
                    this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44925ixm().m44908EcrQTnpuWeUzy("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    com.google.android.gms.internal.measurement.zzdf zzdfVar = this.f48566qkFVOXoBRSAaY;
                    string2 = zzdfVar != null ? m45303OXoBRSAaYbL(zzdfVar.f46263EcrQTnpuWeUz, "Activity") : "Activity";
                }
                zzlt zzltVar = this.f48562ixm;
                if (this.f48563puWeUzyhK && zzltVar != null) {
                    this.f48563puWeUzyhK = false;
                    boolean zEquals = Objects.equals(zzltVar.f48531EcrQTnpuWeUzy, string2);
                    boolean zEquals2 = Objects.equals(zzltVar.f48534zyhKqkFVOX, string);
                    if (zEquals && zEquals2) {
                        this.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                zzib zzibVar = this.f48345zyhKqkFVOX;
                zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Logging screen view with name, class", string == null ? "null" : string, string2 == null ? "null" : string2);
                zzlt zzltVar2 = this.f48562ixm == null ? this.f48559RSAaYb : this.f48562ixm;
                zzlt zzltVar3 = new zzlt(string, string2, zzibVar.m45152LdHgwGPDjtfZsNJM().m45655oBRSAaYb(), true, j);
                this.f48562ixm = zzltVar3;
                this.f48559RSAaYb = zzltVar2;
                this.f48561lCixm = zzltVar3;
                zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzlu(this, bundle, zzltVar3, zzltVar2, zzibVar.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m45297RSAaYbLdHgwGP(zzlt zzltVar, boolean z, long j) {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        zzibVar.m45148YbLdHgw().m44830YbLdHgwGPDjtfZsN(zzibVar.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy());
        if (!zzibVar.m45147EcrQTnpuWeUz().f48717jtfZsNJMlC.m45379RSAaYb(zzltVar != null && zzltVar.f48532RSAaYb, z, j) || zzltVar == null) {
            return;
        }
        zzltVar.f48532RSAaYb = false;
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo44867qkFVOXoB() {
        return false;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m45299EcrQTnpuWeUz(com.google.android.gms.internal.measurement.zzdf zzdfVar) {
        synchronized (this.f48558DjtfZs) {
            try {
                if (Objects.equals(this.f48566qkFVOXoBRSAaY, zzdfVar)) {
                    this.f48566qkFVOXoBRSAaY = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44670OXoBRS()) {
            this.f48565jtfZsNJMlC.remove(Integer.valueOf(zzdfVar.f46264hKqkFVOX));
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ void m45300LdHgwGPDjtfZsNJM(zzlt zzltVar, boolean z, long j) {
        m45297RSAaYbLdHgwGP(zzltVar, false, j);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m45301AaYbLdHgwGPDjtfZ(com.google.android.gms.internal.measurement.zzdf zzdfVar) {
        synchronized (this.f48558DjtfZs) {
            this.f48564YbLdHgwGPDjtfZsN = false;
            this.f48563puWeUzyhK = true;
        }
        zzib zzibVar = this.f48345zyhKqkFVOX;
        long jMo28735EcrQTnpuWeUzy = zzibVar.mo45155jtfZsNJMlC().mo28735EcrQTnpuWeUzy();
        if (!zzibVar.m45141sNJMlCixm().m44670OXoBRS()) {
            this.f48562ixm = null;
            zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzlx(this, jMo28735EcrQTnpuWeUzy));
        } else {
            zzlt zzltVarM45289EcrQTnpuWeU = m45289EcrQTnpuWeU(zzdfVar);
            this.f48559RSAaYb = this.f48562ixm;
            this.f48562ixm = null;
            zzibVar.mo45126EcrQTnpuWeUzy().m45109ixm(new zzly(this, zzltVarM45289EcrQTnpuWeU, jMo28735EcrQTnpuWeUzy));
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m45302xm(com.google.android.gms.internal.measurement.zzdf zzdfVar, Bundle bundle) {
        Bundle bundle2;
        if (!this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44670OXoBRS() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f48565jtfZsNJMlC.put(Integer.valueOf(zzdfVar.f46264hKqkFVOX), new zzlt(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final String m45303OXoBRSAaYbL(String str, String str2) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str3 = length > 0 ? strArrSplit[length - 1] : "";
        zzib zzibVar = this.f48345zyhKqkFVOX;
        return str3.length() > zzibVar.m45141sNJMlCixm().m44692AaYbLdHgwGPDjtfZ(null, false) ? str3.substring(0, zzibVar.m45141sNJMlCixm().m44692AaYbLdHgwGPDjtfZ(null, false)) : str3;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzlt m45304zyhKqkFVOX(boolean z) {
        m44865fZsNJMl();
        mo44836puWeUzyhK();
        if (!z) {
            return this.f48567oBRSAaY;
        }
        zzlt zzltVar = this.f48567oBRSAaY;
        return zzltVar != null ? zzltVar : this.f48560fZsNJMl;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ zzlt m45305jtfZsNJMlC() {
        return this.f48560fZsNJMl;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m45306hKqkFVOX(com.google.android.gms.internal.measurement.zzdf zzdfVar, Bundle bundle) {
        zzlt zzltVar;
        if (!this.f48345zyhKqkFVOX.m45141sNJMlCixm().m44670OXoBRS() || bundle == null || (zzltVar = (zzlt) this.f48565jtfZsNJMlC.get(Integer.valueOf(zzdfVar.f46264hKqkFVOX))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", zzltVar.f48533ixm);
        bundle2.putString("name", zzltVar.f48534zyhKqkFVOX);
        bundle2.putString("referrer_name", zzltVar.f48531EcrQTnpuWeUzy);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m45298ixm(com.google.android.gms.internal.measurement.zzdf zzdfVar, String str, String str2) {
        zzib zzibVar = this.f48345zyhKqkFVOX;
        if (!zzibVar.m45141sNJMlCixm().m44670OXoBRS()) {
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        zzlt zzltVar = this.f48562ixm;
        if (zzltVar == null) {
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("setCurrentScreen cannot be called while no activity active");
            return;
        }
        Map map = this.f48565jtfZsNJMlC;
        Integer numValueOf = Integer.valueOf(zzdfVar.f46264hKqkFVOX);
        if (map.get(numValueOf) == null) {
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = m45303OXoBRSAaYbL(zzdfVar.f46263EcrQTnpuWeUz, "Activity");
        }
        String str3 = zzltVar.f48531EcrQTnpuWeUzy;
        String str4 = zzltVar.f48534zyhKqkFVOX;
        boolean zEquals = Objects.equals(str3, str2);
        boolean zEquals2 = Objects.equals(str4, str);
        if (zEquals && zEquals2) {
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44911zyhKqkFVOX(DkmxfR.UVJZ);
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > zzibVar.m45141sNJMlCixm().m44692AaYbLdHgwGPDjtfZ(null, false))) {
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44908EcrQTnpuWeUzy("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > zzibVar.m45141sNJMlCixm().m44692AaYbLdHgwGPDjtfZ(null, false))) {
            zzibVar.mo45150zyhKqkFVOX().m44925ixm().m44908EcrQTnpuWeUzy("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Setting current screen to name, class", str == null ? "null" : str, str2);
        zzlt zzltVar2 = new zzlt(str, str2, zzibVar.m45152LdHgwGPDjtfZsNJM().m45655oBRSAaYb());
        map.put(numValueOf, zzltVar2);
        m45288lCixm(zzdfVar.f46263EcrQTnpuWeUz, zzltVar2, true);
    }
}
