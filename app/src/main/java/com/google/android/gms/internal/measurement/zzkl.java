package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import com.dev47apps.obsdroidcam.AbstractC0342Vc;
import com.dev47apps.obsdroidcam.AbstractC0529db;
import com.dev47apps.obsdroidcam.AbstractC0539dl;
import com.dev47apps.obsdroidcam.InterfaceC0494cl;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzkl {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final AtomicInteger f46479lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static volatile zzkg f46480puWeUzyhK;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Object f46481qkFVOXoBRSAaY = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f46482EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public volatile int f46483RSAaYb = -1;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Object f46484ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzkf f46485zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public volatile boolean f46486jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public volatile Object f46487oBRSAaY;

    static {
        new AtomicReference();
        AbstractC0342Vc.m19219YbLdHgwGPDjtfZsN(new Object() { // from class: com.google.android.gms.internal.measurement.zzkj
        }, "BuildInfo must be non-null");
        f46479lCixm = new AtomicInteger();
    }

    public /* synthetic */ zzkl(zzkf zzkfVar, String str, Object obj, boolean z, byte[] bArr) {
        if (zzkfVar.f46473zyhKqkFVOX == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f46485zyhKqkFVOX = zzkfVar;
        this.f46482EcrQTnpuWeUzy = str;
        this.f46484ixm = obj;
        this.f46486jtfZsNJMlC = false;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m43212EcrQTnpuWeUzy(final Context context) {
        if (f46480puWeUzyhK != null || context == null) {
            return;
        }
        Object obj = f46481qkFVOXoBRSAaY;
        synchronized (obj) {
            try {
                if (f46480puWeUzyhK == null) {
                    synchronized (obj) {
                        try {
                            zzkg zzkgVar = f46480puWeUzyhK;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (zzkgVar == null || zzkgVar.mo43188zyhKqkFVOX() != context) {
                                if (zzkgVar != null) {
                                    zzjq.m43190RSAaYb();
                                    zzkn.m43215EcrQTnpuWeUzy();
                                    zzjx.m43198ixm();
                                }
                                f46480puWeUzyhK = new zzjn(context, AbstractC0539dl.m20068zyhKqkFVOX(new InterfaceC0494cl() { // from class: com.google.android.gms.internal.measurement.zzkk
                                    @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                                    public final /* synthetic */ Object get() {
                                        Object obj2 = zzkl.f46481qkFVOXoBRSAaY;
                                        return zzjy.m43202zyhKqkFVOX(context);
                                    }
                                }));
                                f46479lCixm.incrementAndGet();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static void m43213ixm() {
        f46479lCixm.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a A[PHI: r2
  0x004a: PHI (r2v1 com.dev47apps.obsdroidcam.db) = (r2v0 com.dev47apps.obsdroidcam.db), (r2v0 com.dev47apps.obsdroidcam.db), (r2v7 com.dev47apps.obsdroidcam.db) binds: [B:8:0x0016, B:10:0x001c, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object m43214RSAaYb() {
        String strM43197zyhKqkFVOX;
        zzju zzjuVarM43216zyhKqkFVOX;
        String strM43200EcrQTnpuWeUzy;
        Object objMo43193sNJMlCixm;
        int i = f46479lCixm.get();
        if (this.f46483RSAaYb < i) {
            synchronized (this) {
                try {
                    if (this.f46483RSAaYb < i) {
                        zzkg zzkgVar = f46480puWeUzyhK;
                        AbstractC0529db abstractC0529dbM20000zyhKqkFVOX = AbstractC0529db.m20000zyhKqkFVOX();
                        Object objMo43205zyhKqkFVOX = null;
                        if (zzkgVar == null || zzkgVar.mo43187EcrQTnpuWeUzy() == null) {
                            strM43197zyhKqkFVOX = null;
                        } else {
                            abstractC0529dbM20000zyhKqkFVOX = (AbstractC0529db) ((InterfaceC0494cl) AbstractC0342Vc.m19211fZsNJMl(zzkgVar.mo43187EcrQTnpuWeUzy())).get();
                            if (abstractC0529dbM20000zyhKqkFVOX.mo20002ixm()) {
                                zzjs zzjsVar = (zzjs) abstractC0529dbM20000zyhKqkFVOX.mo20001EcrQTnpuWeUzy();
                                zzkf zzkfVar = this.f46485zyhKqkFVOX;
                                strM43197zyhKqkFVOX = zzjsVar.m43197zyhKqkFVOX(zzkfVar.f46473zyhKqkFVOX, null, zzkfVar.f46472ixm, this.f46482EcrQTnpuWeUzy);
                            } else {
                                strM43197zyhKqkFVOX = null;
                            }
                        }
                        AbstractC0342Vc.m19212EcrQTnpuWeU(zzkgVar != null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        zzkf zzkfVar2 = this.f46485zyhKqkFVOX;
                        Uri uri = zzkfVar2.f46473zyhKqkFVOX;
                        if (uri != null) {
                            zzjuVarM43216zyhKqkFVOX = zzjz.m43203zyhKqkFVOX(zzkgVar.mo43188zyhKqkFVOX(), uri) ? zzjq.m43191zyhKqkFVOX(zzkgVar.mo43188zyhKqkFVOX().getContentResolver(), uri, new Runnable() { // from class: com.google.android.gms.internal.measurement.zzki
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    zzkl.m43213ixm();
                                }
                            }) : null;
                        } else {
                            zzjuVarM43216zyhKqkFVOX = zzkn.m43216zyhKqkFVOX(zzkgVar.mo43188zyhKqkFVOX(), (String) AbstractC0342Vc.m19211fZsNJMl(null), new Runnable() { // from class: com.google.android.gms.internal.measurement.zzkh
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    zzkl.m43213ixm();
                                }
                            });
                        }
                        Object objMo43205zyhKqkFVOX2 = (zzjuVarM43216zyhKqkFVOX == null || (objMo43193sNJMlCixm = zzjuVarM43216zyhKqkFVOX.mo43193sNJMlCixm(this.f46482EcrQTnpuWeUzy)) == null) ? null : mo43205zyhKqkFVOX(objMo43193sNJMlCixm);
                        if (objMo43205zyhKqkFVOX2 == null) {
                            if (!zzkfVar2.f46471RSAaYb && (strM43200EcrQTnpuWeUzy = zzjx.m43199zyhKqkFVOX(zzkgVar.mo43188zyhKqkFVOX()).mo43193sNJMlCixm(this.f46482EcrQTnpuWeUzy)) != null) {
                                objMo43205zyhKqkFVOX = mo43205zyhKqkFVOX(strM43200EcrQTnpuWeUzy);
                            }
                            objMo43205zyhKqkFVOX2 = objMo43205zyhKqkFVOX == null ? this.f46484ixm : objMo43205zyhKqkFVOX;
                        }
                        if (abstractC0529dbM20000zyhKqkFVOX.mo20002ixm()) {
                            objMo43205zyhKqkFVOX2 = strM43197zyhKqkFVOX == null ? this.f46484ixm : mo43205zyhKqkFVOX(strM43197zyhKqkFVOX);
                        }
                        this.f46487oBRSAaY = objMo43205zyhKqkFVOX2;
                        this.f46483RSAaYb = i;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f46487oBRSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public abstract Object mo43205zyhKqkFVOX(Object obj);
}
