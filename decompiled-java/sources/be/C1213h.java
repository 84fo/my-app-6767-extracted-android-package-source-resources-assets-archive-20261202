package be;

import java.io.File;

/* JADX INFO: renamed from: be.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C1213h implements InterfaceC1218m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1214i f5039a;

    public C1213h(C1214i c1214i) {
        this.f5039a = c1214i;
    }

    @Override // be.InterfaceC1218m
    /* JADX INFO: renamed from: a */
    public final void mo6656a(C1219n c1219n, File file, boolean z10) {
        this.f5039a.f5041b.add(file);
        if (z10) {
            return;
        }
        this.f5039a.f5042c.set(false);
    }
}
