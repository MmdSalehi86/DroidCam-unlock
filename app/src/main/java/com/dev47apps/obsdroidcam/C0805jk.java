package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.jk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0805jk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zyhKqkFVOX f19292EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f19295zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int[][] f19294ixm = new int[10][];

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zyhKqkFVOX[] f19293RSAaYb = new zyhKqkFVOX[10];

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.jk$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f19296EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ixm f19297zyhKqkFVOX;

        public EcrQTnpuWeUzy(ixm ixmVar, float f) {
            this.f19297zyhKqkFVOX = ixmVar;
            this.f19296EcrQTnpuWeUzy = f;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m20596zyhKqkFVOX(int i) {
            ixm ixmVar = this.f19297zyhKqkFVOX;
            if (ixmVar == ixm.PERCENT) {
                return (int) (this.f19296EcrQTnpuWeUzy * i);
            }
            if (ixmVar == ixm.PIXELS) {
                return (int) this.f19296EcrQTnpuWeUzy;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.jk$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public enum ixm {
        PERCENT,
        PIXELS
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.jk$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public EcrQTnpuWeUzy f19301zyhKqkFVOX;

        public zyhKqkFVOX(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
            this.f19301zyhKqkFVOX = ecrQTnpuWeUzy;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static C0805jk m20588EcrQTnpuWeUzy(Context context, TypedArray typedArray, int i) {
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0 || !context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return null;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                C0805jk c0805jk = new C0805jk();
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    c0805jk.m20591puWeUzyhK(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return c0805jk;
            } catch (Throwable th) {
                if (xml != null) {
                    try {
                        xml.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final EcrQTnpuWeUzy m20589RSAaYb(TypedArray typedArray, int i, EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new EcrQTnpuWeUzy(ixm.PIXELS, TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new EcrQTnpuWeUzy(ixm.PERCENT, typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return ecrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m20590ixm(int i) {
        float fMax;
        int i2 = -i;
        for (int i3 = 0; i3 < this.f19295zyhKqkFVOX; i3++) {
            EcrQTnpuWeUzy ecrQTnpuWeUzy = this.f19293RSAaYb[i3].f19301zyhKqkFVOX;
            ixm ixmVar = ecrQTnpuWeUzy.f19297zyhKqkFVOX;
            if (ixmVar == ixm.PIXELS) {
                fMax = Math.max(i2, ecrQTnpuWeUzy.f19296EcrQTnpuWeUzy);
            } else {
                if (ixmVar == ixm.PERCENT) {
                    fMax = Math.max(i2, i * ecrQTnpuWeUzy.f19296EcrQTnpuWeUzy);
                }
            }
            i2 = (int) fMax;
        }
        return i2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m20591puWeUzyhK(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, AbstractC1294ue.StateListSizeChange) : theme.obtainStyledAttributes(attributeSet, AbstractC1294ue.StateListSizeChange, 0, 0);
                EcrQTnpuWeUzy ecrQTnpuWeUzyM20589RSAaYb = m20589RSAaYb(typedArrayObtainAttributes, AbstractC1294ue.StateListSizeChange_widthChange, null);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != AbstractC0844ke.widthChange) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i] = attributeNameResource;
                        i = i3;
                    }
                }
                m20592zyhKqkFVOX(StateSet.trimStateSet(iArr, i), new zyhKqkFVOX(ecrQTnpuWeUzyM20589RSAaYb));
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m20592zyhKqkFVOX(int[] iArr, zyhKqkFVOX zyhkqkfvox) {
        int i = this.f19295zyhKqkFVOX;
        if (i == 0 || iArr.length == 0) {
            this.f19292EcrQTnpuWeUzy = zyhkqkfvox;
        }
        if (i >= this.f19294ixm.length) {
            m20593jtfZsNJMlC(i, i + 10);
        }
        int[][] iArr2 = this.f19294ixm;
        int i2 = this.f19295zyhKqkFVOX;
        iArr2[i2] = iArr;
        this.f19293RSAaYb[i2] = zyhkqkfvox;
        this.f19295zyhKqkFVOX = i2 + 1;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m20593jtfZsNJMlC(int i, int i2) {
        int[][] iArr = new int[i2][];
        System.arraycopy(this.f19294ixm, 0, iArr, 0, i);
        this.f19294ixm = iArr;
        zyhKqkFVOX[] zyhkqkfvoxArr = new zyhKqkFVOX[i2];
        System.arraycopy(this.f19293RSAaYb, 0, zyhkqkfvoxArr, 0, i);
        this.f19293RSAaYb = zyhkqkfvoxArr;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m20594qkFVOXoBRSAaY(int[] iArr) {
        int[][] iArr2 = this.f19294ixm;
        for (int i = 0; i < this.f19295zyhKqkFVOX; i++) {
            if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zyhKqkFVOX m20595oBRSAaY(int[] iArr) {
        int iM20594qkFVOXoBRSAaY = m20594qkFVOXoBRSAaY(iArr);
        if (iM20594qkFVOXoBRSAaY < 0) {
            iM20594qkFVOXoBRSAaY = m20594qkFVOXoBRSAaY(StateSet.WILD_CARD);
        }
        return iM20594qkFVOXoBRSAaY < 0 ? this.f19292EcrQTnpuWeUzy : this.f19293RSAaYb[iM20594qkFVOXoBRSAaY];
    }
}
