package p021b1;

import p297n0.C8578z3;
import p297n0.EnumC8440a0;
import p297n0.EnumC8446b0;
import p297n0.EnumC8452c0;
import p297n0.EnumC8458d0;
import p297n0.EnumC8564x;
import p297n0.EnumC8569y;
import p297n0.EnumC8574z;
import p297n0.InterfaceC8464e0;

/* JADX INFO: renamed from: b1.l */
/* JADX INFO: loaded from: classes.dex */
public class C1095l implements InterfaceC8464e0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8464e0 f4547a;

    /* JADX INFO: renamed from: b */
    public final C8578z3 f4548b;

    /* JADX INFO: renamed from: c */
    public final long f4549c;

    public C1095l(C8578z3 c8578z3, InterfaceC8464e0 interfaceC8464e0) {
        this(interfaceC8464e0, c8578z3, -1L);
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: b */
    public EnumC8458d0 mo6186b() {
        InterfaceC8464e0 interfaceC8464e0 = this.f4547a;
        return interfaceC8464e0 != null ? interfaceC8464e0.mo6186b() : EnumC8458d0.UNKNOWN;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: c */
    public C8578z3 mo6187c() {
        return this.f4548b;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: d */
    public EnumC8446b0 mo6188d() {
        InterfaceC8464e0 interfaceC8464e0 = this.f4547a;
        return interfaceC8464e0 != null ? interfaceC8464e0.mo6188d() : EnumC8446b0.UNKNOWN;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: f */
    public EnumC8564x mo6189f() {
        InterfaceC8464e0 interfaceC8464e0 = this.f4547a;
        return interfaceC8464e0 != null ? interfaceC8464e0.mo6189f() : EnumC8564x.UNKNOWN;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: g */
    public EnumC8440a0 mo6190g() {
        InterfaceC8464e0 interfaceC8464e0 = this.f4547a;
        return interfaceC8464e0 != null ? interfaceC8464e0.mo6190g() : EnumC8440a0.UNKNOWN;
    }

    @Override // p297n0.InterfaceC8464e0
    public long getTimestamp() {
        InterfaceC8464e0 interfaceC8464e0 = this.f4547a;
        if (interfaceC8464e0 != null) {
            return interfaceC8464e0.getTimestamp();
        }
        long j10 = this.f4549c;
        if (j10 != -1) {
            return j10;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: h */
    public EnumC8452c0 mo6191h() {
        InterfaceC8464e0 interfaceC8464e0 = this.f4547a;
        return interfaceC8464e0 != null ? interfaceC8464e0.mo6191h() : EnumC8452c0.UNKNOWN;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: i */
    public EnumC8574z mo6192i() {
        InterfaceC8464e0 interfaceC8464e0 = this.f4547a;
        return interfaceC8464e0 != null ? interfaceC8464e0.mo6192i() : EnumC8574z.UNKNOWN;
    }

    @Override // p297n0.InterfaceC8464e0
    /* JADX INFO: renamed from: j */
    public EnumC8569y mo6193j() {
        InterfaceC8464e0 interfaceC8464e0 = this.f4547a;
        return interfaceC8464e0 != null ? interfaceC8464e0.mo6193j() : EnumC8569y.UNKNOWN;
    }

    public C1095l(C8578z3 c8578z3, long j10) {
        this(null, c8578z3, j10);
    }

    public C1095l(InterfaceC8464e0 interfaceC8464e0, C8578z3 c8578z3, long j10) {
        this.f4547a = interfaceC8464e0;
        this.f4548b = c8578z3;
        this.f4549c = j10;
    }
}
