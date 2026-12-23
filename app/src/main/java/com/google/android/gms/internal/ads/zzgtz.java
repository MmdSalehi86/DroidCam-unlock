package com.google.android.gms.internal.ads;

import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;

/* JADX INFO: loaded from: classes2.dex */
public enum zzgtz {
    JAVA_VERSION("java.version"),
    f41747VOXoBRSAa("java.vendor"),
    JAVA_VENDOR_URL("java.vendor.url"),
    JAVA_HOME("java.home"),
    JAVA_VM_SPECIFICATION_VERSION("java.vm.specification.version"),
    JAVA_VM_SPECIFICATION_VENDOR("java.vm.specification.vendor"),
    JAVA_VM_SPECIFICATION_NAME("java.vm.specification.name"),
    JAVA_VM_VERSION("java.vm.version"),
    JAVA_VM_VENDOR("java.vm.vendor"),
    JAVA_VM_NAME("java.vm.name"),
    JAVA_SPECIFICATION_VERSION(dlDaqGe.jpyKlGZvDJlPbKD),
    JAVA_SPECIFICATION_VENDOR("java.specification.vendor"),
    f41755OXoBRSAa("java.specification.name"),
    JAVA_CLASS_VERSION("java.class.version"),
    f41744OXoBRS("java.class.path"),
    JAVA_LIBRARY_PATH("java.library.path"),
    JAVA_IO_TMPDIR("java.io.tmpdir"),
    JAVA_COMPILER("java.compiler"),
    JAVA_EXT_DIRS("java.ext.dirs"),
    OS_NAME("os.name"),
    OS_ARCH("os.arch"),
    OS_VERSION("os.version"),
    FILE_SEPARATOR("file.separator"),
    PATH_SEPARATOR("path.separator"),
    LINE_SEPARATOR("line.separator"),
    USER_NAME("user.name"),
    USER_HOME("user.home"),
    USER_DIR("user.dir");


    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String f41769hKqkFVOX;

    zzgtz(String str) {
        this.f41769hKqkFVOX = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        String str = this.f41769hKqkFVOX;
        String property = System.getProperty(str);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(property).length());
        sb.append(str);
        sb.append("=");
        sb.append(property);
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m37405RSAaYb() {
        return System.getProperty(this.f41769hKqkFVOX);
    }
}
