package p212j7;

import java.util.Collections;
import p472u7.C11670a;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.q */
/* JADX INFO: loaded from: classes3.dex */
public class C6751q<K, A> extends AbstractC6735a<K, A> {

    /* JADX INFO: renamed from: i */
    public final A f26104i;

    public C6751q(C11672c<A> c11672c) {
        this(c11672c, null);
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: c */
    public float mo28605c() {
        return 1.0f;
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: h */
    public A mo28610h() {
        C11672c<A> c11672c = this.f26041e;
        A a10 = this.f26104i;
        return c11672c.m45248b(0.0f, 0.0f, a10, a10, m28608f(), m28608f(), m28608f());
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: i */
    public A mo28611i(C11670a<K> c11670a, float f10) {
        return mo28610h();
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: l */
    public void mo28614l() {
        if (this.f26041e != null) {
            super.mo28614l();
        }
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: n */
    public void mo28616n(float f10) {
        this.f26040d = f10;
    }

    public C6751q(C11672c<A> c11672c, A a10) {
        super(Collections.EMPTY_LIST);
        m28617o(c11672c);
        this.f26104i = a10;
    }
}
