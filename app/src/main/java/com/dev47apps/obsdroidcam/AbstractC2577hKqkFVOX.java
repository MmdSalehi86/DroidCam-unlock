package com.dev47apps.obsdroidcam;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㽽ÅㅼÃ㦫Ä㗶ïᢀÝቔhሙô㱺KⲙÏ㨄Âᆪq㥈Í㮩kᙤFᨶVᎀçᚻOẴÕ㬗ØᣏX, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2577hKqkFVOX implements Serializable, E1 {
    public static final Object NO_RECEIVER = zyhKqkFVOX.f23580hKqkFVOX;
    public final boolean isTopLevel;
    public final String name;
    public final Class owner;
    public final Object receiver;
    public transient E1 reflected;
    public final String signature;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㽽ÅㅼÃ㦫Ä㗶ïᢀÝቔhሙô㱺KⲙÏ㨄Âᆪq㥈Í㮩kᙤFᨶVᎀçᚻOẴÕ㬗ØᣏX$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX implements Serializable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public static final zyhKqkFVOX f23580hKqkFVOX = new zyhKqkFVOX();
    }

    public AbstractC2577hKqkFVOX(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // com.dev47apps.obsdroidcam.E1
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // com.dev47apps.obsdroidcam.E1
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public E1 compute() {
        E1 e1 = this.reflected;
        if (e1 != null) {
            return e1;
        }
        E1 e1ComputeReflected = computeReflected();
        this.reflected = e1ComputeReflected;
        return e1ComputeReflected;
    }

    public abstract E1 computeReflected();

    @Override // com.dev47apps.obsdroidcam.D1
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public I1 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? AbstractC0399af.m19659ixm(cls) : AbstractC0399af.m19654EcrQTnpuWeUzy(cls);
    }

    @Override // com.dev47apps.obsdroidcam.E1
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public E1 getReflected() {
        E1 e1Compute = compute();
        if (e1Compute != this) {
            return e1Compute;
        }
        throw new C0736i2();
    }

    @Override // com.dev47apps.obsdroidcam.E1
    public T1 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // com.dev47apps.obsdroidcam.E1
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // com.dev47apps.obsdroidcam.E1
    public W1 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // com.dev47apps.obsdroidcam.E1
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // com.dev47apps.obsdroidcam.E1
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // com.dev47apps.obsdroidcam.E1
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
