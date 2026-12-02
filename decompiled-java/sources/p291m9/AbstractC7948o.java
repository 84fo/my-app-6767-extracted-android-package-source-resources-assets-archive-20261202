package p291m9;

import androidx.annotation.NonNull;
import p242k9.C7042d;
import p268l9.C7480a;
import p268l9.C7480a.b;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7948o<A extends C7480a.b, L> {

    /* JADX INFO: renamed from: a */
    public final C7936k f29977a;

    /* JADX INFO: renamed from: b */
    public final C7042d[] f29978b;

    /* JADX INFO: renamed from: c */
    public final boolean f29979c;

    /* JADX INFO: renamed from: d */
    public final int f29980d;

    public AbstractC7948o(@NonNull C7936k<L> c7936k, C7042d[] c7042dArr, boolean z10, int i10) {
        this.f29977a = c7936k;
        this.f29978b = c7042dArr;
        this.f29979c = z10;
        this.f29980d = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m32559a() {
        this.f29977a.m32540a();
    }

    /* JADX INFO: renamed from: b */
    public C7936k.a<L> m32560b() {
        return this.f29977a.m32541b();
    }

    /* JADX INFO: renamed from: c */
    public C7042d[] m32561c() {
        return this.f29978b;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo32562d(@NonNull A a10, @NonNull C11292k<Void> c11292k);

    /* JADX INFO: renamed from: e */
    public final int m32563e() {
        return this.f29980d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m32564f() {
        return this.f29979c;
    }
}
