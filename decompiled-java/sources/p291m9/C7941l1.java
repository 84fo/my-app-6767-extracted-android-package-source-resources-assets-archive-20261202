package p291m9;

import androidx.annotation.NonNull;
import p242k9.C7042d;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C7941l1 extends AbstractC7932i1 {

    /* JADX INFO: renamed from: c */
    public final C7973w0 f29964c;

    public C7941l1(C7973w0 c7973w0, C11292k c11292k) {
        super(3, c11292k);
        this.f29964c = c7973w0;
    }

    @Override // p291m9.AbstractC7950o1
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ void mo32544d(@NonNull C7981z c7981z, boolean z10) {
    }

    @Override // p291m9.AbstractC7958r0
    /* JADX INFO: renamed from: f */
    public final boolean mo32550f(C7934j0 c7934j0) {
        return this.f29964c.f30032a.m32564f();
    }

    @Override // p291m9.AbstractC7958r0
    /* JADX INFO: renamed from: g */
    public final C7042d[] mo32551g(C7934j0 c7934j0) {
        return this.f29964c.f30032a.m32561c();
    }

    @Override // p291m9.AbstractC7932i1
    /* JADX INFO: renamed from: h */
    public final void mo32499h(C7934j0 c7934j0) {
        this.f29964c.f30032a.mo32562d(c7934j0.m32538t(), this.f29942b);
        C7936k.a aVarM32560b = this.f29964c.f30032a.m32560b();
        if (aVarM32560b != null) {
            c7934j0.m32539v().put(aVarM32560b, this.f29964c);
        }
    }
}
