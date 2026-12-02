package gf;

import p131ff.C5209u;
import re.C10684d0;

/* JADX INFO: renamed from: gf.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5929c {

    /* JADX INFO: renamed from: a */
    public final C5927a f23013a;

    public C5929c(C5927a c5927a) {
        this.f23013a = c5927a;
    }

    /* JADX INFO: renamed from: a */
    public static C5929c m26158a(byte[] bArr, C10684d0 c10684d0) {
        if (c10684d0 != null) {
            return new C5929c(C5927a.m26152a(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    /* JADX INFO: renamed from: b */
    public static C5929c m26159b(int i10) {
        return new C5929c(C5927a.m26152a(C5209u.m24207a(i10)));
    }

    /* JADX INFO: renamed from: c */
    public int m26160c() {
        return this.f23013a.m26154c();
    }

    /* JADX INFO: renamed from: d */
    public byte[] m26161d(C10684d0 c10684d0) {
        if (c10684d0 != null) {
            return this.f23013a.m26155d();
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}
