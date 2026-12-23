package androidx.dynamicanimation.animation;

import android.util.AndroidRuntimeException;

/* JADX INFO: loaded from: classes.dex */
public final class SpringAnimation extends DynamicAnimation<SpringAnimation> {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public SpringForce f6006RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public float f6007LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f6008jtfZsNJMlC;

    public SpringAnimation(Object obj, FloatPropertyCompat floatPropertyCompat) {
        super(obj, floatPropertyCompat);
        this.f6006RSAaY = null;
        this.f6007LdHgwGPDjtfZsNJM = Float.MAX_VALUE;
        this.f6008jtfZsNJMlC = false;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m6031DjtfZs(float f) {
        if (m5992jtfZsNJMlC()) {
            this.f6007LdHgwGPDjtfZsNJM = f;
            return;
        }
        if (this.f6006RSAaY == null) {
            this.f6006RSAaY = new SpringForce(f);
        }
        this.f6006RSAaY.m6045qkFVOXoBRSAaY(f);
        mo5988lCixm();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public SpringAnimation m6032EcrQTnpuWeU(SpringForce springForce) {
        this.f6006RSAaY = springForce;
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo5988lCixm() {
        m6033RSAaYbLdHgwGP();
        this.f6006RSAaY.m6040lCixm(m5993oBRSAaY());
        super.mo5988lCixm();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m6033RSAaYbLdHgwGP() {
        SpringForce springForce = this.f6006RSAaY;
        if (springForce == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dM6037EcrQTnpuWeUzy = springForce.m6037EcrQTnpuWeUzy();
        if (dM6037EcrQTnpuWeUzy > this.f5994qkFVOXoBRSAaY) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dM6037EcrQTnpuWeUzy < this.f5990puWeUzyhK) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m6034qkFVOXoB() {
        return this.f6006RSAaY.f6009EcrQTnpuWeUzy > 0.0d;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo5991YbLdHgwGPDjtfZsN(long j) {
        if (this.f6008jtfZsNJMlC) {
            float f = this.f6007LdHgwGPDjtfZsNJM;
            if (f != Float.MAX_VALUE) {
                this.f6006RSAaY.m6045qkFVOXoBRSAaY(f);
                this.f6007LdHgwGPDjtfZsNJM = Float.MAX_VALUE;
            }
            this.f5983EcrQTnpuWeUzy = this.f6006RSAaY.m6037EcrQTnpuWeUzy();
            this.f5991zyhKqkFVOX = 0.0f;
            this.f6008jtfZsNJMlC = false;
            return true;
        }
        if (this.f6007LdHgwGPDjtfZsNJM != Float.MAX_VALUE) {
            long j2 = j / 2;
            DynamicAnimation.MassState massStateM6039fZsNJMl = this.f6006RSAaY.m6039fZsNJMl(this.f5983EcrQTnpuWeUzy, this.f5991zyhKqkFVOX, j2);
            this.f6006RSAaY.m6045qkFVOXoBRSAaY(this.f6007LdHgwGPDjtfZsNJM);
            this.f6007LdHgwGPDjtfZsNJM = Float.MAX_VALUE;
            DynamicAnimation.MassState massStateM6039fZsNJMl2 = this.f6006RSAaY.m6039fZsNJMl(massStateM6039fZsNJMl.f5998zyhKqkFVOX, massStateM6039fZsNJMl.f5997EcrQTnpuWeUzy, j2);
            this.f5983EcrQTnpuWeUzy = massStateM6039fZsNJMl2.f5998zyhKqkFVOX;
            this.f5991zyhKqkFVOX = massStateM6039fZsNJMl2.f5997EcrQTnpuWeUzy;
        } else {
            DynamicAnimation.MassState massStateM6039fZsNJMl3 = this.f6006RSAaY.m6039fZsNJMl(this.f5983EcrQTnpuWeUzy, this.f5991zyhKqkFVOX, j);
            this.f5983EcrQTnpuWeUzy = massStateM6039fZsNJMl3.f5998zyhKqkFVOX;
            this.f5991zyhKqkFVOX = massStateM6039fZsNJMl3.f5997EcrQTnpuWeUzy;
        }
        float fMax = Math.max(this.f5983EcrQTnpuWeUzy, this.f5990puWeUzyhK);
        this.f5983EcrQTnpuWeUzy = fMax;
        float fMin = Math.min(fMax, this.f5994qkFVOXoBRSAaY);
        this.f5983EcrQTnpuWeUzy = fMin;
        if (!m6035zyhKq(fMin, this.f5991zyhKqkFVOX)) {
            return false;
        }
        this.f5983EcrQTnpuWeUzy = this.f6006RSAaY.m6037EcrQTnpuWeUzy();
        this.f5991zyhKqkFVOX = 0.0f;
        return true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m6035zyhKq(float f, float f2) {
        return this.f6006RSAaY.m6046oBRSAaY(f, f2);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m6036zyhKqkFVOX() {
        if (!m6034qkFVOXoB()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!m5989ixm().m5970fZsNJMl()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f5993jtfZsNJMlC) {
            this.f6008jtfZsNJMlC = true;
        }
    }
}
