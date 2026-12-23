package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcjp extends zzhh {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f31878DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean f31879fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f31880EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f31881lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final AtomicLong f31882lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public long f31883DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f31884RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public Uri f31885qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public InterfaceFutureC0647g3 f31886ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f31887puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public InputStream f31888YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public volatile zzbhb f31889zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhp f31890jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzcjn f31891qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f31892OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f31893zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context f31894oBRSAaY;

    public zzcjp(Context context, zzhp zzhpVar, String str, int i, zzin zzinVar, zzcjn zzcjnVar) {
        super(false);
        this.f31894oBRSAaY = context;
        this.f31890jtfZsNJMlC = zzhpVar;
        this.f31891qkFVOXoBRSAaY = zzcjnVar;
        this.f31887puWeUzyhK = str;
        this.f31881lCixm = i;
        this.f31884RSAaYbLdHgwGP = false;
        this.f31880EcrQTnpuWeU = false;
        this.f31893zyhKqkFVOX = false;
        this.f31892OXoBRSAaYbL = false;
        this.f31883DjtfZsNJMl = 0L;
        this.f31882lCixm = new AtomicLong(-1L);
        this.f31886ixm = null;
        this.f31879fZsNJMl = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29513x2c73e2ee)).booleanValue();
        mo32545EcrQTnpuWeUzy(zzinVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        return this.f31885qkFVOXoB;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m32617DjtfZs() {
        return this.f31893zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m32618fZsNJMl() {
        return this.f31884RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final long m32619EcrQTnpuWeU() {
        return this.f31883DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m32620DjtfZsNJMl() {
        if (!this.f31879fZsNJMl) {
            return false;
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29556x2afb572)).booleanValue() || this.f31893zyhKqkFVOX) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30033WeUzyhKqkFVOX)).booleanValue() && !this.f31892OXoBRSAaYbL;
        }
        return true;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m32621RSAaYbLdHgwGP() {
        return this.f31892OXoBRSAaYbL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws Throwable {
        zzbgy zzbgyVarM31041ixm;
        Long l;
        boolean z;
        boolean z2;
        long jMo28735EcrQTnpuWeUzy;
        StringBuilder sb;
        if (this.f31878DjtfZs) {
            throw new IOException("Attempt to open an already open GcacheDataSource.");
        }
        boolean z3 = true;
        this.f31878DjtfZs = true;
        Uri uri = zzhtVar.f42773zyhKqkFVOX;
        this.f31885qkFVOXoB = uri;
        boolean z4 = this.f31879fZsNJMl;
        if (z4 == 0) {
            m38024RSAaYb(zzhtVar);
        }
        this.f31889zyhKq = zzbhb.m31057x30d4d93a(uri);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29508JMlCi)).booleanValue()) {
            if (this.f31889zyhKq != null) {
                this.f31889zyhKq.f29330lCixm = zzhtVar.f42776oBRSAaY;
                this.f31889zyhKq.f29335ZsNJMlCixm = zzgua.m37411zyhKqkFVOX(this.f31887puWeUzyhK);
                this.f31889zyhKq.f29331EcrQTnpuWeU = this.f31881lCixm;
                zzbgyVarM31041ixm = com.google.android.gms.ads.internal.zzt.m27412zyhKq().m31041ixm(this.f31889zyhKq);
            } else {
                zzbgyVarM31041ixm = null;
            }
            if (zzbgyVarM31041ixm != null && zzbgyVarM31041ixm.m31052zyhKqkFVOX()) {
                this.f31884RSAaYbLdHgwGP = zzbgyVarM31041ixm.m31054oBRSAaYb();
                this.f31893zyhKqkFVOX = zzbgyVarM31041ixm.m31053sNJMlC();
                this.f31892OXoBRSAaYbL = zzbgyVarM31041ixm.m31050xm();
                this.f31883DjtfZsNJMl = zzbgyVarM31041ixm.m31051qkFVOXoB();
                this.f31880EcrQTnpuWeU = true;
                if (!m32620DjtfZsNJMl()) {
                    this.f31888YbLdHgwGPDjtfZsN = zzbgyVarM31041ixm.m31048x30d4d93a();
                    if (this.f31879fZsNJMl) {
                        m38024RSAaYb(zzhtVar);
                    }
                    return -1L;
                }
            }
        } else if (this.f31889zyhKq != null) {
            this.f31889zyhKq.f29330lCixm = zzhtVar.f42776oBRSAaY;
            this.f31889zyhKq.f29335ZsNJMlCixm = zzgua.m37411zyhKqkFVOX(this.f31887puWeUzyhK);
            this.f31889zyhKq.f29331EcrQTnpuWeU = this.f31881lCixm;
            if (this.f31889zyhKq.f29334zyhKqkFVO) {
                l = (Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30346YbLdHgwGPDjtfZsNJ);
            } else {
                l = (Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30036PDjtfZsNJMlCix);
            }
            long jLongValue = l.longValue();
            long jMo28735EcrQTnpuWeUzy2 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy();
            com.google.android.gms.ads.internal.zzt.m27420jtfZsNJMlC();
            Future futureM31067zyhKqkFVOX = zzbhm.m31067zyhKqkFVOX(this.f31894oBRSAaY, this.f31889zyhKq);
            try {
                try {
                    zzbhn zzbhnVar = (zzbhn) futureM31067zyhKqkFVOX.get(jLongValue, TimeUnit.MILLISECONDS);
                    try {
                        this.f31884RSAaYbLdHgwGP = zzbhnVar.m31071ixm();
                        this.f31893zyhKqkFVOX = zzbhnVar.m31070RSAaYb();
                        this.f31892OXoBRSAaYbL = zzbhnVar.m31072jtfZsNJMlC();
                        this.f31883DjtfZsNJMl = zzbhnVar.m31073oBRSAaY();
                        if (!m32620DjtfZsNJMl()) {
                            this.f31888YbLdHgwGPDjtfZsN = zzbhnVar.m31069EcrQTnpuWeUzy();
                            if (z4 != 0) {
                                m38024RSAaYb(zzhtVar);
                            }
                            long jMo28735EcrQTnpuWeUzy3 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy2;
                            this.f31891qkFVOXoBRSAaY.mo32616zyhKqkFVOX(true, jMo28735EcrQTnpuWeUzy3);
                            this.f31880EcrQTnpuWeU = true;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy3).length() + 24);
                            sb2.append("Cache connection took ");
                            sb2.append(jMo28735EcrQTnpuWeUzy3);
                            sb2.append("ms");
                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb2.toString());
                            return -1L;
                        }
                        long jMo28735EcrQTnpuWeUzy4 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy2;
                        this.f31891qkFVOXoBRSAaY.mo32616zyhKqkFVOX(true, jMo28735EcrQTnpuWeUzy4);
                        this.f31880EcrQTnpuWeU = true;
                        sb = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy4).length() + 24);
                        sb.append("Cache connection took ");
                        sb.append(jMo28735EcrQTnpuWeUzy4);
                    } catch (InterruptedException unused) {
                        z2 = true;
                        futureM31067zyhKqkFVOX.cancel(true);
                        Thread.currentThread().interrupt();
                        jMo28735EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy2;
                        this.f31891qkFVOXoBRSAaY.mo32616zyhKqkFVOX(z2, jMo28735EcrQTnpuWeUzy);
                        this.f31880EcrQTnpuWeU = z2;
                        int length = String.valueOf(jMo28735EcrQTnpuWeUzy).length() + 24;
                        sb = new StringBuilder(length);
                        z4 = length;
                        sb.append("Cache connection took ");
                        sb.append(jMo28735EcrQTnpuWeUzy);
                    } catch (ExecutionException | TimeoutException unused2) {
                        z = true;
                        futureM31067zyhKqkFVOX.cancel(true);
                        jMo28735EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy2;
                        this.f31891qkFVOXoBRSAaY.mo32616zyhKqkFVOX(z, jMo28735EcrQTnpuWeUzy);
                        this.f31880EcrQTnpuWeU = z;
                        int length2 = String.valueOf(jMo28735EcrQTnpuWeUzy).length() + 24;
                        sb = new StringBuilder(length2);
                        z4 = length2;
                        sb.append("Cache connection took ");
                        sb.append(jMo28735EcrQTnpuWeUzy);
                    } catch (Throwable th) {
                        th = th;
                        long jMo28735EcrQTnpuWeUzy5 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy2;
                        this.f31891qkFVOXoBRSAaY.mo32616zyhKqkFVOX(z3, jMo28735EcrQTnpuWeUzy5);
                        this.f31880EcrQTnpuWeU = z3;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy5).length() + 24);
                        sb3.append("Cache connection took ");
                        sb3.append(jMo28735EcrQTnpuWeUzy5);
                        sb3.append("ms");
                        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb3.toString());
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z3 = z4;
                }
            } catch (InterruptedException unused3) {
                z2 = false;
            } catch (ExecutionException | TimeoutException unused4) {
                z = false;
            } catch (Throwable th3) {
                th = th3;
                z3 = false;
            }
            sb.append("ms");
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
        }
        this.f31880EcrQTnpuWeU = false;
        if (this.f31889zyhKq != null) {
            zzhs zzhsVarM38716EcrQTnpuWeUzy = zzhtVar.m38716EcrQTnpuWeUzy();
            zzhsVarM38716EcrQTnpuWeUzy.m38600zyhKqkFVOX(Uri.parse(this.f31889zyhKq.f29339hKqkFVOX));
            zzhtVar = zzhsVarM38716EcrQTnpuWeUzy.m38601oBRSAaY();
        }
        return this.f31890jtfZsNJMlC.mo32548zyhKqkFVOX(zzhtVar);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m32622YbLdHgwGPDjtfZsN() {
        return this.f31880EcrQTnpuWeU;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() throws IOException {
        if (!this.f31878DjtfZs) {
            throw new IOException("Attempt to close an already closed GcacheDataSource.");
        }
        this.f31878DjtfZs = false;
        this.f31885qkFVOXoB = null;
        boolean z = (this.f31879fZsNJMl && this.f31888YbLdHgwGPDjtfZsN == null) ? false : true;
        InputStream inputStream = this.f31888YbLdHgwGPDjtfZsN;
        if (inputStream != null) {
            IOUtils.m28764zyhKqkFVOX(inputStream);
            this.f31888YbLdHgwGPDjtfZsN = null;
        } else {
            this.f31890jtfZsNJMlC.mo32549qkFVOXoBRSAaY();
        }
        if (z) {
            m38026jtfZsNJMlC();
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final /* synthetic */ Long m32623OXoBRSAaYbL() {
        return Long.valueOf(com.google.android.gms.ads.internal.zzt.m27412zyhKq().m31038RSAaYb(this.f31889zyhKq));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final long m32624zyhKqkFVOX() {
        if (this.f31889zyhKq != null) {
            AtomicLong atomicLong = this.f31882lCixm;
            if (atomicLong.get() != -1) {
                return atomicLong.get();
            }
            synchronized (this) {
                try {
                    if (this.f31886ixm == null) {
                        this.f31886ixm = zzcfr.f31541zyhKqkFVOX.mo37761MlCixm(new Callable() { // from class: com.google.android.gms.internal.ads.zzcjo
                            @Override // java.util.concurrent.Callable
                            public final /* synthetic */ Object call() {
                                return this.f31877zyhKqkFVOX.m32623OXoBRSAaYbL();
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f31886ixm.isDone()) {
                try {
                    this.f31882lCixm.compareAndSet(-1L, ((Long) this.f31886ixm.get()).longValue());
                    return this.f31882lCixm.get();
                } catch (InterruptedException | ExecutionException unused) {
                }
            }
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws IOException {
        if (!this.f31878DjtfZs) {
            throw new IOException("Attempt to read closed GcacheDataSource.");
        }
        InputStream inputStream = this.f31888YbLdHgwGPDjtfZsN;
        int iMo29380VOXoBRSAaYb = inputStream != null ? inputStream.read(bArr, i, i2) : this.f31890jtfZsNJMlC.mo29380VOXoBRSAaYb(bArr, i, i2);
        if (this.f31879fZsNJMl && this.f31888YbLdHgwGPDjtfZsN == null) {
            return iMo29380VOXoBRSAaYb;
        }
        m38027oBRSAaY(iMo29380VOXoBRSAaYb);
        return iMo29380VOXoBRSAaYb;
    }
}
