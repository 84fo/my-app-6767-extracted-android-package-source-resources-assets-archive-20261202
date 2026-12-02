package be;

import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: be.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C1215j implements InterfaceC1217l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Set f5044a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1226u f5045b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1220o f5046c;

    public C1215j(C1220o c1220o, Set set, AbstractC1226u abstractC1226u) {
        this.f5046c = c1220o;
        this.f5044a = set;
        this.f5045b = abstractC1226u;
    }

    @Override // be.InterfaceC1217l
    /* JADX INFO: renamed from: a */
    public final void mo6657a(ZipFile zipFile, Set set) {
        this.f5044a.addAll(C1220o.m6658a(this.f5046c, set, this.f5045b, zipFile));
    }
}
