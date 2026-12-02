package p021b1;

import java.util.UUID;
import p297n0.C8455c3;
import p297n0.C8567x2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8562w2;
import p433s0.InterfaceC10869q;

/* JADX INFO: renamed from: b1.h */
/* JADX INFO: loaded from: classes.dex */
public class C1091h implements InterfaceC8492i4.b<C1090g, C1092i, C1091h> {

    /* JADX INFO: renamed from: a */
    public final C8567x2 f4527a;

    public C1091h() {
        this(C8567x2.m35219k0());
    }

    @Override // p144g0.InterfaceC5530l0
    /* JADX INFO: renamed from: a */
    public InterfaceC8562w2 mo6136a() {
        return this.f4527a;
    }

    @Override // p297n0.InterfaceC8492i4.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1092i mo6140e() {
        return new C1092i(C8455c3.m34736j0(this.f4527a));
    }

    /* JADX INFO: renamed from: c */
    public C1091h m6138c(InterfaceC8498j4.b bVar) {
        mo6136a().mo35187G(InterfaceC8492i4.f32464G, bVar);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C1091h m6139d(Class<C1090g> cls) {
        mo6136a().mo35187G(InterfaceC10869q.f40280N, cls);
        if (mo6136a().mo34744h(InterfaceC10869q.f40279M, null) == null) {
            m6141f(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C1091h m6141f(String str) {
        mo6136a().mo35187G(InterfaceC10869q.f40279M, str);
        return this;
    }

    public C1091h(C8567x2 c8567x2) {
        this.f4527a = c8567x2;
        Class cls = (Class) c8567x2.mo34744h(InterfaceC10869q.f40280N, null);
        if (cls == null || cls.equals(C1090g.class)) {
            m6138c(InterfaceC8498j4.b.STREAM_SHARING);
            m6139d(C1090g.class);
            return;
        }
        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
    }
}
