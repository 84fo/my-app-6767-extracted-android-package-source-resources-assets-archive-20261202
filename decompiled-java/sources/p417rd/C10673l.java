package p417rd;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import p216jb.C6817d;
import p216jb.C6828o;
import p216jb.C6831r;
import p457tb.C11292k;
import p457tb.C11296m;

/* JADX INFO: renamed from: rd.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C10673l {

    /* JADX INFO: renamed from: c */
    public static final C6817d f39682c = new C6817d("AgeSignalsService");

    /* JADX INFO: renamed from: a */
    public final Context f39683a;

    /* JADX INFO: renamed from: b */
    public final C6828o f39684b;

    /* JADX WARN: Type inference failed for: r6v0, types: [rd.i] */
    public C10673l(Context context) {
        this.f39683a = context;
        if (C6831r.m28798b(context)) {
            this.f39684b = new C6828o(context, f39682c, "AgeSignalsService", C10667f.f39674a, new Object() { // from class: rd.i
            }, null);
        } else {
            this.f39684b = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Task m42086d(int i10) {
        f39682c.m28766a("onError(%d)", Integer.valueOf(i10));
        return C11296m.m44271e(new C10662a(i10));
    }

    /* JADX INFO: renamed from: b */
    public final Task m42087b(C10665d c10665d) {
        C6828o c6828o = this.f39684b;
        if (c6828o == null) {
            return m42086d(-2);
        }
        if (C6831r.m28797a(this.f39683a) < 82380000) {
            return m42086d(-6);
        }
        C11292k c11292k = new C11292k();
        c6828o.m28792t(new C10671j(this, c11292k, c11292k, c10665d), c11292k);
        return c11292k.m44262a();
    }
}
