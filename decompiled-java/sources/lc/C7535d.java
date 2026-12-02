package lc;

import android.view.View;
import androidx.core.view.C0400o0;

/* JADX INFO: renamed from: lc.d */
/* JADX INFO: loaded from: classes2.dex */
public class C7535d {

    /* JADX INFO: renamed from: a */
    public final View f28772a;

    /* JADX INFO: renamed from: b */
    public int f28773b;

    /* JADX INFO: renamed from: c */
    public int f28774c;

    /* JADX INFO: renamed from: d */
    public int f28775d;

    /* JADX INFO: renamed from: e */
    public int f28776e;

    /* JADX INFO: renamed from: f */
    public boolean f28777f = true;

    /* JADX INFO: renamed from: g */
    public boolean f28778g = true;

    public C7535d(View view) {
        this.f28772a = view;
    }

    /* JADX INFO: renamed from: a */
    public void m31262a() {
        View view = this.f28772a;
        C0400o0.m2255X(view, this.f28775d - (view.getTop() - this.f28773b));
        View view2 = this.f28772a;
        C0400o0.m2254W(view2, this.f28776e - (view2.getLeft() - this.f28774c));
    }

    /* JADX INFO: renamed from: b */
    public int m31263b() {
        return this.f28775d;
    }

    /* JADX INFO: renamed from: c */
    public void m31264c() {
        this.f28773b = this.f28772a.getTop();
        this.f28774c = this.f28772a.getLeft();
    }

    /* JADX INFO: renamed from: d */
    public boolean m31265d(int i10) {
        if (!this.f28778g || this.f28776e == i10) {
            return false;
        }
        this.f28776e = i10;
        m31262a();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m31266e(int i10) {
        if (!this.f28777f || this.f28775d == i10) {
            return false;
        }
        this.f28775d = i10;
        m31262a();
        return true;
    }
}
