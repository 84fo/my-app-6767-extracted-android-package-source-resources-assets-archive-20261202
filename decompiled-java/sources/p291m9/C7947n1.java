package p291m9;

import androidx.annotation.NonNull;
import p242k9.C7042d;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C7947n1 extends AbstractC7932i1 {

    /* JADX INFO: renamed from: c */
    public final C7936k.a f29976c;

    public C7947n1(C7936k.a aVar, C11292k c11292k) {
        super(4, c11292k);
        this.f29976c = aVar;
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ void mo32544d(@NonNull C7981z c7981z, boolean z10) {
    }

    @Override // p291m9.AbstractC7958r0
    /* JADX INFO: renamed from: f */
    public final boolean mo32550f(C7934j0 c7934j0) {
        C7973w0 c7973w0 = (C7973w0) c7934j0.m32539v().get(this.f29976c);
        return c7973w0 != null && c7973w0.f30032a.m32564f();
    }

    @Override // p291m9.AbstractC7958r0
    /* JADX INFO: renamed from: g */
    public final C7042d[] mo32551g(C7934j0 c7934j0) {
        C7973w0 c7973w0 = (C7973w0) c7934j0.m32539v().get(this.f29976c);
        if (c7973w0 == null) {
            return null;
        }
        return c7973w0.f30032a.m32561c();
    }

    @Override // p291m9.AbstractC7932i1
    /* JADX INFO: renamed from: h */
    public final void mo32499h(C7934j0 c7934j0) {
        C7973w0 c7973w0 = (C7973w0) c7934j0.m32539v().remove(this.f29976c);
        if (c7973w0 == null) {
            this.f29942b.m44266e(Boolean.FALSE);
            return;
        }
        c7973w0.f30033b.mo32606b(c7934j0.m32538t(), this.f29942b);
        c7973w0.f30032a.m32559a();
    }
}
