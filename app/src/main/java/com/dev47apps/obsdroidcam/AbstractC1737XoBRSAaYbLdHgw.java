package com.dev47apps.obsdroidcam;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1737XoBRSAaYbLdHgw implements InterfaceC0830k8 {
    public int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static abstract class zyhKqkFVOX implements InterfaceC0830k8.zyhKqkFVOX {
        @Deprecated
        public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
            addAll((Iterable) iterable, (List) collection);
        }

        public static Eo newUninitializedMessageException(InterfaceC0830k8 interfaceC0830k8) {
            return new Eo(interfaceC0830k8);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m23265zyhKqkFVOX(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        public abstract zyhKqkFVOX internalMergeFrom(AbstractC1737XoBRSAaYbLdHgw abstractC1737XoBRSAaYbLdHgw);

        public boolean mergeDelimitedFrom(InputStream inputStream, C1927fZsNJM c1927fZsNJM) throws IOException {
            int i = inputStream.read();
            if (i == -1) {
                return false;
            }
            mergeFrom((InputStream) new C0069zyhKqkFVOX(inputStream, QTnpuWeUzyhKqkFV.m22377hKqkFVOX(i, inputStream)), c1927fZsNJM);
            return true;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC0830k8.zyhKqkFVOX
        public abstract zyhKqkFVOX mergeFrom(QTnpuWeUzyhKqkFV qTnpuWeUzyhKqkFV, C1927fZsNJM c1927fZsNJM);

        public abstract zyhKqkFVOX mergeFrom(byte[] bArr, int i, int i2);

        public abstract zyhKqkFVOX mergeFrom(byte[] bArr, int i, int i2, C1927fZsNJM c1927fZsNJM);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String m23266EcrQTnpuWeUzy(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
            J.m17741zyhKqkFVOX(iterable);
            if (!(iterable instanceof InterfaceC1499z2)) {
                if (iterable instanceof InterfaceC0755id) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    m23265zyhKqkFVOX(iterable, list);
                    return;
                }
            }
            List listMo18578RSAaY = ((InterfaceC1499z2) iterable).mo18578RSAaY();
            InterfaceC1499z2 interfaceC1499z2 = (InterfaceC1499z2) list;
            int size = list.size();
            for (Object obj : listMo18578RSAaY) {
                if (obj == null) {
                    String str = "Element at index " + (interfaceC1499z2.size() - size) + " is null.";
                    for (int size2 = interfaceC1499z2.size() - 1; size2 >= size; size2--) {
                        interfaceC1499z2.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof EcrQTnpuWeUzyhK) {
                    interfaceC1499z2.mo18579YbLdHgwGPDjtfZsN((EcrQTnpuWeUzyhK) obj);
                } else {
                    interfaceC1499z2.add((String) obj);
                }
            }
        }

        /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name and collision with other inner class name */
        public static final class C0069zyhKqkFVOX extends FilterInputStream {

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public int f21355hKqkFVOX;

            public C0069zyhKqkFVOX(InputStream inputStream, int i) {
                super(inputStream);
                this.f21355hKqkFVOX = i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f21355hKqkFVOX);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f21355hKqkFVOX <= 0) {
                    return -1;
                }
                int i = super.read();
                if (i >= 0) {
                    this.f21355hKqkFVOX--;
                }
                return i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) {
                int iSkip = (int) super.skip(Math.min(j, this.f21355hKqkFVOX));
                if (iSkip >= 0) {
                    this.f21355hKqkFVOX -= iSkip;
                }
                return iSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                int i3 = this.f21355hKqkFVOX;
                if (i3 <= 0) {
                    return -1;
                }
                int i4 = super.read(bArr, i, Math.min(i2, i3));
                if (i4 >= 0) {
                    this.f21355hKqkFVOX -= i4;
                }
                return i4;
            }
        }

        public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
            return mergeDelimitedFrom(inputStream, C1927fZsNJM.m24177EcrQTnpuWeUzy());
        }

        public zyhKqkFVOX mergeFrom(QTnpuWeUzyhKqkFV qTnpuWeUzyhKqkFV) throws IOException {
            return mergeFrom(qTnpuWeUzyhKqkFV, C1927fZsNJM.m24177EcrQTnpuWeUzy());
        }

        public zyhKqkFVOX mergeFrom(EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) throws T {
            try {
                QTnpuWeUzyhKqkFV qTnpuWeUzyhKqkFVMo21567lCixm = ecrQTnpuWeUzyhK.mo21567lCixm();
                mergeFrom(qTnpuWeUzyhKqkFVMo21567lCixm);
                qTnpuWeUzyhKqkFVMo21567lCixm.mo22394zyhKqkFVOX(0);
                return this;
            } catch (T e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(m23266EcrQTnpuWeUzy("ByteString"), e2);
            }
        }

        public zyhKqkFVOX mergeFrom(EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK, C1927fZsNJM c1927fZsNJM) throws T {
            try {
                QTnpuWeUzyhKqkFV qTnpuWeUzyhKqkFVMo21567lCixm = ecrQTnpuWeUzyhK.mo21567lCixm();
                mergeFrom(qTnpuWeUzyhKqkFVMo21567lCixm, c1927fZsNJM);
                qTnpuWeUzyhKqkFVMo21567lCixm.mo22394zyhKqkFVOX(0);
                return this;
            } catch (T e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(m23266EcrQTnpuWeUzy("ByteString"), e2);
            }
        }

        public zyhKqkFVOX mergeFrom(byte[] bArr) throws T {
            return mergeFrom(bArr, 0, bArr.length);
        }

        public zyhKqkFVOX mergeFrom(byte[] bArr, C1927fZsNJM c1927fZsNJM) throws T {
            return mergeFrom(bArr, 0, bArr.length, c1927fZsNJM);
        }

        public zyhKqkFVOX mergeFrom(InputStream inputStream) throws IOException {
            QTnpuWeUzyhKqkFV qTnpuWeUzyhKqkFVM22376qkFVOXoBRSAaY = QTnpuWeUzyhKqkFV.m22376qkFVOXoBRSAaY(inputStream);
            mergeFrom(qTnpuWeUzyhKqkFVM22376qkFVOXoBRSAaY);
            qTnpuWeUzyhKqkFVM22376qkFVOXoBRSAaY.mo22394zyhKqkFVOX(0);
            return this;
        }

        public zyhKqkFVOX mergeFrom(InputStream inputStream, C1927fZsNJM c1927fZsNJM) throws IOException {
            QTnpuWeUzyhKqkFV qTnpuWeUzyhKqkFVM22376qkFVOXoBRSAaY = QTnpuWeUzyhKqkFV.m22376qkFVOXoBRSAaY(inputStream);
            mergeFrom(qTnpuWeUzyhKqkFVM22376qkFVOXoBRSAaY, c1927fZsNJM);
            qTnpuWeUzyhKqkFVM22376qkFVOXoBRSAaY.mo22394zyhKqkFVOX(0);
            return this;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC0830k8.zyhKqkFVOX
        public zyhKqkFVOX mergeFrom(InterfaceC0830k8 interfaceC0830k8) {
            if (getDefaultInstanceForType().getClass().isInstance(interfaceC0830k8)) {
                return internalMergeFrom((AbstractC1737XoBRSAaYbLdHgw) interfaceC0830k8);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        zyhKqkFVOX.addAll((Iterable) iterable, (List) collection);
    }

    public static void checkByteStringIsUtf8(EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) throws IllegalArgumentException {
        if (!ecrQTnpuWeUzyhK.mo21572OXoBRSAaYbL()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    public abstract int getSerializedSize(InterfaceC0346Vg interfaceC0346Vg);

    public Eo newUninitializedMessageException() {
        return new Eo(this);
    }

    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            AbstractC1792zyhKqkFVOX abstractC1792zyhKqkFVOXM23516tfZsNJMlCixm = AbstractC1792zyhKqkFVOX.m23516tfZsNJMlCixm(bArr);
            writeTo(abstractC1792zyhKqkFVOXM23516tfZsNJMlCixm);
            abstractC1792zyhKqkFVOXM23516tfZsNJMlCixm.m23525RSAaYb();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(m23264zyhKqkFVOX("byte array"), e);
        }
    }

    public EcrQTnpuWeUzyhK toByteString() {
        try {
            EcrQTnpuWeUzyhK.puWeUzyhK puweuzyhkM23744ixm = EcrQTnpuWeUzyhK.m23744ixm(getSerializedSize());
            writeTo(puweuzyhkM23744ixm.m23759EcrQTnpuWeUzy());
            return puweuzyhkM23744ixm.m23760zyhKqkFVOX();
        } catch (IOException e) {
            throw new RuntimeException(m23264zyhKqkFVOX("ByteString"), e);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        AbstractC1792zyhKqkFVOX abstractC1792zyhKqkFVOXM23482LdHgwGPDjtfZ = AbstractC1792zyhKqkFVOX.m23482LdHgwGPDjtfZ(outputStream, AbstractC1792zyhKqkFVOX.m23483RSAaY(AbstractC1792zyhKqkFVOX.m23513VOXoBRSAaYb(serializedSize) + serializedSize));
        abstractC1792zyhKqkFVOXM23482LdHgwGPDjtfZ.mo23532JMlC(serializedSize);
        writeTo(abstractC1792zyhKqkFVOXM23482LdHgwGPDjtfZ);
        abstractC1792zyhKqkFVOXM23482LdHgwGPDjtfZ.mo23539x6428a58a();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        AbstractC1792zyhKqkFVOX abstractC1792zyhKqkFVOXM23482LdHgwGPDjtfZ = AbstractC1792zyhKqkFVOX.m23482LdHgwGPDjtfZ(outputStream, AbstractC1792zyhKqkFVOX.m23483RSAaY(getSerializedSize()));
        writeTo(abstractC1792zyhKqkFVOXM23482LdHgwGPDjtfZ);
        abstractC1792zyhKqkFVOXM23482LdHgwGPDjtfZ.mo23539x6428a58a();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m23264zyhKqkFVOX(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        zyhKqkFVOX.addAll((Iterable) iterable, (List) list);
    }
}
