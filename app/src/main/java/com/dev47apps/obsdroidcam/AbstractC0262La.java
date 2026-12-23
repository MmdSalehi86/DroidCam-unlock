package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.La, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0262La {
    public Object value;

    public AbstractC0262La(Object obj) {
        this.value = obj;
    }

    public abstract void afterChange(R1 r1, Object obj, Object obj2);

    public boolean beforeChange(R1 r1, Object obj, Object obj2) {
        N.m18278jtfZsNJMlC(r1, "property");
        return true;
    }

    public Object getValue(Object obj, R1 r1) {
        N.m18278jtfZsNJMlC(r1, "property");
        return this.value;
    }

    public void setValue(Object obj, R1 r1, Object obj2) {
        N.m18278jtfZsNJMlC(r1, "property");
        Object obj3 = this.value;
        if (beforeChange(r1, obj3, obj2)) {
            this.value = obj2;
            afterChange(r1, obj3, obj2);
        }
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
