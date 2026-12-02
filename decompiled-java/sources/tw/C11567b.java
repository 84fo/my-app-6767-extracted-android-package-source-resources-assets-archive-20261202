package tw;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import mv.AbstractC8399g0;
import mv.C8389b0;
import p115ew.C4722e;
import p115ew.InterfaceC4724f;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p445sw.InterfaceC11141h;
import tg.C11377c;

/* JADX INFO: renamed from: tw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C11567b<T> implements InterfaceC11141h<T, AbstractC8399g0> {

    /* JADX INFO: renamed from: d */
    public static final C8389b0 f42359d = C8389b0.m34183e("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: a */
    public final C7548f f42360a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7542a0<T> f42361b;

    /* JADX INFO: renamed from: c */
    public final boolean f42362c;

    public C11567b(C7548f c7548f, AbstractC7542a0<T> abstractC7542a0, boolean z10) {
        this.f42360a = c7548f;
        this.f42361b = abstractC7542a0;
        this.f42362c = z10;
    }

    /* JADX INFO: renamed from: c */
    public static <T> void m44963c(InterfaceC4724f interfaceC4724f, C7548f c7548f, AbstractC7542a0<T> abstractC7542a0, T t8) throws IOException {
        C11377c c11377cM31301q = c7548f.m31301q(new OutputStreamWriter(interfaceC4724f.mo22412q3(), StandardCharsets.UTF_8));
        abstractC7542a0.write(c11377cM31301q, t8);
        c11377cM31301q.close();
    }

    @Override // p445sw.InterfaceC11141h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC8399g0 mo43814a(T t8) throws IOException {
        if (this.f42362c) {
            return new C11569d(this.f42360a, this.f42361b, t8);
        }
        C4722e c4722e = new C4722e();
        m44963c(c4722e, this.f42360a, this.f42361b, t8);
        return AbstractC8399g0.m34405c(f42359d, c4722e.mo22371J2());
    }
}
