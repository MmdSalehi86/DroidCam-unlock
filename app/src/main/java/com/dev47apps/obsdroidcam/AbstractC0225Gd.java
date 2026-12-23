package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0225Gd extends AbstractC2577hKqkFVOX implements R1 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean f16912hKqkFVOX;

    public AbstractC0225Gd(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.f16912hKqkFVOX = (i & 2) == 2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2577hKqkFVOX
    public E1 compute() {
        return this.f16912hKqkFVOX ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0225Gd) {
            AbstractC0225Gd abstractC0225Gd = (AbstractC0225Gd) obj;
            return getOwner().equals(abstractC0225Gd.getOwner()) && getName().equals(abstractC0225Gd.getName()) && getSignature().equals(abstractC0225Gd.getSignature()) && N.m18265EcrQTnpuWeUzy(getBoundReceiver(), abstractC0225Gd.getBoundReceiver());
        }
        if (obj instanceof R1) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public String toString() {
        E1 e1Compute = compute();
        if (e1Compute != this) {
            return e1Compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2577hKqkFVOX
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public R1 getReflected() {
        if (this.f16912hKqkFVOX) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (R1) super.getReflected();
    }
}
