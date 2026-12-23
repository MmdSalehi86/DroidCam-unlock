package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ik, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0761ik {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final C1028oi f19223EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final C1028oi[] f19224RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int[][] f19225ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final C0717hk f19226puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f19227zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final C0717hk f19228jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final C0717hk f19229qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final C0717hk f19230oBRSAaY;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ik$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public C1028oi f19231EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public C1028oi[] f19232RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int[][] f19233ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public C0717hk f19234puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f19235zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public C0717hk f19236jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public C0717hk f19237qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public C0717hk f19238oBRSAaY;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final void m20494DjtfZs(int i, int i2) {
            int[][] iArr = new int[i2][];
            System.arraycopy(this.f19233ixm, 0, iArr, 0, i);
            this.f19233ixm = iArr;
            C1028oi[] c1028oiArr = new C1028oi[i2];
            System.arraycopy(this.f19232RSAaYb, 0, c1028oiArr, 0, i);
            this.f19232RSAaYb = c1028oiArr;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public C0761ik m20495fZsNJMl() {
            if (this.f19235zyhKqkFVOX == 0) {
                return null;
            }
            return new C0761ik(this);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public EcrQTnpuWeUzy m20496lCixm(int[] iArr, C1028oi c1028oi) {
            int i = this.f19235zyhKqkFVOX;
            if (i == 0 || iArr.length == 0) {
                this.f19231EcrQTnpuWeUzy = c1028oi;
            }
            if (i >= this.f19233ixm.length) {
                m20494DjtfZs(i, i + 10);
            }
            int[][] iArr2 = this.f19233ixm;
            int i2 = this.f19235zyhKqkFVOX;
            iArr2[i2] = iArr;
            this.f19232RSAaYb[i2] = c1028oi;
            this.f19235zyhKqkFVOX = i2 + 1;
            return this;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final void m20497qkFVOXoB() {
            this.f19231EcrQTnpuWeUzy = new C1028oi();
            this.f19233ixm = new int[10][];
            this.f19232RSAaYb = new C1028oi[10];
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final boolean m20498YbLdHgwGPDjtfZsN(int i, int i2) {
            return (i2 | i) == i;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public EcrQTnpuWeUzy m20499zyhKq(C0717hk c0717hk, int i) {
            if (m20498YbLdHgwGPDjtfZsN(i, 1)) {
                this.f19238oBRSAaY = c0717hk;
            }
            if (m20498YbLdHgwGPDjtfZsN(i, 2)) {
                this.f19236jtfZsNJMlC = c0717hk;
            }
            if (m20498YbLdHgwGPDjtfZsN(i, 4)) {
                this.f19237qkFVOXoBRSAaY = c0717hk;
            }
            if (m20498YbLdHgwGPDjtfZsN(i, 8)) {
                this.f19234puWeUzyhK = c0717hk;
            }
            return this;
        }

        public EcrQTnpuWeUzy(C0761ik c0761ik) {
            int i = c0761ik.f19227zyhKqkFVOX;
            this.f19235zyhKqkFVOX = i;
            this.f19231EcrQTnpuWeUzy = c0761ik.f19223EcrQTnpuWeUzy;
            int[][] iArr = c0761ik.f19225ixm;
            int[][] iArr2 = new int[iArr.length][];
            this.f19233ixm = iArr2;
            this.f19232RSAaYb = new C1028oi[c0761ik.f19224RSAaYb.length];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(c0761ik.f19224RSAaYb, 0, this.f19232RSAaYb, 0, this.f19235zyhKqkFVOX);
            this.f19238oBRSAaY = c0761ik.f19230oBRSAaY;
            this.f19236jtfZsNJMlC = c0761ik.f19228jtfZsNJMlC;
            this.f19237qkFVOXoBRSAaY = c0761ik.f19229qkFVOXoBRSAaY;
            this.f19234puWeUzyhK = c0761ik.f19226puWeUzyhK;
        }

        public EcrQTnpuWeUzy(C1028oi c1028oi) {
            m20497qkFVOXoB();
            m20496lCixm(StateSet.WILD_CARD, c1028oi);
        }

        public EcrQTnpuWeUzy(Context context, int i) {
            int next;
            m20497qkFVOXoB();
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next == 2) {
                        if (xml.getName().equals("selector")) {
                            C0761ik.m20480qkFVOXoBRSAaY(this, context, xml, attributeSetAsAttributeSet, context.getTheme());
                        }
                        xml.close();
                        return;
                    }
                    throw new XmlPullParserException("No start tag found");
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
                m20497qkFVOXoB();
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static C0761ik m20477EcrQTnpuWeUzy(Context context, TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId != 0 && Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return new EcrQTnpuWeUzy(context, resourceId).m20495fZsNJMl();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m20478puWeUzyhK(int i) {
        int i2 = i & 5;
        return ((i & 10) >> 1) | (i2 << 1);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m20480qkFVOXoBRSAaY(EcrQTnpuWeUzy ecrQTnpuWeUzy, Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, AbstractC1294ue.MaterialShape) : theme.obtainStyledAttributes(attributeSet, AbstractC1294ue.MaterialShape, 0, 0);
                C1028oi c1028oiM21078qkFVOXoB = C1028oi.m21028EcrQTnpuWeUzy(context, typedArrayObtainAttributes.getResourceId(AbstractC1294ue.MaterialShape_shapeAppearance, 0), typedArrayObtainAttributes.getResourceId(AbstractC1294ue.MaterialShape_shapeAppearanceOverlay, 0)).m21078qkFVOXoB();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != AbstractC0844ke.shapeAppearance && attributeNameResource != AbstractC0844ke.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i] = attributeNameResource;
                        i = i3;
                    }
                }
                ecrQTnpuWeUzy.m20496lCixm(StateSet.trimStateSet(iArr, i), c1028oiM21078qkFVOXoB);
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public C1028oi m20481RSAaYb(int[] iArr) {
        int iM20485oBRSAaY = m20485oBRSAaY(iArr);
        if (iM20485oBRSAaY < 0) {
            iM20485oBRSAaY = m20485oBRSAaY(StateSet.WILD_CARD);
        }
        if (this.f19230oBRSAaY == null && this.f19228jtfZsNJMlC == null && this.f19229qkFVOXoBRSAaY == null && this.f19226puWeUzyhK == null) {
            return this.f19224RSAaYb[iM20485oBRSAaY];
        }
        C1028oi.EcrQTnpuWeUzy ecrQTnpuWeUzyM21041sNJMlCixm = this.f19224RSAaYb[iM20485oBRSAaY].m21041sNJMlCixm();
        C0717hk c0717hk = this.f19230oBRSAaY;
        if (c0717hk != null) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21072zyhKqkFVO(c0717hk.m20428RSAaYb(iArr));
        }
        C0717hk c0717hk2 = this.f19228jtfZsNJMlC;
        if (c0717hk2 != null) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21079Cixm(c0717hk2.m20428RSAaYb(iArr));
        }
        C0717hk c0717hk3 = this.f19229qkFVOXoBRSAaY;
        if (c0717hk3 != null) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21075sNJMlCixm(c0717hk3.m20428RSAaYb(iArr));
        }
        C0717hk c0717hk4 = this.f19226puWeUzyhK;
        if (c0717hk4 != null) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21070VOXoBRSAa(c0717hk4.m20428RSAaYb(iArr));
        }
        return ecrQTnpuWeUzyM21041sNJMlCixm.m21078qkFVOXoB();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public EcrQTnpuWeUzy m20482lCixm() {
        return new EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public C1028oi m20483ixm(boolean z) {
        if (!z || (this.f19230oBRSAaY == null && this.f19228jtfZsNJMlC == null && this.f19229qkFVOXoBRSAaY == null && this.f19226puWeUzyhK == null)) {
            return this.f19223EcrQTnpuWeUzy;
        }
        C1028oi.EcrQTnpuWeUzy ecrQTnpuWeUzyM21041sNJMlCixm = this.f19223EcrQTnpuWeUzy.m21041sNJMlCixm();
        C0717hk c0717hk = this.f19230oBRSAaY;
        if (c0717hk != null) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21072zyhKqkFVO(c0717hk.m20434oBRSAaY());
        }
        C0717hk c0717hk2 = this.f19228jtfZsNJMlC;
        if (c0717hk2 != null) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21079Cixm(c0717hk2.m20434oBRSAaY());
        }
        C0717hk c0717hk3 = this.f19229qkFVOXoBRSAaY;
        if (c0717hk3 != null) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21075sNJMlCixm(c0717hk3.m20434oBRSAaY());
        }
        C0717hk c0717hk4 = this.f19226puWeUzyhK;
        if (c0717hk4 != null) {
            ecrQTnpuWeUzyM21041sNJMlCixm.m21070VOXoBRSAa(c0717hk4.m20434oBRSAaY());
        }
        return ecrQTnpuWeUzyM21041sNJMlCixm.m21078qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m20484jtfZsNJMlC() {
        C0717hk c0717hk;
        C0717hk c0717hk2;
        C0717hk c0717hk3;
        C0717hk c0717hk4;
        return this.f19227zyhKqkFVOX > 1 || ((c0717hk = this.f19230oBRSAaY) != null && c0717hk.m20430puWeUzyhK()) || (((c0717hk2 = this.f19228jtfZsNJMlC) != null && c0717hk2.m20430puWeUzyhK()) || (((c0717hk3 = this.f19229qkFVOXoBRSAaY) != null && c0717hk3.m20430puWeUzyhK()) || ((c0717hk4 = this.f19226puWeUzyhK) != null && c0717hk4.m20430puWeUzyhK())));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m20485oBRSAaY(int[] iArr) {
        int[][] iArr2 = this.f19225ixm;
        for (int i = 0; i < this.f19227zyhKqkFVOX; i++) {
            if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                return i;
            }
        }
        return -1;
    }

    public C0761ik(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        this.f19227zyhKqkFVOX = ecrQTnpuWeUzy.f19235zyhKqkFVOX;
        this.f19223EcrQTnpuWeUzy = ecrQTnpuWeUzy.f19231EcrQTnpuWeUzy;
        this.f19225ixm = ecrQTnpuWeUzy.f19233ixm;
        this.f19224RSAaYb = ecrQTnpuWeUzy.f19232RSAaYb;
        this.f19230oBRSAaY = ecrQTnpuWeUzy.f19238oBRSAaY;
        this.f19228jtfZsNJMlC = ecrQTnpuWeUzy.f19236jtfZsNJMlC;
        this.f19229qkFVOXoBRSAaY = ecrQTnpuWeUzy.f19237qkFVOXoBRSAaY;
        this.f19226puWeUzyhK = ecrQTnpuWeUzy.f19234puWeUzyhK;
    }
}
