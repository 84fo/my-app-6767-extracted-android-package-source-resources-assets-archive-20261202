package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.b0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2768b0 extends IOException {

    /* JADX INFO: renamed from: a */
    public InterfaceC2819s0 f10873a;

    /* JADX INFO: renamed from: b */
    public boolean f10874b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.b0$a */
    public static class a extends C2768b0 {
        public a(String str) {
            super(str);
        }
    }

    public C2768b0(String str) {
        super(str);
        this.f10873a = null;
    }

    /* JADX INFO: renamed from: b */
    public static C2768b0 m13754b() {
        return new C2768b0("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: c */
    public static C2768b0 m13755c() {
        return new C2768b0("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: d */
    public static C2768b0 m13756d() {
        return new C2768b0("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: e */
    public static a m13757e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: f */
    public static C2768b0 m13758f() {
        return new C2768b0("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: g */
    public static C2768b0 m13759g() {
        return new C2768b0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: h */
    public static C2768b0 m13760h() {
        return new C2768b0("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: i */
    public static C2768b0 m13761i() {
        return new C2768b0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    /* JADX INFO: renamed from: l */
    public static C2768b0 m13762l() {
        return new C2768b0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: m */
    public static C2768b0 m13763m() {
        return new C2768b0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    public boolean m13764a() {
        return this.f10874b;
    }

    /* JADX INFO: renamed from: j */
    public void m13765j() {
        this.f10874b = true;
    }

    /* JADX INFO: renamed from: k */
    public C2768b0 m13766k(InterfaceC2819s0 interfaceC2819s0) {
        this.f10873a = interfaceC2819s0;
        return this;
    }

    public C2768b0(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f10873a = null;
    }
}
