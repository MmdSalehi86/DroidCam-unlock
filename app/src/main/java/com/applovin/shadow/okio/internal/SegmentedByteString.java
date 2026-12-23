package com.applovin.shadow.okio.internal;

import com.applovin.shadow.okio.Buffer;
import com.applovin.shadow.okio.ByteString;
import com.applovin.shadow.okio.C0169SegmentedByteString;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC2188Cixm;
import com.dev47apps.obsdroidcam.InterfaceC2260KqkFVOXoBRSA;
import com.dev47apps.obsdroidcam.N;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.applovin.shadow.okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000f\u001a\u00020\r*\u00020\u00072\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u000f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0013\u001a$\u0010\u0015\u001a\u00020\u0014*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\f*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a,\u0010\"\u001a\u00020\r*\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\"\u0010#\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010(\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010)\u001a4\u0010,\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b,\u0010-\u001a\u001e\u0010/\u001a\u00020&*\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010.H\u0080\b¢\u0006\u0004\b/\u00100\u001a\u0014\u00101\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b1\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"", "", "value", "fromIndex", "toIndex", "binarySearch", "([IIII)I", "Lcom/applovin/shadow/okio/SegmentedByteString;", "pos", "segment", "(Lcom/applovin/shadow/okio/SegmentedByteString;I)I", "Lkotlin/Function3;", "", "Lcom/dev47apps/obsdroidcam/Ho;", "action", "forEachSegment", "(Lcom/applovin/shadow/okio/SegmentedByteString;Lcom/dev47apps/obsdroidcam/㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑ;)V", "beginIndex", "endIndex", "(Lcom/applovin/shadow/okio/SegmentedByteString;IILcom/dev47apps/obsdroidcam/㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑ;)V", "Lcom/applovin/shadow/okio/ByteString;", "commonSubstring", "(Lcom/applovin/shadow/okio/SegmentedByteString;II)Lcom/applovin/shadow/okio/ByteString;", "", "commonInternalGet", "(Lcom/applovin/shadow/okio/SegmentedByteString;I)B", "commonGetSize", "(Lcom/applovin/shadow/okio/SegmentedByteString;)I", "commonToByteArray", "(Lcom/applovin/shadow/okio/SegmentedByteString;)[B", "Lcom/applovin/shadow/okio/Buffer;", "buffer", "offset", "byteCount", "commonWrite", "(Lcom/applovin/shadow/okio/SegmentedByteString;Lcom/applovin/shadow/okio/Buffer;II)V", "other", "otherOffset", "", "commonRangeEquals", "(Lcom/applovin/shadow/okio/SegmentedByteString;ILcom/applovin/shadow/okio/ByteString;II)Z", "(Lcom/applovin/shadow/okio/SegmentedByteString;I[BII)Z", "target", "targetOffset", "commonCopyInto", "(Lcom/applovin/shadow/okio/SegmentedByteString;I[BII)V", "", "commonEquals", "(Lcom/applovin/shadow/okio/SegmentedByteString;Ljava/lang/Object;)Z", "commonHashCode", "com.applovin.shadow.okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i, int i2, int i3) {
        N.m18278jtfZsNJMlC(iArr, "<this>");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final void commonCopyInto(C0169SegmentedByteString c0169SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        N.m18278jtfZsNJMlC(bArr, "target");
        long j = i3;
        com.applovin.shadow.okio.SegmentedByteString.checkOffsetAndCount(c0169SegmentedByteString.size(), i, j);
        com.applovin.shadow.okio.SegmentedByteString.checkOffsetAndCount(bArr.length, i2, j);
        int i4 = i3 + i;
        int iSegment = segment(c0169SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0169SegmentedByteString.getDirectory()[iSegment - 1];
            int i6 = c0169SegmentedByteString.getDirectory()[iSegment] - i5;
            int i7 = c0169SegmentedByteString.getDirectory()[c0169SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            int i8 = i7 + (i - i5);
            AbstractC2188Cixm.m25226RSAaYb(c0169SegmentedByteString.getSegments()[iSegment], bArr, i2, i8, i8 + iMin);
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(C0169SegmentedByteString c0169SegmentedByteString, Object obj) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        if (obj == c0169SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c0169SegmentedByteString.size() && c0169SegmentedByteString.rangeEquals(0, byteString, 0, c0169SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C0169SegmentedByteString c0169SegmentedByteString) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        return c0169SegmentedByteString.getDirectory()[c0169SegmentedByteString.getSegments().length - 1];
    }

    public static final int commonHashCode(C0169SegmentedByteString c0169SegmentedByteString) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        int hashCode = c0169SegmentedByteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = c0169SegmentedByteString.getSegments().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = c0169SegmentedByteString.getDirectory()[length + i];
            int i5 = c0169SegmentedByteString.getDirectory()[i];
            byte[] bArr = c0169SegmentedByteString.getSegments()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        c0169SegmentedByteString.setHashCode$okio(i2);
        return i2;
    }

    public static final byte commonInternalGet(C0169SegmentedByteString c0169SegmentedByteString, int i) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        com.applovin.shadow.okio.SegmentedByteString.checkOffsetAndCount(c0169SegmentedByteString.getDirectory()[c0169SegmentedByteString.getSegments().length - 1], i, 1L);
        int iSegment = segment(c0169SegmentedByteString, i);
        return c0169SegmentedByteString.getSegments()[iSegment][(i - (iSegment == 0 ? 0 : c0169SegmentedByteString.getDirectory()[iSegment - 1])) + c0169SegmentedByteString.getDirectory()[c0169SegmentedByteString.getSegments().length + iSegment]];
    }

    public static final boolean commonRangeEquals(C0169SegmentedByteString c0169SegmentedByteString, int i, ByteString byteString, int i2, int i3) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        N.m18278jtfZsNJMlC(byteString, "other");
        if (i < 0 || i > c0169SegmentedByteString.size() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c0169SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0169SegmentedByteString.getDirectory()[iSegment - 1];
            int i6 = c0169SegmentedByteString.getDirectory()[iSegment] - i5;
            int i7 = c0169SegmentedByteString.getDirectory()[c0169SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!byteString.rangeEquals(i2, c0169SegmentedByteString.getSegments()[iSegment], i7 + (i - i5), iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C0169SegmentedByteString c0169SegmentedByteString, int i, int i2) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        int iResolveDefaultParameter = com.applovin.shadow.okio.SegmentedByteString.resolveDefaultParameter(c0169SegmentedByteString, i2);
        if (i < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i + " < 0").toString());
        }
        if (iResolveDefaultParameter > c0169SegmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + c0169SegmentedByteString.size() + ')').toString());
        }
        int i3 = iResolveDefaultParameter - i;
        if (i3 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i).toString());
        }
        if (i == 0 && iResolveDefaultParameter == c0169SegmentedByteString.size()) {
            return c0169SegmentedByteString;
        }
        if (i == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c0169SegmentedByteString, i);
        int iSegment2 = segment(c0169SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) AbstractC2188Cixm.m25232qkFVOXoB(c0169SegmentedByteString.getSegments(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i4 = iSegment;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(c0169SegmentedByteString.getDirectory()[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr.length] = c0169SegmentedByteString.getDirectory()[c0169SegmentedByteString.getSegments().length + i4];
                if (i4 == iSegment2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iSegment != 0 ? c0169SegmentedByteString.getDirectory()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i - i7);
        return new C0169SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C0169SegmentedByteString c0169SegmentedByteString) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        byte[] bArr = new byte[c0169SegmentedByteString.size()];
        int length = c0169SegmentedByteString.getSegments().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = c0169SegmentedByteString.getDirectory()[length + i];
            int i5 = c0169SegmentedByteString.getDirectory()[i];
            int i6 = i5 - i2;
            AbstractC2188Cixm.m25226RSAaYb(c0169SegmentedByteString.getSegments()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public static final void commonWrite(C0169SegmentedByteString c0169SegmentedByteString, Buffer buffer, int i, int i2) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        N.m18278jtfZsNJMlC(buffer, "buffer");
        int i3 = i + i2;
        int iSegment = segment(c0169SegmentedByteString, i);
        while (i < i3) {
            int i4 = iSegment == 0 ? 0 : c0169SegmentedByteString.getDirectory()[iSegment - 1];
            int i5 = c0169SegmentedByteString.getDirectory()[iSegment] - i4;
            int i6 = c0169SegmentedByteString.getDirectory()[c0169SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i3, i5 + i4) - i;
            int i7 = i6 + (i - i4);
            Segment segment = new Segment(c0169SegmentedByteString.getSegments()[iSegment], i7, i7 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                N.m18273ixm(segment2);
                Segment segment3 = segment2.prev;
                N.m18273ixm(segment3);
                segment3.push(segment);
            }
            i += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i2));
    }

    public static final void forEachSegment(C0169SegmentedByteString c0169SegmentedByteString, InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        N.m18278jtfZsNJMlC(interfaceC2260KqkFVOXoBRSA, "action");
        int length = c0169SegmentedByteString.getSegments().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = c0169SegmentedByteString.getDirectory()[length + i];
            int i4 = c0169SegmentedByteString.getDirectory()[i];
            interfaceC2260KqkFVOXoBRSA.invoke(c0169SegmentedByteString.getSegments()[i], Integer.valueOf(i3), Integer.valueOf(i4 - i2));
            i++;
            i2 = i4;
        }
    }

    public static final int segment(C0169SegmentedByteString c0169SegmentedByteString, int i) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c0169SegmentedByteString.getDirectory(), i + 1, 0, c0169SegmentedByteString.getSegments().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(C0169SegmentedByteString c0169SegmentedByteString, int i, int i2, InterfaceC2260KqkFVOXoBRSA interfaceC2260KqkFVOXoBRSA) {
        int iSegment = segment(c0169SegmentedByteString, i);
        while (i < i2) {
            int i3 = iSegment == 0 ? 0 : c0169SegmentedByteString.getDirectory()[iSegment - 1];
            int i4 = c0169SegmentedByteString.getDirectory()[iSegment] - i3;
            int i5 = c0169SegmentedByteString.getDirectory()[c0169SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i2, i4 + i3) - i;
            interfaceC2260KqkFVOXoBRSA.invoke(c0169SegmentedByteString.getSegments()[iSegment], Integer.valueOf(i5 + (i - i3)), Integer.valueOf(iMin));
            i += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(C0169SegmentedByteString c0169SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        N.m18278jtfZsNJMlC(c0169SegmentedByteString, "<this>");
        N.m18278jtfZsNJMlC(bArr, "other");
        if (i < 0 || i > c0169SegmentedByteString.size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iSegment = segment(c0169SegmentedByteString, i);
        while (i < i4) {
            int i5 = iSegment == 0 ? 0 : c0169SegmentedByteString.getDirectory()[iSegment - 1];
            int i6 = c0169SegmentedByteString.getDirectory()[iSegment] - i5;
            int i7 = c0169SegmentedByteString.getDirectory()[c0169SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!com.applovin.shadow.okio.SegmentedByteString.arrayRangeEquals(c0169SegmentedByteString.getSegments()[iSegment], i7 + (i - i5), bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iSegment++;
        }
        return true;
    }
}
