package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.core.os.UserManagerCompat;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㤨êᵵãᦨæṘY㛙ÐᡝbᕌÓቒL㱇dἣHᵉìᰠgὍwᣬáჇG㼗PᘁDㄫjᯤÇမtᾭâ㿦Û, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2292YbLdHgwGPDjt implements InterfaceC1607RSAaYbLdHgwGPD, dHgwGPDjtfZsN {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f23037EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Set f23038RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC0364Yd f23039ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC0364Yd f23040zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Executor f23041oBRSAaY;

    public C2292YbLdHgwGPDjt(final Context context, final String str, Set set, InterfaceC0364Yd interfaceC0364Yd, Executor executor) {
        this(new InterfaceC0364Yd() { // from class: com.dev47apps.obsdroidcam.ᏻîᶤQᯈøℯTↄn㳄ÌᕟpᒸuᜨW㮛õᢁe㤾UⵏÈ㐛ÉᖅÚ㷴z㬨ûᙛy㱕ÅᅜÃ㧡Ä㙁ï㽹Ý㼇h㝏ô㦗K㬂ÏᜋÂ㯁q㪧ÍᎠk㰙FⱕV
            @Override // com.dev47apps.obsdroidcam.InterfaceC0364Yd
            public final Object get() {
                return C2292YbLdHgwGPDjt.m25464ixm(context, str);
            }
        }, set, executor, interfaceC0364Yd, context);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static /* synthetic */ String m25462EcrQTnpuWeUzy(C2292YbLdHgwGPDjt c2292YbLdHgwGPDjt) {
        String string;
        synchronized (c2292YbLdHgwGPDjt) {
            try {
                C2059sNJMlCixm c2059sNJMlCixm = (C2059sNJMlCixm) c2292YbLdHgwGPDjt.f23040zyhKqkFVOX.get();
                List listM24651ixm = c2059sNJMlCixm.m24651ixm();
                c2059sNJMlCixm.m24648EcrQTnpuWeUzy();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < listM24651ixm.size(); i++) {
                    AbstractC1820vIEcrQ abstractC1820vIEcrQ = (AbstractC1820vIEcrQ) listM24651ixm.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(xBrkh.MYwKlfEWNc, abstractC1820vIEcrQ.mo22808ixm());
                    jSONObject.put("dates", new JSONArray((Collection) abstractC1820vIEcrQ.mo22807EcrQTnpuWeUzy()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ C2292YbLdHgwGPDjt m25463RSAaYb(C0711he c0711he, InterfaceC1807xm interfaceC1807xm) {
        return new C2292YbLdHgwGPDjt((Context) interfaceC1807xm.mo17245zyhKqkFVOX(Context.class), ((sNJMlCixm) interfaceC1807xm.mo17245zyhKqkFVOX(sNJMlCixm.class)).m22358zyhKq(), interfaceC1807xm.mo17247qkFVOXoBRSAaY(VOXoB.class), interfaceC1807xm.mo17243RSAaYb(InterfaceC1035op.class), (Executor) interfaceC1807xm.mo17246jtfZsNJMlC(c0711he));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static /* synthetic */ C2059sNJMlCixm m25464ixm(Context context, String str) {
        return new C2059sNJMlCixm(context, str);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static C2379GPDjtfZsNJMlC m25465jtfZsNJMlC() {
        final C0711he c0711heM20424zyhKqkFVOX = C0711he.m20424zyhKqkFVOX(InterfaceC1718gwGPDjtf.class, Executor.class);
        return C2379GPDjtfZsNJMlC.m25679jtfZsNJMlC(C2292YbLdHgwGPDjt.class, InterfaceC1607RSAaYbLdHgwGPD.class, dHgwGPDjtfZsN.class).m25692EcrQTnpuWeUzy(C2235KqkFVOXoB.m25367lCixm(Context.class)).m25692EcrQTnpuWeUzy(C2235KqkFVOXoB.m25367lCixm(sNJMlCixm.class)).m25692EcrQTnpuWeUzy(C2235KqkFVOXoB.m25370YbLdHgwGPDjtfZsN(VOXoB.class)).m25692EcrQTnpuWeUzy(C2235KqkFVOXoB.m25366fZsNJMl(InterfaceC1035op.class)).m25692EcrQTnpuWeUzy(C2235KqkFVOXoB.m25368puWeUzyhK(c0711heM20424zyhKqkFVOX)).m25698oBRSAaY(new InterfaceC2328lCixm() { // from class: com.dev47apps.obsdroidcam.ᨕÇ㮬tᔛâ㲢ÛኇfḘÁ㔬à㲺ZᎤèᐈÙᐌs㯪N
            @Override // com.dev47apps.obsdroidcam.InterfaceC2328lCixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final Object mo17600zyhKqkFVOX(InterfaceC1807xm interfaceC1807xm) {
                return C2292YbLdHgwGPDjt.m25463RSAaYb(c0711heM20424zyhKqkFVOX, interfaceC1807xm);
            }
        }).m25694ixm();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ Void m25466oBRSAaY(C2292YbLdHgwGPDjt c2292YbLdHgwGPDjt) {
        synchronized (c2292YbLdHgwGPDjt) {
            ((C2059sNJMlCixm) c2292YbLdHgwGPDjt.f23040zyhKqkFVOX.get()).m24655qkFVOXoBRSAaY(System.currentTimeMillis(), ((InterfaceC1035op) c2292YbLdHgwGPDjt.f23039ixm.get()).mo21107zyhKqkFVOX());
        }
        return null;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1607RSAaYbLdHgwGPD
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public Task mo22675zyhKqkFVOX() {
        return !UserManagerCompat.m4595zyhKqkFVOX(this.f23037EcrQTnpuWeUzy) ? Tasks.forResult("") : Tasks.call(this.f23041oBRSAaY, new Callable() { // from class: com.dev47apps.obsdroidcam.ⳈÅ㪠Ã㪲Ä㯬ïᖄÝ㰽h㥢ô㫭K㡾Ï㩟ÂⰥqὬÍ㰆kᰝFᄨV㝀ç㘽OᏁÕ㹼Ø㒯X㓯Þᙴö
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2292YbLdHgwGPDjt.m25462EcrQTnpuWeUzy(this.f22113zyhKqkFVOX);
            }
        });
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Task m25467qkFVOXoBRSAaY() {
        if (this.f23038RSAaYb.size() <= 0) {
            return Tasks.forResult(null);
        }
        return !UserManagerCompat.m4595zyhKqkFVOX(this.f23037EcrQTnpuWeUzy) ? Tasks.forResult(null) : Tasks.call(this.f23041oBRSAaY, new Callable() { // from class: com.dev47apps.obsdroidcam.㬪m㙶Ëₛë㾬㣴㠴ἺṾቡ㤋㹧ⱂᠹᙂℭỎ㗇ᮏ㱔㞝㤛ᄇẉⰓᙳᱯヾ㚱
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2292YbLdHgwGPDjt.m25466oBRSAaY(this.f23256zyhKqkFVOX);
            }
        });
    }

    public C2292YbLdHgwGPDjt(InterfaceC0364Yd interfaceC0364Yd, Set set, Executor executor, InterfaceC0364Yd interfaceC0364Yd2, Context context) {
        this.f23040zyhKqkFVOX = interfaceC0364Yd;
        this.f23038RSAaYb = set;
        this.f23041oBRSAaY = executor;
        this.f23039ixm = interfaceC0364Yd2;
        this.f23037EcrQTnpuWeUzy = context;
    }
}
