package bo;

import p111eo.AbstractC4377s;
import p156go.C5973h;
import p156go.InterfaceC5971f;

/* JADX INFO: renamed from: bo.k */
/* JADX INFO: loaded from: classes3.dex */
public class C1377k implements InterfaceC5971f {

    /* JADX INFO: renamed from: a */
    public final a f5817a;

    /* JADX INFO: renamed from: b */
    public final AbstractC4377s f5818b;

    /* JADX INFO: renamed from: c */
    public final C5973h f5819c;

    /* JADX INFO: renamed from: d */
    public boolean f5820d = false;

    /* JADX INFO: renamed from: bo.k$a */
    public enum a {
        WRAP,
        REPLACE
    }

    public C1377k(a aVar, AbstractC4377s abstractC4377s, C5973h c5973h) {
        this.f5817a = aVar;
        this.f5818b = abstractC4377s;
        this.f5819c = c5973h;
    }

    @Override // p156go.InterfaceC5971f
    /* JADX INFO: renamed from: c */
    public InterfaceC5971f mo7571c() {
        this.f5820d = true;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC4377s m7572d() {
        return this.f5818b;
    }

    /* JADX INFO: renamed from: e */
    public C5973h m7573e() {
        return this.f5819c;
    }

    /* JADX INFO: renamed from: f */
    public a m7574f() {
        return this.f5817a;
    }

    /* JADX INFO: renamed from: g */
    public boolean m7575g() {
        return this.f5820d;
    }
}
