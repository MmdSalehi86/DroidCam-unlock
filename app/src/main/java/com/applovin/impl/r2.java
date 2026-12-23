package com.applovin.impl;

import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;

/* JADX INFO: loaded from: classes.dex */
public class r2 {
    private String a;
    private String b;
    private int c;
    private int d;

    public static class a {
        private String a;
        private String b;
        private int c;
        private int d;

        public r2 a() {
            return new r2(this.a, this.b, this.c, this.d);
        }

        public a b(int i) {
            this.c = i;
            return this;
        }

        public String toString() {
            return "LicenseVerificationObject.LicenseVerificationObjectBuilder(signedData=" + this.a + ", signature=" + this.b + ", responseCode=" + this.c + ", nonce=" + this.d + ")";
        }

        public a a(int i) {
            this.d = i;
            return this;
        }

        public a b(String str) {
            this.a = str;
            return this;
        }

        public a a(String str) {
            this.b = str;
            return this;
        }
    }

    public r2(String str, String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    public boolean a(Object obj) {
        return obj instanceof r2;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return this.b;
    }

    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        if (!r2Var.a(this) || c() != r2Var.c() || b() != r2Var.b()) {
            return false;
        }
        String strE = e();
        String strE2 = r2Var.e();
        if (strE != null ? !strE.equals(strE2) : strE2 != null) {
            return false;
        }
        String strD = d();
        String strD2 = r2Var.d();
        return strD != null ? strD.equals(strD2) : strD2 == null;
    }

    public int hashCode() {
        int iC = ((c() + 59) * 59) + b();
        String strE = e();
        int iHashCode = (iC * 59) + (strE == null ? 43 : strE.hashCode());
        String strD = d();
        return (iHashCode * 59) + (strD != null ? strD.hashCode() : 43);
    }

    public static a a() {
        return new a();
    }

    public String toString() {
        return "LicenseVerificationObject(signedData=" + e() + GbCuehJmsKna.gxLlaSWUYAkmBe + d() + ", responseCode=" + c() + ", nonce=" + b() + ")";
    }
}
