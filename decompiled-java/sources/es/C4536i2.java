package es;

import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: es.i2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4536i2 implements InterfaceC12697d<Set<Object>> {

    /* JADX INFO: renamed from: es.i2$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final C4536i2 f18341a = new C4536i2();
    }

    /* JADX INFO: renamed from: a */
    public static C4536i2 m21802a() {
        return a.f18341a;
    }

    /* JADX INFO: renamed from: c */
    public static Set<Object> m21803c() {
        return (Set) C12701h.m48415e(C4528h2.m21671a());
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Object> get() {
        return m21803c();
    }
}
