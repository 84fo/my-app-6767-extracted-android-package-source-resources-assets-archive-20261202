package p291m9;

import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import java.util.Set;
import p242k9.C7038b;
import p268l9.C7483d;
import p268l9.InterfaceC7488i;
import p457tb.C11292k;
import p519w1.C12396a;

/* JADX INFO: renamed from: m9.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C7953p1 {

    /* JADX INFO: renamed from: d */
    public int f29996d;

    /* JADX INFO: renamed from: b */
    public final C12396a f29994b = new C12396a();

    /* JADX INFO: renamed from: c */
    public final C11292k f29995c = new C11292k();

    /* JADX INFO: renamed from: e */
    public boolean f29997e = false;

    /* JADX INFO: renamed from: a */
    public final C12396a f29993a = new C12396a();

    public C7953p1(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f29993a.put(((InterfaceC7488i) it.next()).mo31219v(), null);
        }
        this.f29996d = this.f29993a.keySet().size();
    }

    /* JADX INFO: renamed from: a */
    public final Task m32577a() {
        return this.f29995c.m44262a();
    }

    /* JADX INFO: renamed from: b */
    public final Set m32578b() {
        return this.f29993a.keySet();
    }

    /* JADX INFO: renamed from: c */
    public final void m32579c(C7909b c7909b, C7038b c7038b, String str) {
        this.f29993a.put(c7909b, c7038b);
        this.f29994b.put(c7909b, str);
        this.f29996d--;
        if (!c7038b.m29530F3()) {
            this.f29997e = true;
        }
        if (this.f29996d == 0) {
            if (!this.f29997e) {
                this.f29995c.m44264c(this.f29994b);
            } else {
                this.f29995c.m44263b(new C7483d(this.f29993a));
            }
        }
    }
}
