package p301n4;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0727x0;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0685d0;
import androidx.p637lifecycle.InterfaceC0688e0;
import androidx.p637lifecycle.InterfaceC0716s;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import p324o4.C9088b;
import p519w1.C12406k;

/* JADX INFO: renamed from: n4.b */
/* JADX INFO: loaded from: classes.dex */
public class C8603b extends AbstractC8602a {

    /* JADX INFO: renamed from: c */
    public static boolean f32880c = false;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final InterfaceC0716s f32881a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final c f32882b;

    /* JADX INFO: renamed from: n4.b$a */
    public static class a<D> extends C0685d0<D> implements C9088b.a<D> {

        /* JADX INFO: renamed from: l */
        public final int f32883l;

        /* JADX INFO: renamed from: m */
        public final Bundle f32884m;

        /* JADX INFO: renamed from: n */
        @NonNull
        public final C9088b<D> f32885n;

        /* JADX INFO: renamed from: o */
        public InterfaceC0716s f32886o;

        /* JADX INFO: renamed from: p */
        public b<D> f32887p;

        /* JADX INFO: renamed from: q */
        public C9088b<D> f32888q;

        public a(int i10, Bundle bundle, @NonNull C9088b<D> c9088b, C9088b<D> c9088b2) {
            this.f32883l = i10;
            this.f32884m = bundle;
            this.f32885n = c9088b;
            this.f32888q = c9088b2;
            c9088b.m37174r(i10, this);
        }

        @Override // p324o4.C9088b.a
        /* JADX INFO: renamed from: a */
        public void mo35424a(@NonNull C9088b<D> c9088b, D d10) {
            if (C8603b.f32880c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo3601o(d10);
                return;
            }
            if (C8603b.f32880c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo3599m(d10);
        }

        @Override // androidx.p637lifecycle.AbstractC0676a0
        /* JADX INFO: renamed from: k */
        public void mo3597k() {
            if (C8603b.f32880c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f32885n.m37177u();
        }

        @Override // androidx.p637lifecycle.AbstractC0676a0
        /* JADX INFO: renamed from: l */
        public void mo3598l() {
            if (C8603b.f32880c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f32885n.m37178v();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.p637lifecycle.AbstractC0676a0
        /* JADX INFO: renamed from: n */
        public void mo3600n(@NonNull InterfaceC0688e0<? super D> interfaceC0688e0) {
            super.mo3600n(interfaceC0688e0);
            this.f32886o = null;
            this.f32887p = null;
        }

        @Override // androidx.p637lifecycle.C0685d0, androidx.p637lifecycle.AbstractC0676a0
        /* JADX INFO: renamed from: o */
        public void mo3601o(D d10) {
            super.mo3601o(d10);
            C9088b<D> c9088b = this.f32888q;
            if (c9088b != null) {
                c9088b.m37175s();
                this.f32888q = null;
            }
        }

        /* JADX INFO: renamed from: p */
        public C9088b<D> m35425p(boolean z10) {
            if (C8603b.f32880c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f32885n.m37162b();
            this.f32885n.m37161a();
            b<D> bVar = this.f32887p;
            if (bVar != null) {
                mo3600n(bVar);
                if (z10) {
                    bVar.m35432d();
                }
            }
            this.f32885n.m37179w(this);
            if ((bVar == null || bVar.m35431c()) && !z10) {
                return this.f32885n;
            }
            this.f32885n.m37175s();
            return this.f32888q;
        }

        /* JADX INFO: renamed from: q */
        public void m35426q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f32883l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f32884m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f32885n);
            this.f32885n.mo37152g(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f32887p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f32887p);
                this.f32887p.m35430b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m35427r().m37164d(mo3592f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m3594h());
        }

        @NonNull
        /* JADX INFO: renamed from: r */
        public C9088b<D> m35427r() {
            return this.f32885n;
        }

        /* JADX INFO: renamed from: s */
        public void m35428s() {
            InterfaceC0716s interfaceC0716s = this.f32886o;
            b<D> bVar = this.f32887p;
            if (interfaceC0716s == null || bVar == null) {
                return;
            }
            super.mo3600n(bVar);
            m3595i(interfaceC0716s, bVar);
        }

        @NonNull
        /* JADX INFO: renamed from: t */
        public C9088b<D> m35429t(@NonNull InterfaceC0716s interfaceC0716s, @NonNull AbstractC8602a.a<D> aVar) {
            b<D> bVar = new b<>(this.f32885n, aVar);
            m3595i(interfaceC0716s, bVar);
            b<D> bVar2 = this.f32887p;
            if (bVar2 != null) {
                mo3600n(bVar2);
            }
            this.f32886o = interfaceC0716s;
            this.f32887p = bVar;
            return this.f32885n;
        }

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f32883l);
            sb2.append(" : ");
            Class<?> cls = this.f32885n.getClass();
            sb2.append(cls.getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(cls)));
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: n4.b$b */
    public static class b<D> implements InterfaceC0688e0<D> {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final C9088b<D> f32889a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final AbstractC8602a.a<D> f32890b;

        /* JADX INFO: renamed from: c */
        public boolean f32891c = false;

        public b(@NonNull C9088b<D> c9088b, @NonNull AbstractC8602a.a<D> aVar) {
            this.f32889a = c9088b;
            this.f32890b = aVar;
        }

        @Override // androidx.p637lifecycle.InterfaceC0688e0
        /* JADX INFO: renamed from: a */
        public void mo3623a(D d10) {
            if (C8603b.f32880c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f32889a + ": " + this.f32889a.m37164d(d10));
            }
            this.f32891c = true;
            this.f32890b.mo20498a(this.f32889a, d10);
        }

        /* JADX INFO: renamed from: b */
        public void m35430b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f32891c);
        }

        /* JADX INFO: renamed from: c */
        public boolean m35431c() {
            return this.f32891c;
        }

        /* JADX INFO: renamed from: d */
        public void m35432d() {
            if (this.f32891c) {
                if (C8603b.f32880c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f32889a);
                }
                this.f32890b.mo20500c(this.f32889a);
            }
        }

        @NonNull
        public String toString() {
            return this.f32890b.toString();
        }
    }

    /* JADX INFO: renamed from: n4.b$c */
    public static class c extends AbstractC0727x0 {

        /* JADX INFO: renamed from: d */
        public static final C0677a1.c f32892d = new a();

        /* JADX INFO: renamed from: b */
        public C12406k<a> f32893b = new C12406k<>();

        /* JADX INFO: renamed from: c */
        public boolean f32894c = false;

        /* JADX INFO: renamed from: n4.b$c$a */
        public static class a implements C0677a1.c {
            @Override // androidx.p637lifecycle.C0677a1.c
            @NonNull
            /* JADX INFO: renamed from: a */
            public <T extends AbstractC0727x0> T mo3584a(@NonNull Class<T> cls) {
                return new c();
            }
        }

        @NonNull
        /* JADX INFO: renamed from: g */
        public static c m35433g(C0680b1 c0680b1) {
            return (c) new C0677a1(c0680b1, f32892d).m3607a(c.class);
        }

        @Override // androidx.p637lifecycle.AbstractC0727x0
        /* JADX INFO: renamed from: d */
        public void mo3755d() {
            super.mo3755d();
            int iM47916l = this.f32893b.m47916l();
            for (int i10 = 0; i10 < iM47916l; i10++) {
                this.f32893b.m47917o(i10).m35425p(true);
            }
            this.f32893b.m47910b();
        }

        /* JADX INFO: renamed from: e */
        public void m35434e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f32893b.m47916l() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f32893b.m47916l(); i10++) {
                    a aVarM47917o = this.f32893b.m47917o(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f32893b.m47914i(i10));
                    printWriter.print(": ");
                    printWriter.println(aVarM47917o.toString());
                    aVarM47917o.m35426q(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m35435f() {
            this.f32894c = false;
        }

        /* JADX INFO: renamed from: h */
        public <D> a<D> m35436h(int i10) {
            return this.f32893b.m47912e(i10);
        }

        /* JADX INFO: renamed from: i */
        public boolean m35437i() {
            return this.f32894c;
        }

        /* JADX INFO: renamed from: j */
        public void m35438j() {
            int iM47916l = this.f32893b.m47916l();
            for (int i10 = 0; i10 < iM47916l; i10++) {
                this.f32893b.m47917o(i10).m35428s();
            }
        }

        /* JADX INFO: renamed from: k */
        public void m35439k(int i10, @NonNull a aVar) {
            this.f32893b.m47915k(i10, aVar);
        }

        /* JADX INFO: renamed from: l */
        public void m35440l() {
            this.f32894c = true;
        }
    }

    public C8603b(@NonNull InterfaceC0716s interfaceC0716s, @NonNull C0680b1 c0680b1) {
        this.f32881a = interfaceC0716s;
        this.f32882b = c.m35433g(c0680b1);
    }

    @Override // p301n4.AbstractC8602a
    @Deprecated
    /* JADX INFO: renamed from: a */
    public void mo35420a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f32882b.m35434e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p301n4.AbstractC8602a
    @NonNull
    /* JADX INFO: renamed from: c */
    public <D> C9088b<D> mo35421c(int i10, Bundle bundle, @NonNull AbstractC8602a.a<D> aVar) {
        if (this.f32882b.m35437i()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a<D> aVarM35436h = this.f32882b.m35436h(i10);
        if (f32880c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (aVarM35436h == null) {
            return m35423e(i10, bundle, aVar, null);
        }
        if (f32880c) {
            Log.v("LoaderManager", "  Re-using existing loader " + aVarM35436h);
        }
        return aVarM35436h.m35429t(this.f32881a, aVar);
    }

    @Override // p301n4.AbstractC8602a
    /* JADX INFO: renamed from: d */
    public void mo35422d() {
        this.f32882b.m35438j();
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public final <D> C9088b<D> m35423e(int i10, Bundle bundle, @NonNull AbstractC8602a.a<D> aVar, C9088b<D> c9088b) {
        try {
            this.f32882b.m35440l();
            C9088b<D> c9088bMo20499b = aVar.mo20499b(i10, bundle);
            if (c9088bMo20499b == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (c9088bMo20499b.getClass().isMemberClass() && !Modifier.isStatic(c9088bMo20499b.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + c9088bMo20499b);
            }
            a aVar2 = new a(i10, bundle, c9088bMo20499b, c9088b);
            if (f32880c) {
                Log.v("LoaderManager", "  Created new loader " + aVar2);
            }
            this.f32882b.m35439k(i10, aVar2);
            this.f32882b.m35435f();
            return aVar2.m35429t(this.f32881a, aVar);
        } catch (Throwable th2) {
            this.f32882b.m35435f();
            throw th2;
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(Barcode.FORMAT_ITF);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Class<?> cls = this.f32881a.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
