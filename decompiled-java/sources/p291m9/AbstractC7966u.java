package p291m9;

import androidx.annotation.NonNull;
import p242k9.C7042d;
import p268l9.C7480a;
import p268l9.C7480a.b;
import p329o9.C9177s;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7966u<A extends C7480a.b, ResultT> {

    /* JADX INFO: renamed from: a */
    public final C7042d[] f30017a;

    /* JADX INFO: renamed from: b */
    public final boolean f30018b;

    /* JADX INFO: renamed from: c */
    public final int f30019c;

    /* JADX INFO: renamed from: m9.u$a */
    public static class a<A extends C7480a.b, ResultT> {

        /* JADX INFO: renamed from: a */
        public InterfaceC7954q f30020a;

        /* JADX INFO: renamed from: c */
        public C7042d[] f30022c;

        /* JADX INFO: renamed from: b */
        public boolean f30021b = true;

        /* JADX INFO: renamed from: d */
        public int f30023d = 0;

        public /* synthetic */ a(C7929h1 c7929h1) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public AbstractC7966u<A, ResultT> m32597a() {
            C9177s.m37497b(this.f30020a != null, "execute parameter required");
            return new C7926g1(this, this.f30022c, this.f30021b, this.f30023d);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a<A, ResultT> m32598b(@NonNull InterfaceC7954q<A, C11292k<ResultT>> interfaceC7954q) {
            this.f30020a = interfaceC7954q;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a<A, ResultT> m32599c(boolean z10) {
            this.f30021b = z10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a<A, ResultT> m32600d(@NonNull C7042d... c7042dArr) {
            this.f30022c = c7042dArr;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: e */
        public a<A, ResultT> m32601e(int i10) {
            this.f30023d = i10;
            return this;
        }
    }

    public AbstractC7966u(C7042d[] c7042dArr, boolean z10, int i10) {
        this.f30017a = c7042dArr;
        boolean z11 = false;
        if (c7042dArr != null && z10) {
            z11 = true;
        }
        this.f30018b = z11;
        this.f30019c = i10;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static <A extends C7480a.b, ResultT> a<A, ResultT> m32592c() {
        return new a<>(null);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo32482d(@NonNull A a10, @NonNull C11292k<ResultT> c11292k);

    /* JADX INFO: renamed from: e */
    public boolean m32593e() {
        return this.f30018b;
    }

    /* JADX INFO: renamed from: f */
    public final int m32594f() {
        return this.f30019c;
    }

    /* JADX INFO: renamed from: g */
    public final C7042d[] m32595g() {
        return this.f30017a;
    }
}
