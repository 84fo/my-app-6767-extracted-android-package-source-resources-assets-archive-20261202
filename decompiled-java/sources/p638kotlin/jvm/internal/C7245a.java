package p638kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: renamed from: kotlin.jvm.internal.a */
/* JADX INFO: loaded from: classes2.dex */
public class C7245a implements InterfaceC7261i, Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f28145a;

    /* JADX INFO: renamed from: b */
    public final Class f28146b;

    /* JADX INFO: renamed from: c */
    public final String f28147c;

    /* JADX INFO: renamed from: d */
    public final String f28148d;

    /* JADX INFO: renamed from: e */
    public final boolean f28149e;

    /* JADX INFO: renamed from: f */
    public final int f28150f;

    /* JADX INFO: renamed from: g */
    public final int f28151g;

    public C7245a(int i10, Class cls, String str, String str2, int i11) {
        this(i10, AbstractC7251d.NO_RECEIVER, cls, str, str2, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7245a)) {
            return false;
        }
        C7245a c7245a = (C7245a) obj;
        return this.f28149e == c7245a.f28149e && this.f28150f == c7245a.f28150f && this.f28151g == c7245a.f28151g && Intrinsics.m30301c(this.f28145a, c7245a.f28145a) && Intrinsics.m30301c(this.f28146b, c7245a.f28146b) && this.f28147c.equals(c7245a.f28147c) && this.f28148d.equals(c7245a.f28148d);
    }

    @Override // p638kotlin.jvm.internal.InterfaceC7261i
    public int getArity() {
        return this.f28150f;
    }

    public int hashCode() {
        Object obj = this.f28145a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f28146b;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f28147c.hashCode()) * 31) + this.f28148d.hashCode()) * 31) + (this.f28149e ? 1231 : 1237)) * 31) + this.f28150f) * 31) + this.f28151g;
    }

    public String toString() {
        return C7252d0.m30330i(this);
    }

    public C7245a(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f28145a = obj;
        this.f28146b = cls;
        this.f28147c = str;
        this.f28148d = str2;
        this.f28149e = (i11 & 1) == 1;
        this.f28150f = i10;
        this.f28151g = i11 >> 1;
    }
}
