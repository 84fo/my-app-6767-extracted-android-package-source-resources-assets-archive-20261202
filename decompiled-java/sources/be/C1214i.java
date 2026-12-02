package be;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: be.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C1214i implements InterfaceC1217l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1226u f5040a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Set f5041b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AtomicBoolean f5042c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1220o f5043d;

    public C1214i(C1220o c1220o, AbstractC1226u abstractC1226u, Set set, AtomicBoolean atomicBoolean) {
        this.f5043d = c1220o;
        this.f5040a = abstractC1226u;
        this.f5041b = set;
        this.f5042c = atomicBoolean;
    }

    @Override // be.InterfaceC1217l
    /* JADX INFO: renamed from: a */
    public final void mo6657a(ZipFile zipFile, Set set) {
        this.f5043d.m6663f(this.f5040a, set, new C1213h(this));
    }
}
