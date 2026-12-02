package p216jb;

import java.util.Objects;
import p457tb.C11292k;

/* JADX INFO: renamed from: jb.h */
/* JADX INFO: loaded from: classes.dex */
public final class C6821h extends AbstractRunnableC6818e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11292k f26248b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractRunnableC6818e f26249c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6828o f26250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6821h(C6828o c6828o, C11292k c11292k, C11292k c11292k2, AbstractRunnableC6818e abstractRunnableC6818e) {
        super(c11292k);
        this.f26248b = c11292k2;
        this.f26249c = abstractRunnableC6818e;
        Objects.requireNonNull(c6828o);
        this.f26250d = c6828o;
    }

    @Override // p216jb.AbstractRunnableC6818e
    /* JADX INFO: renamed from: b */
    public final void mo28771b() {
        C6828o c6828o = this.f26250d;
        synchronized (c6828o.f26262f) {
            try {
                C6828o.m28785o(c6828o, this.f26248b);
                if (c6828o.f26267k.getAndIncrement() > 0) {
                    c6828o.f26258b.m28768c("Already connected to the service.", new Object[0]);
                }
                C6828o.m28787q(c6828o, this.f26249c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
