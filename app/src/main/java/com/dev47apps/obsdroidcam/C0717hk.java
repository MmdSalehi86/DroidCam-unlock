package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.hk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0717hk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public InterfaceC2307eUzyhKqk f19139EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f19142zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int[][] f19141ixm = new int[10][];

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InterfaceC2307eUzyhKqk[] f19140RSAaYb = new InterfaceC2307eUzyhKqk[10];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static C0717hk m20426EcrQTnpuWeUzy(Context context, TypedArray typedArray, int i, InterfaceC2307eUzyhKqk interfaceC2307eUzyhKqk) {
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0) {
            return m20427ixm(C1028oi.m21030qkFVOXoB(typedArray, i, interfaceC2307eUzyhKqk));
        }
        if (!context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return m20427ixm(C1028oi.m21030qkFVOXoB(typedArray, i, interfaceC2307eUzyhKqk));
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                C0717hk c0717hk = new C0717hk();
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
                    c0717hk.m20429lCixm(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return c0717hk;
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
            return m20427ixm(interfaceC2307eUzyhKqk);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static C0717hk m20427ixm(InterfaceC2307eUzyhKqk interfaceC2307eUzyhKqk) {
        C0717hk c0717hk = new C0717hk();
        c0717hk.m20431zyhKqkFVOX(StateSet.WILD_CARD, interfaceC2307eUzyhKqk);
        return c0717hk;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InterfaceC2307eUzyhKqk m20428RSAaYb(int[] iArr) {
        int iM20433qkFVOXoBRSAaY = m20433qkFVOXoBRSAaY(iArr);
        if (iM20433qkFVOXoBRSAaY < 0) {
            iM20433qkFVOXoBRSAaY = m20433qkFVOXoBRSAaY(StateSet.WILD_CARD);
        }
        return iM20433qkFVOXoBRSAaY < 0 ? this.f19139EcrQTnpuWeUzy : this.f19140RSAaYb[iM20433qkFVOXoBRSAaY];
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m20429lCixm(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, AbstractC1294ue.ShapeAppearance) : theme.obtainStyledAttributes(attributeSet, AbstractC1294ue.ShapeAppearance, 0, 0);
                InterfaceC2307eUzyhKqk interfaceC2307eUzyhKqkM21030qkFVOXoB = C1028oi.m21030qkFVOXoB(typedArrayObtainAttributes, AbstractC1294ue.ShapeAppearance_cornerSize, new C2072puWeUzyhK(0.0f));
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != AbstractC0844ke.cornerSize) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i] = attributeNameResource;
                        i = i3;
                    }
                }
                m20431zyhKqkFVOX(StateSet.trimStateSet(iArr, i), interfaceC2307eUzyhKqkM21030qkFVOXoB);
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m20430puWeUzyhK() {
        return this.f19142zyhKqkFVOX > 1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m20431zyhKqkFVOX(int[] iArr, InterfaceC2307eUzyhKqk interfaceC2307eUzyhKqk) {
        int i = this.f19142zyhKqkFVOX;
        if (i == 0 || iArr.length == 0) {
            this.f19139EcrQTnpuWeUzy = interfaceC2307eUzyhKqk;
        }
        if (i >= this.f19141ixm.length) {
            m20432jtfZsNJMlC(i, i + 10);
        }
        int[][] iArr2 = this.f19141ixm;
        int i2 = this.f19142zyhKqkFVOX;
        iArr2[i2] = iArr;
        this.f19140RSAaYb[i2] = interfaceC2307eUzyhKqk;
        this.f19142zyhKqkFVOX = i2 + 1;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m20432jtfZsNJMlC(int i, int i2) {
        int[][] iArr = new int[i2][];
        System.arraycopy(this.f19141ixm, 0, iArr, 0, i);
        this.f19141ixm = iArr;
        InterfaceC2307eUzyhKqk[] interfaceC2307eUzyhKqkArr = new InterfaceC2307eUzyhKqk[i2];
        System.arraycopy(this.f19140RSAaYb, 0, interfaceC2307eUzyhKqkArr, 0, i);
        this.f19140RSAaYb = interfaceC2307eUzyhKqkArr;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m20433qkFVOXoBRSAaY(int[] iArr) {
        int[][] iArr2 = this.f19141ixm;
        for (int i = 0; i < this.f19142zyhKqkFVOX; i++) {
            if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public InterfaceC2307eUzyhKqk m20434oBRSAaY() {
        return this.f19139EcrQTnpuWeUzy;
    }
}
