package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2250x0 extends AbstractC1902e1 {

    /* JADX INFO: renamed from: b */
    public final String f8991b;

    /* JADX INFO: renamed from: c */
    public final int f8992c;

    /* JADX INFO: renamed from: d */
    public final int f8993d;

    public /* synthetic */ C2250x0(String str, boolean z10, int i10, InterfaceC2196u0 interfaceC2196u0, InterfaceC2214v0 interfaceC2214v0, int i11, byte[] bArr) {
        this.f8991b = str;
        this.f8992c = i10;
        this.f8993d = i11;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1902e1
    /* JADX INFO: renamed from: a */
    public final String mo10315a() {
        return this.f8991b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1902e1
    /* JADX INFO: renamed from: b */
    public final boolean mo10316b() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1902e1
    /* JADX INFO: renamed from: c */
    public final InterfaceC2196u0 mo10317c() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1902e1
    /* JADX INFO: renamed from: d */
    public final InterfaceC2214v0 mo10318d() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1902e1
    /* JADX INFO: renamed from: e */
    public final int mo10319e() {
        return this.f8992c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1902e1) {
            AbstractC1902e1 abstractC1902e1 = (AbstractC1902e1) obj;
            if (this.f8991b.equals(abstractC1902e1.mo10315a())) {
                abstractC1902e1.mo10316b();
                int i10 = this.f8992c;
                int iMo10319e = abstractC1902e1.mo10319e();
                if (i10 == 0) {
                    throw null;
                }
                if (i10 == iMo10319e) {
                    abstractC1902e1.mo10317c();
                    abstractC1902e1.mo10318d();
                    int i11 = this.f8993d;
                    int iMo10320f = abstractC1902e1.mo10320f();
                    if (i11 == 0) {
                        throw null;
                    }
                    if (iMo10320f == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1902e1
    /* JADX INFO: renamed from: f */
    public final int mo10320f() {
        return this.f8993d;
    }

    public final int hashCode() {
        int iHashCode = this.f8991b.hashCode() ^ 1000003;
        int i10 = this.f8992c;
        if (i10 == 0) {
            throw null;
        }
        int i11 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i10;
        if (this.f8993d != 0) {
            return (i11 * 583896283) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        String str;
        int i10 = this.f8992c;
        if (i10 == 1) {
            str = "ALL_CHECKS";
        } else if (i10 == 2) {
            str = "SKIP_COMPLIANCE_CHECK";
        } else if (i10 != 3) {
            str = i10 != 4 ? "null" : "NO_CHECKS";
        } else {
            str = "SKIP_SECURITY_CHECK";
        }
        String str2 = this.f8993d == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.f8991b;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 73 + str.length() + 91 + str2.length() + 1);
        sb2.append("FileComplianceOptions{fileOwner=");
        sb2.append(str3);
        sb2.append(", hasDifferentDmaOwner=false, fileChecks=");
        sb2.append(str);
        sb2.append(", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=");
        sb2.append(str2);
        sb2.append("}");
        return sb2.toString();
    }
}
