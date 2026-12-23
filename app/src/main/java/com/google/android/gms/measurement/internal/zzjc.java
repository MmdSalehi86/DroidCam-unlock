package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.UidVerifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzjc extends zzfz {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public String f48342VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Boolean f48343EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzpf f48344hKqkFVOX;

    public zzjc(zzpf zzpfVar, String str) {
        Preconditions.m28484qkFVOXoB(zzpfVar);
        this.f48344hKqkFVOX = zzpfVar;
        this.f48342VOXoBRSAa = null;
    }

    /* JADX INFO: renamed from: ᄩÍ㗮k㟭FᓛV㧻çὓO㫋ÕᣦØẾX㵢Þ㥪ö㖬ÒᦜäệoㅁBዮíᎲüẩÎ㳦Ô㞔ý㠲RẦS㶫AᮊÑṲaᯛêㆃã㧟æ, reason: contains not printable characters */
    public final void m45162kFVOXoBRSAa(zzr zzrVar, boolean z) {
        Preconditions.m28484qkFVOXoB(zzrVar);
        String str = zzrVar.f48888hKqkFVOX;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        m45164m(str, false);
        this.f48344hKqkFVOX.m45523fZsNJMl().m45628RSAaYbLdHgwGP(zzrVar.f48878EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê, reason: contains not printable characters */
    public final /* synthetic */ void m45163VOXoBRSAa(Bundle bundle, String str, zzr zzrVar) {
        zzpf zzpfVar = this.f48344hKqkFVOX;
        boolean zM44673EcrQTnpuWeU = zzpfVar.m45514HgwGPDjtfZsNJMl().m44673EcrQTnpuWeU(null, zzfx.f47891GPDjtfZsNJMl);
        if (bundle.isEmpty() && zM44673EcrQTnpuWeU) {
            zzav zzavVarM45481hKqkFVO = this.f48344hKqkFVOX.m45481hKqkFVO();
            zzavVarM45481hKqkFVO.mo44836puWeUzyhK();
            zzavVarM45481hKqkFVO.m45418fZsNJMl();
            try {
                zzavVarM45481hKqkFVO.m44718yhKqkFVOXoB().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e) {
                zzavVarM45481hKqkFVO.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Error clearing default event params", e);
                return;
            }
        }
        zzav zzavVarM45481hKqkFVO2 = zzpfVar.m45481hKqkFVO();
        zzavVarM45481hKqkFVO2.mo44836puWeUzyhK();
        zzavVarM45481hKqkFVO2.m45418fZsNJMl();
        byte[] bArrM43228oBRSAaY = zzavVarM45481hKqkFVO2.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY().m45572XoBRSAaYbLdHgw(new zzbb(zzavVarM45481hKqkFVO2.f48345zyhKqkFVOX, "", str, "dep", 0L, 0L, bundle)).m43228oBRSAaY();
        zzib zzibVar = zzavVarM45481hKqkFVO2.f48345zyhKqkFVOX;
        zzibVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("Saving default event parameters, appId, data size", str, Integer.valueOf(bArrM43228oBRSAaY.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrM43228oBRSAaY);
        try {
            if (zzavVarM45481hKqkFVO2.m44718yhKqkFVOXoB().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to insert default event parameters (got -1). appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
            }
        } catch (SQLiteException e2) {
            zzavVarM45481hKqkFVO2.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Error storing default event parameters. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e2);
        }
        zzpf zzpfVar2 = this.f48344hKqkFVOX;
        zzav zzavVarM45481hKqkFVO3 = zzpfVar2.m45481hKqkFVO();
        long j = zzrVar.f48860;
        if (zzavVarM45481hKqkFVO3.m44735XoBRSAaYbLdHgw(str, j)) {
            zzpfVar2.m45481hKqkFVO().m44739eUzyhK(str, Long.valueOf(j), null, bundle);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX INFO: renamed from: ᏂmⶀËㆭëガ㪎㢬ᚳⶮ㶻ᙨ㮁㖒, reason: contains not printable characters */
    public final void m45164m(String str, boolean z) {
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.f48343EcrQTnpuWeUz == null) {
                    if ("com.google.android.gms".equals(this.f48342VOXoBRSAa)) {
                        z2 = true;
                    } else {
                        zzpf zzpfVar = this.f48344hKqkFVOX;
                        if (UidVerifier.m28782zyhKqkFVOX(zzpfVar.mo45158oBRSAaY(), Binder.getCallingUid()) || GoogleSignatureVerifier.m27873zyhKqkFVOX(zzpfVar.mo45158oBRSAaY()).m27876ixm(Binder.getCallingUid())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    this.f48343EcrQTnpuWeUz = Boolean.valueOf(z2);
                }
                if (this.f48343EcrQTnpuWeUz.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Measurement Service called with invalid calling package. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
                throw e;
            }
        }
        if (this.f48342VOXoBRSAa == null && GooglePlayServicesUtilLight.m27860DjtfZs(this.f48344hKqkFVOX.mo45158oBRSAaY(), Binder.getCallingUid(), str)) {
            this.f48342VOXoBRSAa = str;
        }
        if (str.equals(this.f48342VOXoBRSAa)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: Ꮷß㴋v㤔I㺤ó㤍Ê㩲ÜᐱÆⶅª㜏º㰊E㳃cᕼr㭤îᯖQሗøኈT〲nᨏÌ㝞pᵂu */
    public final List mo44841vIEcrQTnpu(String str, String str2, boolean z, zzr zzrVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        String str3 = zzrVar.f48888hKqkFVOX;
        Preconditions.m28484qkFVOXoB(str3);
        try {
            List<zzpm> list = (List) this.f48344hKqkFVOX.mo45126EcrQTnpuWeUzy().m45115OXoBRSAaYbL(new zzii(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzpm zzpmVar : list) {
                if (z || !zzpo.m45593OXoBRS(zzpmVar.f48845ixm)) {
                    arrayList.add(new zzpk(zzpmVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to query user properties. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzrVar.f48888hKqkFVOX), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to query user properties. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzrVar.f48888hKqkFVOX), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ᓤêႥã㬜æᘸYኳÐ㻯bᇷÓ㽜LᡵdⳁHㇶìᏉg㟘w㯀áⰨGㄐP㭺Dㅇj㘆Ç㢠tᬙâ */
    public final List mo44842YbLdHgwGPDjt(String str, String str2, String str3) {
        m45164m(str, true);
        try {
            return (List) this.f48344hKqkFVOX.mo45126EcrQTnpuWeUzy().m45115OXoBRSAaYbL(new zzil(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to get conditional user properties as", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ᔧÒẜäᇊo㰟B㮡íჁüⷘÎℬÔ㩒ýᕩR㧭S㴐AざÑ㛰aሓêḩãᎶæ㗲YῗÐᦙb㡤Ó */
    public final void mo44843oBRSAaYb(long j, String str, String str2, String str3) {
        m45169YbLdHgwGPDjtfZ(new zzif(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ᕭwᅌáᣮGᦱP㮗Dᜠj㱿Ç㘈t㺒â㮖Ûᙕf㵷Áẽà㦊Z */
    public final void mo44844wGPDjtfZ(final zzr zzrVar, final zzaf zzafVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        m45169YbLdHgwGPDjtfZ(new Runnable() { // from class: com.google.android.gms.measurement.internal.zziz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48331hKqkFVOX.m45174XoB(zzrVar, zzafVar);
            }
        });
    }

    /* JADX INFO: renamed from: ᕯZⵎè㓦ÙႭs㴘N㲏J㵗ÀᘇðኌMᚮéဓúᆎlሴþ㩢ùᕏò, reason: contains not printable characters */
    public final void m45165ZsNJMl(zzbg zzbgVar, zzr zzrVar) {
        zzpf zzpfVar = this.f48344hKqkFVOX;
        zzpfVar.m45522jtfZsNJMlC();
        zzpfVar.m45506YbLdHgwGPDjtfZsN(zzbgVar, zzrVar);
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final /* synthetic */ void m45166xa7fb02d5(zzr zzrVar) {
        zzpf zzpfVar = this.f48344hKqkFVOX;
        zzpfVar.m45522jtfZsNJMlC();
        zzpfVar.m45480TnpuWeUzyhK(zzrVar);
    }

    /* JADX INFO: renamed from: ᘩù㶤òḛÿኴCᬱµጰñ㚗åᮺiㄭx㷞mᜡË㷋ë㹲ᆕᛸ㹛㾓㗕ᦸቫ㖪㗽, reason: contains not printable characters */
    public final void m45167Cixm(zzbg zzbgVar, zzr zzrVar) {
        zzpf zzpfVar = this.f48344hKqkFVOX;
        zzhs zzhsVarM45471puWeUzyh = zzpfVar.m45471puWeUzyh();
        String str = zzrVar.f48888hKqkFVOX;
        com.google.android.gms.internal.measurement.zzc zzcVar = TextUtils.isEmpty(str) ? null : (com.google.android.gms.internal.measurement.zzc) zzhsVarM45471puWeUzyh.f48196fZsNJMl.m2027ixm(str);
        if (zzcVar == null) {
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("EES not loaded for", zzrVar.f48888hKqkFVOX);
            m45165ZsNJMl(zzbgVar, zzrVar);
            return;
        }
        try {
            Map mapM45581YbLdHgwG = zzpfVar.m45507qkFVOXoBRSAaY().m45581YbLdHgwG(zzbgVar.f47759EcrQTnpuWeUz.m44820sNJMlC(), true);
            String str2 = zzbgVar.f47760hKqkFVOX;
            String strM45206zyhKqkFVOX = zzjl.m45206zyhKqkFVOX(str2);
            if (strM45206zyhKqkFVOX != null) {
                str2 = strM45206zyhKqkFVOX;
            }
            if (zzcVar.m42337EcrQTnpuWeUzy(new com.google.android.gms.internal.measurement.zzaa(str2, zzbgVar.f47758RSAaY, mapM45581YbLdHgwG))) {
                if (zzcVar.m42339ixm()) {
                    zzpf zzpfVar2 = this.f48344hKqkFVOX;
                    zzpfVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("EES edited event", zzbgVar.f47760hKqkFVOX);
                    m45165ZsNJMl(zzpfVar2.m45507qkFVOXoBRSAaY().m45579qkFVOXoB(zzcVar.m42343oBRSAaY().m42264ixm()), zzrVar);
                } else {
                    m45165ZsNJMl(zzbgVar, zzrVar);
                }
                if (zzcVar.m42338RSAaYb()) {
                    for (com.google.android.gms.internal.measurement.zzaa zzaaVar : zzcVar.m42343oBRSAaY().m42266jtfZsNJMlC()) {
                        zzpf zzpfVar3 = this.f48344hKqkFVOX;
                        zzpfVar3.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("EES logging created event", zzaaVar.m42255EcrQTnpuWeUzy());
                        m45165ZsNJMl(zzpfVar3.m45507qkFVOXoBRSAaY().m45579qkFVOXoB(zzaaVar), zzrVar);
                    }
                    return;
                }
                return;
            }
        } catch (com.google.android.gms.internal.measurement.zzd unused) {
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("EES error. appId, eventName", zzrVar.f48878EcrQTnpuWeUz, zzbgVar.f47760hKqkFVOX);
        }
        this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("EES was not applied to event", zzbgVar.f47760hKqkFVOX);
        m45165ZsNJMl(zzbgVar, zzrVar);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void m45168AaYbLdH(Runnable runnable) {
        Preconditions.m28484qkFVOXoB(runnable);
        zzpf zzpfVar = this.f48344hKqkFVOX;
        if (zzpfVar.mo45126EcrQTnpuWeUzy().m45102EcrQTnpuWeU()) {
            runnable.run();
        } else {
            zzpfVar.mo45126EcrQTnpuWeUzy().m45113xm(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ᛜÌ㳍pᾟu㜫WḵõኁeㅹUᏰÈ㵬ÉㅤÚㄳz㭭û */
    public final void mo44845puWeUz(zzr zzrVar) {
        Preconditions.m28491qkFVOXoBRSAaY(zzrVar.f48888hKqkFVOX);
        Preconditions.m28484qkFVOXoB(zzrVar.f48876sNJMlCixm);
        m45168AaYbLdH(new zzio(this, zzrVar));
    }

    /* JADX INFO: renamed from: ᠪæさYᛝÐ㭴bῂÓ㗐Lᕝd〺Hᣵìㄨg㡄w㼞á㡟G㹈P㥤DァjᅛÇ㵉tᒝâᵩÛ㺫fᢸÁ㗏àᗩZ㺪èᄈÙ, reason: contains not printable characters */
    public final void m45169YbLdHgwGPDjtfZ(Runnable runnable) {
        Preconditions.m28484qkFVOXoB(runnable);
        zzpf zzpfVar = this.f48344hKqkFVOX;
        if (zzpfVar.mo45126EcrQTnpuWeUzy().m45102EcrQTnpuWeU()) {
            runnable.run();
        } else {
            zzpfVar.mo45126EcrQTnpuWeUzy().m45109ixm(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ */
    public final void mo44870YbLdHgwGPDjtf(zzbg zzbgVar, String str, String str2) {
        Preconditions.m28484qkFVOXoB(zzbgVar);
        Preconditions.m28491qkFVOXoBRSAaY(str);
        m45164m(str, true);
        m45169YbLdHgwGPDjtfZ(new zzir(this, zzbgVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ᲀÁㄧà㖱Z㷦è㞳Ùᨦs㭇NῒJᨢÀⳞð㿆MỠéⷐúᵘl㗰þ㮇ùṢòឥÿᖈC㷄µዔñᥝå㐅i㾹xⴻm㰈Ëრëᐅ㬘ᥧẕ㶣ኒ */
    public final void mo44846ZsNJMlCixm(final zzr zzrVar) {
        Preconditions.m28491qkFVOXoBRSAaY(zzrVar.f48888hKqkFVOX);
        Preconditions.m28484qkFVOXoB(zzrVar.f48876sNJMlCixm);
        m45168AaYbLdH(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48341hKqkFVOX.m45173DjtfZsNJ(zzrVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä */
    public final void mo44847npuWeUzy(zzah zzahVar, zzr zzrVar) {
        Preconditions.m28484qkFVOXoB(zzahVar);
        Preconditions.m28484qkFVOXoB(zzahVar.f47661VOXoBRSAa);
        m45162kFVOXoBRSAa(zzrVar, false);
        zzah zzahVar2 = new zzah(zzahVar);
        zzahVar2.f47669hKqkFVOX = zzrVar.f48888hKqkFVOX;
        m45169YbLdHgwGPDjtfZ(new zzig(this, zzahVar2, zzrVar));
    }

    /* JADX INFO: renamed from: ᵱÉ㿢Úᶲz㳆û㾕y㝭ÅᠯÃክÄặïဤÝᑋhᓹôềK㢼ÏㅗÂⶠqṉÍ㖘kびFἵV, reason: contains not printable characters */
    public final /* synthetic */ zzpf m45170zyhKqkFV() {
        return this.f48344hKqkFVOX;
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ṳÑᜭaₚê㟸ãỤæ㯗YろÐ㜸bᐦÓᯡL㿍dᴤHẛìᄜgᆘwⶨáシG㛽P㤒D㑓j㮤Çᯊt */
    public final byte[] mo44848aYbLdHgwGPDjt(zzbg zzbgVar, String str) {
        Preconditions.m28491qkFVOXoBRSAaY(str);
        Preconditions.m28484qkFVOXoB(zzbgVar);
        m45164m(str, true);
        zzpf zzpfVar = this.f48344hKqkFVOX;
        zzgr zzgrVarM44927xm = zzpfVar.mo45150zyhKqkFVOX().m44927xm();
        zzgm zzgmVarM45456lCixm = zzpfVar.m45456lCixm();
        String str2 = zzbgVar.f47760hKqkFVOX;
        zzgrVarM44927xm.m44908EcrQTnpuWeUzy("Log and bundle. event", zzgmVarM45456lCixm.m44902zyhKqkFVOX(str2));
        long jNanoTime = zzpfVar.mo45155jtfZsNJMlC().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) zzpfVar.mo45126EcrQTnpuWeUzy().m45107DjtfZsNJMl(new zzis(this, zzbgVar, str)).get();
            if (bArr == null) {
                zzpfVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Log and bundle returned null. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str));
                bArr = new byte[0];
            }
            zzpfVar.mo45150zyhKqkFVOX().m44927xm().m44909RSAaYb("Log and bundle processed. event, size, time_ms", zzpfVar.m45456lCixm().m44902zyhKqkFVOX(str2), Integer.valueOf(bArr.length), Long.valueOf((zzpfVar.mo45155jtfZsNJMlC().nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e) {
            e = e;
            zzpf zzpfVar2 = this.f48344hKqkFVOX;
            zzpfVar2.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Failed to log and bundle. appId, event, error", zzgt.m44916AaYbLdHgwGPDjtfZ(str), zzpfVar2.m45456lCixm().m44902zyhKqkFVOX(zzbgVar.f47760hKqkFVOX), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            zzpf zzpfVar3 = this.f48344hKqkFVOX;
            zzpfVar3.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44909RSAaYb("Failed to log and bundle. appId, event, error", zzgt.m44916AaYbLdHgwGPDjtfZ(str), zzpfVar3.m45456lCixm().m44902zyhKqkFVOX(zzbgVar.f47760hKqkFVOX), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ẒìᡱgႢwᛆáᚧG㶘P㭐D㛧jᡐÇↁt㥲â㔁Ûズf㙛Á㑄à㗥ZἶèᓐÙᄥsឮN㷸JḈÀṡð㬾Mሷé㸂ú㳽lፊþ㧼ùᳵòᅈÿ㹓Cⴴµ㤽ñổå */
    public final String mo44849x8c2bc7ca(zzr zzrVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        return this.f48344hKqkFVOX.m45465AaYbLdH(zzrVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ẓµ㗩ñᴵåᎼiⲱxᇰm㖓Ëᦤëᚶ㾳ᯀ㤷㞉 */
    public final void mo44850ixm(final zzr zzrVar) {
        Preconditions.m28491qkFVOXoBRSAaY(zzrVar.f48888hKqkFVOX);
        Preconditions.m28484qkFVOXoB(zzrVar.f48876sNJMlCixm);
        m45168AaYbLdH(new Runnable() { // from class: com.google.android.gms.measurement.internal.zziw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48319hKqkFVOX.m45166xa7fb02d5(zzrVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ếbᦾÓỷLὼd㹐H㺻ì㐨gẢwဏá㯖GἨPᏫD㿧jㇲÇ㾄t㫴âᜟÛⷔf㤹Áၵà㩝Z㓘èጾÙ㤌sⲎNᕊJᇥÀᆛð */
    public final void mo44851bLdHgwGPDjtfZsNJ(zzbg zzbgVar, zzr zzrVar) {
        Preconditions.m28484qkFVOXoB(zzbgVar);
        m45162kFVOXoBRSAa(zzrVar, false);
        m45169YbLdHgwGPDjtfZ(new zziq(this, zzbgVar, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J */
    public final List mo44852xb182ba07(String str, String str2, String str3, boolean z) {
        m45164m(str, true);
        try {
            List<zzpm> list = (List) this.f48344hKqkFVOX.mo45126EcrQTnpuWeUzy().m45115OXoBRSAaYbL(new zzij(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzpm zzpmVar : list) {
                if (z || !zzpo.m45593OXoBRS(zzpmVar.f48845ixm)) {
                    arrayList.add(new zzpk(zzpmVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get user properties as. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get user properties as. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: Ⱚs㮦N㟱JⳌÀㅅð㶱M㕂éဣú㪌lᩐþሌùᬠò㘡ÿᑿC㜦µㆨñょåᴧiᲖx㛳mぁË㫰ë㰻Ꮨᬏ㺎㺋ᢶᶙ㙔ゆ㩞ቝ */
    public final void mo44853sNJMlCixm(final Bundle bundle, final zzr zzrVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        final String str = zzrVar.f48888hKqkFVOX;
        Preconditions.m28484qkFVOXoB(str);
        m45169YbLdHgwGPDjtfZ(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzja
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48339hKqkFVOX.m45163VOXoBRSAa(bundle, str, zzrVar);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: ⰽÏᦽÂᤗq㓎Í㮞k㡊F㡽V㫌ç㹭OᔜÕ㐍ØኮX〻ÞᕐöボÒ */
    public final void mo44854qkFVOX(final zzr zzrVar, final Bundle bundle, final zzgd zzgdVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        final String str = (String) Preconditions.m28484qkFVOXoB(zzrVar.f48888hKqkFVOX);
        this.f48344hKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzix
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48324hKqkFVOX.m45175ZsNJMlCi(zzrVar, bundle, zzgdVar, str);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㑨s㼘N㕥JᨂÀ㚾ð㞌M㽖é㚬ú㻭l㾤þነùᬫòᓄÿᨊC㔲µᡕñ㠱å㐆iᮎxᄹmᵛË㺓ëኛᢈᡨᧀ㹅㱲㨵Ἑ */
    public final zzao mo44855sNJMlCixm(zzr zzrVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        Preconditions.m28491qkFVOXoBRSAaY(zzrVar.f48888hKqkFVOX);
        try {
            return (zzao) this.f48344hKqkFVOX.mo45126EcrQTnpuWeUzy().m45107DjtfZsNJMl(new zzip(this, zzrVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get consent. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzrVar.f48888hKqkFVOX), e);
            return new zzao(null);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㔹AᛧÑᒷa㬦ê㢖ãᖲæᣥYấÐⵃb㺢ÓⱹLᕤd㙮H㪔ìᾂgᠤw㱋áḺG㝖PℨDᏞjカÇᏩtᒓâ㮿Û㛝f㞕Á㸼àዃZᏋèካÙᒥs */
    public final List mo44856AaYbLdHgwGPDjtfZs(zzr zzrVar, boolean z) {
        m45162kFVOXoBRSAa(zzrVar, false);
        String str = zzrVar.f48888hKqkFVOX;
        Preconditions.m28484qkFVOXoB(str);
        try {
            List<zzpm> list = (List) this.f48344hKqkFVOX.mo45126EcrQTnpuWeUzy().m45115OXoBRSAaYbL(new zzic(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (zzpm zzpmVar : list) {
                if (z || !zzpo.m45593OXoBRS(zzpmVar.f48845ixm)) {
                    arrayList.add(new zzpk(zzpmVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get user properties. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzrVar.f48888hKqkFVOX), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get user properties. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzrVar.f48888hKqkFVOX), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㗧DヷjᮚÇ㚴tᎭâ㥟ÛῲfῢÁ㨖à㚙Z㮋è㫾Ù㛠s, reason: contains not printable characters */
    public final zzbg m45171DjtfZs(zzbg zzbgVar, zzr zzrVar) {
        zzbe zzbeVar;
        if ("_cmp".equals(zzbgVar.f47760hKqkFVOX) && (zzbeVar = zzbgVar.f47759EcrQTnpuWeUz) != null && zzbeVar.m44819qkFVOXoB() != 0) {
            String strM44818xm = zzbeVar.m44818xm("_cis");
            if ("referrer broadcast".equals(strM44818xm) || "referrer API".equals(strM44818xm)) {
                this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44920lCixm().m44908EcrQTnpuWeUzy("Event has been filtered ", zzbgVar.toString());
                return new zzbg("_cmpx", zzbeVar, zzbgVar.f47757VOXoBRSAa, zzbgVar.f47758RSAaY);
            }
        }
        return zzbgVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㚝A㦭Ñ㶵aỏê㛬ãㆫæ㸫YᰀÐᨾb㶩ÓᒮLᕢd㧽Hᗄì㺣g */
    public final void mo44857AaYbLdHg(zzr zzrVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        m45169YbLdHgwGPDjtfZ(new zzie(this, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㜡z㨍û㳋y㔳ÅᙃÃᢥÄᑇïṷÝ㙗hᵝô㢷KᰗÏ㱧Â㫈q㬰Íⱨk㼓F㒦Vဗç㘕O㝡ÕỴØ㦅XᴸÞⵤöḖÒ㐖ä㠶o㧛Bᢠí */
    public final void mo44858zyhKqkFVOXoB(zzpk zzpkVar, zzr zzrVar) {
        Preconditions.m28484qkFVOXoB(zzpkVar);
        m45162kFVOXoBRSAa(zzrVar, false);
        m45169YbLdHgwGPDjtfZ(new zzit(this, zzpkVar, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㤳Hㄪìⴆg㪣wᄐá㒨GṎP㳊D㺍j㸐Ç㫎t㷆â㵱Ûឤf㿊Á㑠àⰃZᓣè㮌Ù㡗s㕜NᕔJ㑨À㼘ð㕥Mᨂé㚾ú㞌l㽖þ㚬ù */
    public final List mo44871HgwGPDjtfZsNJMl(zzr zzrVar, Bundle bundle) {
        m45162kFVOXoBRSAa(zzrVar, false);
        Preconditions.m28484qkFVOXoB(zzrVar.f48888hKqkFVOX);
        zzpf zzpfVar = this.f48344hKqkFVOX;
        if (!zzpfVar.m45514HgwGPDjtfZsNJMl().m44673EcrQTnpuWeU(null, zzfx.f47981sNJMlCixm)) {
            try {
                return (List) this.f48344hKqkFVOX.mo45126EcrQTnpuWeUzy().m45115OXoBRSAaYbL(new zziv(this, zzrVar, bundle)).get();
            } catch (InterruptedException | ExecutionException e) {
                this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get trigger URIs. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzrVar.f48888hKqkFVOX), e);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) zzpfVar.mo45126EcrQTnpuWeUzy().m45107DjtfZsNJMl(new zziu(this, zzrVar, bundle)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to get trigger URIs. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzrVar.f48888hKqkFVOX), e2);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㥖Ðⱺb㵎Ó㫑Lჰd㳲Hᣓìቊg㓁w㫓áᖦGᕎP㢉D㥥j㻸Çᢹt㙧âᛎÛ㾥f */
    public final void mo44859bLdHgwGPDjtf(zzr zzrVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        m45169YbLdHgwGPDjtfZ(new zzim(this, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㧑ª㪯ºᓁE㥮cᇚr㙾îⵔQᖤø㙬Tᕪn㤦ÌᑝpᯘuቍWⰝõᆭeスUᒘÈῧÉℏÚㄠzⳂûⰷyሢÅドÃᗱÄᔫï㧘Ý㢩hጦô㥩KᵔÏ㲧ÂⲺq */
    public final void mo44860x9615f975(zzr zzrVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        m45169YbLdHgwGPDjtfZ(new zzid(this, zzrVar));
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final /* synthetic */ void m45172Cixm(String str, zzon zzonVar, zzgg zzggVar) {
        zzpf zzpfVar = this.f48344hKqkFVOX;
        zzpfVar.m45522jtfZsNJMlC();
        zzpfVar.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        zzpfVar.m45504EcrQTnpuWeUzy();
        List<zzpi> listM44750RSAaYbLdHgwGP = zzpfVar.m45481hKqkFVO().m44750RSAaYbLdHgwGP(str, zzonVar, ((Integer) zzfx.f47925RSAaY.m44837EcrQTnpuWeUzy(null)).intValue());
        ArrayList arrayList = new ArrayList();
        for (zzpi zzpiVar : listM44750RSAaYbLdHgwGP) {
            if (zzpfVar.m45496ixm(str, zzpiVar.m45546oBRSAaY())) {
                int iM45540lCixm = zzpiVar.m45540lCixm();
                if (iM45540lCixm > 0) {
                    if (iM45540lCixm <= ((Integer) zzfx.f47959EcrQTnpuWeUz.m44837EcrQTnpuWeUzy(null)).intValue()) {
                        if (zzpfVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX() >= zzpiVar.m45542puWeUzyhK() + Math.min(((Long) zzfx.f47979AaYbLdHgwGPDjtfZ.m44837EcrQTnpuWeUzy(null)).longValue() * (1 << (iM45540lCixm - 1)), ((Long) zzfx.f48005hKqkFVOX.m44837EcrQTnpuWeUzy(null)).longValue())) {
                        }
                    }
                    zzpfVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44909RSAaYb("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(zzpiVar.m45541ixm()), Long.valueOf(zzpiVar.m45542puWeUzyhK()));
                }
                zzol zzolVarM45538EcrQTnpuWeUzy = zzpiVar.m45538EcrQTnpuWeUzy();
                try {
                    com.google.android.gms.internal.measurement.zzhz zzhzVar = (com.google.android.gms.internal.measurement.zzhz) zzpj.m45566Cixm(com.google.android.gms.internal.measurement.zzib.m42799xb13f1487(), zzolVarM45538EcrQTnpuWeUzy.f48740EcrQTnpuWeUz);
                    for (int i = 0; i < zzhzVar.m42794AaYbLdHgwGPDjtfZ(); i++) {
                        com.google.android.gms.internal.measurement.zzic zzicVar = (com.google.android.gms.internal.measurement.zzic) zzhzVar.m42796hKqkFVOX(i).m43420zyhKqkFVOX();
                        zzicVar.m42897bLdHgwGPDjt(zzpfVar.mo45155jtfZsNJMlC().mo28736zyhKqkFVOX());
                        zzhzVar.m42789VOXoBRSAa(i, zzicVar);
                    }
                    zzolVarM45538EcrQTnpuWeUzy.f48740EcrQTnpuWeUz = ((com.google.android.gms.internal.measurement.zzib) zzhzVar.m43395ixm()).m43228oBRSAaY();
                    if (Log.isLoggable(zzpfVar.mo45150zyhKqkFVOX().m44926EcrQTnpuWeUz(), 2)) {
                        zzolVarM45538EcrQTnpuWeUzy.f48739zyhKqkFVO = zzpfVar.m45507qkFVOXoBRSAaY().m45573eUzyhK((com.google.android.gms.internal.measurement.zzib) zzhzVar.m43395ixm());
                    }
                    arrayList.add(zzolVarM45538EcrQTnpuWeUzy);
                } catch (com.google.android.gms.internal.measurement.zzmq unused) {
                    zzpfVar.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44908EcrQTnpuWeUzy("Failed to parse queued batch. appId", str);
                }
            } else {
                zzpfVar.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44909RSAaYb("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(zzpiVar.m45541ixm()), zzpiVar.m45546oBRSAaY());
            }
        }
        zzop zzopVar = new zzop(arrayList);
        try {
            zzggVar.mo44874NJMlC(zzopVar);
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44910ixm("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(zzopVar.f48745hKqkFVOX.size()));
        } catch (RemoteException e) {
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("[sgtm] Failed to return upload batches for app", str, e);
        }
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public final /* synthetic */ void m45173DjtfZsNJ(zzr zzrVar) {
        zzpf zzpfVar = this.f48344hKqkFVOX;
        zzpfVar.m45522jtfZsNJMlC();
        zzpfVar.m45463kFVOXoB(zzrVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㲟ÊᙩÜ㳶ÆṊªㆰºᴷEむcⲭr㗛î㰾Qᲆø㝵TἓnἚÌ㽝pᣢu㭓W㮃õᑛe㝷U㛜È㲎É㼚Ú㠃z㫧û㚛yၹÅ㹹ÃⰖÄᲄï㬺Ý */
    public final void mo44872EcrQTnpuWeUzy(zzah zzahVar) {
        Preconditions.m28484qkFVOXoB(zzahVar);
        Preconditions.m28484qkFVOXoB(zzahVar.f47661VOXoBRSAa);
        Preconditions.m28491qkFVOXoBRSAaY(zzahVar.f47669hKqkFVOX);
        m45164m(zzahVar.f47669hKqkFVOX, true);
        m45169YbLdHgwGPDjtfZ(new zzih(this, new zzah(zzahVar)));
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㸩Äለï㝶Ý㭨hᯉô㪻KህÏ㒔Âᧈq㒰Í㟜k㠕FᜃV㡡çゞOᢑÕ㜻Ø〤X㼄Þ */
    public final List mo44861hKqkFVOX(String str, String str2, zzr zzrVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        String str3 = zzrVar.f48888hKqkFVOX;
        Preconditions.m28484qkFVOXoB(str3);
        try {
            return (List) this.f48344hKqkFVOX.mo45126EcrQTnpuWeUzy().m45115OXoBRSAaYbL(new zzik(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Failed to get conditional user properties", e);
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ, reason: contains not printable characters */
    public final /* synthetic */ void m45174XoB(zzr zzrVar, zzaf zzafVar) {
        zzpf zzpfVar = this.f48344hKqkFVOX;
        zzpfVar.m45522jtfZsNJMlC();
        zzpfVar.m45495xm((String) Preconditions.m28484qkFVOXoB(zzrVar.f48888hKqkFVOX), zzafVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ */
    public final void mo44862Cixm(zzr zzrVar) {
        String str = zzrVar.f48888hKqkFVOX;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        m45164m(str, false);
        m45169YbLdHgwGPDjtfZ(new zzin(this, zzrVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzga
    /* JADX INFO: renamed from: 㾘Ú㙄z㩃û㨚yᥣÅሽÃᚯÄ㙓ïᇡÝᚦhჹôፋK㐧Ï㹾Â㓽q㺏Íᶶk㷫F㖭VጐçⲝOᖢÕ㖖ØⰙXፀÞቌö㛎Ò㫸ä㳠o */
    public final void mo44863zyhKqkFVOXo(zzr zzrVar, final zzon zzonVar, final zzgg zzggVar) {
        m45162kFVOXoBRSAa(zzrVar, false);
        final String str = (String) Preconditions.m28484qkFVOXoB(zzrVar.f48888hKqkFVOX);
        this.f48344hKqkFVOX.mo45126EcrQTnpuWeUzy().m45109ixm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zziy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f48328hKqkFVOX.m45172Cixm(str, zzonVar, zzggVar);
            }
        });
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public final /* synthetic */ void m45175ZsNJMlCi(zzr zzrVar, Bundle bundle, zzgd zzgdVar, String str) {
        zzpf zzpfVar = this.f48344hKqkFVOX;
        zzpfVar.m45522jtfZsNJMlC();
        try {
            zzgdVar.mo44873RSAaYbLdHgwGPDjt(zzpfVar.m45524oBRSAaYb(zzrVar, bundle));
        } catch (RemoteException e) {
            this.f48344hKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to return trigger URIs for app", str, e);
        }
    }
}
