package p291m9;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p101eb.HandlerC4173p;
import p519w1.C12396a;

/* JADX INFO: renamed from: m9.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class C7983z1 {

    /* JADX INFO: renamed from: a */
    public final Map f30050a = Collections.synchronizedMap(new C12396a());

    /* JADX INFO: renamed from: b */
    public int f30051b = 0;

    /* JADX INFO: renamed from: c */
    public Bundle f30052c;

    /* JADX INFO: renamed from: a */
    public final C7930i m32616a(String str, Class cls) {
        return (C7930i) cls.cast(this.f30050a.get(str));
    }

    /* JADX INFO: renamed from: b */
    public final void m32617b(String str, C7930i c7930i) {
        Map map = this.f30050a;
        if (map.containsKey(str)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 59);
            sb2.append("LifecycleCallback with tag ");
            sb2.append(str);
            sb2.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb2.toString());
        }
        map.put(str, c7930i);
        if (this.f30051b > 0) {
            new HandlerC4173p(Looper.getMainLooper()).post(new RunnableC7980y1(this, c7930i, str));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m32618c(Bundle bundle) {
        this.f30051b = 1;
        this.f30052c = bundle;
        for (Map.Entry entry : this.f30050a.entrySet()) {
            ((C7930i) entry.getValue()).mo32492f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m32619d() {
        this.f30051b = 2;
        Iterator it = this.f30050a.values().iterator();
        while (it.hasNext()) {
            ((C7930i) it.next()).mo32417j();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m32620e() {
        this.f30051b = 3;
        Iterator it = this.f30050a.values().iterator();
        while (it.hasNext()) {
            ((C7930i) it.next()).mo32416h();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m32621f(int i10, int i11, Intent intent) {
        Iterator it = this.f30050a.values().iterator();
        while (it.hasNext()) {
            ((C7930i) it.next()).mo32491e(i10, i11, intent);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m32622g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f30050a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((C7930i) entry.getValue()).mo32494i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m32623h() {
        this.f30051b = 4;
        Iterator it = this.f30050a.values().iterator();
        while (it.hasNext()) {
            ((C7930i) it.next()).mo32418k();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m32624i() {
        this.f30051b = 5;
        Iterator it = this.f30050a.values().iterator();
        while (it.hasNext()) {
            ((C7930i) it.next()).m32493g();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m32625j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterator it = this.f30050a.values().iterator();
        while (it.hasNext()) {
            ((C7930i) it.next()).m32489a(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int m32626k() {
        return this.f30051b;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Bundle m32627l() {
        return this.f30052c;
    }
}
