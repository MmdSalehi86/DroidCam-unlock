package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.applovin.sdk.AppLovinEventTypes;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zztx extends zzvt implements zzmb {

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public boolean f44737GPDjtfZsNJ;

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final zzse f44738xb6ca75cb;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public long f44739xa7fb02d5;

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final Context f44740vIEcrQTnpuWeUz;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public int f44741npuWeUzy;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public boolean f44742fZsNJMlCixm;

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public boolean f44743sNJMlCixm;

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public long f44744MlCixm;

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final zzru f44745hKqkFVOXoB;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public boolean f44746ZsNJMlCixm;

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public int f44747Cixm;

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public boolean f44748fZsNJMlCixm;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public zzv f44749oBRSAaYbLdHgwGPDj;

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final zzvf f44750bLdHgwGPDjt;

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public boolean f44751hKqkFVOX;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public boolean f44752VOXoBRSAa;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public zzv f44753ixm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zztx(Context context, zzvh zzvhVar, zzvv zzvvVar, boolean z, Handler handler, zzrv zzrvVar, zzse zzseVar) {
        super(context.getApplicationContext(), 1, zzvhVar, zzvvVar, false, 44100.0f);
        zzvf zzvfVar = Build.VERSION.SDK_INT >= 35 ? new zzvf(zzve.f44879zyhKqkFVOX) : null;
        this.f44740vIEcrQTnpuWeUz = context.getApplicationContext();
        this.f44738xb6ca75cb = zzseVar;
        this.f44750bLdHgwGPDjt = zzvfVar;
        this.f44747Cixm = -1000;
        this.f44745hKqkFVOXoB = new zzru(handler, zzrvVar);
        this.f44744MlCixm = -9223372036854775807L;
        zzseVar.mo40789qkFVOXoBRSAaY(new zztw(this, null));
    }

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public static List m40990bLdHgwGPDj(zzvv zzvvVar, zzv zzvVar, boolean z, zzse zzseVar) {
        zzvm zzvmVarM41168zyhKqkFVOX;
        if (zzvVar.f44838EcrQTnpuWeU == null) {
            return zzgwm.m37552EcrQTnpuWeU();
        }
        return (!zzseVar.mo40787jtfZsNJMlC(zzvVar) || (zzvmVarM41168zyhKqkFVOX = zzwf.m41168zyhKqkFVOX()) == null) ? zzwf.m41166ixm(zzvvVar, zzvVar, false, false) : zzgwm.m37563zyhKqkFVOX(zzvmVarM41168zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
    private final void m40991hKqkFVOXo() {
        long jMo40793oBRSAaYbLdHgwGPD = this.f44738xb6ca75cb.mo40793oBRSAaYbLdHgwGPD(mo29141ixm());
        if (jMo40793oBRSAaYbLdHgwGPD != Long.MIN_VALUE) {
            if (!this.f44742fZsNJMlCixm) {
                jMo40793oBRSAaYbLdHgwGPD = Math.max(this.f44739xa7fb02d5, jMo40793oBRSAaYbLdHgwGPD);
            }
            this.f44739xa7fb02d5 = jMo40793oBRSAaYbLdHgwGPD;
            this.f44742fZsNJMlCixm = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    public final void mo29107GPDjtfZsNJMl() {
        this.f44738xb6ca75cb.mo40781puWeUzyhK();
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public final void mo29109RSAaYbLdHg(boolean z, boolean z2) {
        super.mo29109RSAaYbLdHg(z, z2);
        this.f44745hKqkFVOXoB.m40744ixm(this.f44966);
        m40134Cixm();
        zzse zzseVar = this.f44738xb6ca75cb;
        zzseVar.mo40779ixm(m40108LdHgwGPDjtfZ());
        zzseVar.mo40791zyhKqkFVOX(m40135tfZsNJMlCixm());
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù */
    public final boolean mo29110sNJMl(long j, long j2, zzvj zzvjVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzv zzvVar) throws zzjk {
        byteBuffer.getClass();
        this.f44744MlCixm = -9223372036854775807L;
        if (this.f44749oBRSAaYbLdHgwGPDj != null && (i2 & 2) != 0) {
            zzvjVar.getClass();
            zzvjVar.mo41031DjtfZs(i, false);
            return true;
        }
        if (z) {
            if (zzvjVar != null) {
                zzvjVar.mo41031DjtfZs(i, false);
            }
            this.f44966.f43781jtfZsNJMlC += i3;
            this.f44738xb6ca75cb.mo40781puWeUzyhK();
            return true;
        }
        try {
            if (!this.f44738xb6ca75cb.mo40764EcrQTnpuWeUzy(byteBuffer, j3, i3)) {
                this.f44744MlCixm = j3;
                return false;
            }
            if (zzvjVar != null) {
                zzvjVar.mo41031DjtfZs(i, false);
            }
            this.f44966.f43783oBRSAaY += i3;
            return true;
        } catch (zzsa e) {
            zzv zzvVar2 = this.f44753ixm;
            if (m41134xm()) {
                m40134Cixm();
            }
            throw m40103(e, zzvVar2, false, 5001);
        } catch (zzsd e2) {
            if (m41134xm()) {
                m40134Cixm();
            }
            throw m40103(e2, zzvVar, e2.f44505EcrQTnpuWeUz, 5002);
        }
    }

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public final /* synthetic */ zzru m40992x6321fc81() {
        return this.f44745hKqkFVOXoB;
    }

    @Override // com.google.android.gms.internal.ads.zzna, com.google.android.gms.internal.ads.zznc
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final String mo29115xb13f1487() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzmv
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo29116EcrQTnpuWeU(int i, Object obj) {
        zzvf zzvfVar;
        if (i == 2) {
            zzse zzseVar = this.f44738xb6ca75cb;
            obj.getClass();
            zzseVar.mo40772lCixm(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            zzd zzdVar = (zzd) obj;
            zzse zzseVar2 = this.f44738xb6ca75cb;
            zzdVar.getClass();
            zzseVar2.mo40769EcrQTnpuWeU(zzdVar);
            return;
        }
        if (i == 6) {
            zze zzeVar = (zze) obj;
            zzse zzseVar3 = this.f44738xb6ca75cb;
            zzeVar.getClass();
            zzseVar3.mo40786AaYbLdHgwGPDjtfZ(zzeVar);
            return;
        }
        if (i == 12) {
            this.f44738xb6ca75cb.mo40788xm((AudioDeviceInfo) obj);
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.f44747Cixm = ((Integer) obj).intValue();
            zzvj zzvjVarM41137qkFVOXoB = m41137qkFVOXoB();
            if (zzvjVarM41137qkFVOXoB == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f44747Cixm));
            zzvjVarM41137qkFVOXoB.mo41030yhKqkFVOX(bundle);
            return;
        }
        if (i == 19) {
            zzse zzseVar4 = this.f44738xb6ca75cb;
            obj.getClass();
            zzseVar4.mo40792oBRSAaY(((Integer) obj).intValue());
            return;
        }
        if (i == 9) {
            zzse zzseVar5 = this.f44738xb6ca75cb;
            obj.getClass();
            zzseVar5.mo40775DjtfZsNJMl(((Boolean) obj).booleanValue());
        } else {
            if (i != 10) {
                super.mo29116EcrQTnpuWeU(i, obj);
                return;
            }
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            this.f44738xb6ca75cb.mo40765DjtfZs(iIntValue);
            if (Build.VERSION.SDK_INT < 35 || (zzvfVar = this.f44750bLdHgwGPDjt) == null) {
                return;
            }
            zzvfVar.m41087zyhKqkFVOX(iIntValue);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS */
    public final void mo29120OXoBRS() {
        m40991hKqkFVOXo();
        this.f44743sNJMlCixm = false;
        this.f44738xb6ca75cb.mo40784LdHgwGPDjtfZsNJM();
        this.f44748fZsNJMlCixm = false;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ */
    public final float mo29121kFVOXoB(float f, zzv zzvVar, zzv[] zzvVarArr) {
        int iMax = -1;
        for (zzv zzvVar2 : zzvVarArr) {
            int i = zzvVar2.f44854Cixm;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q */
    public final void mo29122zyhKq() {
        zzvf zzvfVar;
        this.f44738xb6ca75cb.mo40778Cixm();
        if (Build.VERSION.SDK_INT < 35 || (zzvfVar = this.f44750bLdHgwGPDjt) == null) {
            return;
        }
        zzvfVar.m41085RSAaYb();
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ */
    public final int mo29125JMlC(zzvv zzvvVar, zzv zzvVar) {
        int i;
        boolean z;
        String str = zzvVar.f44838EcrQTnpuWeU;
        if (!zzas.m30068zyhKqkFVOX(str)) {
            return 128;
        }
        int i2 = zzvVar.f44837xb13f1487;
        boolean zM41113oBRSAaYbLdHgwGPDj = zzvt.m41113oBRSAaYbLdHgwGPDj(zzvVar);
        int i3 = 1;
        if (!zM41113oBRSAaYbLdHgwGPDj || (i2 != 0 && zzwf.m41168zyhKqkFVOX() == null)) {
            i = 0;
        } else {
            zzse zzseVar = this.f44738xb6ca75cb;
            zzqs zzqsVarMo40767RSAaYb = zzseVar.mo40767RSAaYb(zzvVar);
            if (zzqsVarMo40767RSAaYb.f44420zyhKqkFVOX) {
                i = true != zzqsVarMo40767RSAaYb.f44418EcrQTnpuWeUzy ? 512 : 1536;
                if (zzqsVarMo40767RSAaYb.f44419ixm) {
                    i |= 2048;
                }
            } else {
                i = 0;
            }
            if (zzseVar.mo40787jtfZsNJMlC(zzvVar)) {
                return i | 172;
            }
        }
        if (!"audio/raw".equals(str) || this.f44738xb6ca75cb.mo40787jtfZsNJMlC(zzvVar)) {
            zzse zzseVar2 = this.f44738xb6ca75cb;
            if (zzseVar2.mo40787jtfZsNJMlC(zzfl.m35703zyhKqkFVOX(2, zzvVar.f44841EcrQTnpuWeU, zzvVar.f44854Cixm))) {
                List listM40990bLdHgwGPDj = m40990bLdHgwGPDj(zzvvVar, zzvVar, false, zzseVar2);
                if (!listM40990bLdHgwGPDj.isEmpty()) {
                    if (zM41113oBRSAaYbLdHgwGPDj) {
                        zzvm zzvmVar = (zzvm) listM40990bLdHgwGPDj.get(0);
                        Context context = this.f44740vIEcrQTnpuWeUz;
                        boolean zM41099ixm = zzvmVar.m41099ixm(context, zzvVar);
                        if (!zM41099ixm) {
                            int i4 = 1;
                            while (true) {
                                if (i4 >= listM40990bLdHgwGPDj.size()) {
                                    z = true;
                                    break;
                                }
                                zzvm zzvmVar2 = (zzvm) listM40990bLdHgwGPDj.get(i4);
                                if (zzvmVar2.m41099ixm(context, zzvVar)) {
                                    z = false;
                                    zM41099ixm = true;
                                    zzvmVar = zzvmVar2;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            z = true;
                            break;
                        }
                        int i5 = true != zM41099ixm ? 3 : 4;
                        int i6 = 8;
                        if (zM41099ixm && zzvmVar.m41104oBRSAaY(zzvVar)) {
                            i6 = 16;
                        }
                        return i5 | i6 | 32 | (true != zzvmVar.f44899qkFVOXoBRSAaY ? 0 : 64) | (true != z ? 0 : 128) | i;
                    }
                    i3 = 2;
                }
            }
        }
        return i3 | 128;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C */
    public final void mo29127NJMlC(zziz zzizVar) {
        this.f44745hKqkFVOXoB.m40734EcrQTnpuWeU(zzizVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final boolean mo40993tfZsNJ(zzv zzvVar) {
        m40134Cixm();
        return this.f44738xb6ca75cb.mo40787jtfZsNJMlC(zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK */
    public final void mo29132TnpuWeUzyhK(String str, zzvg zzvgVar, long j, long j2) {
        this.f44745hKqkFVOXoB.m40732RSAaYb(str, j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH */
    public final void mo29135XoBRSAaYbLdH(Exception exc) {
        zzeg.m34740jtfZsNJMlC("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f44745hKqkFVOXoB.m40731DjtfZs(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public final void mo29137OXoBRSAa(long j, boolean z, boolean z2) throws zzjk {
        super.mo29137OXoBRSAa(j, z, z2);
        this.f44738xb6ca75cb.mo40771XoBRSAaYbLdHgw();
        this.f44739xa7fb02d5 = j;
        this.f44744MlCixm = -9223372036854775807L;
        this.f44751hKqkFVOX = false;
        this.f44748fZsNJMlCixm = false;
        this.f44742fZsNJMlCixm = true;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
    public final void mo29139RSAaYbLdHgwGPDjt(zzv zzvVar, MediaFormat mediaFormat) throws zzjk {
        int iM35670EcrQTnpuWeUzy;
        int i;
        zzv zzvVar2 = this.f44749oBRSAaYbLdHgwGPDj;
        zzhaf zzhafVarM29462zyhKqkFVOX = null;
        if (zzvVar2 != null) {
            zzvVar = zzvVar2;
        } else if (m41137qkFVOXoB() != null) {
            mediaFormat.getClass();
            if ("audio/raw".equals(zzvVar.f44838EcrQTnpuWeU)) {
                iM35670EcrQTnpuWeUzy = zzvVar.f44844XoBRSAaYbLdHgw;
            } else if (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iM35670EcrQTnpuWeUzy = mediaFormat.containsKey("v-bits-per-sample") ? zzfl.m35670EcrQTnpuWeUzy(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            } else {
                iM35670EcrQTnpuWeUzy = mediaFormat.getInteger("pcm-encoding");
            }
            zzt zztVar = new zzt();
            zztVar.m40864xm("audio/raw");
            zztVar.m40839lCixm(iM35670EcrQTnpuWeUzy);
            zztVar.m40833fZsNJMl(zzvVar.f44847eUzyhK);
            zztVar.m40874YbLdHgwGPDjtfZsN(zzvVar.f44851OXoBRSAa);
            zztVar.m40832x30d4d93a(zzvVar.f44833DjtfZs);
            zztVar.m40843VOXoBRSAa(zzvVar.f44860zyhKqkFVOX);
            zztVar.m40851SAaYbLdH(zzvVar.f44832EcrQTnpuWeUzy);
            zztVar.m40873zyhK(zzvVar.f44856ixm);
            zztVar.m40837Cixm(zzvVar.f44835RSAaYb);
            zztVar.m40823RSAaYbLdHg(zzvVar.f44870oBRSAaY);
            zztVar.m40848kFVOXoBRSAaY(zzvVar.f44865jtfZsNJMlC);
            zztVar.m40884qkFVOXoBRSAaY(mediaFormat.getInteger("channel-count"));
            zztVar.m40871puWeUzyhK(mediaFormat.getInteger("sample-rate"));
            zzv zzvVarM40858RSAaYbLdHgwGP = zztVar.m40858RSAaYbLdHgwGP();
            if (this.f44746ZsNJMlCixm && zzvVarM40858RSAaYbLdHgwGP.f44841EcrQTnpuWeU == 6 && (i = zzvVar.f44841EcrQTnpuWeU) < 6) {
                zzhae zzhaeVarM37714qkFVOXoBRSAaY = zzhaf.m37714qkFVOXoBRSAaY(i);
                for (int i2 = 0; i2 < i; i2++) {
                    zzhaeVarM37714qkFVOXoBRSAaY.m37707zyhKqkFVOX(i2);
                }
                zzhafVarM29462zyhKqkFVOX = zzhaeVarM37714qkFVOXoBRSAaY.m37706EcrQTnpuWeUzy();
            } else if (this.f44752VOXoBRSAa) {
                zzhafVarM29462zyhKqkFVOX = zzahm.m29462zyhKqkFVOX(zzvVarM40858RSAaYbLdHgwGP.f44841EcrQTnpuWeU);
            }
            zzvVar = zzvVarM40858RSAaYbLdHgwGP;
        }
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                if (m41134xm()) {
                    m40134Cixm();
                }
                zzgtj.m37382lCixm(i3 >= 29);
            }
            zzse zzseVar = this.f44738xb6ca75cb;
            zzrw zzrwVar = new zzrw(zzvVar);
            zzrwVar.m40759zyhKqkFVOX(zzhafVarM29462zyhKqkFVOX);
            zzseVar.mo40780ixm(zzrwVar.m40758EcrQTnpuWeUzy());
        } catch (zzrz e) {
            throw m40103(e, e.f44501hKqkFVOX, false, 5001);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ */
    public final void mo29140sNJMlCixm() {
        this.f44751hKqkFVOX = false;
        this.f44748fZsNJMlCixm = false;
        this.f44744MlCixm = -9223372036854775807L;
        try {
            super.mo29140sNJMlCixm();
            if (this.f44737GPDjtfZsNJ) {
            }
        } finally {
            if (this.f44737GPDjtfZsNJ) {
                this.f44737GPDjtfZsNJ = false;
                this.f44738xb6ca75cb.mo40773eUzyhK();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final boolean mo29141ixm() {
        return super.mo29141ixm() && this.f44738xb6ca75cb.mo40777qkFVOXoB();
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ */
    public final zzjc mo29142qkFVOXoBRSAaY(zzlw zzlwVar) throws zzjk {
        zzv zzvVar = zzlwVar.f44064EcrQTnpuWeUzy;
        zzvVar.getClass();
        this.f44753ixm = zzvVar;
        zzjc zzjcVarMo29142qkFVOXoBRSAaY = super.mo29142qkFVOXoBRSAaY(zzlwVar);
        this.f44745hKqkFVOXoB.m40756oBRSAaY(zzvVar, zzjcVarMo29142qkFVOXoBRSAaY);
        return zzjcVarMo29142qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public final void mo29144YbLdHgw() {
        this.f44738xb6ca75cb.mo40783YbLdHgwGPDjtfZsN();
        this.f44743sNJMlCixm = true;
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final zzav mo40175puWeUzyhK() {
        return this.f44738xb6ca75cb.mo40790OXoBRSAaYbL();
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final long mo40994EcrQTnpuWeUzy(long j, long j2, boolean z) {
        zzse zzseVar = this.f44738xb6ca75cb;
        boolean z2 = false;
        if (zzseVar.mo40785zyhKq() && this.f44744MlCixm != -9223372036854775807L) {
            z2 = true;
        }
        if (!this.f44743sNJMlCixm) {
            return (z2 || super.mo29141ixm()) ? 1000000L : 10000L;
        }
        long jMo40766lCixm = zzseVar.mo40766lCixm();
        if (this.f44748fZsNJMlCixm && z2 && jMo40766lCixm != -9223372036854775807L) {
            return Math.max(10000L, (long) ((Math.min(jMo40766lCixm, this.f44744MlCixm - j) / (mo40175puWeUzyhK() != null ? mo40175puWeUzyhK().f28482zyhKqkFVOX : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ */
    public final void mo29146npuWeUzy(String str) {
        this.f44745hKqkFVOXoB.m40746puWeUzyhK(str);
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo40177YbLdHgwGPDjtfZsN(zzav zzavVar) {
        this.f44738xb6ca75cb.mo40774sNJMlCixm(zzavVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY */
    public final List mo29147qkFVOXoBRSAaY(zzvv zzvvVar, zzv zzvVar, boolean z) {
        return zzwf.m41171oBRSAaY(this.f44740vIEcrQTnpuWeUz, m40990bLdHgwGPDj(zzvvVar, zzvVar, false, this.f44738xb6ca75cb), zzvVar);
    }

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public final int m40995bLdHgwGPD(zzvm zzvmVar, zzv zzvVar) {
        if ("OMX.google.raw.decoder".equals(zzvmVar.f44896zyhKqkFVOX) && Build.VERSION.SDK_INT == 23 && !zzfl.m35676EcrQTnpuWeU(this.f44740vIEcrQTnpuWeUz)) {
            return -1;
        }
        return zzvVar.f44869zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final void m40996() {
        this.f44742fZsNJMlCixm = true;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final boolean mo29152AaYbLdHgwGPDjtfZ() {
        return this.f44738xb6ca75cb.mo40785zyhKq();
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷 */
    public final void mo29153sNJMlCixm() throws zzjk {
        try {
            this.f44738xb6ca75cb.mo40770lCixm();
            if (m41146bLdHgwGPDjt() != -9223372036854775807L) {
                this.f44744MlCixm = m41146bLdHgwGPDjt();
            }
        } catch (zzsd e) {
            throw m40103(e, e.f44504VOXoBRSAa, e.f44505EcrQTnpuWeUz, true != m41134xm() ? 5002 : 5003);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo40178jtfZsNJMlC() {
        boolean z = this.f44751hKqkFVOX;
        this.f44751hKqkFVOX = false;
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final zzmb mo40130qkFVOXoBRSAaY() {
        return this;
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final /* synthetic */ zzvf m40997Cixm() {
        return this.f44750bLdHgwGPDjt;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð */
    public final void mo29156DjtfZsNJ(zziv zzivVar) {
        zzv zzvVar;
        if (Build.VERSION.SDK_INT < 29 || (zzvVar = zzivVar.f43742EcrQTnpuWeUzy) == null || !Objects.equals(zzvVar.f44838EcrQTnpuWeU, "audio/opus") || !m41134xm()) {
            return;
        }
        ByteBuffer byteBuffer = zzivVar.f43747qkFVOXoBRSAaY;
        byteBuffer.getClass();
        zzv zzvVar2 = zzivVar.f43742EcrQTnpuWeUzy;
        zzvVar2.getClass();
        int i = zzvVar2.f44847eUzyhK;
        if (byteBuffer.remaining() == 8) {
            this.f44738xb6ca75cb.mo40768fZsNJMl(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final long mo40180oBRSAaY() {
        if (mo40121ixm() == 2) {
            m40991hKqkFVOXo();
        }
        return this.f44739xa7fb02d5;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final void mo29157VOXoBRSAaYb() {
        this.f44737GPDjtfZsNJ = true;
        this.f44753ixm = null;
        this.f44744MlCixm = -9223372036854775807L;
        this.f44748fZsNJMlCixm = false;
        try {
            this.f44738xb6ca75cb.mo40771XoBRSAaYbLdHgw();
            super.mo29157VOXoBRSAaYb();
        } catch (Throwable th) {
            super.mo29157VOXoBRSAaYb();
            throw th;
        } finally {
            this.f44745hKqkFVOXoB.m40735lCixm(this.f44966);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final zzjc mo29163fZsNJMl(zzvm zzvmVar, zzv zzvVar, zzv zzvVar2) {
        int i;
        int i2;
        zzjc zzjcVarM41102jtfZsNJMlC = zzvmVar.m41102jtfZsNJMlC(zzvVar, zzvVar2);
        int i3 = zzjcVarM41102jtfZsNJMlC.f43788oBRSAaY;
        if (m41124AaYbLdH(zzvVar2)) {
            i3 |= 32768;
        }
        if (m40995bLdHgwGPD(zzvmVar, zzvVar2) > this.f44741npuWeUzy) {
            i3 |= 64;
        }
        String str = zzvmVar.f44896zyhKqkFVOX;
        if (i3 != 0) {
            i2 = 0;
            i = i3;
        } else {
            i = 0;
            i2 = zzjcVarM41102jtfZsNJMlC.f43785RSAaYb;
        }
        return new zzjc(str, zzvVar, zzvVar2, i2, i);
    }

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public final /* synthetic */ void m40998qkFVOXoBRS(boolean z) {
        this.f44751hKqkFVOX = true;
    }

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public final /* synthetic */ void m40999gwGPDjtfZ(boolean z) {
        this.f44748fZsNJMlCixm = true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌 */
    public final zzvg mo29113lCixm(zzvm zzvmVar, zzv zzvVar, MediaCrypto mediaCrypto, float f) {
        boolean z;
        boolean z2;
        zzv zzvVar2;
        zzv[] zzvVarArrM40127ixm = m40127ixm();
        int length = zzvVarArrM40127ixm.length;
        int iM40995bLdHgwGPD = m40995bLdHgwGPD(zzvmVar, zzvVar);
        if (length != 1) {
            for (zzv zzvVar3 : zzvVarArrM40127ixm) {
                if (zzvmVar.m41102jtfZsNJMlC(zzvVar, zzvVar3).f43785RSAaYb != 0) {
                    iM40995bLdHgwGPD = Math.max(iM40995bLdHgwGPD, m40995bLdHgwGPD(zzvmVar, zzvVar3));
                }
            }
        }
        this.f44741npuWeUzy = iM40995bLdHgwGPD;
        String str = zzvmVar.f44896zyhKqkFVOX;
        int i = Build.VERSION.SDK_INT;
        if (i < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(Build.MANUFACTURER)) {
            String str2 = Build.DEVICE;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.f44746ZsNJMlCixm = z;
        if (str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder")) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f44752VOXoBRSAa = z2;
        String str3 = zzvmVar.f44894ixm;
        int i2 = this.f44741npuWeUzy;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        int i3 = zzvVar.f44841EcrQTnpuWeU;
        mediaFormat.setInteger(pMSxj.CTgZVwfvW, i3);
        int i4 = zzvVar.f44854Cixm;
        mediaFormat.setInteger("sample-rate", i4);
        zzej.m34813zyhKqkFVOX(mediaFormat, zzvVar.f44850DjtfZsNJMl);
        zzej.m34812EcrQTnpuWeUzy(mediaFormat, "max-input-size", i2);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            if (i == 23) {
                String str4 = Build.MODEL;
                if (!"ZTE B2017G".equals(str4) && !"AXON 7 mini".equals(str4)) {
                    mediaFormat.setFloat("operating-rate", f);
                }
            } else {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        String str5 = zzvVar.f44838EcrQTnpuWeU;
        if ("audio/ac4".equals(str5)) {
            Pair pairM34078oBRSAaY = zzdq.m34078oBRSAaY(zzvVar);
            if (pairM34078oBRSAaY != null) {
                zzej.m34812EcrQTnpuWeUzy(mediaFormat, "profile", ((Integer) pairM34078oBRSAaY.first).intValue());
                zzej.m34812EcrQTnpuWeUzy(mediaFormat, AppLovinEventTypes.USER_COMPLETED_LEVEL, ((Integer) pairM34078oBRSAaY.second).intValue());
            }
            if (i <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        if (i >= 24 && this.f44738xb6ca75cb.mo40782zyhKqkFVOX(zzfl.m35703zyhKqkFVOX(4, i3, i4)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f44747Cixm));
        }
        if (Objects.equals(str5, IlwauBJaofeFM.nDiVdLEzSaLDqT)) {
            zzqh zzqhVarMo40776RSAaYbLdHgwGP = this.f44738xb6ca75cb.mo40776RSAaYbLdHgwGP();
            if (zzqhVarMo40776RSAaYbLdHgwGP == null) {
                zzeg.m34738ixm("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                int iM40987zyhKqkFVOX = zztv.m40987zyhKqkFVOX(zzqhVarMo40776RSAaYbLdHgwGP);
                int iBitCount = Integer.bitCount(iM40987zyhKqkFVOX);
                mediaFormat.setInteger("channel-mask", iM40987zyhKqkFVOX);
                mediaFormat.setInteger("max-output-channel-count", iBitCount);
            }
        }
        m41154ixm(mediaFormat);
        if ("audio/raw".equals(zzvmVar.f44889EcrQTnpuWeUzy) && !"audio/raw".equals(str5)) {
            zzvVar2 = zzvVar;
        } else {
            zzvVar2 = null;
        }
        this.f44749oBRSAaYbLdHgwGPDj = zzvVar2;
        return zzvg.m41089zyhKqkFVOX(zzvmVar, mediaFormat, zzvVar, null, this.f44750bLdHgwGPDjt);
    }
}
