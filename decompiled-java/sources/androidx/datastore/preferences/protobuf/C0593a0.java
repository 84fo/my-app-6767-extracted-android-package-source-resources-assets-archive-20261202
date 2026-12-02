package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C0593a0 extends IOException {

    /* JADX INFO: renamed from: a */
    public InterfaceC0644r0 f2498a;

    /* JADX INFO: renamed from: b */
    public boolean f2499b;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a0$a */
    public static class a extends C0593a0 {
        public a(String str) {
            super(str);
        }
    }

    public C0593a0(String str) {
        super(str);
        this.f2498a = null;
    }

    /* JADX INFO: renamed from: b */
    public static C0593a0 m2578b() {
        return new C0593a0("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: c */
    public static C0593a0 m2579c() {
        return new C0593a0("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: d */
    public static C0593a0 m2580d() {
        return new C0593a0("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: e */
    public static a m2581e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: f */
    public static C0593a0 m2582f() {
        return new C0593a0("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: g */
    public static C0593a0 m2583g() {
        return new C0593a0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: h */
    public static C0593a0 m2584h() {
        return new C0593a0("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: i */
    public static C0593a0 m2585i() {
        return new C0593a0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    /* JADX INFO: renamed from: l */
    public static C0593a0 m2586l() {
        return new C0593a0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: m */
    public static C0593a0 m2587m() {
        return new C0593a0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    public boolean m2588a() {
        return this.f2499b;
    }

    /* JADX INFO: renamed from: j */
    public void m2589j() {
        this.f2499b = true;
    }

    /* JADX INFO: renamed from: k */
    public C0593a0 m2590k(InterfaceC0644r0 interfaceC0644r0) {
        this.f2498a = interfaceC0644r0;
        return this;
    }

    public C0593a0(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f2498a = null;
    }
}
