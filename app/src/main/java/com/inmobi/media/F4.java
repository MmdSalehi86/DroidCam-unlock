package com.inmobi.media;

import com.dev47apps.obsdroidcam.AaYbLdHgwGP;
import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1295uf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0100;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.C0333Ua;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.C1250tf;
import com.dev47apps.obsdroidcam.C1527zm;
import com.dev47apps.obsdroidcam.C2102zyhKqkFVOXoB;
import com.dev47apps.obsdroidcam.EnumC0350Wd;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsN;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class F4 {
    public final com.dev47apps.obsdroidcam.I[] a;
    public final C0333Ua b;
    public final long c;

    public F4(com.dev47apps.obsdroidcam.I[] iArr, com.dev47apps.obsdroidcam.I[] iArr2, HgwGPDjtfZsN hgwGPDjtfZsN, Ok ok) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(hgwGPDjtfZsN, "dispatcher");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ok, "timeoutConfig");
        this.a = iArr2;
        this.c = ok.c;
        C0333Ua.zyhKqkFVOX zyhkqkfvox = new C0333Ua.zyhKqkFVOX();
        if (iArr != null) {
            for (com.dev47apps.obsdroidcam.I i : iArr) {
                zyhkqkfvox.m19022zyhKqkFVOX(i);
            }
        }
        com.dev47apps.obsdroidcam.I[] iArr3 = this.a;
        if (iArr3 != null) {
            for (com.dev47apps.obsdroidcam.I i2 : iArr3) {
                zyhkqkfvox.m18988EcrQTnpuWeUzy(i2);
            }
        }
        zyhkqkfvox.m19022zyhKqkFVOX(new Ui());
        zyhkqkfvox.m18988EcrQTnpuWeUzy(new C2879kc());
        zyhkqkfvox.m19020YbLdHgw(AbstractC2104HgwGPDjtfZsNJMl.m24805RSAaYbLdHgwGP(EnumC0350Wd.HTTP_2, EnumC0350Wd.HTTP_1_1));
        zyhkqkfvox.m19034VOXoBRSAaYb(false);
        zyhkqkfvox.m19028jtfZsNJMlC(hgwGPDjtfZsN);
        long j = ok.a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        zyhkqkfvox.m19033oBRSAaY(j, timeUnit);
        zyhkqkfvox.m18993xb13f1487(ok.b, timeUnit);
        C0333Ua c0333UaM19017ixm = zyhkqkfvox.m19017ixm();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(c0333UaM19017ixm, "build(...)");
        this.b = c0333UaM19017ixm;
    }

    public static C0239Ib a(AbstractC2624af abstractC2624af) {
        AbstractC1295uf c4;
        Set setKeySet;
        C2102zyhKqkFVOXoB c2102zyhKqkFVOXoBM24727DjtfZs = C2102zyhKqkFVOXoB.m24727DjtfZs(abstractC2624af.c());
        if (c2102zyhKqkFVOXoBM24727DjtfZs == null) {
            abstractC2624af.c();
            return new C0239Ib(null, new C2847j6(abstractC2624af.c(), EnumC2822i6.s));
        }
        C1250tf.zyhKqkFVOX zyhkqkfvoxM21474ixm = new C1250tf.zyhKqkFVOX().m21474ixm(c2102zyhKqkFVOXoBM24727DjtfZs);
        Map mapA = abstractC2624af.a();
        if (mapA != null) {
            for (Map.Entry entry : mapA.entrySet()) {
                zyhkqkfvoxM21474ixm.m21477zyhKqkFVOX((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Map mapA2 = abstractC2624af.a();
        if (mapA2 != null && (setKeySet = mapA2.keySet()) != null && !setKeySet.isEmpty()) {
            Iterator it = setKeySet.iterator();
            do {
                if (!it.hasNext()) {
                    zyhkqkfvoxM21474ixm.m21477zyhKqkFVOX("User-Agent", AbstractC2757fj.c());
                    break;
                }
            } while (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((String) it.next(), "User-Agent"));
        } else {
            zyhkqkfvoxM21474ixm.m21477zyhKqkFVOX("User-Agent", AbstractC2757fj.c());
            break;
        }
        Vi viB = abstractC2624af.b();
        if (viB != null) {
            zyhkqkfvoxM21474ixm.m21471DjtfZsNJMl(viB);
        }
        if (abstractC2624af instanceof Xe) {
            zyhkqkfvoxM21474ixm.m21466RSAaYb();
        } else if (abstractC2624af instanceof Ze) {
            try {
                Pi pi = ((Ze) abstractC2624af).d;
                if (pi == null) {
                    c4 = AbstractC1295uf.create((com.dev47apps.obsdroidcam.X7) null, new byte[0]);
                    com.dev47apps.obsdroidcam.N.m18273ixm(c4);
                } else {
                    c4 = new C4(pi);
                }
                zyhkqkfvoxM21474ixm.m21478YbLdHgwGPDjtfZsN(c4);
            } catch (FileNotFoundException e) {
                e.getStackTrace();
                return new C0239Ib(zyhkqkfvoxM21474ixm.m21464EcrQTnpuWeUzy(), new C2847j6(((Ze) abstractC2624af).a, EnumC2822i6.m));
            } catch (IOException e2) {
                e2.getStackTrace();
                return new C0239Ib(zyhkqkfvoxM21474ixm.m21464EcrQTnpuWeUzy(), new C2847j6(((Ze) abstractC2624af).a, EnumC2822i6.e));
            } catch (Exception e3) {
                e3.getStackTrace();
                return new C0239Ib(zyhkqkfvoxM21474ixm.m21464EcrQTnpuWeUzy(), new C2847j6(((Ze) abstractC2624af).a, EnumC2822i6.d));
            }
        } else {
            if (!(abstractC2624af instanceof Ye)) {
                throw new C0572ea();
            }
            zyhkqkfvoxM21474ixm.m21481qkFVOXoBRSAaY();
        }
        return new C0239Ib(zyhkqkfvoxM21474ixm.m21464EcrQTnpuWeUzy(), null);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x016b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0183  */
    /* JADX WARN: Code duplicated, block: B:128:0x019b  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(C0333Ua c0333Ua, C1250tf c1250tf, String str, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        D4 d4;
        String str2;
        String str3;
        C0100 byteString;
        Object c2676cf;
        com.dev47apps.obsdroidcam.X7 x7ContentType;
        AaYbLdHgwGP aaYbLdHgwGPSource;
        if (abstractC1771ixm instanceof D4) {
            d4 = (D4) abstractC1771ixm;
            int i = d4.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                d4.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                d4 = new D4(this, abstractC1771ixm);
            }
        } else {
            d4 = new D4(this, abstractC1771ixm);
        }
        Object objM17260ixm = d4.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = d4.d;
        C0187Bf c0187Bf = null;
        string = null;
        String string = null;
        c0187Bf = null;
        c0187Bf = null;
        c0187Bf = null;
        c0187Bf = null;
        c0187Bf = null;
        c0187Bf = null;
        C0187Bf c0187Bf2 = null;
        C0187Bf c0187Bf3 = null;
        C0187Bf c0187Bf4 = null;
        C0187Bf c0187Bf5 = null;
        C0187Bf c0187Bf6 = null;
        C0187Bf c0187Bf7 = null;
        try {
            try {
                if (i2 == 0) {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM17260ixm);
                    try {
                        long millis = TimeUnit.SECONDS.toMillis(this.c);
                        E4 e4 = new E4(c0333Ua, c1250tf, null);
                        str2 = str;
                        try {
                            d4.a = str2;
                            d4.d = 1;
                            objM17260ixm = com.dev47apps.obsdroidcam.Dm.m17260ixm(millis, e4, d4);
                            if (objM17260ixm == objM18390jtfZsNJMlC) {
                                return objM18390jtfZsNJMlC;
                            }
                            str3 = str2;
                        } catch (C1527zm e) {
                            e = e;
                            str3 = str2;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                            C2847j6 c2847j6 = new C2847j6(str3, EnumC2822i6.r);
                            if (c0187Bf2 != null) {
                                c0187Bf2.close();
                            }
                            return c2847j6;
                        } catch (MalformedURLException e2) {
                            e = e2;
                            str3 = str2;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                            C2847j6 c2847j7 = new C2847j6(str3, EnumC2822i6.p);
                            if (c0187Bf3 != null) {
                                c0187Bf3.close();
                            }
                            return c2847j7;
                        } catch (SocketTimeoutException e3) {
                            e = e3;
                            str3 = str2;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                            C2847j6 c2847j8 = new C2847j6(str3, EnumC2822i6.t);
                            if (c0187Bf4 != null) {
                                c0187Bf4.close();
                            }
                            return c2847j8;
                        } catch (IOException e5) {
                            e = e5;
                            str3 = str2;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                            C2847j6 c2847j9 = new C2847j6(str3, EnumC2822i6.e);
                            if (c0187Bf5 != null) {
                                c0187Bf5.close();
                            }
                            return c2847j9;
                        } catch (NoSuchElementException e6) {
                            e = e6;
                            str3 = str2;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                            C2847j6 c2847j10 = new C2847j6(str3, EnumC2822i6.q);
                            if (c0187Bf6 != null) {
                                c0187Bf6.close();
                            }
                            return c2847j10;
                        } catch (Exception e7) {
                            e = e7;
                            str3 = str2;
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                            C2847j6 c2847j11 = new C2847j6(str3, EnumC2822i6.d);
                            if (c0187Bf7 != null) {
                                c0187Bf7.close();
                            }
                            return c2847j11;
                        }
                    } catch (C1527zm e8) {
                        e = e8;
                        str2 = str;
                    } catch (MalformedURLException e9) {
                        e = e9;
                        str2 = str;
                    } catch (SocketTimeoutException e10) {
                        e = e10;
                        str2 = str;
                    } catch (IOException e11) {
                        e = e11;
                        str2 = str;
                    } catch (NoSuchElementException e12) {
                        e = e12;
                        str2 = str;
                    } catch (Exception e13) {
                        e = e13;
                        str2 = str;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = d4.a;
                    try {
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM17260ixm);
                    } catch (C1527zm e14) {
                        e = e14;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                        C2847j6 c2847j12 = new C2847j6(str3, EnumC2822i6.r);
                        if (c0187Bf2 != null) {
                            c0187Bf2.close();
                        }
                        return c2847j12;
                    } catch (MalformedURLException e15) {
                        e = e15;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                        C2847j6 c2847j13 = new C2847j6(str3, EnumC2822i6.p);
                        if (c0187Bf3 != null) {
                            c0187Bf3.close();
                        }
                        return c2847j13;
                    } catch (SocketTimeoutException e16) {
                        e = e16;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                        C2847j6 c2847j14 = new C2847j6(str3, EnumC2822i6.t);
                        if (c0187Bf4 != null) {
                            c0187Bf4.close();
                        }
                        return c2847j14;
                    } catch (IOException e17) {
                        e = e17;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                        C2847j6 c2847j15 = new C2847j6(str3, EnumC2822i6.e);
                        if (c0187Bf5 != null) {
                            c0187Bf5.close();
                        }
                        return c2847j15;
                    } catch (NoSuchElementException e18) {
                        e = e18;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                        C2847j6 c2847j16 = new C2847j6(str3, EnumC2822i6.q);
                        if (c0187Bf6 != null) {
                            c0187Bf6.close();
                        }
                        return c2847j16;
                    } catch (Exception e19) {
                        e = e19;
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                        C2847j6 c2847j17 = new C2847j6(str3, EnumC2822i6.d);
                        if (c0187Bf7 != null) {
                            c0187Bf7.close();
                        }
                        return c2847j17;
                    }
                }
                C0187Bf c0187Bf8 = (C0187Bf) objM17260ixm;
                try {
                    int iM17015lCixm = c0187Bf8.m17015lCixm();
                    AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187Bf8.m17025zyhKqkFVOX();
                    if (abstractC0195CfM17025zyhKqkFVOX == null || (aaYbLdHgwGPSource = abstractC0195CfM17025zyhKqkFVOX.source()) == null || (byteString = aaYbLdHgwGPSource.readByteString()) == null) {
                        byteString = C0100.f23352LdHgwGPDjtfZsNJM;
                    }
                    Map mapM25482qkFVOXoBRSAaY = c0187Bf8.m17018ZsNJMlCixm().m25482qkFVOXoBRSAaY();
                    AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX2 = c0187Bf8.m17025zyhKqkFVOX();
                    long jContentLength = abstractC0195CfM17025zyhKqkFVOX2 != null ? abstractC0195CfM17025zyhKqkFVOX2.contentLength() : 0L;
                    AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX3 = c0187Bf8.m17025zyhKqkFVOX();
                    if (abstractC0195CfM17025zyhKqkFVOX3 != null && (x7ContentType = abstractC0195CfM17025zyhKqkFVOX3.contentType()) != null) {
                        string = x7ContentType.toString();
                    }
                    long jM17017LdHgwGPDjtfZ = c0187Bf8.m17017LdHgwGPDjtfZ() - c0187Bf8.m17010vIEcrQTnpuWeU();
                    long j = 0;
                    if (jM17017LdHgwGPDjtfZ >= 0) {
                        j = jM17017LdHgwGPDjtfZ;
                    }
                    com.dev47apps.obsdroidcam.N.m18273ixm(mapM25482qkFVOXoBRSAaY);
                    We we = new We(j, mapM25482qkFVOXoBRSAaY, (int) jContentLength, string);
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c0187Bf8, "<this>");
                    int iM17015lCixm2 = c0187Bf8.m17015lCixm();
                    if (400 <= iM17015lCixm2 && iM17015lCixm2 < 600) {
                        EnumC2822i6.b.getClass();
                        c2676cf = new C2847j6(str3, C2770g6.a(iM17015lCixm));
                    } else {
                        c2676cf = new C2676cf(str3, iM17015lCixm, byteString, we);
                    }
                    c0187Bf8.close();
                    return c2676cf;
                } catch (C1527zm e20) {
                    e = e20;
                    c0187Bf2 = c0187Bf8;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                    C2847j6 c2847j18 = new C2847j6(str3, EnumC2822i6.r);
                    if (c0187Bf2 != null) {
                        c0187Bf2.close();
                    }
                    return c2847j18;
                } catch (MalformedURLException e21) {
                    e = e21;
                    c0187Bf3 = c0187Bf8;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                    C2847j6 c2847j19 = new C2847j6(str3, EnumC2822i6.p);
                    if (c0187Bf3 != null) {
                        c0187Bf3.close();
                    }
                    return c2847j19;
                } catch (SocketTimeoutException e22) {
                    e = e22;
                    c0187Bf4 = c0187Bf8;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                    C2847j6 c2847j110 = new C2847j6(str3, EnumC2822i6.t);
                    if (c0187Bf4 != null) {
                        c0187Bf4.close();
                    }
                    return c2847j110;
                } catch (IOException e23) {
                    e = e23;
                    c0187Bf5 = c0187Bf8;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                    C2847j6 c2847j111 = new C2847j6(str3, EnumC2822i6.e);
                    if (c0187Bf5 != null) {
                        c0187Bf5.close();
                    }
                    return c2847j111;
                } catch (NoSuchElementException e24) {
                    e = e24;
                    c0187Bf6 = c0187Bf8;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                    C2847j6 c2847j112 = new C2847j6(str3, EnumC2822i6.q);
                    if (c0187Bf6 != null) {
                        c0187Bf6.close();
                    }
                    return c2847j112;
                } catch (CancellationException e25) {
                    e = e25;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                    throw e;
                } catch (Exception e26) {
                    e = e26;
                    c0187Bf7 = c0187Bf8;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Arrays.toString(e.getStackTrace()), "toString(...)");
                    C2847j6 c2847j113 = new C2847j6(str3, EnumC2822i6.d);
                    if (c0187Bf7 != null) {
                        c0187Bf7.close();
                    }
                    return c2847j113;
                } catch (Throwable th) {
                    th = th;
                    c0187Bf = c0187Bf8;
                    if (c0187Bf != null) {
                        c0187Bf.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (CancellationException e27) {
            e = e27;
        }
    }

    public final Object a(AbstractC2624af abstractC2624af, AbstractC1771ixm abstractC1771ixm) {
        C0333Ua c0333Ua = this.b;
        C0239Ib c0239IbA = a(abstractC2624af);
        C1250tf c1250tf = (C1250tf) c0239IbA.m17687zyhKqkFVOX();
        C2847j6 c2847j6 = (C2847j6) c0239IbA.m17684EcrQTnpuWeUzy();
        if (c2847j6 != null || c1250tf == null) {
            return c2847j6 != null ? c2847j6 : new C2847j6(abstractC2624af.c(), EnumC2822i6.d);
        }
        return a(c0333Ua, c1250tf, abstractC2624af.c(), abstractC1771ixm);
    }
}
