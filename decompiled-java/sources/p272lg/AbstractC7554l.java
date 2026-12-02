package p272lg;

import java.io.IOException;
import ng.C8695h0;
import tg.C11377c;

/* JADX INFO: renamed from: lg.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7554l {
    @Deprecated
    public AbstractC7554l() {
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC7554l mo31335a();

    /* JADX INFO: renamed from: b */
    public boolean mo31336b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: c */
    public double mo31337c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: d */
    public float mo31338d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: e */
    public int mo31339e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: f */
    public C7551i m31347f() {
        if (m31350m()) {
            return (C7551i) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* JADX INFO: renamed from: g */
    public C7557o m31348g() {
        if (m31352q()) {
            return (C7557o) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* JADX INFO: renamed from: h */
    public C7560r m31349h() {
        if (m31353t()) {
            return (C7560r) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* JADX INFO: renamed from: i */
    public long mo31340i() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: j */
    public Number mo31341j() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: l */
    public String mo31342l() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: m */
    public boolean m31350m() {
        return this instanceof C7551i;
    }

    /* JADX INFO: renamed from: n */
    public boolean m31351n() {
        return this instanceof C7556n;
    }

    /* JADX INFO: renamed from: q */
    public boolean m31352q() {
        return this instanceof C7557o;
    }

    /* JADX INFO: renamed from: t */
    public boolean m31353t() {
        return this instanceof C7560r;
    }

    public String toString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            C11377c c11377c = new C11377c(C8695h0.m35643c(sb2));
            c11377c.m44481K(EnumC7566x.LENIENT);
            C8695h0.m35642b(this, c11377c);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
