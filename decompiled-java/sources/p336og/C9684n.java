package p336og;

import java.io.IOException;
import java.util.Objects;
import ng.C8695h0;
import p272lg.AbstractC7542a0;
import p272lg.AbstractC7554l;
import p272lg.C7548f;
import p272lg.InterfaceC7544b0;
import p272lg.InterfaceC7552j;
import p272lg.InterfaceC7553k;
import p272lg.InterfaceC7561s;
import p272lg.InterfaceC7562t;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;

/* JADX INFO: renamed from: og.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C9684n<T> extends AbstractC9683m<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7562t<T> f36410a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7553k<T> f36411b;

    /* JADX INFO: renamed from: c */
    public final C7548f f36412c;

    /* JADX INFO: renamed from: d */
    public final C10991a<T> f36413d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC7544b0 f36414e;

    /* JADX INFO: renamed from: f */
    public final C9684n<T>.b f36415f;

    /* JADX INFO: renamed from: g */
    public final boolean f36416g;

    /* JADX INFO: renamed from: h */
    public volatile AbstractC7542a0<T> f36417h;

    /* JADX INFO: renamed from: og.n$b */
    public final class b implements InterfaceC7561s, InterfaceC7552j {
        public b() {
        }
    }

    /* JADX INFO: renamed from: og.n$c */
    public static final class c implements InterfaceC7544b0 {

        /* JADX INFO: renamed from: a */
        public final C10991a<?> f36419a;

        /* JADX INFO: renamed from: b */
        public final boolean f36420b;

        /* JADX INFO: renamed from: c */
        public final Class<?> f36421c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC7562t<?> f36422d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC7553k<?> f36423e;

        public c(Object obj, C10991a<?> c10991a, boolean z10, Class<?> cls) {
            InterfaceC7562t<?> interfaceC7562t = obj instanceof InterfaceC7562t ? (InterfaceC7562t) obj : null;
            this.f36422d = interfaceC7562t;
            InterfaceC7553k<?> interfaceC7553k = obj instanceof InterfaceC7553k ? (InterfaceC7553k) obj : null;
            this.f36423e = interfaceC7553k;
            if (interfaceC7562t != null || interfaceC7553k != null) {
                this.f36419a = c10991a;
                this.f36420b = z10;
                this.f36421c = cls;
            } else {
                Objects.requireNonNull(obj);
                throw new IllegalArgumentException("Type adapter " + obj.getClass().getName() + " must implement JsonSerializer or JsonDeserializer");
            }
        }

        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            boolean zIsAssignableFrom;
            C10991a<?> c10991a2 = this.f36419a;
            if (c10991a2 != null) {
                zIsAssignableFrom = c10991a2.equals(c10991a) || (this.f36420b && this.f36419a.m43303d() == c10991a.m43302c());
            } else {
                zIsAssignableFrom = this.f36421c.isAssignableFrom(c10991a.m43302c());
            }
            if (zIsAssignableFrom) {
                return new C9684n(this.f36422d, this.f36423e, c7548f, c10991a, this);
            }
            return null;
        }
    }

    public C9684n(InterfaceC7562t<T> interfaceC7562t, InterfaceC7553k<T> interfaceC7553k, C7548f c7548f, C10991a<T> c10991a, InterfaceC7544b0 interfaceC7544b0, boolean z10) {
        this.f36415f = new b();
        this.f36410a = interfaceC7562t;
        this.f36411b = interfaceC7553k;
        this.f36412c = c7548f;
        this.f36413d = c10991a;
        this.f36414e = interfaceC7544b0;
        this.f36416g = z10;
    }

    /* JADX INFO: renamed from: b */
    private AbstractC7542a0<T> m38805b() {
        AbstractC7542a0<T> abstractC7542a0 = this.f36417h;
        if (abstractC7542a0 != null) {
            return abstractC7542a0;
        }
        AbstractC7542a0<T> abstractC7542a0M31299n = this.f36412c.m31299n(this.f36414e, this.f36413d);
        this.f36417h = abstractC7542a0M31299n;
        return abstractC7542a0M31299n;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC7544b0 m38806c(C10991a<?> c10991a, Object obj) {
        return new c(obj, c10991a, c10991a.m43303d() == c10991a.m43302c(), null);
    }

    @Override // p336og.AbstractC9683m
    /* JADX INFO: renamed from: a */
    public AbstractC7542a0<T> mo31322a() {
        return this.f36410a != null ? this : m38805b();
    }

    @Override // p272lg.AbstractC7542a0
    public T read(C11375a c11375a) {
        if (this.f36411b == null) {
            return m38805b().read(c11375a);
        }
        AbstractC7554l abstractC7554lM35641a = C8695h0.m35641a(c11375a);
        if (this.f36416g && abstractC7554lM35641a.m31351n()) {
            return null;
        }
        return this.f36411b.m31346a(abstractC7554lM35641a, this.f36413d.m43303d(), this.f36415f);
    }

    @Override // p272lg.AbstractC7542a0
    public void write(C11377c c11377c, T t8) throws IOException {
        InterfaceC7562t<T> interfaceC7562t = this.f36410a;
        if (interfaceC7562t == null) {
            m38805b().write(c11377c, t8);
        } else if (this.f36416g && t8 == null) {
            c11377c.mo38775s();
        } else {
            C8695h0.m35642b(interfaceC7562t.m31378a(t8, this.f36413d.m43303d(), this.f36415f), c11377c);
        }
    }

    public C9684n(InterfaceC7562t<T> interfaceC7562t, InterfaceC7553k<T> interfaceC7553k, C7548f c7548f, C10991a<T> c10991a, InterfaceC7544b0 interfaceC7544b0) {
        this(interfaceC7562t, interfaceC7553k, c7548f, c10991a, interfaceC7544b0, true);
    }
}
