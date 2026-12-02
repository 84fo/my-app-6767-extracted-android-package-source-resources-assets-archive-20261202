package p121f4;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.core.view.InterfaceC0399o;
import androidx.core.view.InterfaceC0405r;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0720u;
import androidx.p637lifecycle.InterfaceC0683c1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p089e.ActivityC3984p;
import p089e.C3985p0;
import p089e.InterfaceC3989r0;
import p095e5.C4069f;
import p095e5.InterfaceC4072i;
import p116f.InterfaceC4757b;
import p143g.AbstractC5480g;
import p143g.InterfaceC5481h;
import p235k2.C6947b;
import p235k2.C6953h;
import p235k2.C6964s;
import p235k2.InterfaceC6960o;
import p235k2.InterfaceC6961p;
import p261l2.InterfaceC7421e;
import p261l2.InterfaceC7422f;
import p301n4.AbstractC8602a;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: f4.v */
/* JADX INFO: loaded from: classes.dex */
public class ActivityC4929v extends ActivityC3984p implements C6947b.d {

    /* JADX INFO: renamed from: A */
    public boolean f20057A;

    /* JADX INFO: renamed from: z */
    public boolean f20061z;

    /* JADX INFO: renamed from: x */
    public final C4935y f20059x = C4935y.m23672b(new a());

    /* JADX INFO: renamed from: y */
    public final C0720u f20060y = new C0720u(this);

    /* JADX INFO: renamed from: B */
    public boolean f20058B = true;

    /* JADX INFO: renamed from: f4.v$a */
    public class a extends AbstractC4883a0<ActivityC4929v> implements InterfaceC7421e, InterfaceC7422f, InterfaceC6960o, InterfaceC6961p, InterfaceC0683c1, InterfaceC3989r0, InterfaceC5481h, InterfaceC4072i, InterfaceC4916o0, InterfaceC0399o {
        public a() {
            super(ActivityC4929v.this);
        }

        @Override // p095e5.InterfaceC4072i
        @NonNull
        /* JADX INFO: renamed from: A */
        public C4069f mo20176A() {
            return ActivityC4929v.this.mo20176A();
        }

        @Override // p089e.InterfaceC3989r0
        @NonNull
        /* JADX INFO: renamed from: P */
        public C3985p0 mo20180P() {
            return ActivityC4929v.this.mo20180P();
        }

        @Override // androidx.core.view.InterfaceC0399o
        /* JADX INFO: renamed from: Q */
        public void mo1153Q(@NonNull InterfaceC0405r interfaceC0405r) {
            ActivityC4929v.this.mo1153Q(interfaceC0405r);
        }

        @Override // androidx.p637lifecycle.InterfaceC0716s
        @NonNull
        /* JADX INFO: renamed from: a */
        public AbstractC0702l mo3649a() {
            return ActivityC4929v.this.f20060y;
        }

        @Override // p121f4.InterfaceC4916o0
        /* JADX INFO: renamed from: b */
        public void mo23377b(@NonNull AbstractC4908k0 abstractC4908k0, @NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
            ActivityC4929v.this.m23627q1(componentCallbacksC4919q);
        }

        @Override // p261l2.InterfaceC7422f
        /* JADX INFO: renamed from: c0 */
        public void mo20188c0(@NonNull InterfaceC12772a<Integer> interfaceC12772a) {
            ActivityC4929v.this.mo20188c0(interfaceC12772a);
        }

        @Override // p121f4.AbstractC4883a0, p121f4.AbstractC4933x
        /* JADX INFO: renamed from: d */
        public View mo23092d(int i10) {
            return ActivityC4929v.this.findViewById(i10);
        }

        @Override // p235k2.InterfaceC6960o
        /* JADX INFO: renamed from: d0 */
        public void mo20189d0(@NonNull InterfaceC12772a<C6953h> interfaceC12772a) {
            ActivityC4929v.this.mo20189d0(interfaceC12772a);
        }

        @Override // p121f4.AbstractC4883a0, p121f4.AbstractC4933x
        /* JADX INFO: renamed from: e */
        public boolean mo23093e() {
            Window window = ActivityC4929v.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p261l2.InterfaceC7421e
        /* JADX INFO: renamed from: f0 */
        public void mo20191f0(@NonNull InterfaceC12772a<Configuration> interfaceC12772a) {
            ActivityC4929v.this.mo20191f0(interfaceC12772a);
        }

        @Override // p235k2.InterfaceC6961p
        /* JADX INFO: renamed from: h0 */
        public void mo20194h0(@NonNull InterfaceC12772a<C6964s> interfaceC12772a) {
            ActivityC4929v.this.mo20194h0(interfaceC12772a);
        }

        @Override // p261l2.InterfaceC7422f
        /* JADX INFO: renamed from: j */
        public void mo20195j(@NonNull InterfaceC12772a<Integer> interfaceC12772a) {
            ActivityC4929v.this.mo20195j(interfaceC12772a);
        }

        @Override // p121f4.AbstractC4883a0
        /* JADX INFO: renamed from: k */
        public void mo23098k(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
            ActivityC4929v.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.core.view.InterfaceC0399o
        /* JADX INFO: renamed from: l0 */
        public void mo1168l0(@NonNull InterfaceC0405r interfaceC0405r) {
            ActivityC4929v.this.mo1168l0(interfaceC0405r);
        }

        @Override // p121f4.AbstractC4883a0
        @NonNull
        /* JADX INFO: renamed from: m */
        public LayoutInflater mo23100m() {
            return ActivityC4929v.this.getLayoutInflater().cloneInContext(ActivityC4929v.this);
        }

        @Override // p121f4.AbstractC4883a0
        /* JADX INFO: renamed from: o */
        public void mo23102o() {
            m23629p();
        }

        /* JADX INFO: renamed from: p */
        public void m23629p() {
            ActivityC4929v.this.m20187Y0();
        }

        @Override // p261l2.InterfaceC7421e
        /* JADX INFO: renamed from: p0 */
        public void mo20196p0(@NonNull InterfaceC12772a<Configuration> interfaceC12772a) {
            ActivityC4929v.this.mo20196p0(interfaceC12772a);
        }

        @Override // p143g.InterfaceC5481h
        @NonNull
        /* JADX INFO: renamed from: q */
        public AbstractC5480g getActivityResultRegistry() {
            return ActivityC4929v.this.getActivityResultRegistry();
        }

        @Override // p121f4.AbstractC4883a0
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public ActivityC4929v mo23099l() {
            return ActivityC4929v.this;
        }

        @Override // androidx.p637lifecycle.InterfaceC0683c1
        @NonNull
        /* JADX INFO: renamed from: w */
        public C0680b1 mo3632w() {
            return ActivityC4929v.this.mo3632w();
        }

        @Override // p235k2.InterfaceC6960o
        /* JADX INFO: renamed from: y */
        public void mo20198y(@NonNull InterfaceC12772a<C6953h> interfaceC12772a) {
            ActivityC4929v.this.mo20198y(interfaceC12772a);
        }

        @Override // p235k2.InterfaceC6961p
        /* JADX INFO: renamed from: z */
        public void mo20199z(@NonNull InterfaceC12772a<C6964s> interfaceC12772a) {
            ActivityC4929v.this.mo20199z(interfaceC12772a);
        }
    }

    public ActivityC4929v() {
        m23620n1();
    }

    /* JADX INFO: renamed from: i1 */
    public static /* synthetic */ Bundle m23618i1(ActivityC4929v activityC4929v) {
        activityC4929v.m23626o1();
        activityC4929v.f20060y.m3729j(AbstractC0702l.a.ON_STOP);
        return new Bundle();
    }

    /* JADX INFO: renamed from: n1 */
    private void m23620n1() {
        mo20176A().m20400c("android:support:lifecycle", new C4069f.b() { // from class: f4.r
            @Override // p095e5.C4069f.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo3717a() {
                return ActivityC4929v.m23618i1(this.f20010a);
            }
        });
        mo20191f0(new InterfaceC12772a() { // from class: f4.s
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                this.f20019a.f20059x.m23684m();
            }
        });
        m20179O0(new InterfaceC12772a() { // from class: f4.t
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                this.f20024a.f20059x.m23684m();
            }
        });
        m20178N0(new InterfaceC4757b() { // from class: f4.u
            @Override // p116f.InterfaceC4757b
            /* JADX INFO: renamed from: a */
            public final void mo20142a(Context context) {
                this.f20053a.f20059x.m23673a(null);
            }
        });
    }

    /* JADX INFO: renamed from: p1 */
    public static boolean m23621p1(AbstractC4908k0 abstractC4908k0, AbstractC0702l.b bVar) {
        boolean zM23621p1 = false;
        for (ComponentCallbacksC4919q componentCallbacksC4919q : abstractC4908k0.m23373z0()) {
            if (componentCallbacksC4919q != null) {
                if (componentCallbacksC4919q.m23441F() != null) {
                    zM23621p1 |= m23621p1(componentCallbacksC4919q.m23530u(), bVar);
                }
                C4934x0 c4934x0 = componentCallbacksC4919q.f19923W;
                if (c4934x0 != null && c4934x0.mo3649a().getState().m3688b(AbstractC0702l.b.STARTED)) {
                    componentCallbacksC4919q.f19923W.m23671g(bVar);
                    zM23621p1 = true;
                }
                if (componentCallbacksC4919q.f19922V.getState().m3688b(AbstractC0702l.b.STARTED)) {
                    componentCallbacksC4919q.f19922V.m3734o(bVar);
                    zM23621p1 = true;
                }
            }
        }
        return zM23621p1;
    }

    @Override // p235k2.C6947b.d
    @Deprecated
    /* JADX INFO: renamed from: O */
    public final void mo23622O(int i10) {
    }

    @Override // android.app.Activity
    public void dump(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (m29144r0(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f20061z);
            printWriter.print(" mResumed=");
            printWriter.print(this.f20057A);
            printWriter.print(" mStopped=");
            printWriter.print(this.f20058B);
            if (getApplication() != null) {
                AbstractC8602a.m35419b(this).mo35420a(str2, fileDescriptor, printWriter, strArr);
            }
            this.f20059x.m23683l().m23313b0(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: renamed from: k1 */
    public final View m23623k1(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f20059x.m23685n(view, str, context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: l1 */
    public AbstractC4908k0 m23624l1() {
        return this.f20059x.m23683l();
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: m1 */
    public AbstractC8602a m23625m1() {
        return AbstractC8602a.m35419b(this);
    }

    /* JADX INFO: renamed from: o1 */
    public void m23626o1() {
        while (m23621p1(m23624l1(), AbstractC0702l.b.CREATED)) {
        }
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.f20059x.m23684m();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f20060y.m3729j(AbstractC0702l.a.ON_CREATE);
        this.f20059x.m23676e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View viewM23623k1 = m23623k1(view, str, context, attributeSet);
        return viewM23623k1 == null ? super.onCreateView(view, str, context, attributeSet) : viewM23623k1;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f20059x.m23677f();
        this.f20060y.m3729j(AbstractC0702l.a.ON_DESTROY);
    }

    @Override // p089e.ActivityC3984p, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.f20059x.m23675d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f20057A = false;
        this.f20059x.m23678g();
        this.f20060y.m3729j(AbstractC0702l.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m23628r1();
    }

    @Override // p089e.ActivityC3984p, android.app.Activity
    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.f20059x.m23684m();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.f20059x.m23684m();
        super.onResume();
        this.f20057A = true;
        this.f20059x.m23682k();
    }

    @Override // android.app.Activity
    public void onStart() {
        this.f20059x.m23684m();
        super.onStart();
        this.f20058B = false;
        if (!this.f20061z) {
            this.f20061z = true;
            this.f20059x.m23674c();
        }
        this.f20059x.m23682k();
        this.f20060y.m3729j(AbstractC0702l.a.ON_START);
        this.f20059x.m23680i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f20059x.m23684m();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f20058B = true;
        m23626o1();
        this.f20059x.m23681j();
        this.f20060y.m3729j(AbstractC0702l.a.ON_STOP);
    }

    @Deprecated
    /* JADX INFO: renamed from: q1 */
    public void m23627q1(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
    }

    /* JADX INFO: renamed from: r1 */
    public void m23628r1() {
        this.f20060y.m3729j(AbstractC0702l.a.ON_RESUME);
        this.f20059x.m23679h();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View viewM23623k1 = m23623k1(null, str, context, attributeSet);
        return viewM23623k1 == null ? super.onCreateView(str, context, attributeSet) : viewM23623k1;
    }
}
