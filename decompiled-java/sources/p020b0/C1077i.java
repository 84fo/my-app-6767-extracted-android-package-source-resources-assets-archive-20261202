package p020b0;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: renamed from: b0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1077i {

    /* JADX INFO: renamed from: a */
    public final a f4474a;

    /* JADX INFO: renamed from: b0.i$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo6018a(long j10);

        /* JADX INFO: renamed from: b */
        void mo6019b(Surface surface);

        /* JADX INFO: renamed from: c */
        void mo6020c(long j10);

        /* JADX INFO: renamed from: d */
        void mo6021d(String str);

        /* JADX INFO: renamed from: e */
        String mo6022e();

        /* JADX INFO: renamed from: f */
        void mo6023f();

        /* JADX INFO: renamed from: g */
        void mo6024g(int i10);

        Surface getSurface();

        /* JADX INFO: renamed from: h */
        Object mo6025h();
    }

    public C1077i(int i10, Surface surface) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.f4474a = new C1081m(i10, surface);
        } else if (i11 >= 28) {
            this.f4474a = new C1080l(i10, surface);
        } else {
            this.f4474a = new C1079k(i10, surface);
        }
    }

    /* JADX INFO: renamed from: j */
    public static C1077i m6008j(Object obj) {
        a aVarM6027j;
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            aVarM6027j = C1081m.m6028k((OutputConfiguration) obj);
        } else {
            aVarM6027j = i10 >= 28 ? C1080l.m6027j((OutputConfiguration) obj) : C1079k.m6026i((OutputConfiguration) obj);
        }
        if (aVarM6027j == null) {
            return null;
        }
        return new C1077i(aVarM6027j);
    }

    /* JADX INFO: renamed from: a */
    public void m6009a(Surface surface) {
        this.f4474a.mo6019b(surface);
    }

    /* JADX INFO: renamed from: b */
    public void m6010b() {
        this.f4474a.mo6023f();
    }

    /* JADX INFO: renamed from: c */
    public String m6011c() {
        return this.f4474a.mo6022e();
    }

    /* JADX INFO: renamed from: d */
    public Surface m6012d() {
        return this.f4474a.getSurface();
    }

    /* JADX INFO: renamed from: e */
    public void m6013e(long j10) {
        this.f4474a.mo6020c(j10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1077i) {
            return this.f4474a.equals(((C1077i) obj).f4474a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m6014f(int i10) {
        this.f4474a.mo6024g(i10);
    }

    /* JADX INFO: renamed from: g */
    public void m6015g(String str) {
        this.f4474a.mo6021d(str);
    }

    /* JADX INFO: renamed from: h */
    public void m6016h(long j10) {
        this.f4474a.mo6018a(j10);
    }

    public int hashCode() {
        return this.f4474a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Object m6017i() {
        return this.f4474a.mo6025h();
    }

    public C1077i(OutputConfiguration outputConfiguration) {
        this.f4474a = C1081m.m6028k(outputConfiguration);
    }

    public C1077i(a aVar) {
        this.f4474a = aVar;
    }
}
