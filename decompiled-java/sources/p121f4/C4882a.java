package p121f4;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: renamed from: f4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4882a extends AbstractC4926t0 implements AbstractC4908k0.p {

    /* JADX INFO: renamed from: t */
    public final AbstractC4908k0 f19645t;

    /* JADX INFO: renamed from: u */
    public boolean f19646u;

    /* JADX INFO: renamed from: v */
    public int f19647v;

    /* JADX INFO: renamed from: w */
    public boolean f19648w;

    public C4882a(@NonNull AbstractC4908k0 abstractC4908k0) {
        super(abstractC4908k0.m23370y0(), abstractC4908k0.m23261A0() != null ? abstractC4908k0.m23261A0().getContext().getClassLoader() : null);
        this.f19647v = -1;
        this.f19648w = false;
        this.f19645t = abstractC4908k0;
    }

    /* JADX INFO: renamed from: A */
    public void m23073A() {
        for (int size = this.f20027c.size() - 1; size >= 0; size--) {
            AbstractC4926t0.a aVar = this.f20027c.get(size);
            ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.f19945o = this.f19648w;
                componentCallbacksC4919q.m23475T1(true);
                componentCallbacksC4919q.m23473S1(AbstractC4908k0.m23257o1(this.f20032h));
                componentCallbacksC4919q.m23481W1(this.f20041q, this.f20040p);
            }
            switch (aVar.f20044a) {
                case 1:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23350r1(componentCallbacksC4919q, true);
                    this.f19645t.m23329j1(componentCallbacksC4919q);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f20044a);
                case 3:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23333l(componentCallbacksC4919q);
                    break;
                case 4:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23368x1(componentCallbacksC4919q);
                    break;
                case 5:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23350r1(componentCallbacksC4919q, true);
                    this.f19645t.m23281K0(componentCallbacksC4919q);
                    break;
                case 6:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23346q(componentCallbacksC4919q);
                    break;
                case 7:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23350r1(componentCallbacksC4919q, true);
                    this.f19645t.m23263B(componentCallbacksC4919q);
                    break;
                case 8:
                    this.f19645t.m23362v1(null);
                    break;
                case 9:
                    this.f19645t.m23362v1(componentCallbacksC4919q);
                    break;
                case 10:
                    aVar.f20052i = componentCallbacksC4919q.f19921U;
                    this.f19645t.m23359u1(componentCallbacksC4919q, aVar.f20051h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX INFO: renamed from: B */
    public ComponentCallbacksC4919q m23074B(ArrayList<ComponentCallbacksC4919q> arrayList, ComponentCallbacksC4919q componentCallbacksC4919q) {
        ComponentCallbacksC4919q componentCallbacksC4919q2 = componentCallbacksC4919q;
        int i10 = 0;
        while (i10 < this.f20027c.size()) {
            AbstractC4926t0.a aVar = this.f20027c.get(i10);
            int i11 = aVar.f20044a;
            if (i11 == 1) {
                arrayList.add(aVar.f20045b);
            } else if (i11 == 2) {
                ComponentCallbacksC4919q componentCallbacksC4919q3 = aVar.f20045b;
                int i12 = componentCallbacksC4919q3.f19901A;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ComponentCallbacksC4919q componentCallbacksC4919q4 = arrayList.get(size);
                    if (componentCallbacksC4919q4.f19901A == i12) {
                        if (componentCallbacksC4919q4 == componentCallbacksC4919q3) {
                            z10 = true;
                        } else {
                            if (componentCallbacksC4919q4 == componentCallbacksC4919q2) {
                                this.f20027c.add(i10, new AbstractC4926t0.a(9, componentCallbacksC4919q4, true));
                                i10++;
                                componentCallbacksC4919q2 = null;
                            }
                            AbstractC4926t0.a aVar2 = new AbstractC4926t0.a(3, componentCallbacksC4919q4, true);
                            aVar2.f20047d = aVar.f20047d;
                            aVar2.f20049f = aVar.f20049f;
                            aVar2.f20048e = aVar.f20048e;
                            aVar2.f20050g = aVar.f20050g;
                            this.f20027c.add(i10, aVar2);
                            arrayList.remove(componentCallbacksC4919q4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f20027c.remove(i10);
                    i10--;
                } else {
                    aVar.f20044a = 1;
                    aVar.f20046c = true;
                    arrayList.add(componentCallbacksC4919q3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f20045b);
                ComponentCallbacksC4919q componentCallbacksC4919q5 = aVar.f20045b;
                if (componentCallbacksC4919q5 == componentCallbacksC4919q2) {
                    this.f20027c.add(i10, new AbstractC4926t0.a(9, componentCallbacksC4919q5));
                    i10++;
                    componentCallbacksC4919q2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f20045b);
            } else if (i11 == 8) {
                this.f20027c.add(i10, new AbstractC4926t0.a(9, componentCallbacksC4919q2, true));
                aVar.f20046c = true;
                i10++;
                componentCallbacksC4919q2 = aVar.f20045b;
            }
            i10++;
        }
        return componentCallbacksC4919q2;
    }

    /* JADX INFO: renamed from: C */
    public String m23075C() {
        return this.f20035k;
    }

    /* JADX INFO: renamed from: D */
    public void m23076D() {
        if (this.f20043s != null) {
            for (int i10 = 0; i10 < this.f20043s.size(); i10++) {
                this.f20043s.get(i10).run();
            }
            this.f20043s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX INFO: renamed from: E */
    public ComponentCallbacksC4919q m23077E(ArrayList<ComponentCallbacksC4919q> arrayList, ComponentCallbacksC4919q componentCallbacksC4919q) {
        for (int size = this.f20027c.size() - 1; size >= 0; size--) {
            AbstractC4926t0.a aVar = this.f20027c.get(size);
            int i10 = aVar.f20044a;
            if (i10 == 1) {
                arrayList.remove(aVar.f20045b);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(aVar.f20045b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f20045b);
                        break;
                    case 8:
                        componentCallbacksC4919q = null;
                        break;
                    case 9:
                        componentCallbacksC4919q = aVar.f20045b;
                        break;
                    case 10:
                        aVar.f20052i = aVar.f20051h;
                        break;
                }
            } else {
                arrayList.add(aVar.f20045b);
            }
        }
        return componentCallbacksC4919q;
    }

    @Override // p121f4.AbstractC4908k0.p
    /* JADX INFO: renamed from: a */
    public boolean mo23078a(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f20033i) {
            return true;
        }
        this.f19645t.m23330k(this);
        return true;
    }

    @Override // p121f4.AbstractC4926t0
    /* JADX INFO: renamed from: g */
    public int mo23079g() {
        return m23088w(false, true);
    }

    @Override // p121f4.AbstractC4926t0
    /* JADX INFO: renamed from: h */
    public int mo23080h() {
        return m23088w(true, true);
    }

    @Override // p121f4.AbstractC4926t0
    /* JADX INFO: renamed from: i */
    public void mo23081i() {
        m23604k();
        this.f19645t.m23323g0(this, false);
    }

    @Override // p121f4.AbstractC4926t0
    /* JADX INFO: renamed from: j */
    public void mo23082j() {
        m23604k();
        this.f19645t.m23323g0(this, true);
    }

    @Override // p121f4.AbstractC4926t0
    /* JADX INFO: renamed from: l */
    public void mo23083l(int i10, ComponentCallbacksC4919q componentCallbacksC4919q, String str, int i11) {
        super.mo23083l(i10, componentCallbacksC4919q, str, i11);
        componentCallbacksC4919q.f19952v = this.f19645t;
    }

    @Override // p121f4.AbstractC4926t0
    @NonNull
    /* JADX INFO: renamed from: m */
    public AbstractC4926t0 mo23084m(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        AbstractC4908k0 abstractC4908k0 = componentCallbacksC4919q.f19952v;
        if (abstractC4908k0 == null || abstractC4908k0 == this.f19645t) {
            return super.mo23084m(componentCallbacksC4919q);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC4919q.toString() + " is already attached to a FragmentManager.");
    }

    @Override // p121f4.AbstractC4926t0
    @NonNull
    /* JADX INFO: renamed from: t */
    public AbstractC4926t0 mo23085t(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        AbstractC4908k0 abstractC4908k0 = componentCallbacksC4919q.f19952v;
        if (abstractC4908k0 == null || abstractC4908k0 == this.f19645t) {
            return super.mo23085t(componentCallbacksC4919q);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC4919q.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(Barcode.FORMAT_ITF);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f19647v >= 0) {
            sb2.append(" #");
            sb2.append(this.f19647v);
        }
        if (this.f20035k != null) {
            sb2.append(" ");
            sb2.append(this.f20035k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m23086u(int i10) {
        if (this.f20033i) {
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f20027c.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC4926t0.a aVar = this.f20027c.get(i11);
                ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
                if (componentCallbacksC4919q != null) {
                    componentCallbacksC4919q.f19951u += i10;
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f20045b + " to " + aVar.f20045b.f19951u);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public void m23087v() {
        int size = this.f20027c.size() - 1;
        while (size >= 0) {
            AbstractC4926t0.a aVar = this.f20027c.get(size);
            if (aVar.f20046c) {
                if (aVar.f20044a == 8) {
                    aVar.f20046c = false;
                    this.f20027c.remove(size - 1);
                    size--;
                } else {
                    int i10 = aVar.f20045b.f19901A;
                    aVar.f20044a = 2;
                    aVar.f20046c = false;
                    for (int i11 = size - 1; i11 >= 0; i11--) {
                        AbstractC4926t0.a aVar2 = this.f20027c.get(i11);
                        if (aVar2.f20046c && aVar2.f20045b.f19901A == i10) {
                            this.f20027c.remove(i11);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* JADX INFO: renamed from: w */
    public int m23088w(boolean z10, boolean z11) {
        if (this.f19646u) {
            throw new IllegalStateException("commit already called");
        }
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C4938z0("FragmentManager"));
            m23089x("  ", printWriter);
            printWriter.close();
        }
        this.f19646u = true;
        if (this.f20033i) {
            this.f19647v = this.f19645t.m23342o();
        } else {
            this.f19647v = -1;
        }
        if (z11) {
            this.f19645t.m23317d0(this, z10);
        }
        return this.f19647v;
    }

    /* JADX INFO: renamed from: x */
    public void m23089x(String str, PrintWriter printWriter) {
        m23090y(str, printWriter, true);
    }

    /* JADX INFO: renamed from: y */
    public void m23090y(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f20035k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f19647v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f19646u);
            if (this.f20032h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f20032h));
            }
            if (this.f20028d != 0 || this.f20029e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f20028d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f20029e));
            }
            if (this.f20030f != 0 || this.f20031g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f20030f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f20031g));
            }
            if (this.f20036l != 0 || this.f20037m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f20036l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f20037m);
            }
            if (this.f20038n != 0 || this.f20039o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f20038n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f20039o);
            }
        }
        if (this.f20027c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f20027c.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC4926t0.a aVar = this.f20027c.get(i10);
            switch (aVar.f20044a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f20044a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f20045b);
            if (z10) {
                if (aVar.f20047d != 0 || aVar.f20048e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f20047d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f20048e));
                }
                if (aVar.f20049f != 0 || aVar.f20050g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f20049f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f20050g));
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m23091z() {
        int size = this.f20027c.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC4926t0.a aVar = this.f20027c.get(i10);
            ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.f19945o = this.f19648w;
                componentCallbacksC4919q.m23475T1(false);
                componentCallbacksC4919q.m23473S1(this.f20032h);
                componentCallbacksC4919q.m23481W1(this.f20040p, this.f20041q);
            }
            switch (aVar.f20044a) {
                case 1:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23350r1(componentCallbacksC4919q, false);
                    this.f19645t.m23333l(componentCallbacksC4919q);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f20044a);
                case 3:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23329j1(componentCallbacksC4919q);
                    break;
                case 4:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23281K0(componentCallbacksC4919q);
                    break;
                case 5:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23350r1(componentCallbacksC4919q, false);
                    this.f19645t.m23368x1(componentCallbacksC4919q);
                    break;
                case 6:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23263B(componentCallbacksC4919q);
                    break;
                case 7:
                    componentCallbacksC4919q.m23461N1(aVar.f20047d, aVar.f20048e, aVar.f20049f, aVar.f20050g);
                    this.f19645t.m23350r1(componentCallbacksC4919q, false);
                    this.f19645t.m23346q(componentCallbacksC4919q);
                    break;
                case 8:
                    this.f19645t.m23362v1(componentCallbacksC4919q);
                    break;
                case 9:
                    this.f19645t.m23362v1(null);
                    break;
                case 10:
                    aVar.f20051h = componentCallbacksC4919q.f19921U;
                    this.f19645t.m23359u1(componentCallbacksC4919q, aVar.f20052i);
                    break;
            }
        }
    }
}
