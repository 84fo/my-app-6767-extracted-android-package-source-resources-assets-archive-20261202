package p291m9;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: m9.y1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7980y1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7930i f30044a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f30045b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7983z1 f30046c;

    public RunnableC7980y1(C7983z1 c7983z1, C7930i c7930i, String str) {
        this.f30044a = c7930i;
        this.f30045b = str;
        Objects.requireNonNull(c7983z1);
        this.f30046c = c7983z1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        C7983z1 c7983z1 = this.f30046c;
        if (c7983z1.m32626k() > 0) {
            C7930i c7930i = this.f30044a;
            if (c7983z1.m32627l() != null) {
                bundle = c7983z1.m32627l().getBundle(this.f30045b);
            } else {
                bundle = null;
            }
            c7930i.mo32492f(bundle);
        }
        if (c7983z1.m32626k() >= 2) {
            this.f30044a.mo32417j();
        }
        if (c7983z1.m32626k() >= 3) {
            this.f30044a.mo32416h();
        }
        if (c7983z1.m32626k() >= 4) {
            this.f30044a.mo32418k();
        }
        if (c7983z1.m32626k() >= 5) {
            this.f30044a.m32493g();
        }
    }
}
