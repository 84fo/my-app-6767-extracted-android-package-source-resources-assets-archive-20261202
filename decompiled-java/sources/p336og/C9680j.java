package p336og;

import java.io.IOException;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.C7563u;
import p272lg.EnumC7567y;
import p272lg.InterfaceC7544b0;
import p272lg.InterfaceC7568z;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9680j extends AbstractC7542a0<Number> {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7544b0 f36376b = m38781b(EnumC7567y.f28876b);

    /* JADX INFO: renamed from: a */
    public final InterfaceC7568z f36377a;

    /* JADX INFO: renamed from: og.j$a */
    public class a implements InterfaceC7544b0 {
        public a() {
        }

        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            if (c10991a.m43302c() == Number.class) {
                return C9680j.this;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: og.j$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36379a;

        static {
            int[] iArr = new int[EnumC11376b.values().length];
            f36379a = iArr;
            try {
                iArr[EnumC11376b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36379a[EnumC11376b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36379a[EnumC11376b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C9680j(InterfaceC7568z interfaceC7568z) {
        this.f36377a = interfaceC7568z;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7544b0 m38780a(InterfaceC7568z interfaceC7568z) {
        return interfaceC7568z == EnumC7567y.f28876b ? f36376b : m38781b(interfaceC7568z);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC7544b0 m38781b(InterfaceC7568z interfaceC7568z) {
        return new C9680j(interfaceC7568z).new a();
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Number read(C11375a c11375a) throws IOException {
        EnumC11376b enumC11376bMo38746Q = c11375a.mo38746Q();
        int i10 = b.f36379a[enumC11376bMo38746Q.ordinal()];
        if (i10 == 1) {
            c11375a.mo38744K();
            return null;
        }
        if (i10 == 2 || i10 == 3) {
            return this.f36377a.mo31384a(c11375a);
        }
        throw new C7563u("Expecting number, got: " + enumC11376bMo38746Q + "; at path " + c11375a.mo38756x());
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void write(C11377c c11377c, Number number) throws IOException {
        c11377c.mo38764T(number);
    }
}
