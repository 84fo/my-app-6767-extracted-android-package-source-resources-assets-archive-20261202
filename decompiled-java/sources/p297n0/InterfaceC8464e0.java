package p297n0;

import android.hardware.camera2.CaptureResult;
import p353p0.C9827i;

/* JADX INFO: renamed from: n0.e0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8464e0 {

    /* JADX INFO: renamed from: n0.e0$a */
    public static final class a implements InterfaceC8464e0 {
        /* JADX INFO: renamed from: k */
        public static InterfaceC8464e0 m34788k() {
            return new a();
        }

        @Override // p297n0.InterfaceC8464e0
        /* JADX INFO: renamed from: b */
        public EnumC8458d0 mo6186b() {
            return EnumC8458d0.UNKNOWN;
        }

        @Override // p297n0.InterfaceC8464e0
        /* JADX INFO: renamed from: c */
        public C8578z3 mo6187c() {
            return C8578z3.m35276b();
        }

        @Override // p297n0.InterfaceC8464e0
        /* JADX INFO: renamed from: d */
        public EnumC8446b0 mo6188d() {
            return EnumC8446b0.UNKNOWN;
        }

        @Override // p297n0.InterfaceC8464e0
        /* JADX INFO: renamed from: e */
        public CaptureResult mo34787e() {
            return null;
        }

        @Override // p297n0.InterfaceC8464e0
        /* JADX INFO: renamed from: f */
        public EnumC8564x mo6189f() {
            return EnumC8564x.UNKNOWN;
        }

        @Override // p297n0.InterfaceC8464e0
        /* JADX INFO: renamed from: g */
        public EnumC8440a0 mo6190g() {
            return EnumC8440a0.UNKNOWN;
        }

        @Override // p297n0.InterfaceC8464e0
        public long getTimestamp() {
            return -1L;
        }

        @Override // p297n0.InterfaceC8464e0
        /* JADX INFO: renamed from: h */
        public EnumC8452c0 mo6191h() {
            return EnumC8452c0.UNKNOWN;
        }

        @Override // p297n0.InterfaceC8464e0
        /* JADX INFO: renamed from: i */
        public EnumC8574z mo6192i() {
            return EnumC8574z.UNKNOWN;
        }

        @Override // p297n0.InterfaceC8464e0
        /* JADX INFO: renamed from: j */
        public EnumC8569y mo6193j() {
            return EnumC8569y.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: a */
    default void mo34786a(C9827i.b bVar) {
        bVar.m39337g(mo6186b());
    }

    /* JADX INFO: renamed from: b */
    EnumC8458d0 mo6186b();

    /* JADX INFO: renamed from: c */
    C8578z3 mo6187c();

    /* JADX INFO: renamed from: d */
    EnumC8446b0 mo6188d();

    /* JADX INFO: renamed from: e */
    default CaptureResult mo34787e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    EnumC8564x mo6189f();

    /* JADX INFO: renamed from: g */
    EnumC8440a0 mo6190g();

    long getTimestamp();

    /* JADX INFO: renamed from: h */
    EnumC8452c0 mo6191h();

    /* JADX INFO: renamed from: i */
    EnumC8574z mo6192i();

    /* JADX INFO: renamed from: j */
    EnumC8569y mo6193j();
}
