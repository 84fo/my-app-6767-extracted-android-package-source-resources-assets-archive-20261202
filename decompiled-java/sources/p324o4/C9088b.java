package p324o4;

import android.content.Context;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: o4.b */
/* JADX INFO: loaded from: classes.dex */
public class C9088b<D> {

    /* JADX INFO: renamed from: a */
    public int f34590a;

    /* JADX INFO: renamed from: b */
    public a<D> f34591b;

    /* JADX INFO: renamed from: c */
    public Context f34592c;

    /* JADX INFO: renamed from: d */
    public boolean f34593d = false;

    /* JADX INFO: renamed from: e */
    public boolean f34594e = false;

    /* JADX INFO: renamed from: f */
    public boolean f34595f = true;

    /* JADX INFO: renamed from: g */
    public boolean f34596g = false;

    /* JADX INFO: renamed from: h */
    public boolean f34597h = false;

    /* JADX INFO: renamed from: o4.b$a */
    public interface a<D> {
        /* JADX INFO: renamed from: a */
        void mo35424a(@NonNull C9088b<D> c9088b, D d10);
    }

    public C9088b(@NonNull Context context) {
        this.f34592c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public void m37161a() {
        this.f34594e = true;
        m37170k();
    }

    /* JADX INFO: renamed from: b */
    public boolean m37162b() {
        return mo37153l();
    }

    /* JADX INFO: renamed from: c */
    public void m37163c() {
        this.f34597h = false;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public String m37164d(D d10) {
        StringBuilder sb2 = new StringBuilder(64);
        if (d10 == null) {
            sb2.append("null");
        } else {
            Class<?> cls = d10.getClass();
            sb2.append(cls.getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(cls)));
            sb2.append("}");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public void m37165e() {
    }

    /* JADX INFO: renamed from: f */
    public void m37166f(D d10) {
        a<D> aVar = this.f34591b;
        if (aVar != null) {
            aVar.mo35424a(this, d10);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public void mo37152g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f34590a);
        printWriter.print(" mListener=");
        printWriter.println(this.f34591b);
        if (this.f34593d || this.f34596g || this.f34597h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f34593d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f34596g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f34597h);
        }
        if (this.f34594e || this.f34595f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f34594e);
            printWriter.print(" mReset=");
            printWriter.println(this.f34595f);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m37167h() {
        mo37154n();
    }

    /* JADX INFO: renamed from: i */
    public boolean m37168i() {
        return this.f34594e;
    }

    /* JADX INFO: renamed from: j */
    public boolean m37169j() {
        return this.f34593d;
    }

    /* JADX INFO: renamed from: k */
    public void m37170k() {
    }

    /* JADX INFO: renamed from: l */
    public boolean mo37153l() {
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public void m37171m() {
        if (this.f34593d) {
            m37167h();
        } else {
            this.f34596g = true;
        }
    }

    /* JADX INFO: renamed from: n */
    public void mo37154n() {
    }

    /* JADX INFO: renamed from: o */
    public void m37172o() {
    }

    /* JADX INFO: renamed from: p */
    public void mo20483p() {
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public void m37173q() {
    }

    /* JADX INFO: renamed from: r */
    public void m37174r(int i10, @NonNull a<D> aVar) {
        if (this.f34591b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f34591b = aVar;
        this.f34590a = i10;
    }

    /* JADX INFO: renamed from: s */
    public void m37175s() {
        m37172o();
        this.f34595f = true;
        this.f34593d = false;
        this.f34594e = false;
        this.f34596g = false;
        this.f34597h = false;
    }

    /* JADX INFO: renamed from: t */
    public void m37176t() {
        if (this.f34597h) {
            m37171m();
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        Class<?> cls = getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append(" id=");
        sb2.append(this.f34590a);
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m37177u() {
        this.f34593d = true;
        this.f34595f = false;
        this.f34594e = false;
        mo20483p();
    }

    /* JADX INFO: renamed from: v */
    public void m37178v() {
        this.f34593d = false;
        m37173q();
    }

    /* JADX INFO: renamed from: w */
    public void m37179w(@NonNull a<D> aVar) {
        a<D> aVar2 = this.f34591b;
        if (aVar2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (aVar2 != aVar) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f34591b = null;
    }
}
