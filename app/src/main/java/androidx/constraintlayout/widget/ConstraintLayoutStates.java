package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayoutStates {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ConstraintSet f4263EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ConstraintLayout f4266zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f4265ixm = -1;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f4264RSAaYb = -1;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public SparseArray f4269oBRSAaY = new SparseArray();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public SparseArray f4267jtfZsNJMlC = new SparseArray();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ConstraintsChangedListener f4268qkFVOXoBRSAaY = null;

    public static class State {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ArrayList f4270EcrQTnpuWeUzy = new ArrayList();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public ConstraintSet f4271RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f4272ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f4273zyhKqkFVOX;

        public State(Context context, XmlPullParser xmlPullParser) {
            this.f4272ixm = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.State_android_id) {
                    this.f4273zyhKqkFVOX = typedArrayObtainStyledAttributes.getResourceId(index, this.f4273zyhKqkFVOX);
                } else if (index == R.styleable.State_constraints) {
                    this.f4272ixm = typedArrayObtainStyledAttributes.getResourceId(index, this.f4272ixm);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4272ixm);
                    context.getResources().getResourceName(this.f4272ixm);
                    if ("layout".equals(resourceTypeName)) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.f4271RSAaYb = constraintSet;
                        constraintSet.m3357qkFVOXoB(context, this.f4272ixm);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m3327EcrQTnpuWeUzy(float f, float f2) {
            for (int i = 0; i < this.f4270EcrQTnpuWeUzy.size(); i++) {
                if (((Variant) this.f4270EcrQTnpuWeUzy.get(i)).m3329zyhKqkFVOX(f, f2)) {
                    return i;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m3328zyhKqkFVOX(Variant variant) {
            this.f4270EcrQTnpuWeUzy.add(variant);
        }
    }

    public static class Variant {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f4274EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f4275RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f4276ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public float f4277zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public ConstraintSet f4278jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4279oBRSAaY;

        public Variant(Context context, XmlPullParser xmlPullParser) {
            this.f4277zyhKqkFVOX = Float.NaN;
            this.f4274EcrQTnpuWeUzy = Float.NaN;
            this.f4276ixm = Float.NaN;
            this.f4275RSAaYb = Float.NaN;
            this.f4279oBRSAaY = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.Variant_constraints) {
                    this.f4279oBRSAaY = typedArrayObtainStyledAttributes.getResourceId(index, this.f4279oBRSAaY);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f4279oBRSAaY);
                    context.getResources().getResourceName(this.f4279oBRSAaY);
                    if ("layout".equals(resourceTypeName)) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        this.f4278jtfZsNJMlC = constraintSet;
                        constraintSet.m3357qkFVOXoB(context, this.f4279oBRSAaY);
                    }
                } else if (index == R.styleable.Variant_region_heightLessThan) {
                    this.f4275RSAaYb = typedArrayObtainStyledAttributes.getDimension(index, this.f4275RSAaYb);
                } else if (index == R.styleable.Variant_region_heightMoreThan) {
                    this.f4274EcrQTnpuWeUzy = typedArrayObtainStyledAttributes.getDimension(index, this.f4274EcrQTnpuWeUzy);
                } else if (index == R.styleable.Variant_region_widthLessThan) {
                    this.f4276ixm = typedArrayObtainStyledAttributes.getDimension(index, this.f4276ixm);
                } else if (index == R.styleable.Variant_region_widthMoreThan) {
                    this.f4277zyhKqkFVOX = typedArrayObtainStyledAttributes.getDimension(index, this.f4277zyhKqkFVOX);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m3329zyhKqkFVOX(float f, float f2) {
            if (!Float.isNaN(this.f4277zyhKqkFVOX) && f < this.f4277zyhKqkFVOX) {
                return false;
            }
            if (!Float.isNaN(this.f4274EcrQTnpuWeUzy) && f2 < this.f4274EcrQTnpuWeUzy) {
                return false;
            }
            if (Float.isNaN(this.f4276ixm) || f <= this.f4276ixm) {
                return Float.isNaN(this.f4275RSAaYb) || f2 <= this.f4275RSAaYb;
            }
            return false;
        }
    }

    public ConstraintLayoutStates(Context context, ConstraintLayout constraintLayout, int i) {
        this.f4266zyhKqkFVOX = constraintLayout;
        m3326zyhKqkFVOX(context, i);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m3323EcrQTnpuWeUzy(Context context, XmlPullParser xmlPullParser) {
        ConstraintSet constraintSet = new ConstraintSet();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            String attributeValue = xmlPullParser.getAttributeValue(i);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                constraintSet.m3350RSAaY(context, xmlPullParser);
                this.f4267jtfZsNJMlC.put(identifier, constraintSet);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m3324RSAaYb(int i, float f, float f2) {
        int iM3327EcrQTnpuWeUzy;
        int i2 = this.f4265ixm;
        if (i2 == i) {
            State state = i == -1 ? (State) this.f4269oBRSAaY.valueAt(0) : (State) this.f4269oBRSAaY.get(i2);
            int i3 = this.f4264RSAaYb;
            if ((i3 == -1 || !((Variant) state.f4270EcrQTnpuWeUzy.get(i3)).m3329zyhKqkFVOX(f, f2)) && this.f4264RSAaYb != (iM3327EcrQTnpuWeUzy = state.m3327EcrQTnpuWeUzy(f, f2))) {
                ConstraintSet constraintSet = iM3327EcrQTnpuWeUzy == -1 ? this.f4263EcrQTnpuWeUzy : ((Variant) state.f4270EcrQTnpuWeUzy.get(iM3327EcrQTnpuWeUzy)).f4278jtfZsNJMlC;
                int i4 = iM3327EcrQTnpuWeUzy == -1 ? state.f4272ixm : ((Variant) state.f4270EcrQTnpuWeUzy.get(iM3327EcrQTnpuWeUzy)).f4279oBRSAaY;
                if (constraintSet == null) {
                    return;
                }
                this.f4264RSAaYb = iM3327EcrQTnpuWeUzy;
                ConstraintsChangedListener constraintsChangedListener = this.f4268qkFVOXoBRSAaY;
                if (constraintsChangedListener != null) {
                    constraintsChangedListener.m3394EcrQTnpuWeUzy(-1, i4);
                }
                constraintSet.m3348lCixm(this.f4266zyhKqkFVOX);
                ConstraintsChangedListener constraintsChangedListener2 = this.f4268qkFVOXoBRSAaY;
                if (constraintsChangedListener2 != null) {
                    constraintsChangedListener2.m3395zyhKqkFVOX(-1, i4);
                    return;
                }
                return;
            }
            return;
        }
        this.f4265ixm = i;
        State state2 = (State) this.f4269oBRSAaY.get(i);
        int iM3327EcrQTnpuWeUzy2 = state2.m3327EcrQTnpuWeUzy(f, f2);
        ConstraintSet constraintSet2 = iM3327EcrQTnpuWeUzy2 == -1 ? state2.f4271RSAaYb : ((Variant) state2.f4270EcrQTnpuWeUzy.get(iM3327EcrQTnpuWeUzy2)).f4278jtfZsNJMlC;
        int i5 = iM3327EcrQTnpuWeUzy2 == -1 ? state2.f4272ixm : ((Variant) state2.f4270EcrQTnpuWeUzy.get(iM3327EcrQTnpuWeUzy2)).f4279oBRSAaY;
        if (constraintSet2 == null) {
            Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i + ", dim =" + f + ", " + f2);
            return;
        }
        this.f4264RSAaYb = iM3327EcrQTnpuWeUzy2;
        ConstraintsChangedListener constraintsChangedListener3 = this.f4268qkFVOXoBRSAaY;
        if (constraintsChangedListener3 != null) {
            constraintsChangedListener3.m3394EcrQTnpuWeUzy(i, i5);
        }
        constraintSet2.m3348lCixm(this.f4266zyhKqkFVOX);
        ConstraintsChangedListener constraintsChangedListener4 = this.f4268qkFVOXoBRSAaY;
        if (constraintsChangedListener4 != null) {
            constraintsChangedListener4.m3395zyhKqkFVOX(i, i5);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m3325ixm(ConstraintsChangedListener constraintsChangedListener) {
        this.f4268qkFVOXoBRSAaY = constraintsChangedListener;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m3326zyhKqkFVOX(Context context, int i) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            State state = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m3323EcrQTnpuWeUzy(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                state = new State(context, xml);
                                this.f4269oBRSAaY.put(state.f4273zyhKqkFVOX, state);
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                Variant variant = new Variant(context, xml);
                                if (state != null) {
                                    state.m3328zyhKqkFVOX(variant);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }
}
