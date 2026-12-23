package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᲬªᢛºឭE㹝cメr㐠îဋQ㽣ø㱟TはnᡭÌ㯣pቻuỿWᖶõẄeዧU㠄ÈₔÉᓜÚ㰺zṀû㶰y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1806EcrQTnpuWeUzy extends AbstractC2577hKqkFVOX implements J1, KqkFVOXoBRS {
    public final int arity;
    public final int flags;

    public AbstractC1806EcrQTnpuWeUzy(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2577hKqkFVOX
    public E1 computeReflected() {
        return AbstractC0399af.m19661zyhKqkFVOX(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1806EcrQTnpuWeUzy) {
            AbstractC1806EcrQTnpuWeUzy abstractC1806EcrQTnpuWeUzy = (AbstractC1806EcrQTnpuWeUzy) obj;
            return getName().equals(abstractC1806EcrQTnpuWeUzy.getName()) && getSignature().equals(abstractC1806EcrQTnpuWeUzy.getSignature()) && this.flags == abstractC1806EcrQTnpuWeUzy.flags && this.arity == abstractC1806EcrQTnpuWeUzy.arity && N.m18265EcrQTnpuWeUzy(getBoundReceiver(), abstractC1806EcrQTnpuWeUzy.getBoundReceiver()) && N.m18265EcrQTnpuWeUzy(getOwner(), abstractC1806EcrQTnpuWeUzy.getOwner());
        }
        if (obj instanceof J1) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // com.dev47apps.obsdroidcam.KqkFVOXoBRS
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // com.dev47apps.obsdroidcam.J1
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // com.dev47apps.obsdroidcam.J1
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // com.dev47apps.obsdroidcam.J1
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // com.dev47apps.obsdroidcam.J1
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // com.dev47apps.obsdroidcam.J1
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        E1 e1Compute = compute();
        if (e1Compute != this) {
            return e1Compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2577hKqkFVOX
    public J1 getReflected() {
        return (J1) super.getReflected();
    }
}
